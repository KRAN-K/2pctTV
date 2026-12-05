package com.streamflixreborn.streamflix.providers;

import defpackage.c11;
import defpackage.df1;
import defpackage.f11;
import defpackage.ic0;
import defpackage.u02;
import defpackage.vr3;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeriesTurcasProvider$getTvShow$recommendations$2 extends u02 implements df1 {
    public static final SeriesTurcasProvider$getTvShow$recommendations$2 INSTANCE = new SeriesTurcasProvider$getTvShow$recommendations$2();

    public SeriesTurcasProvider$getTvShow$recommendations$2() {
        super(1);
    }

    @Override // defpackage.df1
    public final vr3 invoke(c11 c11Var) {
        f11 f11VarA0 = c11Var.a0(".filmlist > .item");
        xv1.e(f11VarA0, "select(...)");
        return ic0.L(f11VarA0);
    }
}
