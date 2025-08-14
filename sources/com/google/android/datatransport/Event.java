package com.google.android.datatransport;

public abstract class Event {
    public abstract Integer getCode();

    public abstract Object getPayload();

    public abstract Priority getPriority();

    public abstract ProductData getProductData();

    public static Event ofData(Object obj, ProductData productData) {
        return new AutoValue_Event((Integer) null, obj, Priority.DEFAULT, productData);
    }
}
