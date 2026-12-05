package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzoo;
import defpackage.sc0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzac.class)
public abstract class zzbs {
    public static zzbs create(int i, int i2, String str, String str2, String str3) {
        return new zzac(i, i2, str, str2, str3);
    }

    public abstract String alternateText();

    public abstract String creativeType();

    public String getAlternateText() {
        return alternateText();
    }

    public String getCreativeType() {
        return creativeType();
    }

    public int getHeight() {
        return height();
    }

    public String getResourceUri() {
        return imageUrl();
    }

    public int getWidth() {
        return width();
    }

    public abstract int height();

    public abstract String imageUrl();

    public final String toString() {
        int iWidth = width();
        int iHeight = height();
        String strImageUrl = imageUrl();
        String strAlternateText = alternateText();
        String strCreativeType = creativeType();
        StringBuilder sbK = sc0.k(iWidth, iHeight, "IconClickFallbackImageMsgData [width=", ", height=", ", imageUrl=");
        sc0.u(sbK, strImageUrl, ", alternateText=", strAlternateText, ", creativeType=");
        return sc0.i(sbK, strCreativeType, "]");
    }

    public abstract int width();
}
