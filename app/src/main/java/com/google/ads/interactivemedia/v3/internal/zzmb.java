package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzmb extends Exception {
    private final int zza;

    public zzmb(int i) {
        super(cd2.l(i, "Signal SDK error code: "));
        this.zza = i;
    }

    public final int zza() {
        return this.zza;
    }
}
