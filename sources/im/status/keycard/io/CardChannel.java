package im.status.keycard.io;

public interface CardChannel {
    int pairingPasswordPBKDF2IterationCount() {
        return 50000;
    }

    APDUResponse send(APDUCommand aPDUCommand);
}
