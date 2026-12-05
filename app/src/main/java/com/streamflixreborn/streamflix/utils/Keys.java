package com.streamflixreborn.streamflix.utils;

import defpackage.dm3;
import defpackage.o56;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Keys {
    public static final Keys INSTANCE = new Keys();
    private static final boolean isLoaded;

    static {
        boolean z;
        try {
            System.loadLibrary("streamflix-keys");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        isLoaded = z;
    }

    private Keys() {
    }

    private final native String nativeGetUprotApiBase();

    private final native String nativeGetUprotDirectApiBase();

    private final native String nativeGetUprotDirectKey();

    private final native String nativeGetUprotSignKey();

    public final String getUprotApiBase() {
        Object objA;
        if (!isLoaded) {
            return "";
        }
        try {
            objA = nativeGetUprotApiBase();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (String) (objA instanceof dm3 ? "" : objA);
    }

    public final String getUprotDirectApiBase() {
        Object objA;
        if (!isLoaded) {
            return "";
        }
        try {
            objA = nativeGetUprotDirectApiBase();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (String) (objA instanceof dm3 ? "" : objA);
    }

    public final String getUprotDirectKey() {
        Object objA;
        if (!isLoaded) {
            return "";
        }
        try {
            objA = nativeGetUprotDirectKey();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (String) (objA instanceof dm3 ? "" : objA);
    }

    public final String getUprotSignKey() {
        Object objA;
        if (!isLoaded) {
            return "";
        }
        try {
            objA = nativeGetUprotSignKey();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (String) (objA instanceof dm3 ? "" : objA);
    }
}
