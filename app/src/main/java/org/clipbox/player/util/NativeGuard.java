package org.clipbox.player.util;

import defpackage.dm3;
import defpackage.o56;
import defpackage.pu4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class NativeGuard {
    public static final boolean a;

    static {
        Object objA;
        try {
            System.loadLibrary("clipbox-core");
            objA = pu4.a;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        a = !(objA instanceof dm3);
    }

    public static String a(String str) {
        Object objA;
        if (!a) {
            return null;
        }
        try {
            objA = p(str, 1632);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (String) (objA instanceof dm3 ? null : objA);
    }

    private static final native String p(String str, int i);
}
