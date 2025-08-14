package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.crypto.tls.DTLSReliableHandshake;
import org.bouncycastle.crypto.tls.SessionParameters;
import org.bouncycastle.util.Arrays;

public class DTLSClientProtocol extends DTLSProtocol {

    protected static class ClientHandshakeState {
        boolean allowCertificateStatus = false;
        TlsAuthentication authentication = null;
        CertificateRequest certificateRequest = null;
        CertificateStatus certificateStatus = null;
        TlsClient client = null;
        TlsClientContextImpl clientContext = null;
        TlsCredentials clientCredentials = null;
        Hashtable clientExtensions = null;
        boolean expectSessionTicket = false;
        TlsKeyExchange keyExchange = null;
        int[] offeredCipherSuites = null;
        short[] offeredCompressionMethods = null;
        boolean resumedSession = false;
        boolean secure_renegotiation = false;
        byte[] selectedSessionID = null;
        Hashtable serverExtensions = null;
        SessionParameters sessionParameters = null;
        SessionParameters.Builder sessionParametersBuilder = null;
        TlsSession tlsSession = null;

        protected ClientHandshakeState() {
        }
    }

    public DTLSClientProtocol(SecureRandom secureRandom) {
        super(secureRandom);
    }

    protected static byte[] patchClientHelloWithCookie(byte[] bArr, byte[] bArr2) {
        int readUint8 = 35 + TlsUtils.readUint8(bArr, 34);
        int i = readUint8 + 1;
        byte[] bArr3 = new byte[(bArr.length + bArr2.length)];
        System.arraycopy(bArr, 0, bArr3, 0, readUint8);
        TlsUtils.checkUint8(bArr2.length);
        TlsUtils.writeUint8(bArr2.length, bArr3, readUint8);
        System.arraycopy(bArr2, 0, bArr3, i, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length + i, bArr.length - i);
        return bArr3;
    }

    /* access modifiers changed from: protected */
    public void abortClientHandshake(ClientHandshakeState clientHandshakeState, DTLSRecordLayer dTLSRecordLayer, short s) {
        dTLSRecordLayer.fail(s);
        invalidateSession(clientHandshakeState);
    }

