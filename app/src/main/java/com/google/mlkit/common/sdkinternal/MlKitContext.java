package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import defpackage.bf0;
import defpackage.df0;
import defpackage.gf0;
import defpackage.hn3;
import defpackage.j94;
import defpackage.jv5;
import defpackage.jw1;
import defpackage.k26;
import defpackage.me0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class MlKitContext {
    private static final Object zza = new Object();
    private static MlKitContext zzb;
    private gf0 zzc;

    private MlKitContext() {
    }

    public static MlKitContext getInstance() {
        MlKitContext mlKitContext;
        synchronized (zza) {
            k26.j("MlKitContext has not been initialized", zzb != null);
            mlKitContext = zzb;
            k26.h(mlKitContext);
        }
        return mlKitContext;
    }

    public static MlKitContext initialize(Context context, List<df0> list) {
        MlKitContext mlKitContext;
        synchronized (zza) {
            try {
                int i = 0;
                k26.j("MlKitContext is already initialized", zzb == null);
                MlKitContext mlKitContext2 = new MlKitContext();
                zzb = mlKitContext2;
                Context contextZzc = zzc(context);
                HashMap map = new HashMap();
                for (df0 df0Var : list) {
                    map.put(df0Var.getClass(), df0Var);
                }
                ArrayList arrayList = new ArrayList(map.values());
                jw1 jw1Var = j94.a;
                me0[] me0VarArr = {me0.b(contextZzc, Context.class, new Class[0]), me0.b(mlKitContext2, MlKitContext.class, new Class[0])};
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    arrayList2.add(new bf0((df0) obj, 1));
                }
                gf0 gf0Var = new gf0(jw1Var, arrayList2, Arrays.asList(me0VarArr));
                mlKitContext2.zzc = gf0Var;
                gf0Var.g();
                mlKitContext = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mlKitContext;
    }

    public static MlKitContext initializeIfNeeded(Context context) {
        MlKitContext mlKitContextZza;
        synchronized (zza) {
            mlKitContextZza = zzb;
            if (mlKitContextZza == null) {
                mlKitContextZza = zza(context);
            }
        }
        return mlKitContextZza;
    }

    public static MlKitContext zza(Context context) {
        MlKitContext mlKitContextZzb;
        synchronized (zza) {
            mlKitContextZzb = zzb(context, j94.a);
        }
        return mlKitContextZzb;
    }

    public static MlKitContext zzb(Context context, Executor executor) {
        MlKitContext mlKitContext;
        synchronized (zza) {
            k26.j("MlKitContext is already initialized", zzb == null);
            MlKitContext mlKitContext2 = new MlKitContext();
            zzb = mlKitContext2;
            Context contextZzc = zzc(context);
            ArrayList arrayListR = new hn3(contextZzc, new jv5(26)).r();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList.addAll(arrayListR);
            arrayList2.add(me0.b(contextZzc, Context.class, new Class[0]));
            arrayList2.add(me0.b(mlKitContext2, MlKitContext.class, new Class[0]));
            gf0 gf0Var = new gf0(executor, arrayList, arrayList2);
            mlKitContext2.zzc = gf0Var;
            gf0Var.g();
            mlKitContext = zzb;
        }
        return mlKitContext;
    }

    private static Context zzc(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public <T> T get(Class<T> cls) {
        k26.j("MlKitContext has been deleted", zzb == this);
        k26.h(this.zzc);
        return (T) this.zzc.a(cls);
    }

    public Context getApplicationContext() {
        return (Context) get(Context.class);
    }

    public static MlKitContext initializeIfNeeded(Context context, List<df0> list) {
        MlKitContext mlKitContextInitialize;
        synchronized (zza) {
            mlKitContextInitialize = zzb;
            if (mlKitContextInitialize == null) {
                mlKitContextInitialize = initialize(context, list);
            }
        }
        return mlKitContextInitialize;
    }

    public static MlKitContext initializeIfNeeded(Context context, Executor executor) {
        MlKitContext mlKitContextZzb;
        synchronized (zza) {
            mlKitContextZzb = zzb;
            if (mlKitContextZzb == null) {
                mlKitContextZzb = zzb(context, executor);
            }
        }
        return mlKitContextZzb;
    }
}
