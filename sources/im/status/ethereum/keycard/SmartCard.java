package im.status.ethereum.keycard;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.nfc.NfcAdapter;
import android.os.Bundle;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import im.status.keycard.android.NFCCardManager;
import im.status.keycard.applet.ApplicationInfo;
import im.status.keycard.applet.ApplicationStatus;
import im.status.keycard.applet.BIP32KeyPair;
import im.status.keycard.applet.CashCommandSet;
import im.status.keycard.applet.Certificate;
import im.status.keycard.applet.KeyPath;
import im.status.keycard.applet.KeycardCommandSet;
import im.status.keycard.applet.Metadata;
import im.status.keycard.applet.Mnemonic;
import im.status.keycard.applet.Pairing;
import im.status.keycard.applet.RecoverableSignature;
import im.status.keycard.globalplatform.GlobalPlatformCommandSet;
import im.status.keycard.io.APDUException;
import im.status.keycard.io.APDUResponse;
import im.status.keycard.io.CardChannel;
import im.status.keycard.io.CardListener;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
import org.bouncycastle.util.encoders.Hex;

public class SmartCard extends BroadcastReceiver implements CardListener {
    private String[] caPubKeys;
    private CardChannel cardChannel;
    private NFCCardManager cardManager;
    private EventEmitter eventEmitter;
    private volatile boolean listening = false;
    private final Object lock = new Object();
    private NfcAdapter nfcAdapter;
    private HashMap pairings;
    private String skipVerificationUID;
    private boolean started = false;

    public SmartCard(ReactContext reactContext) {
        NFCCardManager nFCCardManager = new NFCCardManager();
        this.cardManager = nFCCardManager;
        nFCCardManager.setCardListener(this);
        this.eventEmitter = new EventEmitter(reactContext);
        this.pairings = new HashMap();
        this.caPubKeys = new String[0];
        this.skipVerificationUID = "";
    }

    public void log(String str) {
        Log.d("SmartCard", str);
    }

    public boolean start(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (!this.started) {
            this.nfcAdapter = NfcAdapter.getDefaultAdapter(activity.getBaseContext());
            this.cardManager.start();
            this.started = true;
        }
        if (this.nfcAdapter != null) {
            activity.registerReceiver(this, new IntentFilter("android.nfc.action.ADAPTER_STATE_CHANGED"));
            this.nfcAdapter.enableReaderMode(activity, this.cardManager, 129, (Bundle) null);
            return true;
        }
        log("not support in this device");
        return false;
    }

    public void startNFC() {
        synchronized (this.lock) {
            this.listening = true;
            if (this.cardChannel != null) {
                this.eventEmitter.emit("keyCardOnConnected", (WritableMap) null);
            }
        }
    }

    public void stopNFC() {
        synchronized (this.lock) {
            this.listening = false;
        }
    }

    public void onConnected(CardChannel cardChannel2) {
        synchronized (this.lock) {
            this.cardChannel = cardChannel2;
            if (this.listening) {
                this.eventEmitter.emit("keyCardOnConnected", (WritableMap) null);
            }
        }
    }

    public void onDisconnected() {
        synchronized (this.lock) {
            this.cardChannel = null;
            if (this.listening) {
                this.eventEmitter.emit("keyCardOnDisconnected", (WritableMap) null);
            }
        }
    }

