package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.UiElement;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzf {
    public abstract zzg build();

    public abstract zzf setBitrate(int i);

    public abstract zzf setDisableUi(boolean z);

    public abstract zzf setEnableFocusSkipButton(boolean z);

    public abstract zzf setEnablePreloading(boolean z);

    public abstract zzf setLoadVideoTimeout(int i);

    public abstract zzf setMimeTypes(@Nullable List<String> list);

    public abstract zzf setPlayAdsAfterTime(double d);

    public abstract zzf setUiElements(@Nullable Set<UiElement> set);
}
