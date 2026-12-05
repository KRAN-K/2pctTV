package com.google.ads.interactivemedia.v3.impl.data;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzbg {
    public abstract zzbh build();

    public abstract zzbg height(int i);

    public abstract zzbg left(int i);

    public zzbg locationOnScreenOfView(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return left(iArr[0]).top(iArr[1]).height(view.getHeight()).width(view.getWidth());
    }

    public abstract zzbg top(int i);

    public abstract zzbg width(int i);
}
