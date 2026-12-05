package com.streamflixreborn.streamflix.utils;

import defpackage.bf1;
import defpackage.u02;
import defpackage.ut2;
import defpackage.xw0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkClient$systemDns$2 extends u02 implements bf1 {
    public static final NetworkClient$systemDns$2 INSTANCE = new NetworkClient$systemDns$2();

    public NetworkClient$systemDns$2() {
        super(0);
    }

    @Override // defpackage.bf1
    public final ut2 invoke() {
        return NetworkClient.buildClient$default(NetworkClient.INSTANCE, xw0.a, null, 2, null);
    }
}
