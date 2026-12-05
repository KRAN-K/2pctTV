package com.google.ads.interactivemedia.v3.internal;

import defpackage.g94;
import defpackage.rj0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzfb implements rj0 {
    public final /* synthetic */ zzff zza;

    @Override // defpackage.rj0
    public final Object then(g94 g94Var) {
        List<g94> list = (List) g94Var.j();
        ArrayList arrayList = new ArrayList(list.size());
        for (g94 g94Var2 : list) {
            if (g94Var2.l()) {
                arrayList.add(g94Var2.j());
            }
        }
        return arrayList;
    }
}