    /* access modifiers changed from: protected */
    public DTLSTransport clientHandshake(ClientHandshakeState clientHandshakeState, DTLSRecordLayer dTLSRecordLayer) {
        DTLSReliableHandshake.Message message;
        Certificate certificate;
        SecurityParameters securityParameters = clientHandshakeState.clientContext.getSecurityParameters();
        DTLSReliableHandshake dTLSReliableHandshake = new DTLSReliableHandshake(clientHandshakeState.clientContext, dTLSRecordLayer);
        byte[] generateClientHello = generateClientHello(clientHandshakeState, clientHandshakeState.client);
        dTLSRecordLayer.setWriteVersion(ProtocolVersion.DTLSv10);
        dTLSReliableHandshake.sendMessage(1, generateClientHello);
        while (true) {
            DTLSReliableHandshake.Message receiveMessage = dTLSReliableHandshake.receiveMessage();
            if (receiveMessage.getType() == 3) {
                if (dTLSRecordLayer.getReadVersion().isEqualOrEarlierVersionOf(clientHandshakeState.clientContext.getClientVersion())) {
                    dTLSRecordLayer.setReadVersion((ProtocolVersion) null);
                    byte[] patchClientHelloWithCookie = patchClientHelloWithCookie(generateClientHello, processHelloVerifyRequest(clientHandshakeState, receiveMessage.getBody()));
                    dTLSReliableHandshake.resetHandshakeMessagesDigest();
                    dTLSReliableHandshake.sendMessage(1, patchClientHelloWithCookie);
                } else {
                    throw new TlsFatalAlert(47);
                }
            } else if (receiveMessage.getType() == 2) {
                ProtocolVersion readVersion = dTLSRecordLayer.getReadVersion();
                reportServerVersion(clientHandshakeState, readVersion);
                dTLSRecordLayer.setWriteVersion(readVersion);
                processServerHello(clientHandshakeState, receiveMessage.getBody());
                dTLSReliableHandshake.notifyHelloComplete();
                DTLSProtocol.applyMaxFragmentLengthExtension(dTLSRecordLayer, securityParameters.maxFragmentLength);
                if (clientHandshakeState.resumedSession) {
                    securityParameters.masterSecret = Arrays.clone(clientHandshakeState.sessionParameters.getMasterSecret());
                    dTLSRecordLayer.initPendingEpoch(clientHandshakeState.client.getCipher());
                    TlsClientContextImpl tlsClientContextImpl = clientHandshakeState.clientContext;
                    processFinished(dTLSReliableHandshake.receiveMessageBody(20), TlsUtils.calculateVerifyData(tlsClientContextImpl, ExporterLabel.server_finished, TlsProtocol.getCurrentPRFHash(tlsClientContextImpl, dTLSReliableHandshake.getHandshakeHash(), (byte[]) null)));
                    TlsClientContextImpl tlsClientContextImpl2 = clientHandshakeState.clientContext;
                    dTLSReliableHandshake.sendMessage(20, TlsUtils.calculateVerifyData(tlsClientContextImpl2, ExporterLabel.client_finished, TlsProtocol.getCurrentPRFHash(tlsClientContextImpl2, dTLSReliableHandshake.getHandshakeHash(), (byte[]) null)));
                    dTLSReliableHandshake.finish();
                    clientHandshakeState.clientContext.setResumableSession(clientHandshakeState.tlsSession);
                    clientHandshakeState.client.notifyHandshakeComplete();
                    return new DTLSTransport(dTLSRecordLayer);
                }
                invalidateSession(clientHandshakeState);
                byte[] bArr = clientHandshakeState.selectedSessionID;
                if (bArr.length > 0) {
                    clientHandshakeState.tlsSession = new TlsSessionImpl(bArr, (SessionParameters) null);
                }
                DTLSReliableHandshake.Message receiveMessage2 = dTLSReliableHandshake.receiveMessage();
                if (receiveMessage2.getType() == 23) {
                    processServerSupplementalData(clientHandshakeState, receiveMessage2.getBody());
                    receiveMessage2 = dTLSReliableHandshake.receiveMessage();
                } else {
                    clientHandshakeState.client.processServerSupplementalData((Vector) null);
                }
                TlsKeyExchange keyExchange = clientHandshakeState.client.getKeyExchange();
                clientHandshakeState.keyExchange = keyExchange;
                keyExchange.init(clientHandshakeState.clientContext);
                if (receiveMessage2.getType() == 11) {
                    certificate = processServerCertificate(clientHandshakeState, receiveMessage2.getBody());
                    message = dTLSReliableHandshake.receiveMessage();
                } else {
                    clientHandshakeState.keyExchange.skipServerCredentials();
                    message = receiveMessage2;
                    certificate = null;
                }
                if (certificate == null || certificate.isEmpty()) {
                    clientHandshakeState.allowCertificateStatus = false;
                }
                if (message.getType() == 22) {
                    processCertificateStatus(clientHandshakeState, message.getBody());
                    message = dTLSReliableHandshake.receiveMessage();
                }
                if (message.getType() == 12) {
                    processServerKeyExchange(clientHandshakeState, message.getBody());
                    message = dTLSReliableHandshake.receiveMessage();
                } else {
                    clientHandshakeState.keyExchange.skipServerKeyExchange();
                }
                if (message.getType() == 13) {
                    processCertificateRequest(clientHandshakeState, message.getBody());
                    TlsUtils.trackHashAlgorithms(dTLSReliableHandshake.getHandshakeHash(), clientHandshakeState.certificateRequest.getSupportedSignatureAlgorithms());
                    message = dTLSReliableHandshake.receiveMessage();
                }
                if (message.getType() != 14) {
                    throw new TlsFatalAlert(10);
                } else if (message.getBody().length == 0) {
                    dTLSReliableHandshake.getHandshakeHash().sealHashAlgorithms();
                    Vector clientSupplementalData = clientHandshakeState.client.getClientSupplementalData();
                    if (clientSupplementalData != null) {
                        dTLSReliableHandshake.sendMessage(23, DTLSProtocol.generateSupplementalData(clientSupplementalData));
                    }
                    CertificateRequest certificateRequest = clientHandshakeState.certificateRequest;
                    if (certificateRequest != null) {
                        TlsCredentials clientCredentials = clientHandshakeState.authentication.getClientCredentials(certificateRequest);
                        clientHandshakeState.clientCredentials = clientCredentials;
                        Certificate certificate2 = clientCredentials != null ? clientCredentials.getCertificate() : null;
                        if (certificate2 == null) {
                            certificate2 = Certificate.EMPTY_CHAIN;
                        }
                        dTLSReliableHandshake.sendMessage(11, DTLSProtocol.generateCertificate(certificate2));
                    }
                    TlsCredentials tlsCredentials = clientHandshakeState.clientCredentials;
                    if (tlsCredentials != null) {
                        clientHandshakeState.keyExchange.processClientCredentials(tlsCredentials);
                    } else {
                        clientHandshakeState.keyExchange.skipClientCredentials();
                    }
                    dTLSReliableHandshake.sendMessage(16, generateClientKeyExchange(clientHandshakeState));
                    TlsHandshakeHash prepareToFinish = dTLSReliableHandshake.prepareToFinish();
                    securityParameters.sessionHash = TlsProtocol.getCurrentPRFHash(clientHandshakeState.clientContext, prepareToFinish, (byte[]) null);
                    TlsProtocol.establishMasterSecret(clientHandshakeState.clientContext, clientHandshakeState.keyExchange);
                    dTLSRecordLayer.initPendingEpoch(clientHandshakeState.client.getCipher());
                    TlsCredentials tlsCredentials2 = clientHandshakeState.clientCredentials;
                    if (tlsCredentials2 != null && (tlsCredentials2 instanceof TlsSignerCredentials)) {
                        TlsSignerCredentials tlsSignerCredentials = (TlsSignerCredentials) tlsCredentials2;
                        SignatureAndHashAlgorithm signatureAndHashAlgorithm = TlsUtils.getSignatureAndHashAlgorithm(clientHandshakeState.clientContext, tlsSignerCredentials);
                        dTLSReliableHandshake.sendMessage(15, generateCertificateVerify(clientHandshakeState, new DigitallySigned(signatureAndHashAlgorithm, tlsSignerCredentials.generateCertificateSignature(signatureAndHashAlgorithm == null ? securityParameters.getSessionHash() : prepareToFinish.getFinalHash(signatureAndHashAlgorithm.getHash())))));
                    }
                    TlsClientContextImpl tlsClientContextImpl3 = clientHandshakeState.clientContext;
                    dTLSReliableHandshake.sendMessage(20, TlsUtils.calculateVerifyData(tlsClientContextImpl3, ExporterLabel.client_finished, TlsProtocol.getCurrentPRFHash(tlsClientContextImpl3, dTLSReliableHandshake.getHandshakeHash(), (byte[]) null)));
                    if (clientHandshakeState.expectSessionTicket) {
                        DTLSReliableHandshake.Message receiveMessage3 = dTLSReliableHandshake.receiveMessage();
                        if (receiveMessage3.getType() == 4) {
                            processNewSessionTicket(clientHandshakeState, receiveMessage3.getBody());
                        } else {
                            throw new TlsFatalAlert(10);
                        }
                    }
                    TlsClientContextImpl tlsClientContextImpl4 = clientHandshakeState.clientContext;
                    processFinished(dTLSReliableHandshake.receiveMessageBody(20), TlsUtils.calculateVerifyData(tlsClientContextImpl4, ExporterLabel.server_finished, TlsProtocol.getCurrentPRFHash(tlsClientContextImpl4, dTLSReliableHandshake.getHandshakeHash(), (byte[]) null)));
                    dTLSReliableHandshake.finish();
                    if (clientHandshakeState.tlsSession != null) {
                        clientHandshakeState.sessionParameters = new SessionParameters.Builder().setCipherSuite(securityParameters.getCipherSuite()).setCompressionAlgorithm(securityParameters.getCompressionAlgorithm()).setMasterSecret(securityParameters.getMasterSecret()).setPeerCertificate(certificate).setPSKIdentity(securityParameters.getPSKIdentity()).setSRPIdentity(securityParameters.getSRPIdentity()).setServerExtensions(clientHandshakeState.serverExtensions).build();
                        TlsSession importSession = TlsUtils.importSession(clientHandshakeState.tlsSession.getSessionID(), clientHandshakeState.sessionParameters);
                        clientHandshakeState.tlsSession = importSession;
                        clientHandshakeState.clientContext.setResumableSession(importSession);
                    }
                    clientHandshakeState.client.notifyHandshakeComplete();
                    return new DTLSTransport(dTLSRecordLayer);
                } else {
                    throw new TlsFatalAlert(50);
                }
            } else {
                throw new TlsFatalAlert(10);
            }
        }
    }

