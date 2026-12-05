package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import com.google.ads.interactivemedia.v3.api.signals.SecureSignalsAdapter;
import defpackage.f34;
import defpackage.g94;
import defpackage.i94;
import defpackage.j94;
import defpackage.pi6;
import defpackage.q86;
import defpackage.qu2;
import defpackage.rj0;
import defpackage.sc0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzff {
    private final List zza = new ArrayList(0);
    private final i94 zzb = new i94();
    private final i94 zzc = new i94();
    private final Context zzd;
    private final ExecutorService zze;
    private final zzel zzf;
    private Integer zzg;

    public zzff(Context context, ExecutorService executorService, zzel zzelVar) {
        this.zzd = context;
        this.zze = executorService;
        this.zzf = zzelVar;
    }

    public static g94 zza(zzff zzffVar, g94 g94Var) {
        final List list = (List) g94Var.j();
        return ((list == null || list.isEmpty()) ? q86.e(Collections.EMPTY_LIST) : q86.g(list).h(j94.a, new f34(list, 11))).g(zzffVar.zze, new rj0() { // from class: com.google.ads.interactivemedia.v3.internal.zzey
            @Override // defpackage.rj0
            public final Object then(g94 g94Var2) {
                return list;
            }
        });
    }

    public static /* synthetic */ Void zzd(zzff zzffVar, g94 g94Var) {
        zzffVar.zzc.d(zzffVar.zza);
        return null;
    }

    private final void zzi(com.google.ads.interactivemedia.v3.impl.data.zzbz zzbzVar, Exception exc) {
        this.zzf.zzd(com.google.ads.interactivemedia.v3.impl.data.zzbx.NATIVE_ESP, zzbzVar, exc);
    }

    private final void zzj(zzev zzevVar) {
        this.zza.remove(zzevVar);
    }

    private static final Exception zzk(zzev zzevVar, Exception exc) {
        return new Exception(sc0.g("Exception with SecureSignalsAdapter ", zzevVar.zze(), ":", zzevVar.zzf()), exc);
    }

    public final g94 zzb() {
        this.zzb.a.g(this.zze, new rj0() { // from class: com.google.ads.interactivemedia.v3.internal.zzfd
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                List<zzev> list = (List) g94Var.j();
                ArrayList arrayList = new ArrayList(list.size());
                for (final zzev zzevVar : list) {
                    final zzff zzffVar = this.zza;
                    g94 g94VarZzc = zzevVar.zzc();
                    g94VarZzc.d(new qu2() { // from class: com.google.ads.interactivemedia.v3.internal.zzex
                        @Override // defpackage.qu2
                        public final void onFailure(Exception exc) {
                            zzffVar.zzh(zzevVar, exc);
                        }
                    });
                    arrayList.add(g94VarZzc);
                }
                return arrayList;
            }
        }).h(this.zze, new zzfa(this)).g(this.zze, new zzfb(this)).g(this.zze, new rj0() { // from class: com.google.ads.interactivemedia.v3.internal.zzfe
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                zzff.zzd(this.zza, g94Var);
                return null;
            }
        });
        return this.zzc.a;
    }

    public final g94 zzc(List list, Integer num) {
        if (num.intValue() == 0) {
            this.zzb.c(new Exception("No adapters to load"));
            return this.zzb.a;
        }
        this.zzg = num;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zzev zzevVar = null;
            try {
                Class<?> cls = Class.forName(str, false, zzff.class.getClassLoader());
                Class<?>[] interfaces = cls.getInterfaces();
                String name = SecureSignalsAdapter.class.getName();
                for (Class<?> cls2 : interfaces) {
                    if (cls2.getName().equals(name)) {
                        zzevVar = new zzev((SecureSignalsAdapter) cls.getDeclaredConstructor(null).newInstance(null), str, this.zzd);
                        break;
                    }
                }
            } catch (Throwable unused) {
            }
            if (zzevVar != null) {
                try {
                    this.zza.add(zzevVar);
                } catch (Exception e) {
                    zzi(com.google.ads.interactivemedia.v3.impl.data.zzbz.LOAD_ADAPTER, new Exception("Exception with SecureSignalsAdapter ".concat(String.valueOf(str)), e));
                }
            }
        }
        this.zzb.d(this.zza);
        return this.zzb.a;
    }

    public final List zze() {
        pi6 pi6VarI;
        try {
            pi6 pi6VarG = this.zzc.a.g(this.zze, new rj0() { // from class: com.google.ads.interactivemedia.v3.internal.zzez
                @Override // defpackage.rj0
                public final Object then(g94 g94Var) {
                    List<zzev> list = (List) g94Var.j();
                    ArrayList arrayList = new ArrayList(list.size());
                    for (final zzev zzevVar : list) {
                        final zzff zzffVar = this.zza;
                        g94 g94VarZzb = zzevVar.zzb();
                        qu2 qu2Var = new qu2() { // from class: com.google.ads.interactivemedia.v3.internal.zzew
                            @Override // defpackage.qu2
                            public final void onFailure(Exception exc) {
                                zzffVar.zzg(zzevVar, exc);
                            }
                        };
                        pi6 pi6Var = (pi6) g94VarZzb;
                        pi6Var.getClass();
                        pi6Var.e(j94.a, qu2Var);
                        arrayList.add(pi6Var);
                    }
                    return arrayList;
                }
            }).h(this.zze, new zzfa(this)).g(this.zze, new zzfb(this));
            Integer num = this.zzg;
            if (num == null) {
                pi6VarI = q86.e(new ArrayList());
            } else {
                long jIntValue = num.intValue();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                pi6VarI = q86.i(pi6VarG, jIntValue);
                qu2 qu2Var = new qu2() { // from class: com.google.ads.interactivemedia.v3.internal.zzfc
                    @Override // defpackage.qu2
                    public final void onFailure(Exception exc) {
                        this.zza.zzf(exc);
                    }
                };
                pi6VarI.getClass();
                pi6VarI.e(j94.a, qu2Var);
            }
            return (List) q86.a(pi6VarI);
        } catch (InterruptedException | ExecutionException unused) {
            return new ArrayList();
        }
    }

    public final /* synthetic */ void zzf(Exception exc) {
        zzi(com.google.ads.interactivemedia.v3.impl.data.zzbz.COLLECT_SIGNALS, exc);
    }

    public final /* synthetic */ void zzg(zzev zzevVar, Exception exc) {
        zzj(zzevVar);
        zzi(com.google.ads.interactivemedia.v3.impl.data.zzbz.COLLECT_SIGNALS, zzk(zzevVar, exc));
    }

    public final /* synthetic */ void zzh(zzev zzevVar, Exception exc) {
        zzj(zzevVar);
        zzi(com.google.ads.interactivemedia.v3.impl.data.zzbz.INIT, zzk(zzevVar, exc));
    }
}
