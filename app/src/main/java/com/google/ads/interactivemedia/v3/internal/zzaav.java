package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.internal.zzaau;
import com.google.ads.interactivemedia.v3.internal.zzaav;
import defpackage.cd2;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzaav<MessageType extends zzaav<MessageType, BuilderType>, BuilderType extends zzaau<MessageType, BuilderType>> implements zzadz {
    protected int zza = 0;

    public int zzat(zzaet zzaetVar) {
        throw null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadz
    public final zzabn zzau() {
        try {
            int iZzax = zzax();
            zzabn zzabnVar = zzabn.zzb;
            byte[] bArr = new byte[iZzax];
            zzabw zzabwVarZzy = zzabw.zzy(bArr, 0, iZzax);
            zzaR(zzabwVarZzy);
            zzabwVarZzy.zzz();
            return new zzabk(bArr);
        } catch (IOException e) {
            throw new RuntimeException(cd2.p("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
        }
    }

    public final byte[] zzav() {
        try {
            int iZzax = zzax();
            byte[] bArr = new byte[iZzax];
            zzabw zzabwVarZzy = zzabw.zzy(bArr, 0, iZzax);
            zzaR(zzabwVarZzy);
            zzabwVarZzy.zzz();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(cd2.p("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }
}
