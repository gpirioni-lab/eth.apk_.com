package im.status.keycard.android;

import android.nfc.tech.IsoDep;
import android.util.Log;
import im.status.keycard.io.APDUCommand;
import im.status.keycard.io.APDUResponse;
import im.status.keycard.io.CardChannel;
import java.io.IOException;

public class NFCCardChannel implements CardChannel {
    private IsoDep isoDep;

    public NFCCardChannel(IsoDep isoDep2) {
        this.isoDep = isoDep2;
    }

    public APDUResponse send(APDUCommand aPDUCommand) {
        byte[] serialize = aPDUCommand.serialize();
        Log.d("CardChannel", String.format("COMMAND CLA: %02X INS: %02X P1: %02X P2: %02X LC: %02X", new Object[]{Integer.valueOf(aPDUCommand.getCla()), Integer.valueOf(aPDUCommand.getIns()), Integer.valueOf(aPDUCommand.getP1()), Integer.valueOf(aPDUCommand.getP2()), Integer.valueOf(aPDUCommand.getData().length)}));
        try {
            APDUResponse aPDUResponse = new APDUResponse(this.isoDep.transceive(serialize));
            Log.d("CardChannel", String.format("RESPONSE LEN: %02X, SW: %04X %n-----------------------", new Object[]{Integer.valueOf(aPDUResponse.getData().length), Integer.valueOf(aPDUResponse.getSw())}));
            return aPDUResponse;
        } catch (SecurityException e) {
            throw new IOException("Tag disconnected", e);
        } catch (IllegalArgumentException e2) {
            throw new IOException("Malformed card response", e2);
        }
    }
}
