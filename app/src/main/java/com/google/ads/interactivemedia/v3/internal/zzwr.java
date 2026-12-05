package com.google.ads.interactivemedia.v3.internal;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzwr {
    public static zzuc zza(zzaaq zzaaqVar) throws zzug {
        boolean z;
        try {
            try {
                zzaaqVar.zzr();
                z = false;
                try {
                    return (zzuc) zzzt.zzV.read(zzaaqVar);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return zzue.zza;
                    }
                    throw new zzuk(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (zzaat e3) {
            throw new zzuk(e3);
        } catch (IOException e4) {
            throw new zzud(e4);
        } catch (NumberFormatException e5) {
            throw new zzuk(e5);
        }
    }
}
