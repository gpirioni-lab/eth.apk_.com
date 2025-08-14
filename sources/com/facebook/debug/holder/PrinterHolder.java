package com.facebook.debug.holder;

public abstract class PrinterHolder {
    private static Printer sPrinter = NoopPrinter.INSTANCE;

    public static Printer getPrinter() {
        return sPrinter;
    }
}
