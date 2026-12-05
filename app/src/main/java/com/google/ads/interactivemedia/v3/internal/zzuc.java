package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zzuc {
    @Deprecated
    public zzuc() {
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            zzaas zzaasVar = new zzaas(stringWriter);
            zzaasVar.zzr(zzuq.LENIENT);
            zzzt.zzV.write(zzaasVar, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
