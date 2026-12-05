package com.google.ads.interactivemedia.v3.impl.data;

import android.view.View;
import com.google.ads.interactivemedia.v3.api.FriendlyObstructionPurpose;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface zzbo {
    zzbp build();

    zzbo detailedReason(String str);

    zzbo purpose(FriendlyObstructionPurpose friendlyObstructionPurpose);

    zzbo view(View view);
}
