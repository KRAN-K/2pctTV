package com.streamflixreborn.streamflix.utils;

import defpackage.bf1;
import defpackage.u02;
import defpackage.ut2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkClient$default$2 extends u02 implements bf1 {
    public static final NetworkClient$default$2 INSTANCE = new NetworkClient$default$2();

    public NetworkClient$default$2() {
        super(0);
    }

    @Override // defpackage.bf1
    public final ut2 invoke() {
        return NetworkClient.buildClient$default(NetworkClient.INSTANCE, DnsResolver.INSTANCE.getDoh(), null, 2, null);
    }
}
