package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r30 implements k10 {
    public final x20 R;
    public final x20 S;
    public final t65 T;
    public final aw4 U;
    public final ml V;
    public final ArrayList W;
    public final ArrayList X;
    public final kj4 Y;
    public List Z;
    public final h20 a0;
    public final Object b0;
    public boolean c0;
    public gg0 d0;
    public uv4 e0;
    public k14 f0;
    public final xl3 g0;
    public final yl3 h0;
    public final yl3 i0;
    public final v01 j0;
    public final v01 k0;

    public r30(x20 x20Var, x20 x20Var2, yl3 yl3Var, yl3 yl3Var2, kj4 kj4Var, t65 t65Var, j10 j10Var) {
        v01 v01Var = v01.c0;
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Z = Collections.EMPTY_LIST;
        this.b0 = new Object();
        this.c0 = true;
        this.d0 = null;
        this.R = x20Var;
        this.S = x20Var2;
        this.j0 = v01Var;
        this.k0 = v01Var;
        this.Y = kj4Var;
        this.T = t65Var;
        this.U = j10Var;
        h20 h20Var = yl3Var.c;
        this.a0 = h20Var;
        h20Var.y();
        this.g0 = new xl3(x20Var.f());
        this.h0 = yl3Var;
        this.i0 = yl3Var2;
        this.V = t(yl3Var, yl3Var2);
    }

    public static ArrayList A(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uv4) obj).getClass();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw cd2.k(it);
            }
        }
        return arrayList2;
    }

    public static Matrix o(Rect rect, Size size) {
        n26.a("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static ks1 q() {
        Object objE;
        Object objE2;
        Object objE3;
        g10 g10Var = new g10(2);
        pl plVar = c94.C;
        co2 co2Var = g10Var.S;
        co2Var.m(plVar, "ImageCapture-Extra");
        pl plVar2 = ls1.U;
        co2Var.getClass();
        Object objE4 = null;
        try {
            objE = co2Var.e(plVar2);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        Integer num = (Integer) objE;
        if (num != null) {
            co2Var.m(ss1.l, num);
        } else {
            hs1 hs1Var = ks1.x;
            try {
                objE2 = co2Var.e(ls1.V);
            } catch (IllegalArgumentException unused2) {
                objE2 = null;
            }
            if (Objects.equals(objE2, 1)) {
                co2Var.m(ss1.l, 4101);
                co2Var.m(ss1.m, e01.c);
            } else {
                co2Var.m(ss1.l, 256);
            }
        }
        ls1 ls1Var = new ls1(mv2.d(co2Var));
        us1.D(ls1Var);
        ks1 ks1Var = new ks1(ls1Var);
        try {
            objE3 = co2Var.e(us1.r);
        } catch (IllegalArgumentException unused3) {
            objE3 = null;
        }
        Size size = (Size) objE3;
        if (size != null) {
            new Rational(size.getWidth(), size.getHeight());
        }
        pl plVar3 = iw1.x;
        Object objC = a66.c();
        try {
            objC = co2Var.e(plVar3);
        } catch (IllegalArgumentException unused4) {
        }
        n26.e((Executor) objC, "The IO executor can't be null");
        pl plVar4 = ls1.T;
        if (co2Var.R.containsKey(plVar4)) {
            Integer num2 = (Integer) co2Var.e(plVar4);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
            }
            if (num2.intValue() == 3) {
                try {
                    objE4 = co2Var.e(ls1.Z);
                } catch (IllegalArgumentException unused5) {
                }
                if (objE4 == null) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                }
            }
        }
        return ks1Var;
    }

    public static ml t(yl3 yl3Var, yl3 yl3Var2) {
        StringBuilder sb = new StringBuilder();
        sb.append(yl3Var.a.b());
        sb.append(yl3Var2 == null ? "" : yl3Var2.a.b());
        return new ml(sb.toString(), yl3Var.c.R);
    }

    public static HashMap u(ArrayList arrayList, aw4 aw4Var, aw4 aw4Var2) {
        xv4 xv4VarE;
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uv4 uv4Var = (uv4) obj;
            if (uv4Var instanceof k14) {
                k14 k14Var = (k14) uv4Var;
                z93 z93Var = new z93(mv2.d(new g10(3).S));
                us1.D(z93Var);
                y93 y93Var = new y93(z93Var);
                y93Var.p = y93.w;
                xv4 xv4VarE2 = y93Var.e(false, aw4Var);
                if (xv4VarE2 == null) {
                    xv4VarE = null;
                } else {
                    co2 co2VarK = co2.k(xv4VarE2);
                    co2VarK.R.remove(c94.D);
                    xv4VarE = ((x30) k14Var.j(co2VarK)).e();
                }
            } else {
                xv4VarE = uv4Var.e(false, aw4Var);
            }
            xv4 xv4VarE3 = uv4Var.e(true, aw4Var2);
            q30 q30Var = new q30();
            q30Var.a = xv4VarE;
            q30Var.b = xv4VarE3;
            map.put(uv4Var, q30Var);
        }
        return map;
    }

    public static boolean y(nm nmVar, it3 it3Var) {
        gg0 gg0Var = nmVar.d;
        mv2 mv2Var = it3Var.g.b;
        if (gg0Var.c().size() != it3Var.g.b.c().size()) {
            return true;
        }
        for (pl plVar : gg0Var.c()) {
            if (!mv2Var.R.containsKey(plVar) || !Objects.equals(mv2Var.e(plVar), gg0Var.e(plVar))) {
                return true;
            }
        }
        return false;
    }

    public final void B(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashMap map;
        int i2;
        nm nmVar;
        gg0 gg0Var;
        int i3;
        boolean z2;
        synchronized (this.b0) {
            try {
                x();
                synchronized (this.b0) {
                    try {
                        if (!this.Z.isEmpty()) {
                            Iterator it = linkedHashSet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                uv4 uv4Var = (uv4) it.next();
                                if (uv4Var instanceof ks1) {
                                    xv4 xv4Var = uv4Var.f;
                                    pl plVar = ls1.V;
                                    if (xv4Var.h(plVar)) {
                                        Integer num = (Integer) xv4Var.e(plVar);
                                        num.getClass();
                                        if (num.intValue() == 1) {
                                            z2 = true;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            if (z2) {
                                throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z) {
                    x();
                }
                k14 k14VarR = r(linkedHashSet, z);
                uv4 uv4VarH = h(linkedHashSet, k14VarR);
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (uv4VarH != null) {
                    arrayList.add(uv4VarH);
                }
                if (k14VarR != null) {
                    arrayList.add(k14VarR);
                    arrayList.removeAll(k14VarR.p.R);
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList2.removeAll(this.X);
                ArrayList arrayList3 = new ArrayList(arrayList);
                arrayList3.retainAll(this.X);
                ArrayList arrayList4 = new ArrayList(this.X);
                arrayList4.removeAll(arrayList);
                HashMap mapU = u(arrayList2, (aw4) this.a0.b(f20.a, aw4.a), this.U);
                Map mapP = Collections.EMPTY_MAP;
                try {
                    synchronized (this.b0) {
                        try {
                            i = this.Y.S == 2 ? 1 : 0;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    HashMap mapP2 = p(i, this.R.n(), arrayList2, arrayList3, mapU);
                    if (this.S != null) {
                        synchronized (this.b0) {
                            try {
                                i3 = this.Y.S == 2 ? 1 : 0;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        x20 x20Var = this.S;
                        Objects.requireNonNull(x20Var);
                        map = mapP2;
                        mapP = p(i3, x20Var.n(), arrayList2, arrayList3, mapU);
                    } else {
                        map = mapP2;
                    }
                    C(map, arrayList);
                    ArrayList arrayListA = A(arrayList, this.Z);
                    ArrayList arrayList5 = new ArrayList(linkedHashSet);
                    arrayList5.removeAll(arrayList);
                    ArrayList arrayListA2 = A(arrayList5, arrayListA);
                    if (arrayListA2.size() > 0) {
                        arrayListA2.toString();
                        ej5.h("CameraUseCaseAdapter");
                    }
                    int size = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList4.get(i4);
                        i4++;
                        ((uv4) obj).z(this.R);
                    }
                    this.R.j(arrayList4);
                    if (this.S != null) {
                        int size2 = arrayList4.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList4.get(i5);
                            i5++;
                            x20 x20Var2 = this.S;
                            Objects.requireNonNull(x20Var2);
                            ((uv4) obj2).z(x20Var2);
                        }
                        x20 x20Var3 = this.S;
                        Objects.requireNonNull(x20Var3);
                        x20Var3.j(arrayList4);
                    }
                    if (arrayList4.isEmpty()) {
                        int size3 = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj3 = arrayList3.get(i6);
                            i6++;
                            uv4 uv4Var2 = (uv4) obj3;
                            if (!map.containsKey(uv4Var2) || (gg0Var = (nmVar = (nm) map.get(uv4Var2)).d) == null) {
                                i2 = size3;
                            } else {
                                i2 = size3;
                                if (y(nmVar, uv4Var2.m)) {
                                    uv4Var2.g = uv4Var2.u(gg0Var);
                                    if (this.c0) {
                                        this.R.h(uv4Var2);
                                        x20 x20Var4 = this.S;
                                        if (x20Var4 != null) {
                                            x20Var4.h(uv4Var2);
                                        }
                                    }
                                }
                            }
                            size3 = i2;
                        }
                    }
                    int i7 = 0;
                    for (int size4 = arrayList2.size(); i7 < size4; size4 = size4) {
                        Object obj4 = arrayList2.get(i7);
                        i7++;
                        uv4 uv4Var3 = (uv4) obj4;
                        q30 q30Var = (q30) mapU.get(uv4Var3);
                        Objects.requireNonNull(q30Var);
                        x20 x20Var5 = this.S;
                        if (x20Var5 != null) {
                            uv4Var3.a(this.R, x20Var5, q30Var.a, q30Var.b);
                            nm nmVar2 = (nm) map.get(uv4Var3);
                            nmVar2.getClass();
                            uv4Var3.g = uv4Var3.v(nmVar2, (nm) mapP.get(uv4Var3));
                        } else {
                            uv4Var3.a(this.R, null, q30Var.a, q30Var.b);
                            nm nmVar3 = (nm) map.get(uv4Var3);
                            nmVar3.getClass();
                            uv4Var3.g = uv4Var3.v(nmVar3, null);
                        }
                    }
                    if (this.c0) {
                        this.R.k(arrayList2);
                        x20 x20Var6 = this.S;
                        if (x20Var6 != null) {
                            x20Var6.k(arrayList2);
                        }
                    }
                    int size5 = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size5) {
                        Object obj5 = arrayList2.get(i8);
                        i8++;
                        ((uv4) obj5).o();
                    }
                    this.W.clear();
                    this.W.addAll(linkedHashSet);
                    this.X.clear();
                    this.X.addAll(arrayList);
                    this.e0 = uv4VarH;
                    this.f0 = k14VarR;
                } catch (IllegalArgumentException e) {
                    if (!z) {
                        x();
                        if (this.Y.S != 2) {
                            B(linkedHashSet, true);
                            return;
                        }
                    }
                    throw e;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void C(HashMap map, ArrayList arrayList) {
        synchronized (this.b0) {
            try {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uv4 uv4Var = (uv4) obj;
                    Rect rectB = this.R.f().b();
                    nm nmVar = (nm) map.get(uv4Var);
                    nmVar.getClass();
                    uv4Var.x(o(rectB, nmVar.a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.k10
    public final v20 a() {
        return this.h0;
    }

    public final void b(List list) {
        synchronized (this.b0) {
            try {
                this.R.c(this.a0);
                x20 x20Var = this.S;
                if (x20Var != null) {
                    x20Var.c(this.a0);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.W);
                linkedHashSet.addAll(list);
                try {
                    B(linkedHashSet, this.S != null);
                } catch (IllegalArgumentException e) {
                    throw new p30(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.b0) {
            try {
                if (!this.c0) {
                    if (!this.X.isEmpty()) {
                        this.R.c(this.a0);
                        x20 x20Var = this.S;
                        if (x20Var != null) {
                            x20Var.c(this.a0);
                        }
                    }
                    this.R.k(this.X);
                    x20 x20Var2 = this.S;
                    if (x20Var2 != null) {
                        x20Var2.k(this.X);
                    }
                    synchronized (this.b0) {
                        try {
                            if (this.d0 != null) {
                                this.R.f().a(this.d0);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ArrayList arrayList = this.X;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((uv4) obj).o();
                    }
                    this.c0 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    public final uv4 h(LinkedHashSet linkedHashSet, k14 k14Var) {
        boolean z;
        boolean z2;
        uv4 uv4VarQ;
        synchronized (this.b0) {
            try {
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (k14Var != null) {
                    arrayList.add(k14Var);
                    arrayList.removeAll(k14Var.p.R);
                }
                synchronized (this.b0) {
                    z = false;
                    z2 = ((Integer) this.a0.b(f20.b, 0)).intValue() == 1;
                }
                if (z2) {
                    int size = arrayList.size();
                    boolean z3 = false;
                    boolean z4 = false;
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        uv4 uv4Var = (uv4) obj;
                        if ((uv4Var instanceof y93) || (uv4Var instanceof k14)) {
                            z4 = true;
                        } else if (uv4Var instanceof ks1) {
                            z3 = true;
                        }
                    }
                    if (!z3 || z4) {
                        int size2 = arrayList.size();
                        boolean z5 = false;
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            uv4 uv4Var2 = (uv4) obj2;
                            if ((uv4Var2 instanceof y93) || (uv4Var2 instanceof k14)) {
                                z = true;
                            } else if (uv4Var2 instanceof ks1) {
                                z5 = true;
                            }
                        }
                        if (!z || z5) {
                            uv4VarQ = null;
                        } else {
                            uv4 uv4Var3 = this.e0;
                            uv4VarQ = uv4Var3 instanceof ks1 ? uv4Var3 : q();
                        }
                    } else {
                        uv4 uv4Var4 = this.e0;
                        if (uv4Var4 instanceof y93) {
                            uv4VarQ = uv4Var4;
                        } else {
                            g10 g10Var = new g10(3);
                            g10Var.S.m(c94.C, "Preview-Extra");
                            z93 z93Var = new z93(mv2.d(g10Var.S));
                            us1.D(z93Var);
                            y93 y93Var = new y93(z93Var);
                            y93Var.p = y93.w;
                            y93Var.C(new i2(7));
                            uv4VarQ = y93Var;
                        }
                    }
                } else {
                    uv4VarQ = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return uv4VarQ;
    }

    public final HashMap p(int i, v20 v20Var, ArrayList arrayList, ArrayList arrayList2, HashMap map) {
        t65 t65Var;
        Rect rectB;
        int size;
        int i2;
        boolean z;
        ArrayList arrayList3 = new ArrayList();
        String strB = v20Var.b();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (true) {
            t65Var = this.T;
            if (i3 >= size2) {
                break;
            }
            Object obj = arrayList2.get(i3);
            i3++;
            uv4 uv4Var = (uv4) obj;
            int iP = uv4Var.f.p();
            nm nmVar = uv4Var.g;
            Size size3 = nmVar != null ? nmVar.a : null;
            c54 c54Var = (c54) ((HashMap) t65Var.S).get(strB);
            pm pmVarB = c54Var != null ? pm.b(i, iP, size3, c54Var.i(iP)) : null;
            int iP2 = uv4Var.f.p();
            nm nmVar2 = uv4Var.g;
            Size size4 = nmVar2 != null ? nmVar2.a : null;
            nmVar2.getClass();
            fl flVar = new fl(pmVarB, iP2, size4, nmVar2.b, k14.F(uv4Var), uv4Var.g.d, (Range) uv4Var.f.b(xv4.K, null));
            arrayList3.add(flVar);
            map3.put(flVar, uv4Var);
            map2.put(uv4Var, uv4Var.g);
            size2 = size2;
        }
        if (!arrayList.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectB = this.R.f().b();
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    uv4 uv4Var2 = (uv4) obj2;
                    if (uv4Var2 != null) {
                        if (uv4Var2.f.h(xv4.N)) {
                            if (uv4Var2.f.x() == zv4.U) {
                                z = true;
                                break;
                            }
                        } else {
                            Log.e("CameraUseCaseAdapter", uv4Var2 + " UseCase does not have capture type.");
                        }
                    }
                }
            } catch (NullPointerException unused) {
                rectB = null;
            }
            l65 l65Var = new l65(v20Var, rectB != null ? qj4.d(rectB) : null);
            int size5 = arrayList.size();
            boolean z2 = false;
            int i4 = 0;
            while (i4 < size5) {
                Object obj3 = arrayList.get(i4);
                i4++;
                uv4 uv4Var3 = (uv4) obj3;
                q30 q30Var = (q30) map.get(uv4Var3);
                ArrayList arrayList4 = arrayList3;
                xv4 xv4VarL = uv4Var3.l(v20Var, q30Var.a, q30Var.b);
                map4.put(xv4VarL, uv4Var3);
                map5.put(xv4VarL, l65Var.v(xv4VarL));
                xv4 xv4Var = uv4Var3.f;
                if (xv4Var instanceof z93) {
                    z2 = ((z93) xv4Var).B() == 2;
                }
                arrayList3 = arrayList4;
            }
            ArrayList arrayList5 = arrayList3;
            size = arrayList.size();
            i2 = 0;
            t65Var.getClass();
            n26.a("No new use cases to be bound.", !map5.isEmpty());
            c54 c54Var2 = (c54) ((HashMap) t65Var.S).get(strB);
            if (c54Var2 == null) {
                throw new IllegalArgumentException(t00.z("No such camera id in supported combination list: ", strB));
            }
            Pair pairG = c54Var2.g(i, arrayList5, map5, z2, z);
            for (Map.Entry entry : map4.entrySet()) {
                map2.put((uv4) entry.getValue(), (nm) ((Map) pairG.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairG.second).entrySet()) {
                if (map3.containsKey(entry2.getKey())) {
                    map2.put((uv4) map3.get(entry2.getKey()), (nm) entry2.getValue());
                }
            }
        }
        return map2;
    }

    public final k14 r(LinkedHashSet linkedHashSet, boolean z) {
        boolean z2;
        synchronized (this.b0) {
            try {
                HashSet<uv4> hashSetV = v(linkedHashSet, z);
                if (hashSetV.size() < 2) {
                    x();
                    return null;
                }
                k14 k14Var = this.f0;
                if (k14Var != null && k14Var.p.R.equals(hashSetV)) {
                    k14 k14Var2 = this.f0;
                    Objects.requireNonNull(k14Var2);
                    return k14Var2;
                }
                int[] iArr = {1, 2, 4};
                HashSet hashSet = new HashSet();
                for (uv4 uv4Var : hashSetV) {
                    for (int i = 0; i < 3; i++) {
                        int i2 = iArr[i];
                        Iterator it = uv4Var.i().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            int iIntValue = ((Integer) it.next()).intValue();
                            if ((i2 & iIntValue) == iIntValue) {
                                z2 = true;
                                break;
                            }
                        }
                        if (z2) {
                            if (hashSet.contains(Integer.valueOf(i2))) {
                                return null;
                            }
                            hashSet.add(Integer.valueOf(i2));
                        }
                    }
                }
                return new k14(this.R, this.S, this.j0, this.k0, hashSetV, this.U);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        synchronized (this.b0) {
            try {
                if (this.c0) {
                    this.R.j(new ArrayList(this.X));
                    x20 x20Var = this.S;
                    if (x20Var != null) {
                        x20Var.j(new ArrayList(this.X));
                    }
                    synchronized (this.b0) {
                        k20 k20VarF = this.R.f();
                        this.d0 = k20VarF.g();
                        k20VarF.h();
                    }
                    this.c0 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet v(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashSet hashSet = new HashSet();
        synchronized (this.b0) {
            Iterator it = this.Z.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
            i = z ? 3 : 0;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            uv4 uv4Var = (uv4) it2.next();
            n26.a("Only support one level of sharing for now.", !(uv4Var instanceof k14));
            Iterator it3 = uv4Var.i().iterator();
            while (it3.hasNext()) {
                int iIntValue = ((Integer) it3.next()).intValue();
                if ((i & iIntValue) == iIntValue) {
                    hashSet.add(uv4Var);
                    break;
                }
            }
        }
        return hashSet;
    }

    public final List w() {
        ArrayList arrayList;
        synchronized (this.b0) {
            arrayList = new ArrayList(this.W);
        }
        return arrayList;
    }

    public final void x() {
        synchronized (this.b0) {
            this.a0.y();
        }
    }

    public final void z(ArrayList arrayList) {
        synchronized (this.b0) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.W);
            linkedHashSet.removeAll(arrayList);
            B(linkedHashSet, this.S != null);
        }
    }
}
