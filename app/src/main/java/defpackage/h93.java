package defpackage;

import android.animation.Animator;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import androidx.work.impl.WorkDatabase;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h93 implements fg1, g40, uq2, y71, pm0, cf5 {
    public static final fv2 U = new fv2();
    public static final ev2 V = new ev2();
    public final /* synthetic */ int R;
    public Object S;
    public Object T;

    public /* synthetic */ h93(int i, Object obj, Object obj2, boolean z) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    @Override // defpackage.cf5
    public void a(String str, long j, long j2, long j3) {
        cf5 cf5Var = (cf5) this.S;
        if (cf5Var != null) {
            cf5Var.a(str, j, j2, j3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v11 it3, still in use, count: 2, list:
          (r1v11 it3) from 0x004d: INVOKE (r1v11 it3) VIRTUAL call: it3.b():java.util.List A[MD:():java.util.List (m), WRAPPED] (LINE:78)
          (r1v11 it3) from 0x0059: PHI (r1 I:??) = (r1v8 it3), (r1v11 it3) binds: [B:19:0x0058, B:34:0x0059] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.fg1
    public void b(java.lang.Throwable r5) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h93.b(java.lang.Throwable):void");
    }

    public s42 c(byte[] bArr) {
        byte[] bArr2;
        l65 l65Var = (l65) this.T;
        if (l65Var != null && (bArr2 = (byte[]) l65Var.S) != null && Arrays.equals(bArr2, bArr)) {
            s42 s42Var = (s42) ((l65) this.T).U;
            r26.h(s42Var);
            return s42Var;
        }
        en0 en0Var = (en0) this.S;
        s42 s42VarA = ((qm2) en0Var.a).a(new cn0(en0Var, bArr));
        this.T = new l65(bArr, s42VarA);
        return s42VarA;
    }

    public CctBackendFactory d(String str) {
        Bundle bundle;
        Map map;
        ServiceInfo serviceInfo;
        if (((Map) this.T) == null) {
            Context context = (Context) this.S;
            try {
                PackageManager packageManager = context.getPackageManager();
                bundle = (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) ? null : serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (bundle == null) {
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map2 = new HashMap();
                for (String str2 : bundle.keySet()) {
                    Object obj = bundle.get(str2);
                    if ((obj instanceof String) && str2.startsWith("backend:")) {
                        for (String str3 : ((String) obj).split(",", -1)) {
                            String strTrim = str3.trim();
                            if (!strTrim.isEmpty()) {
                                map2.put(strTrim, str2.substring(8));
                            }
                        }
                    }
                }
                map = map2;
            }
            this.T = map;
        }
        String str4 = (String) ((Map) this.T).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused2) {
            StringBuilder sb = new StringBuilder("Class ");
            sb.append(str4);
            sb.append(" is not found.");
            return null;
        } catch (IllegalAccessException unused3) {
            StringBuilder sb2 = new StringBuilder("Could not instantiate ");
            sb2.append(str4);
            sb2.append(".");
            return null;
        } catch (InstantiationException unused4) {
            StringBuilder sb3 = new StringBuilder("Could not instantiate ");
            sb3.append(str4);
            sb3.append(".");
            return null;
        } catch (NoSuchMethodException unused5) {
            "Could not instantiate ".concat(str4);
            return null;
        } catch (InvocationTargetException unused6) {
            "Could not instantiate ".concat(str4);
            return null;
        }
    }

    @Override // defpackage.uq2
    public void e(rq2 rq2Var, int i) {
        try {
            rq2Var.C((Appendable) this.S, i, (ax0) this.T);
        } catch (IOException e) {
            throw new ke0(e);
        }
    }

    @Override // defpackage.pm0
    public void f(Exception exc) {
        sx3 sx3Var = (sx3) this.T;
        gm2 gm2Var = (gm2) this.S;
        gm2 gm2Var2 = sx3Var.W;
        if (gm2Var2 == null || gm2Var2 != gm2Var) {
            return;
        }
        wn0 wn0Var = sx3Var.S;
        om0 om0Var = sx3Var.X;
        qm0 qm0Var = gm2Var.c;
        wn0Var.c(om0Var, exc, qm0Var, qm0Var.e());
    }

    @Override // defpackage.pm0
    public void g(Object obj) {
        sx3 sx3Var = (sx3) this.T;
        gm2 gm2Var = (gm2) this.S;
        gm2 gm2Var2 = sx3Var.W;
        if (gm2Var2 == null || gm2Var2 != gm2Var) {
            return;
        }
        uv0 uv0Var = sx3Var.R.p;
        if (obj != null && uv0Var.a(gm2Var.c.e())) {
            sx3Var.V = obj;
            sx3Var.S.k();
        } else {
            wn0 wn0Var = sx3Var.S;
            h02 h02Var = gm2Var.a;
            qm0 qm0Var = gm2Var.c;
            wn0Var.b(h02Var, obj, qm0Var, qm0Var.e(), sx3Var.X);
        }
    }

    @Override // defpackage.fd3
    public Object get() {
        s14 s14Var = new s14(10);
        t14 t14Var = new t14(5);
        Object obj = ((fd3) this.S).get();
        fd3 fd3Var = (fd3) this.T;
        return new bo3(s14Var, t14Var, wl.f, (pp3) obj, fd3Var);
    }

    @Override // defpackage.cf5
    public void h(String str, long j, int i, Object obj, long j2, long j3) {
        ((xe5) this.T).g = null;
        cf5 cf5Var = (cf5) this.S;
        if (cf5Var != null) {
            cf5Var.h(str, j, i, obj, j2, j3);
        }
    }

    public Long i(String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.S;
        gn3 gn3VarF = gn3.f(1, "SELECT long_value FROM Preference where `key`=?");
        gn3VarF.h(1, str);
        workDatabase.b();
        Cursor cursorM = workDatabase.m(gn3VarF);
        try {
            Long lValueOf = null;
            if (cursorM.moveToFirst() && !cursorM.isNull(0)) {
                lValueOf = Long.valueOf(cursorM.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM.close();
            gn3VarF.k();
        }
    }

    public synchronized Map j() {
        try {
            if (((Map) this.T) == null) {
                this.T = Collections.unmodifiableMap(new HashMap((HashMap) this.S));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.T;
    }

    @Override // defpackage.uq2
    public void k(rq2 rq2Var, int i) {
        if (rq2Var.z().equals("#text")) {
            return;
        }
        try {
            rq2Var.D((Appendable) this.S, i, (ax0) this.T);
        } catch (IOException e) {
            throw new ke0(e);
        }
    }

    public void l(g93 g93Var) {
        WorkDatabase workDatabase = (WorkDatabase) this.S;
        workDatabase.b();
        workDatabase.c();
        try {
            ((qt0) this.T).m(g93Var);
            workDatabase.o();
        } finally {
            workDatabase.k();
        }
    }

    public void m(f16 f16Var) {
        eu3 eu3Var = (eu3) this.T;
        ((bo2) this.S).i(f16Var);
        if (f16Var instanceof fv2) {
            eu3Var.i((fv2) f16Var);
        } else if (f16Var instanceof dv2) {
            eu3Var.j(((dv2) f16Var).e);
        }
    }

    public void n(a04 a04Var, int i) {
        xv1.f(a04Var, "workSpecId");
        ((i65) this.T).a(new m04((eb3) this.S, a04Var, false, i));
    }

    public void o(bz4 bz4Var) {
        Handler handler = (Handler) this.S;
        if (handler != null) {
            handler.post(new my3(this, bz4Var, 12));
        }
    }

    @Override // defpackage.g40
    public void onCancel() {
        ((Animator) this.S).end();
        if (ud1.F(2)) {
            Objects.toString((yx3) this.T);
        }
    }

    @Override // defpackage.fg1
    public void onSuccess(Object obj) {
        switch (this.R) {
            case 4:
                x00 x00Var = (x00) this.T;
                if (x00Var.g0.S == 2 && x00Var.y0 == 9) {
                    ((x00) this.T).E(10);
                    break;
                }
                break;
            case 13:
                ((wz) this.S).a((w30) this.T);
                break;
            default:
                n26.f(null, ((wz) this.S).a(null));
                break;
        }
    }

    public Object p() {
        Boolean bool = (Boolean) this.T;
        us5 us5Var = (us5) lt5.a.get();
        if (us5Var == null) {
            if (lt5.b.get() == null) {
                return bool;
            }
            throw new ClassCastException();
        }
        String str = (String) this.S;
        boolean zBooleanValue = bool.booleanValue();
        ws5 ws5Var = us5Var.a;
        try {
            return Boolean.valueOf(ws5Var.e.getBoolean(str, zBooleanValue));
        } catch (ClassCastException unused) {
            return Boolean.valueOf(ws5Var.e.getString(str, String.valueOf(zBooleanValue)));
        }
    }

    public /* synthetic */ h93(int i, Object obj, boolean z) {
        this.R = i;
        this.T = null;
        this.S = obj;
    }

    public /* synthetic */ h93(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    public /* synthetic */ h93(Object obj, Object obj2, int i) {
        this.R = i;
        this.T = obj;
        this.S = obj2;
    }

    public h93(k35 k35Var) {
        this.R = 21;
        this.S = k35Var == null ? null : k35Var.S;
    }

    public h93(WorkDatabase workDatabase) {
        this.R = 0;
        this.S = workDatabase;
        this.T = new qt0(workDatabase);
    }

    public h93(int i) {
        this.R = i;
        switch (i) {
            case 2:
                break;
            case 10:
                this.S = new HashMap();
                break;
            default:
                this.S = new bo2();
                this.T = new eu3();
                m(V);
                break;
        }
    }

    public h93(m30 m30Var) {
        this.R = 5;
        this.S = m30Var;
        bo2 bo2Var = new bo2();
        this.T = bo2Var;
        bo2Var.i(new jl(5, null));
    }

    public h93(eb3 eb3Var, i65 i65Var) {
        this.R = 18;
        xv1.f(eb3Var, "processor");
        xv1.f(i65Var, "workTaskExecutor");
        this.S = eb3Var;
        this.T = i65Var;
    }

    public h93(Animator animator) {
        this.R = 9;
        this.S = null;
        this.T = animator;
    }
}
