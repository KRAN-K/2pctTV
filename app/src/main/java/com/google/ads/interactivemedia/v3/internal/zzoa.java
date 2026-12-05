package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Bundle;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzoa {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzob zzc;
    private final zzmo zzd;
    private final zzmj zze;
    private zznp zzf;
    private final Object zzg = new Object();

    public zzoa(Context context, zzob zzobVar, zzmo zzmoVar, zzmj zzmjVar) {
        this.zzb = context;
        this.zzc = zzobVar;
        this.zzd = zzmoVar;
        this.zze = zzmjVar;
    }

    private final synchronized Class zzd(zznq zznqVar) throws zznz {
        try {
            String strZzk = zznqVar.zza().zzk();
            HashMap map = zza;
            Class cls = (Class) map.get(strZzk);
            if (cls != null) {
                return cls;
            }
            try {
                if (!this.zze.zza(zznqVar.zzc())) {
                    throw new zznz(2026, "VM did not pass signature verification");
                }
                try {
                    File fileZzb = zznqVar.zzb();
                    if (!fileZzb.exists()) {
                        fileZzb.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(zznqVar.zzc().getAbsolutePath(), fileZzb.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strZzk, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e) {
                    e = e;
                    throw new zznz(2008, e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    throw new zznz(2008, e);
                } catch (SecurityException e3) {
                    e = e3;
                    throw new zznz(2008, e);
                }
            } catch (GeneralSecurityException e4) {
                throw new zznz(2026, e4);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final zzmr zza() {
        zznp zznpVar;
        synchronized (this.zzg) {
            zznpVar = this.zzf;
        }
        return zznpVar;
    }

    public final zznq zzb() {
        synchronized (this.zzg) {
            try {
                zznp zznpVar = this.zzf;
                if (zznpVar == null) {
                    return null;
                }
                return zznpVar.zzf();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc(zznq zznqVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zznp zznpVar = new zznp(zzd(zznqVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zznqVar.zze(), null, new Bundle(), 2), zznqVar, this.zzc, this.zzd);
                if (!zznpVar.zzh()) {
                    throw new zznz(4000, "init failed");
                }
                int iZze = zznpVar.zze();
                if (iZze != 0) {
                    throw new zznz(4001, "ci: " + iZze);
                }
                synchronized (this.zzg) {
                    zznp zznpVar2 = this.zzf;
                    if (zznpVar2 != null) {
                        try {
                            zznpVar2.zzg();
                        } catch (zznz e) {
                            this.zzd.zzc(e.zza(), -1L, e);
                        }
                        this.zzf = zznpVar;
                    } else {
                        this.zzf = zznpVar;
                    }
                    throw th;
                }
                this.zzd.zzd(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                throw new zznz(2004, e2);
            }
        } catch (zznz e3) {
            this.zzd.zzc(e3.zza(), System.currentTimeMillis() - jCurrentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.zzd.zzc(4010, System.currentTimeMillis() - jCurrentTimeMillis, e4);
            return false;
        }
    }
}
