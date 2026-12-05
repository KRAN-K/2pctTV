package com.streamflixreborn.streamflix.providers;

import defpackage.ae3;
import defpackage.bf1;
import defpackage.r74;
import defpackage.t00;
import defpackage.tt2;
import defpackage.u02;
import defpackage.ut2;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeSaturnProvider$kitsuService$2 extends u02 implements bf1 {
    public static final AnimeSaturnProvider$kitsuService$2 INSTANCE = new AnimeSaturnProvider$kitsuService$2();

    public AnimeSaturnProvider$kitsuService$2() {
        super(0);
    }

    @Override // defpackage.bf1
    public final AnimeSaturnProvider.KitsuService invoke() {
        tt2 tt2VarA = ae3.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        ut2 ut2Var = new ut2(tt2VarA);
        r74 r74VarF = t00.f("https://kitsu.io/api/");
        r74VarF.S = ut2Var;
        return (AnimeSaturnProvider.KitsuService) r74VarF.z().b(AnimeSaturnProvider.KitsuService.class);
    }
}
