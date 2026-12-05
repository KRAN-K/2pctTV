package com.google.android.gms.internal.mlkit_translate;

import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzvm {
    static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[ModelType.values().length];
        zza = iArr;
        try {
            iArr[ModelType.TRANSLATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zza[ModelType.DIGITAL_INK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            zza[ModelType.CUSTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            zza[ModelType.BASE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
