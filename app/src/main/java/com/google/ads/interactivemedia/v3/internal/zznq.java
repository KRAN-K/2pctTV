package com.google.ads.interactivemedia.v3.internal;

import defpackage.sn0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zznq {
    private final zzkd zza;
    private final File zzb;
    private final File zzc;
    private final File zzd;
    private byte[] zze;

    public zznq(zzkd zzkdVar, File file, File file2, File file3) {
        this.zza = zzkdVar;
        this.zzb = file;
        this.zzc = file3;
        this.zzd = file2;
    }

    public final zzkd zza() {
        return this.zza;
    }

    public final File zzb() {
        return this.zzc;
    }

    public final File zzc() {
        return this.zzb;
    }

    public final boolean zzd(long j) {
        return this.zza.zzb() - (System.currentTimeMillis() / 1000) < 3600;
    }

    public final byte[] zze() throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrZzx;
        FileInputStream fileInputStream2 = null;
        if (this.zze == null) {
            try {
                fileInputStream = new FileInputStream(this.zzd);
                try {
                    bArrZzx = zzabn.zzt(fileInputStream).zzx();
                    sn0.a(fileInputStream);
                } catch (IOException unused) {
                    sn0.a(fileInputStream);
                    bArrZzx = null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    sn0.a(fileInputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.zze = bArrZzx;
        }
        byte[] bArr = this.zze;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
