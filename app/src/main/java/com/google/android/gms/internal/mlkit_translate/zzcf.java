package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zzcf extends RuntimeException {
    public zzcf(String str) {
        super("Did not consume the entire document.");
    }

    public zzcf(String str, Throwable th) {
        super(str, th);
    }

    public zzcf(Throwable th) {
        super(th);
    }
}
