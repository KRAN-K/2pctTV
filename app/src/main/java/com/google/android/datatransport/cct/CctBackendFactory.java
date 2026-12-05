package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import defpackage.d70;
import defpackage.nk4;
import defpackage.ql;
import defpackage.zk0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory {
    public nk4 create(zk0 zk0Var) {
        ql qlVar = (ql) zk0Var;
        return new d70(qlVar.a, qlVar.b, qlVar.c);
    }
}
