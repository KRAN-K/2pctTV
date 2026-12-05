package com.streamflixreborn.streamflix.providers;

import defpackage.df1;
import defpackage.u02;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SoloLatinoProvider$solvePoW$hashStr$1 extends u02 implements df1 {
    public static final SoloLatinoProvider$solvePoW$hashStr$1 INSTANCE = new SoloLatinoProvider$solvePoW$hashStr$1();

    public SoloLatinoProvider$solvePoW$hashStr$1() {
        super(1);
    }

    public final CharSequence invoke(byte b) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
    }

    @Override // defpackage.df1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).byteValue());
    }
}
