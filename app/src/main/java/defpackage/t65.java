package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.g;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t65 implements rz, fg1, ox2, ht2, sz, bu, mu2 {
    public final /* synthetic */ int R;
    public Object S;
    public Object T;

    public /* synthetic */ t65(int i, Object obj, Object obj2, boolean z) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    public static final t65 A(dz5 dz5Var) throws GeneralSecurityException {
        String str;
        try {
            si6 si6VarA = dz5Var.a();
            for (qi6 qi6Var : si6VarA.q()) {
                if (qi6Var.n().n() == 1 || qi6Var.n().n() == 2 || qi6Var.n().n() == 3) {
                    switch (qi6Var.n().n()) {
                        case 1:
                            str = "UNKNOWN_KEYMATERIAL";
                            break;
                        case 2:
                            str = "SYMMETRIC";
                            break;
                        case 3:
                            str = "ASYMMETRIC_PRIVATE";
                            break;
                        case 4:
                            str = "ASYMMETRIC_PUBLIC";
                            break;
                        case 5:
                            str = "REMOTE";
                            break;
                        case 6:
                            str = "UNRECOGNIZED";
                            break;
                        default:
                            throw null;
                    }
                    throw new GeneralSecurityException("keyset contains key material of type " + str + " for type url " + qi6Var.n().q());
                }
            }
            if (si6VarA.m() > 0) {
                return new t65(si6VarA);
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (tb5 unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    public Object B() throws GeneralSecurityException {
        si6 si6Var = (si6) this.S;
        a16 a16Var = (a16) e16.f.get(az5.class);
        Class clsZza = a16Var == null ? null : a16Var.zza();
        if (clsZza == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(az5.class.getName()));
        }
        int i = h16.a;
        int iN = si6Var.n();
        Iterator it = si6Var.q().iterator();
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            int i3 = 3;
            if (!it.hasNext()) {
                if (i2 == 0) {
                    throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
                }
                if (!z2 && !z) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                i65 i65Var = new i65();
                i65Var.b = new ConcurrentHashMap();
                i65Var.a = clsZza;
                i65Var.d = xb6.b;
                xb6 xb6Var = (xb6) this.T;
                if (((ConcurrentHashMap) i65Var.b) == null) {
                    throw new IllegalStateException("setAnnotations cannot be called after build");
                }
                i65Var.d = xb6Var;
                for (qi6 qi6Var : si6Var.q()) {
                    if (qi6Var.s() == i3) {
                        gi6 gi6VarN = qi6Var.n();
                        String strQ = gi6VarN.q();
                        va5 va5VarP = gi6VarN.p();
                        k65 k65VarA = ((xz5) e16.b.get()).a(clsZza, strQ);
                        iv3 iv3Var = (iv3) k65VarA.S;
                        try {
                            qa5 qa5VarG = iv3Var.g(va5VarP);
                            iv3 iv3Var2 = (iv3) k65VarA.S;
                            Class cls = (Class) k65VarA.T;
                            if (Void.class.equals(cls)) {
                                throw new GeneralSecurityException("Cannot create a primitive for Void");
                            }
                            iv3Var2.i(qa5VarG);
                            Object objK = iv3Var2.k(qa5VarG, cls);
                            if (qi6Var.m() == si6Var.n()) {
                                i65Var.f(objK, qi6Var, true);
                            } else {
                                i65Var.f(objK, qi6Var, false);
                            }
                            i3 = 3;
                        } catch (tb5 e) {
                            throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) iv3Var.a).getName()), e);
                        }
                    }
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) i65Var.b;
                if (concurrentHashMap == null) {
                    throw new IllegalStateException("build cannot be called twice");
                }
                n06 n06Var = (n06) i65Var.c;
                xb6 xb6Var2 = (xb6) i65Var.d;
                Class cls2 = (Class) i65Var.a;
                j45 j45Var = new j45(concurrentHashMap, n06Var, xb6Var2, cls2);
                i65Var.b = null;
                a16 a16Var2 = (a16) e16.f.get(az5.class);
                if (a16Var2 == null) {
                    throw new GeneralSecurityException("No wrapper found for ".concat(cls2.getName()));
                }
                if (a16Var2.zza().equals(cls2)) {
                    return a16Var2.a(j45Var);
                }
                throw new GeneralSecurityException(sc0.g("Wrong input primitive class, expected ", a16Var2.zza().toString(), ", got ", cls2.toString()));
            }
            qi6 qi6Var2 = (qi6) it.next();
            if (qi6Var2.s() == 3) {
                if (!qi6Var2.r()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(qi6Var2.m())));
                }
                if (qi6Var2.t() == 2) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(qi6Var2.m())));
                }
                if (qi6Var2.s() == 2) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(qi6Var2.m())));
                }
                if (qi6Var2.m() == iN) {
                    if (z2) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z2 = true;
                }
                z &= qi6Var2.n().n() == 4;
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    @Override // defpackage.bu
    public au a(v71 v71Var, long j) {
        int iA;
        long position = v71Var.getPosition();
        int iMin = (int) Math.min(20000L, v71Var.getLength() - position);
        jx2 jx2Var = (jx2) this.T;
        jx2Var.D(iMin);
        v71Var.d(0, jx2Var.a, iMin);
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (jx2Var.a() >= 4) {
            if (xa1.a(jx2Var.b, jx2Var.a) != 442) {
                jx2Var.H(1);
            } else {
                jx2Var.H(4);
                long jC = ce3.c(jx2Var);
                if (jC != -9223372036854775807L) {
                    long jB = ((xb4) this.S).b(jC);
                    if (jB > j) {
                        return j2 == -9223372036854775807L ? new au(-1, jB, position) : new au(0, -9223372036854775807L, position + ((long) i2));
                    }
                    if (jB + 100000 > j) {
                        return new au(0, -9223372036854775807L, position + ((long) jx2Var.b));
                    }
                    j2 = jB;
                    i2 = jx2Var.b;
                }
                int i3 = jx2Var.c;
                if (jx2Var.a() >= 10) {
                    jx2Var.H(9);
                    int iU = jx2Var.u() & 7;
                    if (jx2Var.a() >= iU) {
                        jx2Var.H(iU);
                        if (jx2Var.a() >= 4) {
                            if (xa1.a(jx2Var.b, jx2Var.a) != 443) {
                                while (jx2Var.a() >= 4) {
                                    iA = xa1.a(jx2Var.b, jx2Var.a);
                                    if (iA == 442) {
                                        break;
                                    }
                                    break;
                                }
                            }
                            jx2Var.H(4);
                            int iA2 = jx2Var.A();
                            if (jx2Var.a() < iA2) {
                                jx2Var.G(i3);
                            } else {
                                jx2Var.H(iA2);
                                while (jx2Var.a() >= 4) {
                                    iA = xa1.a(jx2Var.b, jx2Var.a);
                                    if (iA == 442 || iA == 441 || (iA >>> 8) != 1) {
                                        break;
                                    }
                                    jx2Var.H(4);
                                    if (jx2Var.a() < 2) {
                                        jx2Var.G(i3);
                                        break;
                                    }
                                    jx2Var.G(Math.min(jx2Var.c, jx2Var.b + jx2Var.A()));
                                }
                            }
                        } else {
                            jx2Var.G(i3);
                        }
                    } else {
                        jx2Var.G(i3);
                    }
                } else {
                    jx2Var.G(i3);
                }
                i = jx2Var.b;
            }
        }
        return j2 != -9223372036854775807L ? new au(-2, j2, position + ((long) i)) : au.d;
    }

    @Override // defpackage.fg1
    public void b(Throwable th) {
        switch (this.R) {
            case 7:
                int i = ((k54) this.S).f;
                if (i == 2 && (th instanceof CancellationException)) {
                    ej5.a("DualSurfaceProcessorNode");
                    return;
                } else {
                    h86.b(i);
                    ej5.i("DualSurfaceProcessorNode");
                    return;
                }
            case 11:
                throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
            default:
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
        }
    }

    @Override // defpackage.ht2
    public void c(Executor executor, gt2 gt2Var) {
        synchronized (((HashMap) this.T)) {
            l52 l52Var = (l52) ((HashMap) this.T).get(gt2Var);
            if (l52Var != null) {
                l52Var.R.set(false);
            }
            l52 l52Var2 = new l52(executor, (pf0) gt2Var);
            ((HashMap) this.T).put(gt2Var, l52Var2);
            a66.d().execute(new q7(this, l52Var, l52Var2, 16));
        }
    }

    @Override // defpackage.ht2
    public void d(gt2 gt2Var) {
        synchronized (((HashMap) this.T)) {
            try {
                l52 l52Var = (l52) ((HashMap) this.T).remove(gt2Var);
                if (l52Var != null) {
                    l52Var.R.set(false);
                    a66.d().execute(new mz0(this, l52Var, 8));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bu
    public void e() {
        jx2 jx2Var = (jx2) this.T;
        byte[] bArr = lw4.f;
        jx2Var.getClass();
        jx2Var.E(bArr.length, bArr);
    }

    public void f(g gVar, ru0 ru0Var) {
        vv3 vv3Var = (vv3) this.S;
        h05 h05VarA = (h05) vv3Var.getOrDefault(gVar, null);
        if (h05VarA == null) {
            h05VarA = h05.a();
            vv3Var.put(gVar, h05VarA);
        }
        h05VarA.c = ru0Var;
        h05VarA.a |= 8;
    }

    public Bundle g(String str) {
        kc2 kc2Var = (kc2) this.S;
        if (!kc2Var.b) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = (Bundle) kc2Var.h;
        if (bundle == null) {
            return null;
        }
        Bundle bundleB = bundle.containsKey(str) ? d66.b(str, bundle) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            kc2Var.h = null;
        }
        return bundleB;
    }

    public boolean h(int i) {
        return ((db1) this.S).a.get(i);
    }

    public boolean i(d65 d65Var) {
        boolean zContainsKey;
        synchronized (this.S) {
            zContainsKey = ((LinkedHashMap) this.T).containsKey(d65Var);
        }
        return zContainsKey;
    }

    public void j(fo0 fo0Var) {
        synchronized (fo0Var) {
        }
        Handler handler = (Handler) this.S;
        if (handler != null) {
            handler.post(new g(this, fo0Var, 8));
        }
    }

    @Override // defpackage.ox2
    public Object k(Uri uri, gn0 gn0Var) {
        la1 la1Var = (la1) ((ox2) this.S).k(uri, gn0Var);
        List list = (List) this.T;
        return (list == null || list.isEmpty()) ? la1Var : (la1) la1Var.a(list);
    }

    public vo3 l() {
        vo3 vo3Var;
        kc2 kc2Var = (kc2) this.S;
        synchronized (((t14) kc2Var.f)) {
            Iterator it = ((LinkedHashMap) kc2Var.g).entrySet().iterator();
            do {
                vo3Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                vo3 vo3Var2 = (vo3) entry.getValue();
                if (xv1.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    vo3Var = vo3Var2;
                }
            } while (vo3Var == null);
        }
        return vo3Var;
    }

    public ArrayList m(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.S;
        gn3 gn3VarF = gn3.f(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            gn3VarF.H(1);
        } else {
            gn3VarF.h(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                arrayList.add(cursorM.isNull(0) ? null : cursorM.getString(0));
            }
            return arrayList;
        } finally {
            cursorM.close();
            gn3VarF.k();
        }
    }

    public ru0 n(g gVar, int i) {
        h05 h05Var;
        ru0 ru0Var;
        vv3 vv3Var = (vv3) this.S;
        int iF = vv3Var.f(gVar);
        if (iF >= 0 && (h05Var = (h05) vv3Var.n(iF)) != null) {
            int i2 = h05Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                h05Var.a = i3;
                if (i == 4) {
                    ru0Var = h05Var.b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    ru0Var = h05Var.c;
                }
                if ((i3 & 12) == 0) {
                    vv3Var.l(iF);
                    h05Var.a = 0;
                    h05Var.b = null;
                    h05Var.c = null;
                    h05.d.a(h05Var);
                }
                return ru0Var;
            }
        }
        return null;
    }

    @Override // defpackage.rz
    public void o(mz mzVar, Throwable th) {
        ((qp0) this.T).R.execute(new q7(this, (rz) this.S, th, 10));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    @Override // defpackage.mu2
    public void onComplete(g94 g94Var) {
        boolean z;
        w50 w50Var;
        switch (this.R) {
            case 18:
                ((Map) ((sp5) this.T).S).remove((i94) this.S);
                break;
            default:
                zg5 zg5Var = (zg5) this.S;
                w50 w50Var2 = (w50) this.T;
                vf2 vf2Var = zg5Var.g;
                a72 a72Var = zg5.l;
                boolean z2 = false;
                if (g94Var.l()) {
                    Bundle bundle = (Bundle) g94Var.j();
                    boolean z3 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                    a72Var.a("The module-to-client output switcher flag %s", true != z3 ? "not existed" : "existed");
                    if (z3) {
                        z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
                a72Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(w50Var2.d0));
                boolean z4 = z && w50Var2.d0;
                if (vf2Var != null && (w50Var = zg5Var.h) != null) {
                    boolean z5 = w50Var.b0;
                    boolean z6 = w50Var.a0;
                    rj rjVar = new rj();
                    int i = Build.VERSION.SDK_INT;
                    rjVar.a = i >= 30;
                    if (i >= 30) {
                        rjVar.a = z4;
                    }
                    if (i >= 30) {
                        rjVar.c = z5;
                    }
                    if (i >= 30) {
                        rjVar.b = z6;
                    }
                    bg2 bg2Var = new bg2(rjVar);
                    vf2.b();
                    qf2 qf2VarC = vf2.c();
                    bg2 bg2Var2 = qf2VarC.q;
                    qf2VarC.q = bg2Var;
                    if (qf2VarC.f()) {
                        if (qf2VarC.f == null) {
                            wd2 wd2Var = new wd2(qf2VarC.a, new b11(qf2VarC, 16));
                            qf2VarC.f = wd2Var;
                            qf2VarC.a(wd2Var, true);
                            qf2VarC.l();
                            pr0 pr0Var = qf2VarC.d;
                            ((Handler) pr0Var.d).post((s4) pr0Var.h);
                        }
                        if (bg2Var2 != null && bg2Var2.c) {
                            z2 = true;
                        }
                        if (z2 != bg2Var.c) {
                            wd2 wd2Var2 = qf2VarC.f;
                            wd2Var2.V = qf2VarC.z;
                            if (!wd2Var2.W) {
                                wd2Var2.W = true;
                                wd2Var2.T.sendEmptyMessage(2);
                            }
                        }
                    } else {
                        wd2 wd2Var3 = qf2VarC.f;
                        if (wd2Var3 != null) {
                            qf2VarC.i(wd2Var3);
                            qf2VarC.f = null;
                            pr0 pr0Var2 = qf2VarC.d;
                            ((Handler) pr0Var2.d).post((s4) pr0Var2.h);
                        }
                    }
                    qf2VarC.n.b(769, bg2Var);
                    a72Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(zg5Var.k), Boolean.valueOf(z4), Boolean.valueOf(z5), Boolean.valueOf(z6));
                    if (z5) {
                        th5 th5Var = zg5Var.j;
                        k26.h(th5Var);
                        lg5 lg5Var = new lg5(th5Var);
                        vf2.b();
                        vf2.c().B = lg5Var;
                        u56.a(t26.CAST_TRANSFER_TO_LOCAL_ENABLED);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.fg1
    public void onSuccess(Object obj) {
        switch (this.R) {
            case 7:
                l54 l54Var = (l54) obj;
                l54Var.getClass();
                oz0 oz0Var = (oz0) ((qc0) this.T).S;
                if (!oz0Var.X.get()) {
                    mz0 mz0Var = new mz0(oz0Var, l54Var, 0);
                    Objects.requireNonNull(l54Var);
                    oz0Var.b(mz0Var, new dp0(l54Var, 3));
                } else {
                    l54Var.close();
                }
                break;
            case 11:
                ((Surface) this.S).release();
                ((SurfaceTexture) this.T).release();
                break;
            default:
                n26.f("Unexpected result from SurfaceRequest. Surface was provided twice.", ((sm) obj).a != 3);
                ej5.a("TextureViewImpl");
                ((SurfaceTexture) this.S).release();
                ta4 ta4Var = ((sa4) this.T).R;
                if (ta4Var.j != null) {
                    ta4Var.j = null;
                }
                break;
        }
    }

    public void p(String str, vo3 vo3Var) {
        xv1.f(vo3Var, "provider");
        kc2 kc2Var = (kc2) this.S;
        synchronized (((t14) kc2Var.f)) {
            if (((LinkedHashMap) kc2Var.g).containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            ((LinkedHashMap) kc2Var.g).put(str, vo3Var);
        }
    }

    public a04 q(d65 d65Var) {
        a04 a04Var;
        synchronized (this.S) {
            a04Var = (a04) ((LinkedHashMap) this.T).remove(d65Var);
        }
        return a04Var;
    }

    @Override // defpackage.sz
    public void r(gg3 gg3Var, ul3 ul3Var) {
        rz rzVar = (rz) this.S;
        st2 st2Var = (st2) this.T;
        try {
            try {
                rzVar.z(st2Var, st2Var.c(ul3Var));
            } catch (Throwable th) {
                k06.o(th);
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            k06.o(th2);
            try {
                rzVar.o(st2Var, th2);
            } catch (Throwable th3) {
                k06.o(th3);
                th3.printStackTrace();
            }
        }
    }

    public List s(String str) {
        List listW0;
        xv1.f(str, "workSpecId");
        synchronized (this.S) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.T;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (xv1.a(((d65) entry.getKey()).a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.T).remove((d65) it.next());
                }
                listW0 = ic0.w0(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listW0;
    }

    public void t(g gVar) {
        h05 h05Var = (h05) ((vv3) this.S).getOrDefault(gVar, null);
        if (h05Var == null) {
            return;
        }
        h05Var.a &= -2;
    }

    public String toString() {
        switch (this.R) {
            case 20:
                si6 si6Var = (si6) this.S;
                int i = h16.a;
                ui6 ui6VarM = zi6.m();
                int iN = si6Var.n();
                if (ui6VarM.T) {
                    ui6VarM.h();
                    ui6VarM.T = false;
                }
                ((zi6) ui6VarM.S).zze = iN;
                for (qi6 qi6Var : si6Var.q()) {
                    vi6 vi6VarM = xi6.m();
                    String strQ = qi6Var.n().q();
                    if (vi6VarM.T) {
                        vi6VarM.h();
                        vi6VarM.T = false;
                    }
                    xi6.n((xi6) vi6VarM.S, strQ);
                    int iS = qi6Var.s();
                    if (vi6VarM.T) {
                        vi6VarM.h();
                        vi6VarM.T = false;
                    }
                    xi6.q((xi6) vi6VarM.S, iS);
                    int iT = qi6Var.t();
                    if (vi6VarM.T) {
                        vi6VarM.h();
                        vi6VarM.T = false;
                    }
                    ((xi6) vi6VarM.S).zzh = q06.d(iT);
                    int iM = qi6Var.m();
                    if (vi6VarM.T) {
                        vi6VarM.h();
                        vi6VarM.T = false;
                    }
                    ((xi6) vi6VarM.S).zzg = iM;
                    xi6 xi6Var = (xi6) vi6VarM.e();
                    if (ui6VarM.T) {
                        ui6VarM.h();
                        ui6VarM.T = false;
                    }
                    zi6.o((zi6) ui6VarM.S, xi6Var);
                }
                return ((zi6) ui6VarM.e()).toString();
            default:
                return super.toString();
        }
    }

    public void u(g gVar) {
        h72 h72Var = (h72) this.T;
        for (int iG = h72Var.g() - 1; iG >= 0; iG--) {
            if (gVar == h72Var.h(iG)) {
                Object[] objArr = h72Var.T;
                Object obj = objArr[iG];
                Object obj2 = h72.V;
                if (obj == obj2) {
                    break;
                }
                objArr[iG] = obj2;
                h72Var.R = true;
                break;
            }
        }
        h05 h05Var = (h05) ((vv3) this.S).remove(gVar);
        if (h05Var != null) {
            h05Var.a = 0;
            h05Var.b = null;
            h05Var.c = null;
            h05.d.a(h05Var);
        }
    }

    public void v() {
        if (!((kc2) this.S).c) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        xc xcVar = (xc) this.T;
        if (xcVar == null) {
            xcVar = new xc(this);
        }
        this.T = xcVar;
        try {
            j22.class.getDeclaredConstructor(null);
            xc xcVar2 = (xc) this.T;
            if (xcVar2 != null) {
                ((LinkedHashSet) xcVar2.b).add(j22.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + j22.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public void w(int i, int i2, int i3, int i4) {
        CardView cardView = (CardView) this.T;
        cardView.U.set(i, i2, i3, i4);
        Rect rect = cardView.T;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    @Override // defpackage.sz
    public void x(gg3 gg3Var, IOException iOException) {
        try {
            ((rz) this.S).o((st2) this.T, iOException);
        } catch (Throwable th) {
            k06.o(th);
            th.printStackTrace();
        }
    }

    public a04 y(d65 d65Var) {
        a04 a04Var;
        synchronized (this.S) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.T;
                Object a04Var2 = linkedHashMap.get(d65Var);
                if (a04Var2 == null) {
                    a04Var2 = new a04(d65Var);
                    linkedHashMap.put(d65Var, a04Var2);
                }
                a04Var = (a04) a04Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a04Var;
    }

    @Override // defpackage.rz
    public void z(mz mzVar, tl3 tl3Var) {
        ((qp0) this.T).R.execute(new q7(this, (rz) this.S, tl3Var, 9));
    }

    public /* synthetic */ t65(Object obj, Object obj2, int i) {
        this.R = i;
        this.T = obj;
        this.S = obj2;
    }

    public t65(ty5 ty5Var) {
        this.R = 21;
        this.S = ty5Var;
        this.T = null;
    }

    public t65(xy5 xy5Var) {
        this.R = 21;
        this.S = null;
        this.T = xy5Var;
    }

    public t65(si6 si6Var) {
        this.R = 20;
        this.S = si6Var;
        this.T = xb6.b;
    }

    public t65(kc2 kc2Var) {
        this.R = 14;
        this.S = kc2Var;
    }

    public t65(WorkDatabase_Impl workDatabase_Impl) {
        this.R = 0;
        this.S = workDatabase_Impl;
        this.T = new qt0(workDatabase_Impl, 6);
        new q74(workDatabase_Impl, 20);
    }

    public t65(int i) {
        this.R = i;
        switch (i) {
            case 15:
                this.S = new Object();
                this.T = new LinkedHashMap();
                break;
            case 16:
            default:
                this.S = new bo2();
                this.T = new HashMap();
                break;
            case 17:
                this.S = new vv3();
                this.T = new h72();
                break;
        }
    }

    public t65(Context context, Object obj, LinkedHashSet linkedHashSet) {
        a30 a30VarA;
        this.R = 4;
        mv5 mv5Var = new mv5(24);
        this.S = new HashMap();
        this.T = mv5Var;
        if (obj instanceof a30) {
            a30VarA = (a30) obj;
        } else {
            a30VarA = a30.a(context, s72.c());
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((HashMap) this.S).put(str, new c54(context, str, a30VarA, (mv5) this.T));
        }
    }

    public t65(xb4 xb4Var) {
        this.R = 13;
        this.S = xb4Var;
        this.T = new jx2();
    }

    public t65(Context context) {
        this.R = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(qj5.d(context, R.attr.materialCalendarStyle, u92.class.getCanonicalName()).data, af3.t);
        mv5.g(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        mv5.g(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        mv5.g(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        mv5.g(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListB = tj5.b(context, typedArrayObtainStyledAttributes, 7);
        this.S = mv5.g(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        mv5.g(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.T = mv5.g(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(colorStateListB.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }

    public t65(db1 db1Var, SparseArray sparseArray) {
        this.R = 1;
        this.S = db1Var;
        SparseBooleanArray sparseBooleanArray = db1Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int iB = db1Var.b(i);
            u9 u9Var = (u9) sparseArray.get(iB);
            u9Var.getClass();
            sparseArray2.append(iB, u9Var);
        }
        this.T = sparseArray2;
    }

    public t65(Handler handler, ck ckVar) {
        this.R = 2;
        if (ckVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.S = handler;
        this.T = ckVar;
    }

    public t65(CardView cardView) {
        this.R = 5;
        this.T = cardView;
    }
}
