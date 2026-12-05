package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y40 {
    public e74 d;
    public e74 e;
    public it3 f;
    public int i;
    public zz j;
    public wz k;
    public final if2 o;
    public final qk5 p;
    public final lx2 q;
    public final boolean r;
    public final Object a = new Object();
    public final ArrayList b = new ArrayList();
    public final HashMap g = new HashMap();
    public List h = Collections.EMPTY_LIST;
    public HashMap l = new HashMap();
    public final st3 m = new st3(1);
    public final st3 n = new st3(3);
    public final x40 c = new x40(this);

    public y40(qk5 qk5Var, rk1 rk1Var, boolean z) {
        this.i = 1;
        this.i = 2;
        this.p = qk5Var;
        this.o = new if2(rk1Var.g(CaptureNoResponseQuirk.class));
        this.q = new lx2(rk1Var, 2);
        this.r = z;
    }

    public static a10 b(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback a10Var;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m10 m10Var = (m10) it.next();
            if (m10Var == null) {
                a10Var = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                g66.d(m10Var, arrayList2);
                a10Var = arrayList2.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList2.get(0) : new a10(arrayList2);
            }
            arrayList.add(a10Var);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new a10(arrayList);
    }

    public static HashMap c(HashMap map, HashMap map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) map.get(num)).iterator();
            if (it.hasNext()) {
                SurfaceUtil.a((Surface) map2.get(((lm) it.next()).a));
                aj.q();
                throw null;
            }
            ej5.b("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: 0, streamInfos size: " + arrayList.size());
        }
        return map3;
    }

    public static HashMap f(ArrayList arrayList) {
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lm lmVar = (lm) obj;
            int i2 = lmVar.d;
            if (i2 > 0 && lmVar.b.isEmpty()) {
                List arrayList2 = (List) map.get(Integer.valueOf(i2));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(Integer.valueOf(i2), arrayList2);
                }
                arrayList2.add(lmVar);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    public final void a() {
        synchronized (this.a) {
            try {
                int iB = t00.B(this.i);
                if (iB == 0) {
                    throw new IllegalStateException("close() should not be possible in state: ".concat(t00.D(this.i)));
                }
                if (iB == 1) {
                    this.i = 8;
                } else if (iB == 2) {
                    n26.e(this.d, "The Opener shouldn't null in state:".concat(t00.D(this.i)));
                    this.d.q();
                    this.i = 8;
                } else if (iB == 3 || iB == 4) {
                    n26.e(this.d, "The Opener shouldn't null in state:".concat(t00.D(this.i)));
                    this.d.q();
                    this.i = 6;
                    this.o.d();
                    this.f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.i == 8) {
            ej5.a("CaptureSession");
            return;
        }
        this.i = 8;
        this.e = null;
        wz wzVar = this.k;
        if (wzVar != null) {
            wzVar.a(null);
            this.k = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    public final tv2 e(lm lmVar, HashMap map, String str) {
        long jLongValue;
        zs0 zs0Var = lmVar.a;
        List list = lmVar.b;
        Surface surface = (Surface) map.get(zs0Var);
        n26.e(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        tv2 tv2Var = new tv2(lmVar.d, surface);
        vv2 vv2Var = tv2Var.a;
        if (str != null) {
            vv2Var.i(str);
        } else {
            vv2Var.i(null);
        }
        int i = lmVar.c;
        if (i == 0) {
            vv2Var.h(1);
        } else if (i == 1) {
            vv2Var.h(2);
        }
        if (!list.isEmpty()) {
            vv2Var.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) map.get((zs0) it.next());
                n26.e(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                vv2Var.a(surface2);
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            qk5 qk5Var = this.p;
            qk5Var.getClass();
            n26.f("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", i2 >= 33);
            DynamicRangeProfiles dynamicRangeProfilesA = ((h01) qk5Var.S).a();
            if (dynamicRangeProfilesA == null) {
                jLongValue = 1;
            } else {
                e01 e01Var = lmVar.e;
                Long lA = f01.a(e01Var, dynamicRangeProfilesA);
                if (lA == null) {
                    ej5.b("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + e01Var);
                    jLongValue = 1;
                } else {
                    jLongValue = lA.longValue();
                }
            }
        } else {
            jLongValue = 1;
        }
        vv2Var.g(jLongValue);
        return tv2Var;
    }

    public final boolean g() {
        boolean z;
        synchronized (this.a) {
            int i = this.i;
            z = i == 5 || i == 4;
        }
        return z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(ArrayList arrayList) {
        s10 s10Var;
        synchronized (this.a) {
            try {
                if (this.i != 5) {
                    ej5.a("CaptureSession");
                    return;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                try {
                    i00 i00Var = new i00(1);
                    ArrayList arrayList2 = new ArrayList();
                    ej5.a("CaptureSession");
                    int size = arrayList.size();
                    boolean z = false;
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        n40 n40Var = (n40) obj;
                        if (!Collections.unmodifiableList(n40Var.a).isEmpty()) {
                            Iterator it = Collections.unmodifiableList(n40Var.a).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (n40Var.c == 2) {
                                        z = true;
                                    }
                                    m40 m40Var = new m40(n40Var);
                                    if (n40Var.c == 5 && (s10Var = n40Var.g) != null) {
                                        m40Var.X = s10Var;
                                    }
                                    it3 it3Var = this.f;
                                    if (it3Var != null) {
                                        m40Var.c(it3Var.g.b);
                                    }
                                    m40Var.c(n40Var.b);
                                    n40 n40VarD = m40Var.d();
                                    e74 e74Var = this.e;
                                    e74Var.g.getClass();
                                    CaptureRequest captureRequestC = h56.c(n40VarD, ((CameraCaptureSession) ((sp5) e74Var.g.S).R).getDevice(), this.g, false, this.q);
                                    if (captureRequestC != null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator it2 = n40Var.d.iterator();
                                        while (it2.hasNext()) {
                                            g66.d((m10) it2.next(), arrayList3);
                                        }
                                        i00Var.a(captureRequestC, arrayList3);
                                        arrayList2.add(captureRequestC);
                                        break;
                                    }
                                    ej5.a("CaptureSession");
                                    return;
                                }
                                zs0 zs0Var = (zs0) it.next();
                                if (!this.g.containsKey(zs0Var)) {
                                    Objects.toString(zs0Var);
                                    ej5.a("CaptureSession");
                                    break;
                                }
                            }
                        } else {
                            ej5.a("CaptureSession");
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        ej5.a("CaptureSession");
                        return;
                    }
                    if (this.m.c(arrayList2, z)) {
                        e74 e74Var2 = this.e;
                        n26.e(e74Var2.g, "Need to call openCaptureSession before using this API.");
                        ((CameraCaptureSession) ((sp5) e74Var2.g.S).R).stopRepeating();
                        i00Var.c = new v40(this);
                    }
                    if (this.n.b(arrayList2, z)) {
                        i00Var.a((CaptureRequest) arrayList2.get(arrayList2.size() - 1), Collections.singletonList(new a10(this)));
                    }
                    this.e.i(arrayList2, i00Var);
                } catch (CameraAccessException e) {
                    ej5.b("CaptureSession", "Unable to access camera: " + e.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(List list) {
        synchronized (this.a) {
            try {
                switch (t00.B(this.i)) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: ".concat(t00.D(this.i)));
                    case 1:
                    case 2:
                    case 3:
                        this.b.addAll(list);
                        break;
                    case 4:
                        this.b.addAll(list);
                        this.o.c().a(new d3(this, 17), a66.a());
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(it3 it3Var) {
        synchronized (this.a) {
            try {
                if (it3Var == null) {
                    ej5.a("CaptureSession");
                    return;
                }
                if (this.i != 5) {
                    ej5.a("CaptureSession");
                    return;
                }
                n40 n40Var = it3Var.g;
                if (Collections.unmodifiableList(n40Var.a).isEmpty()) {
                    ej5.a("CaptureSession");
                    try {
                        e74 e74Var = this.e;
                        n26.e(e74Var.g, "Need to call openCaptureSession before using this API.");
                        ((CameraCaptureSession) ((sp5) e74Var.g.S).R).stopRepeating();
                    } catch (CameraAccessException e) {
                        ej5.b("CaptureSession", "Unable to access camera: " + e.getMessage());
                        Thread.dumpStack();
                    }
                    return;
                }
                try {
                    ej5.a("CaptureSession");
                    e74 e74Var2 = this.e;
                    e74Var2.g.getClass();
                    CaptureRequest captureRequestC = h56.c(n40Var, ((CameraCaptureSession) ((sp5) e74Var2.g.S).R).getDevice(), this.g, true, this.q);
                    if (captureRequestC == null) {
                        ej5.a("CaptureSession");
                        return;
                    } else {
                        this.e.o(captureRequestC, this.o.a(b(n40Var.d, new CameraCaptureSession.CaptureCallback[0])));
                        return;
                    }
                } catch (CameraAccessException e2) {
                    ej5.b("CaptureSession", "Unable to access camera: " + e2.getMessage());
                    Thread.dumpStack();
                    return;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final s42 k(it3 it3Var, CameraDevice cameraDevice, e74 e74Var) {
        s42 s42VarP;
        synchronized (this.a) {
            try {
                if (t00.B(this.i) != 1) {
                    ej5.b("CaptureSession", "Open not allowed in state: ".concat(t00.D(this.i)));
                    return new gt1(new IllegalStateException("open() should not allow the state: ".concat(t00.D(this.i))), 1);
                }
                this.i = 3;
                ArrayList arrayList = new ArrayList(it3Var.b());
                this.h = arrayList;
                this.d = e74Var;
                synchronized (e74Var.p) {
                    e74Var.q = arrayList;
                    s42VarP = e74Var.p(arrayList);
                }
                s70 s70VarH = di5.h(gg1.b(s42VarP), new w40(this, it3Var, cameraDevice, 0), this.d.d);
                qk5 qk5Var = new qk5(this, 12);
                s70VarH.a(new lg1(s70VarH, qk5Var, 0), this.d.d);
                return di5.f(s70VarH);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final s42 l() {
        synchronized (this.a) {
            try {
                switch (t00.B(this.i)) {
                    case 0:
                        throw new IllegalStateException("release() should not be possible in state: ".concat(t00.D(this.i)));
                    case 2:
                        n26.e(this.d, "The Opener shouldn't null in state:".concat(t00.D(this.i)));
                        this.d.q();
                    case 1:
                        this.i = 8;
                        return gt1.T;
                    case 4:
                    case 5:
                        e74 e74Var = this.e;
                        if (e74Var != null) {
                            e74Var.j();
                            break;
                        }
                    case 3:
                        this.i = 7;
                        this.o.d();
                        n26.e(this.d, "The Opener shouldn't null in state:".concat(t00.D(this.i)));
                        if (this.d.q()) {
                            d();
                            return gt1.T;
                        }
                    case 6:
                        if (this.j == null) {
                            this.j = f56.a(new v40(this));
                        }
                        return this.j;
                    default:
                        return gt1.T;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(it3 it3Var) {
        synchronized (this.a) {
            try {
                switch (t00.B(this.i)) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: ".concat(t00.D(this.i)));
                    case 1:
                    case 2:
                    case 3:
                        this.f = it3Var;
                        break;
                    case 4:
                        this.f = it3Var;
                        if (it3Var == null) {
                            return;
                        }
                        if (!this.g.keySet().containsAll(it3Var.b())) {
                            ej5.b("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            ej5.a("CaptureSession");
                            j(this.f);
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
