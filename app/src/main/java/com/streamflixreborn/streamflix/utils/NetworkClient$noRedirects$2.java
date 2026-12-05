package com.streamflixreborn.streamflix.utils;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.bf1;
import defpackage.df1;
import defpackage.pu4;
import defpackage.tt2;
import defpackage.u02;
import defpackage.ut2;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkClient$noRedirects$2 extends u02 implements bf1 {
    public static final NetworkClient$noRedirects$2 INSTANCE = new NetworkClient$noRedirects$2();

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.NetworkClient$noRedirects$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass1 extends u02 implements df1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // defpackage.df1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((tt2) obj);
            return pu4.a;
        }

        public final void invoke(tt2 tt2Var) {
            xv1.f(tt2Var, TranslateLanguage.ITALIAN);
            tt2Var.h = false;
            tt2Var.i = false;
        }
    }

    public NetworkClient$noRedirects$2() {
        super(0);
    }

    @Override // defpackage.bf1
    public final ut2 invoke() {
        return NetworkClient.INSTANCE.buildClient(DnsResolver.INSTANCE.getDoh(), AnonymousClass1.INSTANCE);
    }
}
