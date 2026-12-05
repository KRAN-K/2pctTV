package com.google.ads.interactivemedia.v3.impl.data;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzcz {
    public abstract zzda build();

    public abstract zzcz volume(float f);

    public zzcz volumePercentage(int i) {
        return volume(i / 100.0f);
    }
}
