package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x00 implements x20 {
    public final lo2 R;
    public final a30 S;
    public final ds3 T;
    public final zj1 U;
    public final t65 V;
    public final h93 W;
    public final k00 X;
    public final w00 Y;
    public final z00 Z;
    public CameraDevice a0;
    public int b0;
    public y40 c0;
    public final LinkedHashMap d0;
    public int e0;
    public final r00 f0;
    public final kj4 g0;
    public final m30 h0;
    public final boolean i0;
    public final boolean j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public jl2 n0;
    public final jl2 o0;
    public final jl2 p0;
    public final HashSet q0;
    public f20 r0;
    public final Object s0;
    public boolean t0;
    public final mw0 u0;
    public final qk5 v0;
    public final c54 w0;
    public final k65 x0;
    public volatile int y0 = 3;

    public x00(Context context, a30 a30Var, String str, z00 z00Var, kj4 kj4Var, m30 m30Var, Executor executor, Handler handler, mw0 mw0Var, long j) throws n30 {
        t65 t65Var = new t65(10);
        this.V = t65Var;
        this.b0 = 0;
        new AtomicInteger(0);
        this.d0 = new LinkedHashMap();
        this.e0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = true;
        this.q0 = new HashSet();
        this.r0 = i20.a;
        this.s0 = new Object();
        this.t0 = false;
        this.x0 = new k65(this);
        this.S = a30Var;
        this.g0 = kj4Var;
        this.h0 = m30Var;
        zj1 zj1Var = new zj1(handler);
        this.U = zj1Var;
        ds3 ds3Var = new ds3(executor);
        this.T = ds3Var;
        this.Y = new w00(this, ds3Var, zj1Var, j);
        this.R = new lo2(str);
        ((bo2) t65Var.S).i(new m52(w20.CLOSED));
        h93 h93Var = new h93(m30Var);
        this.W = h93Var;
        jl2 jl2Var = new jl2();
        jl2Var.b = new Object();
        jl2Var.c = new LinkedHashSet();
        jl2Var.d = new LinkedHashSet();
        jl2Var.e = new LinkedHashSet();
        jl2Var.f = new q20(jl2Var);
        jl2Var.a = ds3Var;
        this.o0 = jl2Var;
        this.u0 = mw0Var;
        try {
            e20 e20VarB = a30Var.b(str);
            k00 k00Var = new k00(e20VarB, zj1Var, ds3Var, new qk5(this, 10), z00Var.h);
            this.X = k00Var;
            this.Z = z00Var;
            z00Var.l(k00Var);
            z00Var.f.j((bo2) h93Var.T);
            this.v0 = qk5.u(e20VarB);
            this.c0 = z();
            this.p0 = new jl2(ds3Var, zj1Var, handler, jl2Var, z00Var.h, vu0.a);
            this.i0 = z00Var.h.g(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.j0 = z00Var.h.g(LegacyCameraSurfaceCleanupQuirk.class);
            r00 r00Var = new r00(this, str);
            this.f0 = r00Var;
            m35 m35Var = new m35(this, 13);
            synchronized (m30Var.b) {
                n26.f("Camera is already registered: " + this, !m30Var.e.containsKey(this));
                m30Var.e.put(this, new l30(ds3Var, m35Var, r00Var));
            }
            a30Var.a.z(ds3Var, r00Var);
            this.w0 = new c54(context, str, a30Var, new rv5(23));
        } catch (l10 e) {
            throw new n30(e);
        }
    }

    public static String v(int i) {
        if (i == 0) {
            return "ERROR_NONE";
        }
        if (i == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i != 4) {
            return i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    public static String w(jl2 jl2Var) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        jl2Var.getClass();
        sb.append(jl2Var.hashCode());
        return sb.toString();
    }

    public static String x(uv4 uv4Var) {
        return uv4Var.f() + uv4Var.hashCode();
    }

    public final void A(boolean z) {
        if (!z) {
            this.Y.e.b = -1L;
        }
        this.Y.a();
        this.x0.d();
        t("Opening camera.");
        E(8);
        try {
            this.S.a.w(this.Z.a, this.T, s());
        } catch (SecurityException e) {
            t("Unable to open camera due to " + e.getMessage());
            E(7);
            this.Y.b();
        } catch (l10 e2) {
            t("Unable to open camera due to " + e2.getMessage());
            if (e2.R == 10001) {
                F(3, new kl(7, e2), true);
                return;
            }
            k65 k65Var = this.x0;
            if (((x00) k65Var.T).y0 != 8) {
                ((x00) k65Var.T).t("Don't need the onError timeout handler.");
                return;
            }
            ((x00) k65Var.T).t("Camera waiting for onError.");
            k65Var.d();
            ah2 ah2Var = new ah2();
            ah2Var.T = k65Var;
            ah2Var.S = new AtomicBoolean(false);
            ah2Var.R = ((x00) k65Var.T).U.schedule(new s00(ah2Var, 0), 2000L, TimeUnit.MILLISECONDS);
            k65Var.S = ah2Var;
        }
    }

    public final void B() {
        n26.f(null, this.y0 == 9);
        ht3 ht3VarA = this.R.a();
        if (!ht3VarA.k || !ht3VarA.j) {
            t("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.h0.e(this.a0.getId(), this.g0.z(this.a0.getId()))) {
            t("Unable to create capture session in camera operating mode = " + this.g0.S);
            return;
        }
        HashMap map = new HashMap();
        Collection<it3> collectionB = this.R.b();
        Collection collectionC = this.R.c();
        pl plVar = m14.a;
        ArrayList arrayList = new ArrayList(collectionC);
        for (it3 it3Var : collectionB) {
            if (it3Var.g.b.R.containsKey(plVar) && it3Var.b().size() != 1) {
                ej5.b("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(it3Var.b().size())));
                break;
            }
            if (it3Var.g.b.R.containsKey(plVar)) {
                int i = 0;
                for (it3 it3Var2 : collectionB) {
                    if (((xv4) arrayList.get(i)).x() == zv4.W) {
                        n26.f("MeteringRepeating should contain a surface", !it3Var2.b().isEmpty());
                        map.put((zs0) it3Var2.b().get(0), 1L);
                    } else if (it3Var2.g.b.R.containsKey(plVar) && !it3Var2.b().isEmpty()) {
                        map.put((zs0) it3Var2.b().get(0), (Long) it3Var2.g.b.e(plVar));
                    }
                    i++;
                }
                break;
            }
        }
        y40 y40Var = this.c0;
        synchronized (y40Var.a) {
            y40Var.l = map;
        }
        y40 y40Var2 = this.c0;
        it3 it3VarB = ht3VarA.b();
        CameraDevice cameraDevice = this.a0;
        cameraDevice.getClass();
        jl2 jl2Var = this.p0;
        s42 s42VarK = y40Var2.k(it3VarB, cameraDevice, new e74((rk1) jl2Var.e, (rk1) jl2Var.f, (jl2) jl2Var.d, (ds3) jl2Var.a, (zj1) jl2Var.b, (Handler) jl2Var.c));
        s42VarK.a(new lg1(s42VarK, new h93(this, y40Var2, 4), 0), this.T);
    }

    public final void C() {
        if (this.n0 != null) {
            StringBuilder sb = new StringBuilder("MeteringRepeating");
            this.n0.getClass();
            sb.append(this.n0.hashCode());
            String string = sb.toString();
            lo2 lo2Var = this.R;
            LinkedHashMap linkedHashMap = lo2Var.R;
            if (linkedHashMap.containsKey(string)) {
                vv4 vv4Var = (vv4) linkedHashMap.get(string);
                vv4Var.e = false;
                if (!vv4Var.f) {
                    linkedHashMap.remove(string);
                }
            }
            StringBuilder sb2 = new StringBuilder("MeteringRepeating");
            this.n0.getClass();
            sb2.append(this.n0.hashCode());
            String string2 = sb2.toString();
            LinkedHashMap linkedHashMap2 = lo2Var.R;
            if (linkedHashMap2.containsKey(string2)) {
                vv4 vv4Var2 = (vv4) linkedHashMap2.get(string2);
                vv4Var2.f = false;
                if (!vv4Var2.e) {
                    linkedHashMap2.remove(string2);
                }
            }
            jl2 jl2Var = this.n0;
            jl2Var.getClass();
            ej5.a("MeteringRepeating");
            it1 it1Var = (it1) jl2Var.a;
            if (it1Var != null) {
                it1Var.a();
            }
            jl2Var.a = null;
            this.n0 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D() {
        it3 it3Var;
        List listUnmodifiableList;
        n26.f(null, this.c0 != null);
        t("Resetting Capture Session");
        y40 y40Var = this.c0;
        synchronized (y40Var.a) {
            it3Var = y40Var.f;
        }
        synchronized (y40Var.a) {
            listUnmodifiableList = Collections.unmodifiableList(y40Var.b);
        }
        y40 y40VarZ = z();
        this.c0 = y40VarZ;
        y40VarZ.m(it3Var);
        this.c0.i(listUnmodifiableList);
        if (t00.B(this.y0) != 8) {
            t("Skipping Capture Session state check due to current camera state: " + t00.C(this.y0) + " and previous session status: " + y40Var.g());
        } else if (this.i0 && y40Var.g()) {
            t("Close camera before creating new session");
            E(6);
        }
        if (this.j0 && y40Var.g()) {
            t("ConfigAndClose is required when close the camera.");
            this.k0 = true;
        }
        y40Var.a();
        s42 s42VarL = y40Var.l();
        t("Releasing session in state ".concat(t00.A(this.y0)));
        this.d0.put(y40Var, s42VarL);
        s42VarL.a(new lg1((Object) s42VarL, (Object) new rt0(4, this, y40Var, false), (int) (0 == true ? 1 : 0)), a66.a());
    }

    public final void E(int i) {
        F(i, null, true);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    public final void F(int i, kl klVar, boolean z) {
        w20 w20Var;
        w20 w20Var2;
        l30 l30VarA;
        HashMap map;
        jl jlVar;
        t("Transitioning camera internal state: " + t00.C(this.y0) + " --> " + t00.C(i));
        if (j96.a()) {
            j96.b(t00.B(i), "CX:C2State[" + this + "]");
            if (klVar != null) {
                this.e0++;
            }
            if (this.e0 > 0) {
                j96.b(klVar != null ? klVar.a : 0, "CX:C2StateErrorCode[" + this + "]");
            }
        }
        this.y0 = i;
        switch (t00.B(i)) {
            case 0:
                w20Var = w20.RELEASED;
                break;
            case 1:
                w20Var = w20.RELEASING;
                break;
            case 2:
                w20Var = w20.CLOSED;
                break;
            case 3:
                w20Var = w20.PENDING_OPEN;
                break;
            case 4:
            case 5:
                w20Var = w20.CLOSING;
                break;
            case 6:
            case 7:
                w20Var = w20.OPENING;
                break;
            case 8:
                w20Var = w20.OPEN;
                break;
            case 9:
                w20Var = w20.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: ".concat(t00.C(i)));
        }
        m30 m30Var = this.h0;
        synchronized (m30Var.b) {
            try {
                int i2 = m30Var.f;
                if (w20Var == w20.RELEASED) {
                    l30 l30Var = (l30) m30Var.e.remove(this);
                    if (l30Var != null) {
                        m30Var.b();
                        w20Var2 = l30Var.a;
                    } else {
                        w20Var2 = null;
                    }
                } else {
                    l30 l30Var2 = (l30) m30Var.e.get(this);
                    n26.e(l30Var2, "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()");
                    w20 w20Var3 = l30Var2.a;
                    l30Var2.a = w20Var;
                    w20 w20Var4 = w20.OPENING;
                    if (w20Var == w20Var4) {
                        n26.f("Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()", w20Var.R || w20Var3 == w20Var4);
                    }
                    if (w20Var3 != w20Var) {
                        m30.c(this, w20Var);
                        m30Var.b();
                    }
                    w20Var2 = w20Var3;
                }
                if (w20Var2 != w20Var) {
                    if (m30Var.d.S == 2 && w20Var == w20.CONFIGURED) {
                        String strZ = m30Var.d.z(n().b());
                        if (strZ != null) {
                            l30VarA = m30Var.a(strZ);
                        } else {
                            l30VarA = null;
                        }
                    } else {
                        l30VarA = null;
                    }
                    if (i2 < 1 && m30Var.f > 0) {
                        map = new HashMap();
                        for (Map.Entry entry : m30Var.e.entrySet()) {
                            if (((l30) entry.getValue()).a == w20.PENDING_OPEN) {
                                map.put((k10) entry.getKey(), (l30) entry.getValue());
                            }
                        }
                    } else if (w20Var != w20.PENDING_OPEN || m30Var.f <= 0) {
                        map = null;
                    } else {
                        map = new HashMap();
                        map.put(this, (l30) m30Var.e.get(this));
                    }
                    if (map != null && !z) {
                        map.remove(this);
                    }
                    if (map != null) {
                        for (l30 l30Var3 : map.values()) {
                            l30Var3.getClass();
                            try {
                                l30Var3.b.execute(new d3(l30Var3.d, 13));
                            } catch (RejectedExecutionException e) {
                                ej5.c("CameraStateRegistry", "Unable to notify camera to open.", e);
                            }
                        }
                    }
                    if (l30VarA != null) {
                        try {
                            l30VarA.b.execute(new d3(l30VarA.c, 14));
                        } catch (RejectedExecutionException e2) {
                            ej5.c("CameraStateRegistry", "Unable to notify camera to configure.", e2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((bo2) this.V.S).i(new m52(w20Var));
        h93 h93Var = this.W;
        h93Var.getClass();
        switch (w20Var) {
            case RELEASED:
            case CLOSED:
                jlVar = new jl(5, klVar);
                break;
            case RELEASING:
            case CLOSING:
                jlVar = new jl(4, klVar);
                break;
            case PENDING_OPEN:
                m30 m30Var2 = (m30) h93Var.S;
                synchronized (m30Var2.b) {
                    Iterator it = m30Var2.e.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            jlVar = new jl(1, null);
                        } else if (((l30) ((Map.Entry) it.next()).getValue()).a == w20.CLOSING) {
                            jlVar = new jl(2, null);
                        }
                    }
                }
                break;
            case OPENING:
                jlVar = new jl(2, klVar);
                break;
            case OPEN:
            case CONFIGURED:
                jlVar = new jl(3, klVar);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + w20Var);
        }
        jlVar.toString();
        w20Var.toString();
        Objects.toString(klVar);
        ej5.a("CameraStateMachine");
        if (Objects.equals((jl) ((bo2) h93Var.T).c(), jlVar)) {
            return;
        }
        jlVar.toString();
        ej5.a("CameraStateMachine");
        ((bo2) h93Var.T).i(jlVar);
    }

    public final ArrayList G(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uv4 uv4Var = (uv4) obj;
            boolean z = this.m0;
            String strX = x(uv4Var);
            Class<?> cls = uv4Var.getClass();
            it3 it3Var = z ? uv4Var.m : uv4Var.n;
            xv4 xv4Var = uv4Var.f;
            nm nmVar = uv4Var.g;
            arrayList2.add(new il(strX, cls, it3Var, xv4Var, nmVar != null ? nmVar.a : null, nmVar, uv4Var.b() != null ? k14.F(uv4Var) : null));
        }
        return arrayList2;
    }

    public final void H(ArrayList arrayList) {
        boolean z;
        vv4 vv4Var;
        Size size;
        boolean zIsEmpty = this.R.b().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        Rational rational = null;
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            il ilVar = (il) obj;
            if (!this.R.d(ilVar.a)) {
                lo2 lo2Var = this.R;
                String str = ilVar.a;
                it3 it3Var = ilVar.c;
                xv4 xv4Var = ilVar.d;
                nm nmVar = ilVar.f;
                List list = ilVar.g;
                LinkedHashMap linkedHashMap = lo2Var.R;
                vv4 vv4Var2 = (vv4) linkedHashMap.get(str);
                if (vv4Var2 == null) {
                    vv4Var = new vv4(it3Var, xv4Var, nmVar, list);
                    linkedHashMap.put(str, vv4Var);
                } else {
                    vv4Var = vv4Var2;
                }
                vv4Var.e = true;
                lo2Var.e(str, it3Var, xv4Var, nmVar, list);
                arrayList2.add(ilVar.a);
                if (ilVar.b == y93.class && (size = ilVar.e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        t("Use cases [" + TextUtils.join(", ", arrayList2) + "] now ATTACHED");
        if (zIsEmpty) {
            z = true;
            this.X.p(true);
            k00 k00Var = this.X;
            synchronized (k00Var.d) {
                k00Var.p++;
            }
        } else {
            z = true;
        }
        p();
        L();
        K();
        D();
        if (this.y0 == 9) {
            B();
        } else {
            int iB = t00.B(this.y0);
            if (iB == 2 || iB == 3) {
                I(false);
            } else if (iB != 4) {
                t("open() ignored due to being in state: ".concat(t00.C(this.y0)));
            } else {
                E(7);
                if (!this.d0.isEmpty() && !this.l0 && this.b0 == 0) {
                    if (this.a0 == null) {
                        z = false;
                    }
                    n26.f("Camera Device should be open if session close is not complete", z);
                    E(9);
                    B();
                }
            }
        }
        if (rational != null) {
            this.X.h.getClass();
        }
    }

    public final void I(boolean z) {
        t("Attempting to force open the camera.");
        if (this.h0.d(this)) {
            A(z);
        } else {
            t("No cameras available. Waiting for available camera before opening camera.");
            E(4);
        }
    }

    public final void J(boolean z) {
        t("Attempting to open the camera.");
        if (this.f0.b && this.h0.d(this)) {
            A(z);
        } else {
            t("No cameras available. Waiting for available camera before opening camera.");
            E(4);
        }
    }

    public final void K() {
        lo2 lo2Var = this.R;
        lo2Var.getClass();
        ht3 ht3Var = new ht3();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : lo2Var.R.entrySet()) {
            vv4 vv4Var = (vv4) entry.getValue();
            if (vv4Var.f && vv4Var.e) {
                String str = (String) entry.getKey();
                ht3Var.a(vv4Var.a);
                arrayList.add(str);
            }
        }
        arrayList.toString();
        ej5.a("UseCaseAttachState");
        boolean z = ht3Var.k;
        k00 k00Var = this.X;
        if (!z || !ht3Var.j) {
            k00Var.v = 1;
            k00Var.h.c = 1;
            k00Var.n.getClass();
            this.c0.m(k00Var.l());
            return;
        }
        int i = ht3Var.b().g.c;
        k00Var.v = i;
        k00Var.h.c = i;
        k00Var.n.getClass();
        ht3Var.a(k00Var.l());
        this.c0.m(ht3Var.b());
    }

    public final void L() {
        Iterator it = this.R.c().iterator();
        boolean zBooleanValue = false;
        while (it.hasNext()) {
            zBooleanValue |= ((Boolean) ((xv4) it.next()).b(xv4.L, Boolean.FALSE)).booleanValue();
        }
        this.X.l.c = zBooleanValue;
    }

    @Override // defpackage.tv4
    public final void b(uv4 uv4Var) {
        this.T.execute(new o00(this, x(uv4Var), this.m0 ? uv4Var.m : uv4Var.n, uv4Var.f, uv4Var.g, uv4Var.b() == null ? null : k14.F(uv4Var), 0));
    }

    @Override // defpackage.x20
    public final void c(h20 h20Var) {
        if (h20Var == null) {
            h20Var = i20.a;
        }
        h20Var.y();
        this.r0 = h20Var;
        synchronized (this.s0) {
        }
    }

    @Override // defpackage.tv4
    public final void d(uv4 uv4Var) {
        this.T.execute(new o00(this, x(uv4Var), this.m0 ? uv4Var.m : uv4Var.n, uv4Var.f, uv4Var.g, uv4Var.b() == null ? null : k14.F(uv4Var), 2));
    }

    @Override // defpackage.x20
    public final ht2 e() {
        return this.V;
    }

    @Override // defpackage.x20
    public final k20 f() {
        return this.X;
    }

    @Override // defpackage.x20
    public final f20 g() {
        return this.r0;
    }

    @Override // defpackage.tv4
    public final void h(uv4 uv4Var) {
        this.T.execute(new o00(this, x(uv4Var), this.m0 ? uv4Var.m : uv4Var.n, uv4Var.f, uv4Var.g, uv4Var.b() == null ? null : k14.F(uv4Var), 1));
    }

    @Override // defpackage.x20
    public final void i(boolean z) {
        this.T.execute(new bk(3, this, z));
    }

    @Override // defpackage.x20
    public final void j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(G(arrayList2));
        ArrayList arrayList4 = new ArrayList(arrayList2);
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList4.get(i);
            i++;
            uv4 uv4Var = (uv4) obj;
            String strX = x(uv4Var);
            HashSet hashSet = this.q0;
            if (hashSet.contains(strX)) {
                uv4Var.t();
                hashSet.remove(strX);
            }
        }
        this.T.execute(new n00(this, arrayList3, 0));
    }

    @Override // defpackage.x20
    public final void k(ArrayList arrayList) {
        k00 k00Var = this.X;
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        synchronized (k00Var.d) {
            k00Var.p++;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        HashSet hashSet = this.q0;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            uv4 uv4Var = (uv4) obj;
            String strX = x(uv4Var);
            if (!hashSet.contains(strX)) {
                hashSet.add(strX);
                uv4Var.s();
                uv4Var.q();
            }
        }
        try {
            this.T.execute(new n00(this, new ArrayList(G(arrayList2)), 1));
        } catch (RejectedExecutionException unused) {
            t("Unable to attach use cases.");
            k00Var.j();
        }
    }

    @Override // defpackage.x20
    public final void m(boolean z) {
        this.m0 = z;
    }

    @Override // defpackage.x20
    public final v20 n() {
        return this.Z;
    }

    @Override // defpackage.tv4
    public final void o(uv4 uv4Var) {
        this.T.execute(new g(this, x(uv4Var), 14));
    }

    public final void p() {
        int i;
        Size size;
        lo2 lo2Var = this.R;
        it3 it3VarB = lo2Var.a().b();
        n40 n40Var = it3VarB.g;
        int size2 = Collections.unmodifiableList(n40Var.a).size();
        int size3 = it3VarB.b().size();
        if (it3VarB.b().isEmpty()) {
            return;
        }
        if (!Collections.unmodifiableList(n40Var.a).isEmpty()) {
            if (size3 == 1 && size2 == 1) {
                C();
                return;
            }
            if (size2 >= 2) {
                C();
                return;
            } else if (this.n0 == null || y()) {
                ej5.a("Camera2CameraImpl");
                return;
            } else {
                C();
                return;
            }
        }
        if (this.n0 == null) {
            e20 e20Var = this.Z.b;
            m00 m00Var = new m00(this, 2);
            jl2 jl2Var = new jl2();
            b54 b54Var = new b54();
            Size size4 = null;
            jl2Var.f = null;
            jl2Var.c = new il2();
            jl2Var.e = m00Var;
            Size[] sizeArrR = e20Var.b().r(34);
            int i2 = 0;
            if (sizeArrR != null) {
                if (b54Var.a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                    ArrayList arrayList = new ArrayList();
                    for (Size size5 : sizeArrR) {
                        if (b54.c.compare(size5, b54.b) >= 0) {
                            arrayList.add(size5);
                        }
                    }
                    sizeArrR = (Size[]) arrayList.toArray(new Size[0]);
                }
                List listAsList = Arrays.asList(sizeArrR);
                Collections.sort(listAsList, new ts(12));
                Size sizeE = this.u0.e();
                long jMin = Math.min(((long) sizeE.getWidth()) * ((long) sizeE.getHeight()), 307200L);
                int length = sizeArrR.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        Size size6 = sizeArrR[i3];
                        Size size7 = size4;
                        long j = jMin;
                        long width = ((long) size6.getWidth()) * ((long) size6.getHeight());
                        if (width == j) {
                            size = size6;
                            break;
                        }
                        if (width <= j) {
                            i3++;
                            size4 = size6;
                            jMin = j;
                            i2 = 0;
                        } else {
                            if (size7 != null) {
                                size = size7;
                                break;
                            }
                            i = 0;
                        }
                    } else {
                        i = i2;
                    }
                    size = (Size) listAsList.get(i);
                    break;
                }
            } else {
                ej5.b("MeteringRepeating", "Can not get output size list.");
                size = new Size(0, 0);
            }
            jl2Var.d = size;
            Objects.toString(size);
            ej5.a("MeteringRepeating");
            jl2Var.b = jl2Var.g();
            this.n0 = jl2Var;
        }
        if (!y()) {
            ej5.b("Camera2CameraImpl", "Failed to add a repeating surface, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
            return;
        }
        jl2 jl2Var2 = this.n0;
        if (jl2Var2 != null) {
            String strW = w(jl2Var2);
            jl2 jl2Var3 = this.n0;
            it3 it3Var = (it3) jl2Var3.b;
            il2 il2Var = (il2) jl2Var3.c;
            zv4 zv4Var = zv4.W;
            List listSingletonList = Collections.singletonList(zv4Var);
            LinkedHashMap linkedHashMap = lo2Var.R;
            vv4 vv4Var = (vv4) linkedHashMap.get(strW);
            if (vv4Var == null) {
                vv4Var = new vv4(it3Var, il2Var, null, listSingletonList);
                linkedHashMap.put(strW, vv4Var);
            }
            vv4Var.e = true;
            lo2Var.e(strW, it3Var, il2Var, null, listSingletonList);
            jl2 jl2Var4 = this.n0;
            it3 it3Var2 = (it3) jl2Var4.b;
            il2 il2Var2 = (il2) jl2Var4.c;
            List listSingletonList2 = Collections.singletonList(zv4Var);
            LinkedHashMap linkedHashMap2 = lo2Var.R;
            vv4 vv4Var2 = (vv4) linkedHashMap2.get(strW);
            if (vv4Var2 == null) {
                vv4Var2 = new vv4(it3Var2, il2Var2, null, listSingletonList2);
                linkedHashMap2.put(strW, vv4Var2);
            }
            vv4Var2.f = true;
        }
    }

    public final void q() {
        ArrayList arrayList;
        int i = 0;
        n26.f("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + t00.C(this.y0) + " (error: " + v(this.b0) + ")", this.y0 == 5 || this.y0 == 2 || (this.y0 == 7 && this.b0 != 0));
        D();
        y40 y40Var = this.c0;
        synchronized (y40Var.a) {
            try {
                if (y40Var.b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(y40Var.b);
                    y40Var.b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                n40 n40Var = (n40) obj;
                for (m10 m10Var : n40Var.d) {
                    Object obj2 = n40Var.f.a.get("CAPTURE_CONFIG_ID_KEY");
                    m10Var.a(obj2 == null ? -1 : ((Integer) obj2).intValue());
                }
            }
        }
    }

    public final void r() {
        n26.f(null, this.y0 == 2 || this.y0 == 5);
        n26.f(null, this.d0.isEmpty());
        if (!this.k0) {
            u();
            return;
        }
        if (this.l0) {
            t("Ignored since configAndClose is processing");
            return;
        }
        if (!this.f0.b) {
            this.k0 = false;
            u();
            t("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            t("Open camera to configAndClose");
            zz zzVarA = f56.a(new m00(this, 1));
            this.l0 = true;
            zzVarA.S.a(new d3(this, 9), this.T);
        }
    }

    public final CameraDevice.StateCallback s() {
        ArrayList arrayList = new ArrayList(this.R.a().b().c);
        arrayList.add((q20) this.o0.f);
        arrayList.add(this.Y);
        return j56.a(arrayList);
    }

    public final void t(String str) {
        toString();
        ej5.f(3, ej5.g("Camera2CameraImpl"));
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.Z.a);
    }

    public final void u() {
        n26.f(null, this.y0 == 2 || this.y0 == 5);
        n26.f(null, this.d0.isEmpty());
        this.a0 = null;
        if (this.y0 == 5) {
            E(3);
            return;
        }
        this.S.a.A(this.f0);
        E(1);
    }

    public final boolean y() {
        int i;
        ArrayList arrayList = new ArrayList();
        synchronized (this.s0) {
            try {
                i = this.g0.S == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        lo2 lo2Var = this.R;
        lo2Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : lo2Var.R.entrySet()) {
            if (((vv4) entry.getValue()).e) {
                arrayList2.add((vv4) entry.getValue());
            }
        }
        for (vv4 vv4Var : Collections.unmodifiableCollection(arrayList2)) {
            List list = vv4Var.d;
            if (list == null || list.get(0) != zv4.W) {
                if (vv4Var.c == null || vv4Var.d == null) {
                    vv4Var.toString();
                    ej5.h("Camera2CameraImpl");
                    return false;
                }
                it3 it3Var = vv4Var.a;
                xv4 xv4Var = vv4Var.b;
                for (zs0 zs0Var : it3Var.b()) {
                    c54 c54Var = this.w0;
                    int iP = xv4Var.p();
                    pm pmVarB = pm.b(i, iP, zs0Var.h, c54Var.i(iP));
                    int iP2 = xv4Var.p();
                    Size size = zs0Var.h;
                    nm nmVar = vv4Var.c;
                    arrayList.add(new fl(pmVarB, iP2, size, nmVar.b, vv4Var.d, nmVar.d, (Range) xv4Var.b(xv4.K, null)));
                }
            }
        }
        this.n0.getClass();
        HashMap map = new HashMap();
        jl2 jl2Var = this.n0;
        map.put((il2) jl2Var.c, Collections.singletonList((Size) jl2Var.d));
        try {
            this.w0.g(i, arrayList, map, false, false);
            t("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException unused) {
            t("Surface combination with metering repeating  not supported!");
            return false;
        }
    }

    public final y40 z() {
        y40 y40Var;
        synchronized (this.s0) {
            y40Var = new y40(this.v0, this.Z.h, false);
        }
        return y40Var;
    }
}
