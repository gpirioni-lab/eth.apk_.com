package org.bouncycastle.crypto.tls;

import org.bouncycastle.asn1.cmc.BodyPartID;

class DTLSRecordLayer implements DatagramTransport {
    private static final int MAX_FRAGMENT_LENGTH = 16384;
    private static final int RECORD_HEADER_LENGTH = 13;
    private static final long RETRANSMIT_TIMEOUT = 240000;
    private static final long TCP_MSL = 120000;
    private volatile boolean closed = false;
    private final TlsContext context;
    private DTLSEpoch currentEpoch;
    private volatile boolean failed = false;
    private volatile boolean inHandshake;
    private final TlsPeer peer;
    private DTLSEpoch pendingEpoch;
    private volatile int plaintextLimit;
    private DTLSEpoch readEpoch;
    private volatile ProtocolVersion readVersion = null;
    private final ByteQueue recordQueue = new ByteQueue();
    private DTLSHandshakeRetransmit retransmit = null;
    private DTLSEpoch retransmitEpoch = null;
    private long retransmitExpiry = 0;
    private final DatagramTransport transport;
    private DTLSEpoch writeEpoch;
    private volatile ProtocolVersion writeVersion = null;

    DTLSRecordLayer(DatagramTransport datagramTransport, TlsContext tlsContext, TlsPeer tlsPeer, short s) {
        this.transport = datagramTransport;
        this.context = tlsContext;
        this.peer = tlsPeer;
        this.inHandshake = true;
        DTLSEpoch dTLSEpoch = new DTLSEpoch(0, new TlsNullCipher(tlsContext));
        this.currentEpoch = dTLSEpoch;
        this.pendingEpoch = null;
        this.readEpoch = dTLSEpoch;
        this.writeEpoch = dTLSEpoch;
        setPlaintextLimit(16384);
    }

    private void closeTransport() {
        if (!this.closed) {
            try {
                if (!this.failed) {
                    warn(0, (String) null);
                }
                this.transport.close();
            } catch (Exception unused) {
            }
            this.closed = true;
        }
    }

    private static long getMacSequenceNumber(int i, long j) {
        return ((((long) i) & BodyPartID.bodyIdMax) << 48) | j;
    }

    private void raiseAlert(short s, short s2, String str, Throwable th) {
        this.peer.notifyAlertRaised(s, s2, str, th);
        sendRecord(21, new byte[]{(byte) s, (byte) s2}, 0, 2);
    }

    private int receiveRecord(byte[] bArr, int i, int i2, int i3) {
        int readUint16;
        int i4;
        if (this.recordQueue.available() > 0) {
            if (this.recordQueue.available() >= 13) {
                byte[] bArr2 = new byte[2];
                this.recordQueue.read(bArr2, 0, 2, 11);
                i4 = TlsUtils.readUint16(bArr2, 0);
            } else {
                i4 = 0;
            }
            int min = Math.min(this.recordQueue.available(), i4 + 13);
            this.recordQueue.removeData(bArr, i, min, 0);
            return min;
        }
        int receive = this.transport.receive(bArr, i, i2, i3);
        if (receive < 13 || receive <= (readUint16 = TlsUtils.readUint16(bArr, i + 11) + 13)) {
            return receive;
        }
        this.recordQueue.addData(bArr, i + readUint16, receive - readUint16);
        return readUint16;
    }

    private void sendRecord(short s, byte[] bArr, int i, int i2) {
        short s2 = s;
        int i3 = i2;
        if (this.writeVersion != null) {
            if (i3 > this.plaintextLimit) {
                throw new TlsFatalAlert(80);
            } else if (i3 >= 1 || s2 == 23) {
                int epoch = this.writeEpoch.getEpoch();
                long allocateSequenceNumber = this.writeEpoch.allocateSequenceNumber();
                byte[] encodePlaintext = this.writeEpoch.getCipher().encodePlaintext(getMacSequenceNumber(epoch, allocateSequenceNumber), s, bArr, i, i2);
                int length = encodePlaintext.length + 13;
                byte[] bArr2 = new byte[length];
                TlsUtils.writeUint8(s, bArr2, 0);
                TlsUtils.writeVersion(this.writeVersion, bArr2, 1);
                TlsUtils.writeUint16(epoch, bArr2, 3);
                TlsUtils.writeUint48(allocateSequenceNumber, bArr2, 5);
                TlsUtils.writeUint16(encodePlaintext.length, bArr2, 11);
                System.arraycopy(encodePlaintext, 0, bArr2, 13, encodePlaintext.length);
                this.transport.send(bArr2, 0, length);
            } else {
                throw new TlsFatalAlert(80);
            }
        }
    }

