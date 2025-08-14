package com.reactnativenavigation.utils;

public class Assertions {
    public static void assertNotNull(Object obj) {
        if (obj == null) {
            throw new AssertionError();
        }
    }
}