    public DTLSTransport connect(TlsClient tlsClient, DatagramTransport datagramTransport) {
        SessionParameters exportSessionParameters;
        if (tlsClient == null) {
            throw new IllegalArgumentException("'client' cannot be null");
        } else if (datagramTransport != null) {
            SecurityParameters securityParameters = new SecurityParameters();
            securityParameters.entity = 1;
            ClientHandshakeState clientHandshakeState = new ClientHandshakeState();
            clientHandshakeState.client = tlsClient;
            clientHandshakeState.clientContext = new TlsClientContextImpl(this.secureRandom, securityParameters);
            securityParameters.clientRandom = TlsProtocol.createRandomBlock(tlsClient.shouldUseGMTUnixTime(), clientHandshakeState.clientContext.getNonceRandomGenerator());
            tlsClient.init(clientHandshakeState.clientContext);
            DTLSRecordLayer dTLSRecordLayer = new DTLSRecordLayer(datagramTransport, clientHandshakeState.clientContext, tlsClient, 22);
            TlsSession sessionToResume = clientHandshakeState.client.getSessionToResume();
            if (!(sessionToResume == null || !sessionToResume.isResumable() || (exportSessionParameters = sessionToResume.exportSessionParameters()) == null)) {
                clientHandshakeState.tlsSession = sessionToResume;
                clientHandshakeState.sessionParameters = exportSessionParameters;
            }
            try {
                DTLSTransport clientHandshake = clientHandshake(clientHandshakeState, dTLSRecordLayer);
                securityParameters.clear();
                return clientHandshake;
            } catch (TlsFatalAlert e) {
                abortClientHandshake(clientHandshakeState, dTLSRecordLayer, e.getAlertDescription());
                throw e;
            } catch (IOException e2) {
                abortClientHandshake(clientHandshakeState, dTLSRecordLayer, 80);
                throw e2;
            } catch (RuntimeException e3) {
                abortClientHandshake(clientHandshakeState, dTLSRecordLayer, 80);
                throw new TlsFatalAlert(80, e3);
            } catch (Throwable th) {
                securityParameters.clear();
                throw th;
            }
        } else {
            throw new IllegalArgumentException("'transport' cannot be null");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] generateCertificateVerify(ClientHandshakeState clientHandshakeState, DigitallySigned digitallySigned) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        digitallySigned.encode(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* access modifiers changed from: protected */
    public byte[] generateClientHello(ClientHandshakeState clientHandshakeState, TlsClient tlsClient) {
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ProtocolVersion clientVersion = tlsClient.getClientVersion();
        if (clientVersion.isDTLS()) {
            TlsClientContextImpl tlsClientContextImpl = clientHandshakeState.clientContext;
            tlsClientContextImpl.setClientVersion(clientVersion);
            TlsUtils.writeVersion(clientVersion, byteArrayOutputStream);
            byteArrayOutputStream.write(tlsClientContextImpl.getSecurityParameters().getClientRandom());
            byte[] bArr2 = TlsUtils.EMPTY_BYTES;
            TlsSession tlsSession = clientHandshakeState.tlsSession;
            if (tlsSession == null || (bArr = tlsSession.getSessionID()) == null || bArr.length > 32) {
                bArr = bArr2;
            }
            TlsUtils.writeOpaque8(bArr, byteArrayOutputStream);
            TlsUtils.writeOpaque8(bArr2, byteArrayOutputStream);
            boolean isFallback = tlsClient.isFallback();
            clientHandshakeState.offeredCipherSuites = tlsClient.getCipherSuites();
            Hashtable clientExtensions = tlsClient.getClientExtensions();
            clientHandshakeState.clientExtensions = clientExtensions;
            boolean z = TlsUtils.getExtensionData(clientExtensions, TlsProtocol.EXT_RenegotiationInfo) == null;
            boolean z2 = !Arrays.contains(clientHandshakeState.offeredCipherSuites, 255);
            if (z && z2) {
                clientHandshakeState.offeredCipherSuites = Arrays.append(clientHandshakeState.offeredCipherSuites, 255);
            }
            if (isFallback && !Arrays.contains(clientHandshakeState.offeredCipherSuites, (int) CipherSuite.TLS_FALLBACK_SCSV)) {
                clientHandshakeState.offeredCipherSuites = Arrays.append(clientHandshakeState.offeredCipherSuites, (int) CipherSuite.TLS_FALLBACK_SCSV);
            }
            TlsUtils.writeUint16ArrayWithUint16Length(clientHandshakeState.offeredCipherSuites, byteArrayOutputStream);
            short[] sArr = {0};
            clientHandshakeState.offeredCompressionMethods = sArr;
            TlsUtils.writeUint8ArrayWithUint8Length(sArr, byteArrayOutputStream);
            Hashtable hashtable = clientHandshakeState.clientExtensions;
            if (hashtable != null) {
                TlsProtocol.writeExtensions(byteArrayOutputStream, hashtable);
            }
            return byteArrayOutputStream.toByteArray();
        }
        throw new TlsFatalAlert(80);
    }

    /* access modifiers changed from: protected */
    public byte[] generateClientKeyExchange(ClientHandshakeState clientHandshakeState) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        clientHandshakeState.keyExchange.generateClientKeyExchange(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* access modifiers changed from: protected */
    public void invalidateSession(ClientHandshakeState clientHandshakeState) {
        SessionParameters sessionParameters = clientHandshakeState.sessionParameters;
        if (sessionParameters != null) {
            sessionParameters.clear();
            clientHandshakeState.sessionParameters = null;
        }
        TlsSession tlsSession = clientHandshakeState.tlsSession;
        if (tlsSession != null) {
            tlsSession.invalidate();
            clientHandshakeState.tlsSession = null;
        }
    }

    /* access modifiers changed from: protected */
    public void processCertificateRequest(ClientHandshakeState clientHandshakeState, byte[] bArr) {
        if (clientHandshakeState.authentication != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            clientHandshakeState.certificateRequest = CertificateRequest.parse(clientHandshakeState.clientContext, byteArrayInputStream);
            TlsProtocol.assertEmpty(byteArrayInputStream);
            clientHandshakeState.keyExchange.validateCertificateRequest(clientHandshakeState.certificateRequest);
            return;
        }
        throw new TlsFatalAlert(40);
    }

    /* access modifiers changed from: protected */
    public void processCertificateStatus(ClientHandshakeState clientHandshakeState, byte[] bArr) {
        if (clientHandshakeState.allowCertificateStatus) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            clientHandshakeState.certificateStatus = CertificateStatus.parse(byteArrayInputStream);
            TlsProtocol.assertEmpty(byteArrayInputStream);
            return;
        }
        throw new TlsFatalAlert(10);
    }

    /* access modifiers changed from: protected */
    public byte[] processHelloVerifyRequest(ClientHandshakeState clientHandshakeState, byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ProtocolVersion readVersion = TlsUtils.readVersion(byteArrayInputStream);
        byte[] readOpaque8 = TlsUtils.readOpaque8(byteArrayInputStream);
        TlsProtocol.assertEmpty(byteArrayInputStream);
        if (!readVersion.isEqualOrEarlierVersionOf(clientHandshakeState.clientContext.getClientVersion())) {
            throw new TlsFatalAlert(47);
        } else if (ProtocolVersion.DTLSv12.isEqualOrEarlierVersionOf(readVersion) || readOpaque8.length <= 32) {
            return readOpaque8;
        } else {
            throw new TlsFatalAlert(47);
        }
    }

    /* access modifiers changed from: protected */
    public void processNewSessionTicket(ClientHandshakeState clientHandshakeState, byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        NewSessionTicket parse = NewSessionTicket.parse(byteArrayInputStream);
        TlsProtocol.assertEmpty(byteArrayInputStream);
        clientHandshakeState.client.notifyNewSessionTicket(parse);
    }

    /* access modifiers changed from: protected */
    public Certificate processServerCertificate(ClientHandshakeState clientHandshakeState, byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        Certificate parse = Certificate.parse(byteArrayInputStream);
        TlsProtocol.assertEmpty(byteArrayInputStream);
        clientHandshakeState.keyExchange.processServerCertificate(parse);
        TlsAuthentication authentication = clientHandshakeState.client.getAuthentication();
        clientHandshakeState.authentication = authentication;
        authentication.notifyServerCertificate(parse);
        return parse;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0031, code lost:
        r2 = r9.tlsSession;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void processServerHello(org.bouncycastle.crypto.tls.DTLSClientProtocol.ClientHandshakeState r9, byte[] r10) {
        /*
            r8 = this;
            org.bouncycastle.crypto.tls.TlsClientContextImpl r0 = r9.clientContext
            org.bouncycastle.crypto.tls.SecurityParameters r0 = r0.getSecurityParameters()
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r10)
            org.bouncycastle.crypto.tls.ProtocolVersion r10 = org.bouncycastle.crypto.tls.TlsUtils.readVersion(r1)
            r8.reportServerVersion(r9, r10)
            r10 = 32
            byte[] r2 = org.bouncycastle.crypto.tls.TlsUtils.readFully((int) r10, (java.io.InputStream) r1)
            r0.serverRandom = r2
            byte[] r2 = org.bouncycastle.crypto.tls.TlsUtils.readOpaque8(r1)
            r9.selectedSessionID = r2
            int r3 = r2.length
            r4 = 47
            if (r3 > r10) goto L_0x0174
            org.bouncycastle.crypto.tls.TlsClient r10 = r9.client
            r10.notifySessionID(r2)
            byte[] r10 = r9.selectedSessionID
            int r2 = r10.length
            r3 = 0
            r5 = 1
            if (r2 <= 0) goto L_0x0041
            org.bouncycastle.crypto.tls.TlsSession r2 = r9.tlsSession
            if (r2 == 0) goto L_0x0041
            byte[] r2 = r2.getSessionID()
            boolean r10 = org.bouncycastle.util.Arrays.areEqual((byte[]) r10, (byte[]) r2)
            if (r10 == 0) goto L_0x0041
            r10 = r5
            goto L_0x0042
        L_0x0041:
            r10 = r3
        L_0x0042:
            r9.resumedSession = r10
            int r10 = org.bouncycastle.crypto.tls.TlsUtils.readUint16(r1)
            int[] r2 = r9.offeredCipherSuites
            boolean r2 = org.bouncycastle.util.Arrays.contains((int[]) r2, (int) r10)
            if (r2 == 0) goto L_0x016e
            if (r10 == 0) goto L_0x016e
            boolean r2 = org.bouncycastle.crypto.tls.CipherSuite.isSCSV(r10)
            if (r2 != 0) goto L_0x016e
            org.bouncycastle.crypto.tls.TlsClientContextImpl r2 = r9.clientContext
            org.bouncycastle.crypto.tls.ProtocolVersion r2 = r2.getServerVersion()
            boolean r2 = org.bouncycastle.crypto.tls.TlsUtils.isValidCipherSuiteForVersion(r10, r2)
            if (r2 == 0) goto L_0x016e
            org.bouncycastle.crypto.tls.DTLSProtocol.validateSelectedCipherSuite(r10, r4)
            org.bouncycastle.crypto.tls.TlsClient r2 = r9.client
            r2.notifySelectedCipherSuite(r10)
            short r2 = org.bouncycastle.crypto.tls.TlsUtils.readUint8(r1)
            short[] r6 = r9.offeredCompressionMethods
            boolean r6 = org.bouncycastle.util.Arrays.contains((short[]) r6, (short) r2)
            if (r6 == 0) goto L_0x0168
            org.bouncycastle.crypto.tls.TlsClient r6 = r9.client
            r6.notifySelectedCompressionMethod(r2)
            java.util.Hashtable r1 = org.bouncycastle.crypto.tls.TlsProtocol.readExtensions(r1)
            r9.serverExtensions = r1
            if (r1 == 0) goto L_0x00af
            java.util.Enumeration r1 = r1.keys()
        L_0x0089:
            boolean r6 = r1.hasMoreElements()
            if (r6 == 0) goto L_0x00af
            java.lang.Object r6 = r1.nextElement()
            java.lang.Integer r6 = (java.lang.Integer) r6
            java.lang.Integer r7 = org.bouncycastle.crypto.tls.TlsProtocol.EXT_RenegotiationInfo
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x009e
            goto L_0x0089
        L_0x009e:
            java.util.Hashtable r7 = r9.clientExtensions
            byte[] r6 = org.bouncycastle.crypto.tls.TlsUtils.getExtensionData(r7, r6)
            if (r6 == 0) goto L_0x00a7
            goto L_0x0089
        L_0x00a7:
            org.bouncycastle.crypto.tls.TlsFatalAlert r9 = new org.bouncycastle.crypto.tls.TlsFatalAlert
            r10 = 110(0x6e, float:1.54E-43)
            r9.<init>(r10)
            throw r9
        L_0x00af:
            java.util.Hashtable r1 = r9.serverExtensions
            java.lang.Integer r6 = org.bouncycastle.crypto.tls.TlsProtocol.EXT_RenegotiationInfo
            byte[] r1 = org.bouncycastle.crypto.tls.TlsUtils.getExtensionData(r1, r6)
            if (r1 == 0) goto L_0x00d0
            r9.secure_renegotiation = r5
            byte[] r6 = org.bouncycastle.crypto.tls.TlsUtils.EMPTY_BYTES
            byte[] r6 = org.bouncycastle.crypto.tls.TlsProtocol.createRenegotiationInfo(r6)
            boolean r1 = org.bouncycastle.util.Arrays.constantTimeAreEqual(r1, r6)
            if (r1 == 0) goto L_0x00c8
            goto L_0x00d0
        L_0x00c8:
            org.bouncycastle.crypto.tls.TlsFatalAlert r9 = new org.bouncycastle.crypto.tls.TlsFatalAlert
            r10 = 40
            r9.<init>(r10)
            throw r9
        L_0x00d0:
            org.bouncycastle.crypto.tls.TlsClient r1 = r9.client
            boolean r6 = r9.secure_renegotiation
            r1.notifySecureRenegotiation(r6)
            java.util.Hashtable r1 = r9.clientExtensions
            java.util.Hashtable r6 = r9.serverExtensions
            boolean r7 = r9.resumedSession
            if (r7 == 0) goto L_0x00fd
            org.bouncycastle.crypto.tls.SessionParameters r1 = r9.sessionParameters
            int r1 = r1.getCipherSuite()
            if (r10 != r1) goto L_0x00f7
            org.bouncycastle.crypto.tls.SessionParameters r1 = r9.sessionParameters
            short r1 = r1.getCompressionAlgorithm()
            if (r2 != r1) goto L_0x00f7
            org.bouncycastle.crypto.tls.SessionParameters r1 = r9.sessionParameters
            java.util.Hashtable r6 = r1.readServerExtensions()
            r1 = 0
            goto L_0x00fd
        L_0x00f7:
            org.bouncycastle.crypto.tls.TlsFatalAlert r9 = new org.bouncycastle.crypto.tls.TlsFatalAlert
            r9.<init>(r4)
            throw r9
        L_0x00fd:
            r0.cipherSuite = r10
            r0.compressionAlgorithm = r2
            if (r6 == 0) goto L_0x0150
            boolean r10 = org.bouncycastle.crypto.tls.TlsExtensionsUtils.hasEncryptThenMACExtension(r6)
            if (r10 == 0) goto L_0x011a
            int r2 = r0.getCipherSuite()
            boolean r2 = org.bouncycastle.crypto.tls.TlsUtils.isBlockCipherSuite(r2)
            if (r2 == 0) goto L_0x0114
            goto L_0x011a
        L_0x0114:
            org.bouncycastle.crypto.tls.TlsFatalAlert r9 = new org.bouncycastle.crypto.tls.TlsFatalAlert
            r9.<init>(r4)
            throw r9
        L_0x011a:
            r0.encryptThenMAC = r10
            boolean r10 = org.bouncycastle.crypto.tls.TlsExtensionsUtils.hasExtendedMasterSecretExtension(r6)
            r0.extendedMasterSecret = r10
            boolean r10 = r9.resumedSession
            short r10 = org.bouncycastle.crypto.tls.DTLSProtocol.evaluateMaxFragmentLengthExtension(r10, r1, r6, r4)
            r0.maxFragmentLength = r10
            boolean r10 = org.bouncycastle.crypto.tls.TlsExtensionsUtils.hasTruncatedHMacExtension(r6)
            r0.truncatedHMac = r10
            boolean r10 = r9.resumedSession
            if (r10 != 0) goto L_0x013e
            java.lang.Integer r10 = org.bouncycastle.crypto.tls.TlsExtensionsUtils.EXT_status_request
            boolean r10 = org.bouncycastle.crypto.tls.TlsUtils.hasExpectedEmptyExtensionData(r6, r10, r4)
            if (r10 == 0) goto L_0x013e
            r10 = r5
            goto L_0x013f
        L_0x013e:
            r10 = r3
        L_0x013f:
            r9.allowCertificateStatus = r10
            boolean r10 = r9.resumedSession
            if (r10 != 0) goto L_0x014e
            java.lang.Integer r10 = org.bouncycastle.crypto.tls.TlsProtocol.EXT_SessionTicket
            boolean r10 = org.bouncycastle.crypto.tls.TlsUtils.hasExpectedEmptyExtensionData(r6, r10, r4)
            if (r10 == 0) goto L_0x014e
            r3 = r5
        L_0x014e:
            r9.expectSessionTicket = r3
        L_0x0150:
            if (r1 == 0) goto L_0x0157
            org.bouncycastle.crypto.tls.TlsClient r10 = r9.client
            r10.processServerExtensions(r6)
        L_0x0157:
            org.bouncycastle.crypto.tls.TlsClientContextImpl r9 = r9.clientContext
            int r10 = r0.getCipherSuite()
            int r9 = org.bouncycastle.crypto.tls.TlsProtocol.getPRFAlgorithm(r9, r10)
            r0.prfAlgorithm = r9
            r9 = 12
            r0.verifyDataLength = r9
            return
        L_0x0168:
            org.bouncycastle.crypto.tls.TlsFatalAlert r9 = new org.bouncycastle.crypto.tls.TlsFatalAlert
            r9.<init>(r4)
            throw r9
        L_0x016e:
            org.bouncycastle.crypto.tls.TlsFatalAlert r9 = new org.bouncycastle.crypto.tls.TlsFatalAlert
            r9.<init>(r4)
            throw r9
        L_0x0174:
            org.bouncycastle.crypto.tls.TlsFatalAlert r9 = new org.bouncycastle.crypto.tls.TlsFatalAlert
            r9.<init>(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.tls.DTLSClientProtocol.processServerHello(org.bouncycastle.crypto.tls.DTLSClientProtocol$ClientHandshakeState, byte[]):void");
    }

    /* access modifiers changed from: protected */
    public void processServerKeyExchange(ClientHandshakeState clientHandshakeState, byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        clientHandshakeState.keyExchange.processServerKeyExchange(byteArrayInputStream);
        TlsProtocol.assertEmpty(byteArrayInputStream);
    }

    /* access modifiers changed from: protected */
    public void processServerSupplementalData(ClientHandshakeState clientHandshakeState, byte[] bArr) {
        clientHandshakeState.client.processServerSupplementalData(TlsProtocol.readSupplementalDataMessage(new ByteArrayInputStream(bArr)));
    }

    /* access modifiers changed from: protected */
    public void reportServerVersion(ClientHandshakeState clientHandshakeState, ProtocolVersion protocolVersion) {
        TlsClientContextImpl tlsClientContextImpl = clientHandshakeState.clientContext;
        ProtocolVersion serverVersion = tlsClientContextImpl.getServerVersion();
        if (serverVersion == null) {
            tlsClientContextImpl.setServerVersion(protocolVersion);
            clientHandshakeState.client.notifyServerVersion(protocolVersion);
        } else if (!serverVersion.equals(protocolVersion)) {
            throw new TlsFatalAlert(47);
        }
    }
}