    public void close() {
        if (!this.closed) {
            if (this.inHandshake) {
                warn(90, "User canceled handshake");
            }
            closeTransport();
        }
    }

    /* access modifiers changed from: package-private */
    public void fail(short s) {
        if (!this.closed) {
            try {
                raiseAlert(2, s, (String) null, (Throwable) null);
            } catch (Exception unused) {
            }
            this.failed = true;
            closeTransport();
        }
    }

    /* access modifiers changed from: package-private */
    public void failed() {
        if (!this.closed) {
            this.failed = true;
            closeTransport();
        }
    }

    /* access modifiers changed from: package-private */
    public int getReadEpoch() {
        return this.readEpoch.getEpoch();
    }

    /* access modifiers changed from: package-private */
    public ProtocolVersion getReadVersion() {
        return this.readVersion;
    }

    public int getReceiveLimit() {
        return Math.min(this.plaintextLimit, this.readEpoch.getCipher().getPlaintextLimit(this.transport.getReceiveLimit() - 13));
    }

    public int getSendLimit() {
        return Math.min(this.plaintextLimit, this.writeEpoch.getCipher().getPlaintextLimit(this.transport.getSendLimit() - 13));
    }

    /* access modifiers changed from: package-private */
    public void handshakeSuccessful(DTLSHandshakeRetransmit dTLSHandshakeRetransmit) {
        DTLSEpoch dTLSEpoch = this.readEpoch;
        DTLSEpoch dTLSEpoch2 = this.currentEpoch;
        if (dTLSEpoch == dTLSEpoch2 || this.writeEpoch == dTLSEpoch2) {
            throw new IllegalStateException();
        }
        if (dTLSHandshakeRetransmit != null) {
            this.retransmit = dTLSHandshakeRetransmit;
            this.retransmitEpoch = dTLSEpoch2;
            this.retransmitExpiry = System.currentTimeMillis() + RETRANSMIT_TIMEOUT;
        }
        this.inHandshake = false;
        this.currentEpoch = this.pendingEpoch;
        this.pendingEpoch = null;
    }