    public void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("android.nfc.extra.ADAPTER_STATE", 1);
        if (intExtra == 1) {
            this.eventEmitter.emit("keyCardOnNFCDisabled", (WritableMap) null);
            log("NFC OFF");
        } else if (intExtra != 3) {
            log("other");
        } else {
            this.eventEmitter.emit("keyCardOnNFCEnabled", (WritableMap) null);
            log("NFC ON");
        }
    }

    public boolean isNfcSupported(Activity activity) {
        return activity != null && activity.getPackageManager().hasSystemFeature("android.hardware.nfc");
    }

    public boolean isNfcEnabled() {
        NfcAdapter nfcAdapter2 = this.nfcAdapter;
        if (nfcAdapter2 != null) {
            return nfcAdapter2.isEnabled();
        }
        return false;
    }

    public SmartCardSecrets init(String str) {
        KeycardCommandSet commandSet = commandSet();
        commandSet.select().checkOK();
        SmartCardSecrets generate = SmartCardSecrets.generate(str);
        commandSet.init(generate.getPin(), generate.getPuk(), generate.getPairingPassword()).checkOK();
        return generate;
    }

    public String pair(String str) {
        KeycardCommandSet commandSet = commandSet();
        Log.i("SmartCard", "Applet selection successful");
        ApplicationInfo applicationInfo = new ApplicationInfo(commandSet.select().checkOK().getData());
        String hexString = Hex.toHexString(applicationInfo.getInstanceUID());
        Log.i("SmartCard", "Instance UID: " + hexString);
        Log.i("SmartCard", "Key UID: " + Hex.toHexString(applicationInfo.getKeyUID()));
        Log.i("SmartCard", "Secure channel public key: " + Hex.toHexString(applicationInfo.getSecureChannelPubKey()));
        Log.i("SmartCard", "Application version: " + applicationInfo.getAppVersionString());
        Log.i("SmartCard", "Free pairing slots: " + applicationInfo.getFreePairingSlots());
        commandSet.autoPair(str);
        Pairing pairing = commandSet.getPairing();
        this.pairings.put(hexString, pairing.toBase64());
        return pairing.toBase64();
    }

    public String generateMnemonic(String str) {
        Mnemonic mnemonic = new Mnemonic(securedCommandSet().generateMnemonic(4).checkOK().getData());
        Scanner scanner = new Scanner(str);
        ArrayList arrayList = new ArrayList();
        while (scanner.hasNextLine()) {
            arrayList.add(scanner.nextLine());
        }
        scanner.close();
        mnemonic.setWordlist((String[]) arrayList.toArray(new String[2048]));
        return mnemonic.toMnemonicPhrase();
    }

    public void saveMnemonic(String str, String str2) {
        authenticatedCommandSet(str2).loadKey(Mnemonic.toBinarySeed(str, ""));
        log("seed loaded to card");
    }

    public boolean tryDefaultPairing(KeycardCommandSet keycardCommandSet, String str, WritableMap writableMap) {
        try {
            keycardCommandSet.autoPair("KeycardDefaultPairing");
            String base64 = keycardCommandSet.getPairing().toBase64();
            this.pairings.put(str, base64);
            writableMap.putString("new-pairing", base64);
            WritableMap createMap = Arguments.createMap();
            createMap.putString("pairing", base64);
            createMap.putString("instanceUID", str);
            this.eventEmitter.emit("keyCardNewPairing", createMap);
            openSecureChannel(keycardCommandSet);
            return true;
        } catch (APDUException e) {
            Log.i("SmartCard", "autoOpenSecureChannel failed: " + e.getMessage());
            return false;
        }
    }

    private boolean verifyAuthenticity(KeycardCommandSet keycardCommandSet, String str) {
        if (this.caPubKeys.length == 0 || str.equals(this.skipVerificationUID)) {
            this.skipVerificationUID = "";
            return true;
        }
        try {
            byte[] randomBytes = SmartCardSecrets.randomBytes(32);
            byte[] verifyIdentity = Certificate.verifyIdentity(randomBytes, keycardCommandSet.identifyCard(randomBytes).checkOK().getData());
            if (verifyIdentity == null) {
                return false;
            }
            String hexString = Hex.toHexString(verifyIdentity);
            int i = 0;
            while (true) {
                String[] strArr = this.caPubKeys;
                if (i >= strArr.length) {
                    break;
                } else if (hexString.equals(strArr[i])) {
                    return true;
                } else {
                    i++;
                }
            }
            return false;
        } catch (APDUException e) {
            Log.i("SmartCard", "verification failed: " + e.getMessage());
        }
    }

    public WritableMap getApplicationInfo() {
        Boolean bool;
        KeycardCommandSet commandSet = commandSet();
        ApplicationInfo applicationInfo = new ApplicationInfo(commandSet.select().checkOK().getData());
        Log.i("SmartCard", "Card initialized? " + applicationInfo.isInitializedCard());
        WritableMap createMap = Arguments.createMap();
        createMap.putBoolean("initialized?", applicationInfo.isInitializedCard());
        if (applicationInfo.isInitializedCard()) {
            String hexString = Hex.toHexString(applicationInfo.getInstanceUID());
            String cardNameOrDefault = getCardNameOrDefault(commandSet);
            createMap.putString("card-name", cardNameOrDefault);
            Log.i("SmartCard", "Instance UID: " + hexString);
            Log.i("SmartCard", "Card name: " + cardNameOrDefault);
            Log.i("SmartCard", "Key UID: " + Hex.toHexString(applicationInfo.getKeyUID()));
            Log.i("SmartCard", "Secure channel public key: " + Hex.toHexString(applicationInfo.getSecureChannelPubKey()));
            Log.i("SmartCard", "Application version: " + applicationInfo.getAppVersionString());
            Log.i("SmartCard", "Free pairing slots: " + applicationInfo.getFreePairingSlots());
            Boolean bool2 = Boolean.FALSE;
            if (!this.pairings.containsKey(hexString)) {
                bool = Boolean.valueOf(verifyAuthenticity(commandSet, hexString));
                if (bool.booleanValue()) {
                    bool2 = Boolean.valueOf(tryDefaultPairing(commandSet, hexString, createMap));
                }
            } else {
                try {
                    openSecureChannel(commandSet);
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                } catch (APDUException unused) {
                    bool = Boolean.valueOf(verifyAuthenticity(commandSet, hexString));
                    if (bool.booleanValue()) {
                        bool2 = Boolean.valueOf(tryDefaultPairing(commandSet, hexString, createMap));
                    }
                }
            }
            createMap.putBoolean("authentic?", bool.booleanValue());
            if (bool2.booleanValue()) {
                ApplicationStatus applicationStatus = new ApplicationStatus(commandSet.getStatus((byte) 0).checkOK().getData());
                Log.i("SmartCard", "PIN retry counter: " + applicationStatus.getPINRetryCount());
                Log.i("SmartCard", "PUK retry counter: " + applicationStatus.getPUKRetryCount());
                createMap.putInt("pin-retry-counter", applicationStatus.getPINRetryCount());
                createMap.putInt("puk-retry-counter", applicationStatus.getPUKRetryCount());
            }
            createMap.putBoolean("has-master-key?", applicationInfo.hasMasterKey());
            createMap.putBoolean("paired?", bool2.booleanValue());
            createMap.putString("instance-uid", Hex.toHexString(applicationInfo.getInstanceUID()));
            createMap.putString("key-uid", Hex.toHexString(applicationInfo.getKeyUID()));
            createMap.putString("secure-channel-pub-key", Hex.toHexString(applicationInfo.getSecureChannelPubKey()));
            createMap.putString("app-version", applicationInfo.getAppVersionString());
            createMap.putInt("free-pairing-slots", applicationInfo.getFreePairingSlots());
        }
        return createMap;
    }

    public WritableMap factoryResetPost() {
        ApplicationInfo applicationInfo = new ApplicationInfo(commandSet().select().checkOK().getData());
        Log.i("SmartCard", "Selecting the factory reset Keycard applet succeeded");
        WritableMap createMap = Arguments.createMap();
        createMap.putBoolean("initialized?", applicationInfo.isInitializedCard());
        return createMap;
    }

    public WritableMap factoryResetFallback() {
        GlobalPlatformCommandSet gpCommandSet = gpCommandSet();
        gpCommandSet.select().checkOK();
        Log.i("SmartCard", "ISD selected");
        gpCommandSet.openSecureChannel();
        Log.i("SmartCard", "SecureChannel opened");
        gpCommandSet.deleteKeycardInstance().checkSW(36864, 27272);
        Log.i("SmartCard", "Keycard applet instance deleted");
        gpCommandSet.installKeycardApplet().checkOK();
        Log.i("SmartCard", "Keycard applet instance re-installed");
        return factoryResetPost();
    }

    public WritableMap factoryReset() {
        KeycardCommandSet commandSet = commandSet();
        APDUResponse select = commandSet.select();
        if (!select.isOK()) {
            return factoryResetFallback();
        }
        if (!new ApplicationInfo(select.getData()).hasFactoryResetCapability()) {
            return factoryResetFallback();
        }
        if (!commandSet.factoryReset().isOK()) {
            return factoryResetFallback();
        }
        return factoryResetPost();
    }

    public void deriveKey(String str, String str2) {
        KeycardCommandSet authenticatedCommandSet = authenticatedCommandSet(str2);
        KeyPath keyPath = new KeyPath(authenticatedCommandSet.getStatus((byte) 1).checkOK().getData());
        Log.i("SmartCard", "Current key path: " + keyPath);
        if (!keyPath.toString().equals(str)) {
            authenticatedCommandSet.deriveKey(str).checkOK();
            Log.i("SmartCard", "Derived " + str);
        }
    }

    public String exportKey(String str) {
        return Hex.toHexString(authenticatedCommandSet(str).exportCurrentKey(true).checkOK().getData());
    }

    public String exportKeyWithPath(String str, String str2) {
        return Hex.toHexString(BIP32KeyPair.fromTLV(authenticatedCommandSet(str).exportKey(str2, false, true).checkOK().getData()).getPublicKey());
    }

    public WritableMap getKeys(String str) {
        KeycardCommandSet authenticatedCommandSet = authenticatedCommandSet(str);
        BIP32KeyPair fromTLV = BIP32KeyPair.fromTLV(authenticatedCommandSet.exportKey("m/43'/60'/1581'/0'/0", false, false).checkOK().getData());
        BIP32KeyPair fromTLV2 = BIP32KeyPair.fromTLV(authenticatedCommandSet.exportKey("m/43'/60'/1581'/1'/0", false, false).checkOK().getData());
        ApplicationInfo applicationInfo = authenticatedCommandSet.getApplicationInfo();
        WritableMap createMap = Arguments.createMap();
        createMap.putString("whisper-address", Hex.toHexString(fromTLV.toEthereumAddress()));
        createMap.putString("whisper-public-key", Hex.toHexString(fromTLV.getPublicKey()));
        createMap.putString("whisper-private-key", Hex.toHexString(fromTLV.getPrivateKey()));
        createMap.putString("encryption-public-key", Hex.toHexString(fromTLV2.getPublicKey()));
        createMap.putString("instance-uid", Hex.toHexString(applicationInfo.getInstanceUID()));
        createMap.putString("key-uid", Hex.toHexString(applicationInfo.getKeyUID()));
        return createMap;
    }

    public WritableMap importKeys(String str) {
        KeycardCommandSet authenticatedCommandSet = authenticatedCommandSet(str);
        ApplicationInfo applicationInfo = authenticatedCommandSet.getApplicationInfo();
        byte b = applicationInfo.getAppVersion() < 784 ? (byte) 1 : 2;
        BIP32KeyPair fromTLV = BIP32KeyPair.fromTLV(authenticatedCommandSet.exportKey("m/43'/60'/1581'/1'/0", false, false).checkOK().getData());
        BIP32KeyPair fromTLV2 = BIP32KeyPair.fromTLV(authenticatedCommandSet.exportKey("m", false, true).checkOK().getData());
        BIP32KeyPair fromTLV3 = BIP32KeyPair.fromTLV(authenticatedCommandSet.exportKey("m/44'/60'/0'/0", false, b).checkOK().getData());
        BIP32KeyPair fromTLV4 = BIP32KeyPair.fromTLV(authenticatedCommandSet.exportKey("m/43'/60'/1581'/0'/0", false, false).checkOK().getData());
        WritableMap createMap = Arguments.createMap();
        createMap.putString("address", Hex.toHexString(fromTLV2.toEthereumAddress()));
        createMap.putString("public-key", Hex.toHexString(fromTLV2.getPublicKey()));
        createMap.putString("wallet-root-address", Hex.toHexString(fromTLV3.toEthereumAddress()));
        createMap.putString("wallet-root-public-key", Hex.toHexString(fromTLV3.getPublicKey()));
        if (fromTLV3.isExtended()) {
            createMap.putString("wallet-root-chain-code", Hex.toHexString(fromTLV3.getChainCode()));
        }
        BIP32KeyPair fromTLV5 = BIP32KeyPair.fromTLV(authenticatedCommandSet.exportKey("m/44'/60'/0'/0/0", false, true).checkOK().getData());
        createMap.putString("wallet-address", Hex.toHexString(fromTLV5.toEthereumAddress()));
        createMap.putString("wallet-public-key", Hex.toHexString(fromTLV5.getPublicKey()));
        createMap.putString("whisper-address", Hex.toHexString(fromTLV4.toEthereumAddress()));
        createMap.putString("whisper-public-key", Hex.toHexString(fromTLV4.getPublicKey()));
        createMap.putString("whisper-private-key", Hex.toHexString(fromTLV4.getPrivateKey()));
        createMap.putString("encryption-public-key", Hex.toHexString(fromTLV.getPublicKey()));
        createMap.putString("instance-uid", Hex.toHexString(applicationInfo.getInstanceUID()));
        createMap.putString("key-uid", Hex.toHexString(applicationInfo.getKeyUID()));
        return createMap;
    }

    public WritableMap generateAndLoadKey(String str, String str2) {
        KeycardCommandSet authenticatedCommandSet = authenticatedCommandSet(str2);
        byte b = authenticatedCommandSet.getApplicationInfo().getAppVersion() < 784 ? (byte) 1 : 2;
        BIP32KeyPair fromBinarySeed = BIP32KeyPair.fromBinarySeed(Mnemonic.toBinarySeed(str, ""));
        authenticatedCommandSet.loadKey(fromBinarySeed).checkOK();
        log("keypair loaded to card");
        byte[] data = authenticatedCommandSet.exportKey("m/44'/60'/0'/0", false, b).checkOK().getData();
        Log.i("SmartCard", "Derived m/44'/60'/0'/0");
        BIP32KeyPair fromTLV = BIP32KeyPair.fromTLV(data);
        byte[] data2 = authenticatedCommandSet.exportKey("m/43'/60'/1581'/0'/0", false, false).checkOK().getData();
        Log.i("SmartCard", "Derived m/43'/60'/1581'/0'/0");
        BIP32KeyPair fromTLV2 = BIP32KeyPair.fromTLV(data2);
        byte[] data3 = authenticatedCommandSet.exportKey("m/43'/60'/1581'/1'/0", false, false).checkOK().getData();
        Log.i("SmartCard", "Derived m/43'/60'/1581'/1'/0");
        BIP32KeyPair fromTLV3 = BIP32KeyPair.fromTLV(data3);
        WritableMap createMap = Arguments.createMap();
        createMap.putString("address", Hex.toHexString(fromBinarySeed.toEthereumAddress()));
        createMap.putString("public-key", Hex.toHexString(fromBinarySeed.getPublicKey()));
        createMap.putString("wallet-root-address", Hex.toHexString(fromTLV.toEthereumAddress()));
        createMap.putString("wallet-root-public-key", Hex.toHexString(fromTLV.getPublicKey()));
        if (fromTLV.isExtended()) {
            createMap.putString("wallet-root-chain-code", Hex.toHexString(fromTLV.getChainCode()));
        }
        BIP32KeyPair fromTLV4 = BIP32KeyPair.fromTLV(authenticatedCommandSet.exportKey("m/44'/60'/0'/0/0", false, true).checkOK().getData());
        createMap.putString("wallet-address", Hex.toHexString(fromTLV4.toEthereumAddress()));
        createMap.putString("wallet-public-key", Hex.toHexString(fromTLV4.getPublicKey()));
        createMap.putString("whisper-address", Hex.toHexString(fromTLV2.toEthereumAddress()));
        createMap.putString("whisper-public-key", Hex.toHexString(fromTLV2.getPublicKey()));
        createMap.putString("whisper-private-key", Hex.toHexString(fromTLV2.getPrivateKey()));
        createMap.putString("encryption-public-key", Hex.toHexString(fromTLV3.getPublicKey()));
        ApplicationInfo applicationInfo = new ApplicationInfo(authenticatedCommandSet.select().checkOK().getData());
        createMap.putString("instance-uid", Hex.toHexString(applicationInfo.getInstanceUID()));
        createMap.putString("key-uid", Hex.toHexString(applicationInfo.getKeyUID()));
        return createMap;
    }

    public int verifyPin(String str) {
        authenticatedCommandSet(str);
        return 3;
    }

    public void changePairingPassword(String str, String str2) {
        authenticatedCommandSet(str).changePairingPassword(str2);
        Log.i("SmartCard", "pairing password changed");
    }

    public void changePUK(String str, String str2) {
        authenticatedCommandSet(str).changePUK(str2);
        Log.i("SmartCard", "puk changed");
    }

    public void changePin(String str, String str2) {
        authenticatedCommandSet(str).changePIN(str2);
        Log.i("SmartCard", "pin changed");
    }

    public void unblockPin(String str, String str2) {
        securedCommandSet().unblockPIN(str, str2).checkOK();
        Log.i("SmartCard", "pin unblocked");
    }

    public void unpair(String str) {
        KeycardCommandSet authenticatedCommandSet = authenticatedCommandSet(str);
        authenticatedCommandSet.autoUnpair();
        Log.i("SmartCard", "card unpaired");
        this.pairings.remove(Hex.toHexString(authenticatedCommandSet.getApplicationInfo().getInstanceUID()));
    }

    public void removeKey(String str) {
        authenticatedCommandSet(str).removeKey();
        Log.i("SmartCard", "key removed");
    }

    public void removeKeyWithUnpair(String str) {
        KeycardCommandSet authenticatedCommandSet = authenticatedCommandSet(str);
        authenticatedCommandSet.removeKey();
        Log.i("SmartCard", "key removed");
        authenticatedCommandSet.unpairOthers();
        Log.i("SmartCard", "unpaired others");
        authenticatedCommandSet.autoUnpair();
        Log.i("SmartCard", "card unpaired");
        this.pairings.remove(Hex.toHexString(authenticatedCommandSet.getApplicationInfo().getInstanceUID()));
    }

    public String sign(String str, String str2) {
        KeycardCommandSet authenticatedCommandSet = authenticatedCommandSet(str);
        byte[] decode = Hex.decode(str2);
        RecoverableSignature recoverableSignature = new RecoverableSignature(decode, authenticatedCommandSet.sign(decode).checkOK().getData());
        Log.i("SmartCard", "Signed hash: " + Hex.toHexString(decode));
        Log.i("SmartCard", "Recovery ID: " + recoverableSignature.getRecId());
        Log.i("SmartCard", "R: " + Hex.toHexString(recoverableSignature.getR()));
        Log.i("SmartCard", "S: " + Hex.toHexString(recoverableSignature.getS()));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(recoverableSignature.getR());
        byteArrayOutputStream.write(recoverableSignature.getS());
        byteArrayOutputStream.write(recoverableSignature.getRecId());
        String hexString = Hex.toHexString(byteArrayOutputStream.toByteArray());
        Log.i("SmartCard", "Signature: " + hexString);
        return hexString;
    }

    public String signWithPath(String str, String str2, String str3) {
        RecoverableSignature recoverableSignature;
        KeycardCommandSet authenticatedCommandSet = authenticatedCommandSet(str);
        byte[] decode = Hex.decode(str3);
        if (authenticatedCommandSet.getApplicationInfo().getAppVersion() < 514) {
            if (!new KeyPath(authenticatedCommandSet.getStatus((byte) 1).checkOK().getData()).toString().equals(str2)) {
                authenticatedCommandSet.deriveKey(str2).checkOK();
            }
            recoverableSignature = new RecoverableSignature(decode, authenticatedCommandSet.sign(decode).checkOK().getData());
        } else {
            recoverableSignature = new RecoverableSignature(decode, authenticatedCommandSet.signWithPath(decode, str2, false).checkOK().getData());
        }
        Log.i("SmartCard", "Signed hash: " + Hex.toHexString(decode));
        Log.i("SmartCard", "Recovery ID: " + recoverableSignature.getRecId());
        Log.i("SmartCard", "R: " + Hex.toHexString(recoverableSignature.getR()));
        Log.i("SmartCard", "S: " + Hex.toHexString(recoverableSignature.getS()));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(recoverableSignature.getR());
        byteArrayOutputStream.write(recoverableSignature.getS());
        byteArrayOutputStream.write(recoverableSignature.getRecId());
        String hexString = Hex.toHexString(byteArrayOutputStream.toByteArray());
        Log.i("SmartCard", "Signature: " + hexString);
        return hexString;
    }

    public String signPinless(String str) {
        CashCommandSet cashCommandSet = cashCommandSet();
        cashCommandSet.select().checkOK();
        byte[] decode = Hex.decode(str);
        RecoverableSignature recoverableSignature = new RecoverableSignature(decode, cashCommandSet.sign(decode).checkOK().getData());
        Log.i("SmartCard", "Signed hash: " + Hex.toHexString(decode));
        Log.i("SmartCard", "Recovery ID: " + recoverableSignature.getRecId());
        Log.i("SmartCard", "R: " + Hex.toHexString(recoverableSignature.getR()));
        Log.i("SmartCard", "S: " + Hex.toHexString(recoverableSignature.getS()));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(recoverableSignature.getR());
        byteArrayOutputStream.write(recoverableSignature.getS());
        byteArrayOutputStream.write(recoverableSignature.getRecId());
        String hexString = Hex.toHexString(byteArrayOutputStream.toByteArray());
        Log.i("SmartCard", "Signature: " + hexString);
        return hexString;
    }

    public String getCardName() {
        KeycardCommandSet commandSet = commandSet();
        commandSet.select().checkOK();
        return getCardNameOrDefault(commandSet);
    }

    public void setCardName(String str, String str2) {
        authenticatedCommandSet(str).storeData(new Metadata(str2).toByteArray(), (byte) 0).checkOK();
    }

    public WritableMap verifyCard(String str) {
        KeycardCommandSet commandSet = commandSet();
        commandSet.select().checkOK();
        byte[] decode = Hex.decode(str);
        byte[] data = commandSet.identifyCard(decode).checkOK().getData();
        byte[] verifyIdentity = Certificate.verifyIdentity(decode, data);
        WritableMap createMap = Arguments.createMap();
        createMap.putString("ca-public-key", Hex.toHexString(verifyIdentity));
        createMap.putString("tlv-data", Hex.toHexString(data));
        return createMap;
    }

    public void setPairings(ReadableMap readableMap) {
        this.pairings.clear();
        Iterator<Map.Entry<String, Object>> entryIterator = readableMap.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry next = entryIterator.next();
            this.pairings.put((String) next.getKey(), ((ReadableMap) next.getValue()).getString("pairing"));
        }
    }

    public void setCertificationAuthorities(ReadableArray readableArray) {
        this.caPubKeys = new String[readableArray.size()];
        for (int i = 0; i < readableArray.size(); i++) {
            this.caPubKeys[i] = readableArray.getString(i);
        }
    }

    public void setOneTimeVerificationSkip(String str) {
        this.skipVerificationUID = str;
    }

    private KeycardCommandSet authenticatedCommandSet(String str) {
        KeycardCommandSet securedCommandSet = securedCommandSet();
        securedCommandSet.verifyPIN(str).checkOK();
        Log.i("SmartCard", "pin verified");
        return securedCommandSet;
    }

    private KeycardCommandSet securedCommandSet() {
        KeycardCommandSet commandSet = commandSet();
        commandSet.select().checkOK();
        openSecureChannel(commandSet);
        return commandSet;
    }

    private KeycardCommandSet commandSet() {
        synchronized (this.lock) {
            CardChannel cardChannel2 = this.cardChannel;
            if (cardChannel2 != null) {
                KeycardCommandSet keycardCommandSet = new KeycardCommandSet(cardChannel2);
                return keycardCommandSet;
            }
            throw new IOException("Tag was lost.");
        }
    }

    private CashCommandSet cashCommandSet() {
        synchronized (this.lock) {
            CardChannel cardChannel2 = this.cardChannel;
            if (cardChannel2 != null) {
                CashCommandSet cashCommandSet = new CashCommandSet(cardChannel2);
                return cashCommandSet;
            }
            throw new IOException("Tag was lost.");
        }
    }

    private GlobalPlatformCommandSet gpCommandSet() {
        synchronized (this.lock) {
            CardChannel cardChannel2 = this.cardChannel;
            if (cardChannel2 != null) {
                GlobalPlatformCommandSet globalPlatformCommandSet = new GlobalPlatformCommandSet(cardChannel2);
                return globalPlatformCommandSet;
            }
            throw new IOException("Tag was lost.");
        }
    }

    private String getCardNameOrDefault(KeycardCommandSet keycardCommandSet) {
        try {
            return Metadata.fromData(keycardCommandSet.getData((byte) 0).checkOK().getData()).getCardName();
        } catch (Exception unused) {
            return "";
        }
    }

    private void openSecureChannel(KeycardCommandSet keycardCommandSet) {
        String str = (String) this.pairings.get(Hex.toHexString(keycardCommandSet.getApplicationInfo().getInstanceUID()));
        if (str != null) {
            keycardCommandSet.setPairing(new Pairing(str));
            keycardCommandSet.autoOpenSecureChannel();
            Log.i("SmartCard", "secure channel opened");
            return;
        }
        throw new APDUException("No pairing found");
    }
}
