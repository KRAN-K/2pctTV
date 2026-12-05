package com.google.ads.interactivemedia.v3.internal;

import defpackage.sc0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzym extends zzuu {
    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ Object read(zzaaq zzaaqVar) throws IOException {
        if (zzaaqVar.zzr() == 9) {
            zzaaqVar.zzm();
            return null;
        }
        String strZzh = zzaaqVar.zzh();
        if (strZzh.length() == 1) {
            return Character.valueOf(strZzh.charAt(0));
        }
        throw new zzuk(sc0.g("Expecting character, got: ", strZzh, "; at ", zzaaqVar.zzf()));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ void write(zzaas zzaasVar, Object obj) throws IOException {
        Character ch = (Character) obj;
        zzaasVar.zzl(ch == null ? null : ch.toString());
    }
}