    /* access modifiers changed from: package-private */
    public void initPendingEpoch(TlsCipher tlsCipher) {
        if (this.pendingEpoch == null) {
            this.pendingEpoch = new DTLSEpoch(this.writeEpoch.getEpoch() + 1, tlsCipher);
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v1, types: [org.bouncycastle.crypto.tls.DTLSEpoch, org.bouncycastle.crypto.tls.DTLSHandshakeRetransmit] */
    /* JADX WARNING: type inference failed for: r1v21 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int receive(byte[] r19, int r20, int r21, int r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = r1
        L_0x0004:
            int r3 = r18.getReceiveLimit()
            r4 = r21
            int r3 = java.lang.Math.min(r4, r3)
            r5 = 13
            int r3 = r3 + r5
            if (r2 == 0) goto L_0x0016
            int r6 = r2.length
            if (r6 >= r3) goto L_0x0018
        L_0x0016:
            byte[] r2 = new byte[r3]
        L_0x0018:
            org.bouncycastle.crypto.tls.DTLSHandshakeRetransmit r6 = r0.retransmit
            if (r6 == 0) goto L_0x002a
            long r6 = java.lang.System.currentTimeMillis()
            long r8 = r0.retransmitExpiry
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L_0x002a
            r0.retransmit = r1
            r0.retransmitEpoch = r1
        L_0x002a:
            r13 = 0
            r14 = r22
            int r3 = r0.receiveRecord(r2, r13, r3, r14)
            if (r3 >= 0) goto L_0x0034
            return r3
        L_0x0034:
            if (r3 >= r5) goto L_0x003b
        L_0x0036:
            r5 = r19
            r6 = r20
            goto L_0x0004
        L_0x003b:
            r6 = 11
            int r6 = org.bouncycastle.crypto.tls.TlsUtils.readUint16(r2, r6)
            int r6 = r6 + r5
            if (r3 == r6) goto L_0x0045
            goto L_0x0036
        L_0x0045:
            short r5 = org.bouncycastle.crypto.tls.TlsUtils.readUint8(r2, r13)
            switch(r5) {
                case 20: goto L_0x004d;
                case 21: goto L_0x004d;
                case 22: goto L_0x004d;
                case 23: goto L_0x004d;
                case 24: goto L_0x004d;
                default: goto L_0x004c;
            }
        L_0x004c:
            goto L_0x0036
        L_0x004d:
            r6 = 3
            int r15 = org.bouncycastle.crypto.tls.TlsUtils.readUint16(r2, r6)
            org.bouncycastle.crypto.tls.DTLSEpoch r6 = r0.readEpoch
            int r6 = r6.getEpoch()
            if (r15 != r6) goto L_0x005f
            org.bouncycastle.crypto.tls.DTLSEpoch r6 = r0.readEpoch
        L_0x005c:
            r16 = r6
            goto L_0x0072
        L_0x005f:
            r6 = 22
            if (r5 != r6) goto L_0x0070
            org.bouncycastle.crypto.tls.DTLSEpoch r6 = r0.retransmitEpoch
            if (r6 == 0) goto L_0x0070
            int r6 = r6.getEpoch()
            if (r15 != r6) goto L_0x0070
            org.bouncycastle.crypto.tls.DTLSEpoch r6 = r0.retransmitEpoch
            goto L_0x005c
        L_0x0070:
            r16 = r1
        L_0x0072:
            if (r16 != 0) goto L_0x0075
            goto L_0x0036
        L_0x0075:
            r6 = 5
            long r11 = org.bouncycastle.crypto.tls.TlsUtils.readUint48(r2, r6)
            org.bouncycastle.crypto.tls.DTLSReplayWindow r6 = r16.getReplayWindow()
            boolean r6 = r6.shouldDiscard(r11)
            if (r6 == 0) goto L_0x0085
            goto L_0x0036
        L_0x0085:
            r10 = 1
            org.bouncycastle.crypto.tls.ProtocolVersion r9 = org.bouncycastle.crypto.tls.TlsUtils.readVersion(r2, r10)
            boolean r6 = r9.isDTLS()
            if (r6 != 0) goto L_0x0091
            goto L_0x0036
        L_0x0091:
            org.bouncycastle.crypto.tls.ProtocolVersion r6 = r0.readVersion
            if (r6 == 0) goto L_0x009e
            org.bouncycastle.crypto.tls.ProtocolVersion r6 = r0.readVersion
            boolean r6 = r6.equals((org.bouncycastle.crypto.tls.ProtocolVersion) r9)
            if (r6 != 0) goto L_0x009e
            goto L_0x0036
        L_0x009e:
            org.bouncycastle.crypto.tls.TlsCipher r6 = r16.getCipher()
            int r7 = r16.getEpoch()
            long r7 = getMacSequenceNumber(r7, r11)
            r17 = 13
            int r3 = r3 + -13
            r1 = r9
            r9 = r5
            r10 = r2
            r13 = r11
            r11 = r17
            r12 = r3
            byte[] r3 = r6.decodeCiphertext(r7, r9, r10, r11, r12)
            org.bouncycastle.crypto.tls.DTLSReplayWindow r6 = r16.getReplayWindow()
            r6.reportAuthenticated(r13)
            int r6 = r3.length
            int r7 = r0.plaintextLimit
            if (r6 <= r7) goto L_0x00cc
        L_0x00c5:
            r5 = r19
            r6 = r20
            r1 = 0
            goto L_0x0004
        L_0x00cc:
            org.bouncycastle.crypto.tls.ProtocolVersion r6 = r0.readVersion
            if (r6 != 0) goto L_0x00d2
            r0.readVersion = r1
        L_0x00d2:
            switch(r5) {
                case 20: goto L_0x010b;
                case 21: goto L_0x00e9;
                case 22: goto L_0x00db;
                case 23: goto L_0x00d6;
                case 24: goto L_0x00c5;
                default: goto L_0x00d5;
            }
        L_0x00d5:
            goto L_0x0120
        L_0x00d6:
            boolean r1 = r0.inHandshake
            if (r1 == 0) goto L_0x0120
            goto L_0x00c5
        L_0x00db:
            boolean r1 = r0.inHandshake
            if (r1 != 0) goto L_0x0120
            org.bouncycastle.crypto.tls.DTLSHandshakeRetransmit r1 = r0.retransmit
            if (r1 == 0) goto L_0x00c5
            int r5 = r3.length
            r6 = 0
            r1.receivedHandshakeRecord(r15, r3, r6, r5)
            goto L_0x00c5
        L_0x00e9:
            r6 = 0
            int r1 = r3.length
            r5 = 2
            if (r1 != r5) goto L_0x00c5
            byte r1 = r3[r6]
            short r1 = (short) r1
            r6 = 1
            byte r3 = r3[r6]
            short r3 = (short) r3
            org.bouncycastle.crypto.tls.TlsPeer r6 = r0.peer
            r6.notifyAlertReceived(r1, r3)
            if (r1 == r5) goto L_0x0102
            if (r3 != 0) goto L_0x00c5
            r18.closeTransport()
            goto L_0x00c5
        L_0x0102:
            r18.failed()
            org.bouncycastle.crypto.tls.TlsFatalAlert r1 = new org.bouncycastle.crypto.tls.TlsFatalAlert
            r1.<init>(r3)
            throw r1
        L_0x010b:
            r6 = 1
            r13 = 0
        L_0x010d:
            int r1 = r3.length
            if (r13 >= r1) goto L_0x00c5
            short r1 = org.bouncycastle.crypto.tls.TlsUtils.readUint8(r3, r13)
            if (r1 == r6) goto L_0x0117
            goto L_0x011d
        L_0x0117:
            org.bouncycastle.crypto.tls.DTLSEpoch r1 = r0.pendingEpoch
            if (r1 == 0) goto L_0x011d
            r0.readEpoch = r1
        L_0x011d:
            int r13 = r13 + 1
            goto L_0x010d
        L_0x0120:
            boolean r1 = r0.inHandshake
            if (r1 != 0) goto L_0x012d
            org.bouncycastle.crypto.tls.DTLSHandshakeRetransmit r1 = r0.retransmit
            if (r1 == 0) goto L_0x012d
            r1 = 0
            r0.retransmit = r1
            r0.retransmitEpoch = r1
        L_0x012d:
            int r1 = r3.length
            r5 = r19
            r6 = r20
            r2 = 0
            java.lang.System.arraycopy(r3, r2, r5, r6, r1)
            int r1 = r3.length
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.tls.DTLSRecordLayer.receive(byte[], int, int, int):int");
    }

    /* access modifiers changed from: package-private */
    public void resetWriteEpoch() {
        DTLSEpoch dTLSEpoch = this.retransmitEpoch;
        if (dTLSEpoch == null) {
            dTLSEpoch = this.currentEpoch;
        }
        this.writeEpoch = dTLSEpoch;
    }

    public void send(byte[] bArr, int i, int i2) {
        short s;
        if (this.inHandshake || this.writeEpoch == this.retransmitEpoch) {
            if (TlsUtils.readUint8(bArr, i) == 20) {
                DTLSEpoch dTLSEpoch = this.inHandshake ? this.pendingEpoch : this.writeEpoch == this.retransmitEpoch ? this.currentEpoch : null;
                if (dTLSEpoch != null) {
                    sendRecord(20, new byte[]{1}, 0, 1);
                    this.writeEpoch = dTLSEpoch;
                } else {
                    throw new IllegalStateException();
                }
            }
            s = 22;
        } else {
            s = 23;
        }
        sendRecord(s, bArr, i, i2);
    }

    /* access modifiers changed from: package-private */
    public void setPlaintextLimit(int i) {
        this.plaintextLimit = i;
    }

    /* access modifiers changed from: package-private */
    public void setReadVersion(ProtocolVersion protocolVersion) {
        this.readVersion = protocolVersion;
    }

    /* access modifiers changed from: package-private */
    public void setWriteVersion(ProtocolVersion protocolVersion) {
        this.writeVersion = protocolVersion;
    }

    /* access modifiers changed from: package-private */
    public void warn(short s, String str) {
        raiseAlert(1, s, str, (Throwable) null);
    }
}
