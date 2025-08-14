package com.reactnativenavigation.options.params;

public class DontApplyColour extends Colour {
    public boolean canApplyValue() {
        return false;
    }

    public boolean hasValue() {
        return true;
    }

    public String toString() {
        return "NoColor";
    }

    public DontApplyColour() {
        super(0);
    }
}
