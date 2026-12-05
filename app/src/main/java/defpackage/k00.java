package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.ImageWriter;
import android.os.Build;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Range;
import android.util.Size;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k00 implements k20 {
    public final i00 b;
    public final ds3 c;
    public final Object d = new Object();
    public final e20 e;
    public final qk5 f;
    public final et3 g;
    public final qb1 h;
    public final pf0 i;
    public final ti4 j;
    public final ka k;
    public final y75 l;
    public final e00 m;
    public final jv5 n;
    public final yb4 o;
    public int p;
    public volatile boolean q;
    public volatile int r;
    public final m35 s;
    public final lx2 t;
    public final AtomicLong u;
    public int v;
    public long w;
    public final h00 x;

    public k00(e20 e20Var, zj1 zj1Var, ds3 ds3Var, qk5 qk5Var, rk1 rk1Var) {
        et3 et3Var = new et3();
        this.g = et3Var;
        this.p = 0;
        this.q = false;
        this.r = 2;
        this.u = new AtomicLong(0L);
        this.v = 1;
        this.w = 0L;
        h00 h00Var = new h00();
        h00Var.b = new HashSet();
        h00Var.c = new ArrayMap();
        this.x = h00Var;
        this.e = e20Var;
        this.f = qk5Var;
        this.c = ds3Var;
        this.o = new yb4(ds3Var);
        i00 i00Var = new i00(ds3Var);
        this.b = i00Var;
        et3Var.b.R = this.v;
        et3Var.b.b(new l40(i00Var));
        et3Var.b.b(h00Var);
        ka kaVar = new ka();
        kaVar.R = false;
        kaVar.S = new xm0();
        this.k = kaVar;
        this.h = new qb1(this, ds3Var);
        this.i = new pf0(this, e20Var, ds3Var);
        this.j = new ti4(this, e20Var, ds3Var);
        this.l = new y75(e20Var);
        this.s = new m35(rk1Var, 5);
        this.t = new lx2(rk1Var, 1);
        this.m = new e00(this, ds3Var);
        this.n = new jv5(this, e20Var, rk1Var, ds3Var, zj1Var);
    }

    public static int m(e20 e20Var, int i) {
        int[] iArr = (int[]) e20Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (o(iArr, i)) {
            return i;
        }
        return o(iArr, 1) ? 1 : 0;
    }

    public static boolean o(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.k20
    public final void a(gg0 gg0Var) {
        e00 e00Var = this.m;
        m35 m35VarM = hn3.s(gg0Var).m();
        synchronized (e00Var.e) {
            g10 g10Var = (g10) e00Var.f;
            g10Var.getClass();
            fg0 fg0Var = fg0.T;
            for (pl plVar : m35VarM.c()) {
                g10Var.S.l(plVar, fg0Var, m35VarM.e(plVar));
            }
        }
        di5.f(f56.a(new c00(e00Var, 0))).a(new z8(1), a66.a());
    }

    @Override // defpackage.k20
    public final Rect b() {
        Rect rect = (Rect) this.e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // defpackage.k20
    public final void c(int i) {
        if (!n()) {
            ej5.h("Camera2CameraControlImp");
            return;
        }
        this.r = i;
        ej5.a("Camera2CameraControlImp");
        y75 y75Var = this.l;
        if (this.r != 1) {
            int i2 = this.r;
        }
        y75Var.getClass();
        di5.f(f56.a(new l7(this, 1)));
    }

    @Override // defpackage.k20
    public final void e(et3 et3Var) throws Exception {
        boolean zIsEmpty;
        HashMap map;
        StreamConfigurationMap streamConfigurationMap;
        int[] validOutputFormatsForInput;
        y75 y75Var = this.l;
        z75 z75Var = y75Var.b;
        while (true) {
            synchronized (z75Var.S) {
                zIsEmpty = ((ArrayDeque) z75Var.R).isEmpty();
            }
            if (zIsEmpty) {
                break;
            } else {
                ((ws1) z75Var.a()).close();
            }
        }
        it1 it1Var = y75Var.h;
        StreamConfigurationMap streamConfigurationMap2 = null;
        if (it1Var != null) {
            m40 m40Var = y75Var.f;
            if (m40Var != null) {
                di5.f(it1Var.e).a(new t40(m40Var, 2), a66.d());
                y75Var.f = null;
            }
            it1Var.a();
            y75Var.h = null;
        }
        ImageWriter imageWriter = y75Var.i;
        if (imageWriter != null) {
            imageWriter.close();
            y75Var.i = null;
        }
        if (y75Var.c) {
            et3Var.b.R = 1;
            return;
        }
        if (y75Var.e) {
            et3Var.b.R = 1;
            return;
        }
        try {
            streamConfigurationMap2 = (StreamConfigurationMap) y75Var.a.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e) {
            ej5.b("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e.getMessage());
        }
        if (streamConfigurationMap2 == null || streamConfigurationMap2.getInputFormats() == null) {
            map = new HashMap();
        } else {
            map = new HashMap();
            for (int i : streamConfigurationMap2.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap2.getInputSizes(i);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new wd0(true));
                    map.put(Integer.valueOf(i), inputSizes[0]);
                }
            }
        }
        if (y75Var.d && !map.isEmpty() && map.containsKey(34) && (streamConfigurationMap = (StreamConfigurationMap) y75Var.a.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(34)) != null) {
            for (int i2 : validOutputFormatsForInput) {
                if (i2 == 256) {
                    Size size = (Size) map.get(34);
                    bl2 bl2Var = new bl2(size.getWidth(), size.getHeight(), 34, 9);
                    y75Var.g = bl2Var.S;
                    y75Var.f = new m40(bl2Var);
                    bl2Var.E(new li2(y75Var, 26), a66.c());
                    it1 it1Var2 = new it1(y75Var.f.getSurface(), new Size(y75Var.f.getWidth(), y75Var.f.getHeight()), 34);
                    y75Var.h = it1Var2;
                    m40 m40Var2 = y75Var.f;
                    s42 s42VarF = di5.f(it1Var2.e);
                    Objects.requireNonNull(m40Var2);
                    s42VarF.a(new t40(m40Var2, 2), a66.d());
                    et3Var.b(y75Var.h, e01.d, -1);
                    u40 u40Var = y75Var.g;
                    et3Var.b.b(u40Var);
                    ArrayList arrayList = et3Var.e;
                    if (!arrayList.contains(u40Var)) {
                        arrayList.add(u40Var);
                    }
                    b20 b20Var = new b20(y75Var, 2);
                    ArrayList arrayList2 = et3Var.d;
                    if (!arrayList2.contains(b20Var)) {
                        arrayList2.add(b20Var);
                    }
                    et3Var.g = new InputConfiguration(y75Var.f.getWidth(), y75Var.f.getHeight(), y75Var.f.i());
                    return;
                }
            }
        }
        et3Var.b.R = 1;
    }

    @Override // defpackage.k20
    public final s42 f(boolean z) {
        s42 s42VarA;
        if (!n()) {
            return new gt1(new gk("Camera is not active."), 1);
        }
        ti4 ti4Var = this.j;
        if (ti4Var.c) {
            ti4.a(ti4Var.b, Integer.valueOf(z ? 1 : 0));
            s42VarA = f56.a(new ii2(3, ti4Var, z));
        } else {
            ej5.a("TorchControl");
            s42VarA = new gt1(new IllegalStateException("No flash unit"), 1);
        }
        return di5.f(s42VarA);
    }

    @Override // defpackage.k20
    public final gg0 g() {
        h10 h10Var;
        e00 e00Var = this.m;
        synchronized (e00Var.e) {
            g10 g10Var = (g10) e00Var.f;
            g10Var.getClass();
            h10Var = new h10(mv2.d(g10Var.S), 15);
        }
        return h10Var;
    }

    @Override // defpackage.k20
    public final void h() {
        e00 e00Var = this.m;
        synchronized (e00Var.e) {
            e00Var.f = new g10(0);
        }
        int i = 1;
        di5.f(f56.a(new c00(e00Var, i))).a(new z8(i), a66.a());
    }

    public final void i(j00 j00Var) {
        ((HashSet) this.b.b).add(j00Var);
    }

    public final void j() {
        synchronized (this.d) {
            try {
                int i = this.p;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.p = i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(boolean z) {
        this.q = z;
        if (!z) {
            m40 m40Var = new m40();
            m40Var.R = this.v;
            m40Var.S = true;
            co2 co2VarJ = co2.j();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            co2VarJ.m(h10.L(key), Integer.valueOf(m(this.e, 1)));
            co2VarJ.m(h10.L(CaptureRequest.FLASH_MODE), 0);
            m40Var.c(new h10(mv2.d(co2VarJ), 15));
            q(Collections.singletonList(m40Var.d()));
        }
        r();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e A[Catch: all -> 0x0163, LOOP:0: B:62:0x0118->B:64:0x011e, LOOP_END, TryCatch #0 {, blocks: (B:61:0x0108, B:62:0x0118, B:64:0x011e, B:65:0x012e), top: B:74:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0036  */
    public final it3 l() {
        int[] iArr;
        ka kaVar;
        e00 e00Var;
        co2 co2Var;
        fg0 fg0Var;
        et3 et3Var = this.g;
        et3Var.b.R = this.v;
        g10 g10Var = new g10(0);
        int i = 1;
        g10Var.b(CaptureRequest.CONTROL_MODE, 1);
        qb1 qb1Var = this.h;
        qb1Var.getClass();
        int i2 = 3;
        int i3 = qb1Var.c != 3 ? 4 : 3;
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        int[] iArr2 = (int[]) qb1Var.a.e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr2 == null) {
            i3 = 0;
        } else if (!o(iArr2, i3)) {
            i3 = 4;
            if (!o(iArr2, 4)) {
                i3 = 1;
                if (!o(iArr2, 1)) {
                    i3 = 0;
                }
            }
        }
        g10Var.b(key, Integer.valueOf(i3));
        MeteringRectangle[] meteringRectangleArr = qb1Var.d;
        if (meteringRectangleArr.length != 0) {
            g10Var.b(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        MeteringRectangle[] meteringRectangleArr2 = qb1Var.e;
        if (meteringRectangleArr2.length != 0) {
            g10Var.b(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        }
        MeteringRectangle[] meteringRectangleArr3 = qb1Var.f;
        if (meteringRectangleArr3.length != 0) {
            g10Var.b(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3);
        }
        Range range = (Range) this.s.S;
        if (range != null) {
            g10Var.b(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        }
        ((t75) this.i.V).l(g10Var);
        int i4 = this.h.g ? 5 : 1;
        if (!this.q) {
            int i5 = this.r;
            if (i5 == 0) {
                lx2 lx2Var = this.t;
                if (lx2Var.a || lx2Var.b) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
            } else if (i5 != 1) {
                if (i5 == 2) {
                    i2 = 1;
                }
            }
            g10Var.b(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(m(this.e, i2)));
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
            iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
            if (iArr != null || (!o(iArr, 1) && !o(iArr, 1))) {
                i = 0;
            }
            g10Var.b(key2, Integer.valueOf(i));
            kaVar = this.k;
            kaVar.getClass();
            CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
            synchronized (((xm0) kaVar.S).R) {
            }
            g10Var.b(key3, 0);
            e00Var = this.m;
            synchronized (e00Var.e) {
                co2Var = ((g10) e00Var.f).S;
                fg0Var = fg0.R;
                for (pl plVar : co2Var.c()) {
                    g10Var.S.l(plVar, fg0Var, co2Var.e(plVar));
                }
            }
            h10 h10Var = new h10(mv2.d(g10Var.S), 15);
            m40 m40Var = et3Var.b;
            m40Var.getClass();
            m40Var.U = co2.k(h10Var);
            ((fo2) this.g.b.W).a.put("CameraControlSessionUpdateId", Long.valueOf(this.w));
            return this.g.c();
        }
        g10Var.b(CaptureRequest.FLASH_MODE, 2);
        i2 = i4;
        g10Var.b(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(m(this.e, i2)));
        CaptureRequest.Key key4 = CaptureRequest.CONTROL_AWB_MODE;
        iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr != null) {
            i = 0;
        } else {
            i = 0;
        }
        g10Var.b(key4, Integer.valueOf(i));
        kaVar = this.k;
        kaVar.getClass();
        CaptureRequest.Key key5 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
        synchronized (((xm0) kaVar.S).R) {
            g10Var.b(key5, 0);
            e00Var = this.m;
            synchronized (e00Var.e) {
                co2Var = ((g10) e00Var.f).S;
                fg0Var = fg0.R;
                while (r5.hasNext()) {
                    g10Var.S.l(plVar, fg0Var, co2Var.e(plVar));
                }
                h10 h10Var2 = new h10(mv2.d(g10Var.S), 15);
                m40 m40Var2 = et3Var.b;
                m40Var2.getClass();
                m40Var2.U = co2.k(h10Var2);
                ((fo2) this.g.b.W).a.put("CameraControlSessionUpdateId", Long.valueOf(this.w));
                return this.g.c();
            }
        }
    }

    public final boolean n() {
        int i;
        synchronized (this.d) {
            i = this.p;
        }
        return i > 0;
    }

    public final void p(boolean z) {
        am amVar;
        ej5.a("Camera2CameraControlImp");
        qb1 qb1Var = this.h;
        if (z != qb1Var.b) {
            qb1Var.b = z;
            if (!qb1Var.b) {
                k00 k00Var = qb1Var.a;
                ((HashSet) k00Var.b.b).remove(null);
                ((HashSet) k00Var.b.b).remove(null);
                if (qb1Var.d.length > 0 && qb1Var.b) {
                    m40 m40Var = new m40();
                    m40Var.S = true;
                    m40Var.R = qb1Var.c;
                    co2 co2VarJ = co2.j();
                    co2VarJ.m(h10.L(CaptureRequest.CONTROL_AF_TRIGGER), 2);
                    m40Var.c(new h10(mv2.d(co2VarJ), 15));
                    qb1Var.a.q(Collections.singletonList(m40Var.d()));
                }
                MeteringRectangle[] meteringRectangleArr = qb1.h;
                qb1Var.d = meteringRectangleArr;
                qb1Var.e = meteringRectangleArr;
                qb1Var.f = meteringRectangleArr;
                k00Var.r();
            }
        }
        pf0 pf0Var = this.i;
        if (pf0Var.R != z) {
            pf0Var.R = z;
            if (!z) {
                synchronized (((v75) pf0Var.T)) {
                    ((v75) pf0Var.T).e();
                    v75 v75Var = (v75) pf0Var.T;
                    amVar = new am(v75Var.d(), v75Var.b(), v75Var.c(), v75Var.a());
                }
                bo2 bo2Var = (bo2) pf0Var.U;
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    bo2Var.h(amVar);
                } else {
                    bo2Var.i(amVar);
                }
                ((t75) pf0Var.V).o();
                ((k00) pf0Var.S).r();
            }
        }
        ti4 ti4Var = this.j;
        if (ti4Var.e != z) {
            ti4Var.e = z;
            if (!z) {
                if (ti4Var.g) {
                    ti4Var.g = false;
                    ti4Var.a.k(false);
                    ti4.a(ti4Var.b, 0);
                }
                wz wzVar = ti4Var.f;
                if (wzVar != null) {
                    wzVar.b(new gk("Camera is not active."));
                    ti4Var.f = null;
                }
            }
        }
        ka kaVar = this.k;
        if (z != kaVar.R) {
            kaVar.R = z;
            if (!z) {
                synchronized (((xm0) kaVar.S).R) {
                }
            }
        }
        e00 e00Var = this.m;
        ((ds3) e00Var.d).execute(new bk(2, e00Var, z));
        if (z) {
            return;
        }
        ((AtomicInteger) this.o.S).set(0);
        ej5.a("VideoUsageControl");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:57:0x016a A[LOOP:5: B:55:0x0164->B:57:0x016a, LOOP_END] */
    public final void q(List list) {
        ArrayMap arrayMap;
        ArrayMap arrayMap2;
        int iB;
        int iA;
        s10 s10Var;
        x00 x00Var = (x00) this.f.S;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n40 n40Var = (n40) it.next();
            HashSet hashSet = new HashSet();
            co2.j();
            ArrayList arrayList2 = new ArrayList();
            fo2.a();
            hashSet.addAll(n40Var.a);
            co2 co2VarK = co2.k(n40Var.b);
            int i = n40Var.c;
            arrayList2.addAll(n40Var.d);
            boolean z = n40Var.e;
            x84 x84Var = n40Var.f;
            ArrayMap arrayMap3 = new ArrayMap();
            for (String str : x84Var.a.keySet()) {
                arrayMap3.put(str, x84Var.a.get(str));
            }
            fo2 fo2Var = new fo2(arrayMap3);
            s10 s10Var2 = (n40Var.c != 5 || (s10Var = n40Var.g) == null) ? null : s10Var;
            if (!Collections.unmodifiableList(n40Var.a).isEmpty() || !n40Var.e) {
                ArrayList arrayList3 = new ArrayList(hashSet);
                mv2 mv2VarD = mv2.d(co2VarK);
                ArrayList arrayList4 = new ArrayList(arrayList2);
                x84 x84Var2 = x84.b;
                arrayMap = new ArrayMap();
                arrayMap2 = fo2Var.a;
                for (String str2 : arrayMap2.keySet()) {
                    arrayMap.put(str2, arrayMap2.get(str2));
                }
                arrayList.add(new n40(arrayList3, mv2VarD, i, arrayList4, z, new x84(arrayMap), s10Var2));
            } else if (hashSet.isEmpty()) {
                lo2 lo2Var = x00Var.R;
                lo2Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                for (Map.Entry entry : lo2Var.R.entrySet()) {
                    vv4 vv4Var = (vv4) entry.getValue();
                    if (vv4Var.f && vv4Var.e) {
                        arrayList5.add(((vv4) entry.getValue()).a);
                    }
                }
                Iterator it2 = Collections.unmodifiableCollection(arrayList5).iterator();
                while (it2.hasNext()) {
                    n40 n40Var2 = ((it3) it2.next()).g;
                    List listUnmodifiableList = Collections.unmodifiableList(n40Var2.a);
                    if (!listUnmodifiableList.isEmpty()) {
                        if (n40Var2.a() != 0 && (iA = n40Var2.a()) != 0) {
                            co2VarK.m(xv4.O, Integer.valueOf(iA));
                        }
                        if (n40Var2.b() != 0 && (iB = n40Var2.b()) != 0) {
                            co2VarK.m(xv4.P, Integer.valueOf(iB));
                        }
                        Iterator it3 = listUnmodifiableList.iterator();
                        while (it3.hasNext()) {
                            hashSet.add((zs0) it3.next());
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    ej5.h("Camera2CameraImpl");
                } else {
                    ArrayList arrayList6 = new ArrayList(hashSet);
                    mv2 mv2VarD2 = mv2.d(co2VarK);
                    ArrayList arrayList7 = new ArrayList(arrayList2);
                    x84 x84Var3 = x84.b;
                    arrayMap = new ArrayMap();
                    arrayMap2 = fo2Var.a;
                    while (r6.hasNext()) {
                        arrayMap.put(str2, arrayMap2.get(str2));
                    }
                    arrayList.add(new n40(arrayList6, mv2VarD2, i, arrayList7, z, new x84(arrayMap), s10Var2));
                }
            } else {
                ej5.h("Camera2CameraImpl");
            }
        }
        x00Var.t("Issue capture request");
        x00Var.c0.i(arrayList);
    }

    public final long r() {
        this.w = this.u.getAndIncrement();
        ((x00) this.f.S).K();
        return this.w;
    }

    @Override // defpackage.k20
    public final void d(is1 is1Var) {
    }
}
