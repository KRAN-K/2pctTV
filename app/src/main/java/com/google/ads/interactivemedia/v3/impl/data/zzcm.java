package com.google.ads.interactivemedia.v3.impl.data;

import android.view.View;
import com.google.ads.interactivemedia.v3.api.FriendlyObstructionPurpose;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzcm {
    public abstract zzcm attached(boolean z);

    public abstract zzcm bounds(zzbh zzbhVar);

    public abstract zzcn build();

    public abstract zzcm detailedReason(String str);

    public abstract zzcm hidden(boolean z);

    public abstract zzcm purpose(FriendlyObstructionPurpose friendlyObstructionPurpose);

    public abstract zzcm type(String str);

    public zzcm view(View view) {
        return attached(view.isAttachedToWindow()).bounds(zzbh.builder().locationOnScreenOfView(view).build()).hidden(!view.isShown()).type(view.getClass().getCanonicalName());
    }
}
