package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k14 extends uv4 {
    public ft3 A;
    public final l14 o;
    public final v15 p;
    public final v01 q;
    public final v01 r;
    public ah2 s;
    public qc0 t;
    public k54 u;
    public k54 v;
    public k54 w;
    public k54 x;
    public et3 y;
    public et3 z;

    public k14(x20 x20Var, x20 x20Var2, v01 v01Var, v01 v01Var2, HashSet hashSet, aw4 aw4Var) {
        super(G(hashSet));
        this.o = G(hashSet);
        this.q = v01Var;
        this.r = v01Var2;
        this.p = new v15(x20Var, x20Var2, hashSet, aw4Var, new ki2(29));
    }

    public static ArrayList F(uv4 uv4Var) {
        ArrayList arrayList = new ArrayList();
        if (!(uv4Var instanceof k14)) {
            arrayList.add(uv4Var.f.x());
            return arrayList;
        }
        Iterator it = ((k14) uv4Var).p.R.iterator();
        while (it.hasNext()) {
            arrayList.add(((uv4) it.next()).f.x());
        }
        return arrayList;
    }

    public static l14 G(HashSet hashSet) {
        co2 co2VarJ = co2.j();
        new x30(co2VarJ);
        co2VarJ.m(ss1.l, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            uv4 uv4Var = (uv4) it.next();
            if (uv4Var.f.h(xv4.N)) {
                arrayList.add(uv4Var.f.x());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        co2VarJ.m(l14.S, arrayList);
        co2VarJ.m(us1.q, 2);
        return new l14(mv2.d(co2VarJ));
    }

    public final void B() {
        ft3 ft3Var = this.A;
        if (ft3Var != null) {
            ft3Var.b();
            this.A = null;
        }
        k54 k54Var = this.u;
        if (k54Var != null) {
            k54Var.b();
            this.u = null;
        }
        k54 k54Var2 = this.v;
        if (k54Var2 != null) {
            k54Var2.b();
            this.v = null;
        }
        k54 k54Var3 = this.w;
        if (k54Var3 != null) {
            k54Var3.b();
            this.w = null;
        }
        k54 k54Var4 = this.x;
        if (k54Var4 != null) {
            k54Var4.b();
            this.x = null;
        }
        ah2 ah2Var = this.s;
        if (ah2Var != null) {
            ((hs0) ah2Var.R).e();
            a96.d(new j73(ah2Var, 11));
            this.s = null;
        }
        qc0 qc0Var = this.t;
        if (qc0Var != null) {
            ((oz0) qc0Var.S).d();
            a96.d(new dp0(qc0Var, 14));
            this.t = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List C(String str, String str2, xv4 xv4Var, nm nmVar, nm nmVar2) {
        boolean z;
        a96.a();
        v15 v15Var = this.p;
        if (nmVar2 == null) {
            D(str, str2, xv4Var, nmVar, null);
            x20 x20VarB = b();
            Objects.requireNonNull(x20VarB);
            hs0 hs0Var = new hs0(nmVar.b);
            ah2 ah2Var = new ah2();
            ah2Var.S = x20VarB;
            ah2Var.R = hs0Var;
            this.s = ah2Var;
            boolean z2 = this.i != null;
            k54 k54Var = this.w;
            int iW = ((us1) this.f).w();
            v15Var.getClass();
            HashMap map = new HashMap();
            for (uv4 uv4Var : v15Var.R) {
                xk3 xk3Var = v15Var.b0;
                x20 x20Var = v15Var.W;
                v15 v15Var2 = v15Var;
                boolean z3 = z2;
                map.put(uv4Var, v15Var2.p(uv4Var, xk3Var, x20Var, k54Var, iW, z3));
                z2 = z3;
                v15Var = v15Var2;
            }
            v15 v15Var3 = v15Var;
            ah2 ah2Var2 = this.s;
            k54 k54Var2 = this.w;
            ArrayList arrayList = new ArrayList(map.values());
            if (k54Var2 == null) {
                throw new NullPointerException("Null surfaceEdge");
            }
            ah2Var2.getClass();
            a96.a();
            ah2Var2.T = new pz0();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                int i2 = i + 1;
                gm gmVar = (gm) obj;
                pz0 pz0Var = (pz0) ah2Var2.T;
                Rect rect = gmVar.d;
                int i3 = gmVar.f;
                boolean z4 = gmVar.g;
                Matrix matrix = new Matrix(k54Var2.b);
                RectF rectF = new RectF(rect);
                Size size2 = gmVar.e;
                RectF rectF2 = qj4.a;
                ArrayList arrayList2 = arrayList;
                int i4 = size;
                float f = 0;
                HashMap map2 = map;
                matrix.postConcat(qj4.a(rectF, new RectF(f, f, size2.getWidth(), size2.getHeight()), i3, z4));
                n26.b(qj4.c(qj4.e(qj4.d(rect), i3), false, size2));
                Rect rect2 = new Rect(0, 0, size2.getWidth(), size2.getHeight());
                qc0 qc0VarA = k54Var2.g.a();
                qc0VarA.S = size2;
                pz0Var.put(gmVar, new k54(gmVar.b, gmVar.c, qc0VarA.c(), matrix, false, rect2, k54Var2.i - i3, -1, k54Var2.e != z4));
                arrayList = arrayList2;
                size = i4;
                i = i2;
                map = map2;
            }
            HashMap map3 = map;
            hs0 hs0Var2 = (hs0) ah2Var2.R;
            r54 r54VarC = k54Var2.c((x20) ah2Var2.S, true);
            if (hs0Var2.V.get()) {
                r54VarC.c();
            } else {
                hs0Var2.b(new g(hs0Var2, r54VarC, 25), new fs0(r54VarC, 0));
            }
            for (Map.Entry entry : ((pz0) ah2Var2.T).entrySet()) {
                ah2Var2.C(k54Var2, entry);
                k54 k54Var3 = (k54) entry.getValue();
                rk3 rk3Var = new rk3(ah2Var2, k54Var2, entry, 3);
                k54Var3.getClass();
                a96.a();
                k54Var3.a();
                k54Var3.m.add(rk3Var);
            }
            k54Var2.o.add(new s40((pz0) ah2Var2.T, 1));
            pz0 pz0Var2 = (pz0) ah2Var2.T;
            HashMap map4 = new HashMap();
            for (Map.Entry entry2 : map3.entrySet()) {
                map4.put((uv4) entry2.getKey(), (k54) pz0Var2.get(entry2.getValue()));
            }
            v15Var3.t(map4);
            Object[] objArr = {this.y.c()};
            ArrayList arrayList3 = new ArrayList(1);
            Object obj2 = objArr[0];
            Objects.requireNonNull(obj2);
            arrayList3.add(obj2);
            return Collections.unmodifiableList(arrayList3);
        }
        D(str, str2, xv4Var, nmVar, nmVar2);
        Matrix matrix2 = this.j;
        x20 x20VarH = h();
        Objects.requireNonNull(x20VarH);
        boolean zL = x20VarH.l();
        Size size3 = nmVar2.a;
        Rect rect3 = this.i;
        if (rect3 != null) {
            z = false;
        } else {
            z = false;
            rect3 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
        }
        Rect rect4 = rect3;
        x20 x20VarH2 = h();
        Objects.requireNonNull(x20VarH2);
        int iG = g(x20VarH2, z);
        x20 x20VarH3 = h();
        Objects.requireNonNull(x20VarH3);
        k54 k54Var4 = new k54(3, 34, nmVar2, matrix2, zL, rect4, iG, -1, k(x20VarH3));
        this.v = k54Var4;
        Objects.requireNonNull(h());
        this.x = k54Var4;
        et3 et3VarE = E(this.v, xv4Var, nmVar2);
        this.z = et3VarE;
        ft3 ft3Var = this.A;
        if (ft3Var != null) {
            ft3Var.b();
        }
        ft3 ft3Var2 = new ft3(new j14(this, str, str2, xv4Var, nmVar, nmVar2));
        this.A = ft3Var2;
        et3VarE.f = ft3Var2;
        this.t = new qc0(b(), h(), new oz0(nmVar.b, this.q, this.r));
        boolean z5 = this.i != null;
        k54 k54Var5 = this.w;
        k54 k54Var6 = this.x;
        int iW2 = ((us1) this.f).w();
        v15Var.getClass();
        HashMap map5 = new HashMap();
        for (uv4 uv4Var2 : v15Var.R) {
            gm gmVarP = v15Var.p(uv4Var2, v15Var.b0, v15Var.W, k54Var5, iW2, z5);
            xk3 xk3Var2 = v15Var.c0;
            x20 x20Var2 = v15Var.X;
            Objects.requireNonNull(x20Var2);
            map5.put(uv4Var2, new sl(gmVarP, v15Var.p(uv4Var2, xk3Var2, x20Var2, k54Var6, iW2, z5)));
            k54Var5 = k54Var5;
        }
        qc0 qc0Var = this.t;
        tl tlVar = new tl(this.w, this.x, new ArrayList(map5.values()));
        qc0Var.getClass();
        oz0 oz0Var = (oz0) qc0Var.S;
        a96.a();
        qc0Var.W = tlVar;
        qc0Var.V = new pz0();
        tl tlVar2 = (tl) qc0Var.W;
        k54 k54Var7 = tlVar2.a;
        k54 k54Var8 = tlVar2.b;
        ArrayList arrayList4 = tlVar2.c;
        int size4 = arrayList4.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj3 = arrayList4.get(i5);
            int i6 = i5 + 1;
            sl slVar = (sl) obj3;
            pz0 pz0Var3 = (pz0) qc0Var.V;
            gm gmVar2 = slVar.a;
            Rect rect5 = gmVar2.d;
            int i7 = gmVar2.f;
            boolean z6 = gmVar2.g;
            Matrix matrix3 = new Matrix();
            Size sizeE = qj4.e(qj4.d(rect5), i7);
            ArrayList arrayList5 = arrayList4;
            Size size5 = gmVar2.e;
            int i8 = size4;
            n26.b(qj4.c(sizeE, false, size5));
            HashMap map6 = map5;
            Rect rect6 = new Rect(0, 0, size5.getWidth(), size5.getHeight());
            qc0 qc0VarA2 = k54Var7.g.a();
            qc0VarA2.S = size5;
            pz0Var3.put(slVar, new k54(gmVar2.b, gmVar2.c, qc0VarA2.c(), matrix3, false, rect6, k54Var7.i - i7, -1, k54Var7.e != z6));
            size4 = i8;
            i5 = i6;
            map5 = map6;
            arrayList4 = arrayList5;
        }
        HashMap map7 = map5;
        oz0Var.c(k54Var7.c((x20) qc0Var.T, true));
        oz0Var.c(k54Var8.c((x20) qc0Var.U, false));
        x20 x20Var3 = (x20) qc0Var.T;
        x20 x20Var4 = (x20) qc0Var.U;
        for (Map.Entry entry3 : ((pz0) qc0Var.V).entrySet()) {
            k54 k54Var9 = k54Var7;
            k54 k54Var10 = k54Var8;
            qc0Var.d(x20Var3, x20Var4, k54Var9, k54Var10, entry3);
            k54 k54Var11 = (k54) entry3.getValue();
            x20 x20Var5 = x20Var4;
            x20 x20Var6 = x20Var3;
            qc0 qc0Var2 = qc0Var;
            x5 x5Var = new x5(qc0Var2, x20Var6, x20Var5, k54Var9, k54Var10, entry3, 1);
            qc0Var = qc0Var2;
            x20Var3 = x20Var6;
            x20Var4 = x20Var5;
            k54Var11.getClass();
            a96.a();
            k54Var11.a();
            k54Var11.m.add(x5Var);
            k54Var7 = k54Var9;
            k54Var8 = k54Var10;
        }
        pz0 pz0Var4 = (pz0) qc0Var.V;
        HashMap map8 = new HashMap();
        for (Map.Entry entry4 : map7.entrySet()) {
            map8.put((uv4) entry4.getKey(), (k54) pz0Var4.get(entry4.getValue()));
        }
        v15Var.t(map8);
        Object[] objArr2 = {this.y.c(), this.z.c()};
        ArrayList arrayList6 = new ArrayList(2);
        for (int i9 = 0; i9 < 2; i9++) {
            Object obj4 = objArr2[i9];
            Objects.requireNonNull(obj4);
            arrayList6.add(obj4);
        }
        return Collections.unmodifiableList(arrayList6);
    }

    public final void D(String str, String str2, xv4 xv4Var, nm nmVar, nm nmVar2) {
        Matrix matrix = this.j;
        x20 x20VarB = b();
        Objects.requireNonNull(x20VarB);
        boolean zL = x20VarB.l();
        Size size = nmVar.a;
        Rect rect = this.i;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        x20 x20VarB2 = b();
        Objects.requireNonNull(x20VarB2);
        int iG = g(x20VarB2, false);
        x20 x20VarB3 = b();
        Objects.requireNonNull(x20VarB3);
        k54 k54Var = new k54(3, 34, nmVar, matrix, zL, rect, iG, -1, k(x20VarB3));
        this.u = k54Var;
        Objects.requireNonNull(b());
        this.w = k54Var;
        et3 et3VarE = E(this.u, xv4Var, nmVar);
        this.y = et3VarE;
        ft3 ft3Var = this.A;
        if (ft3Var != null) {
            ft3Var.b();
        }
        ft3 ft3Var2 = new ft3(new j14(this, str, str2, xv4Var, nmVar, nmVar2));
        this.A = ft3Var2;
        et3VarE.f = ft3Var2;
    }

    public final et3 E(k54 k54Var, xv4 xv4Var, nm nmVar) {
        et3 et3VarD = et3.d(xv4Var, nmVar.a);
        m40 m40Var = et3VarD.b;
        v15 v15Var = this.p;
        Iterator it = v15Var.R.iterator();
        int i = -1;
        while (it.hasNext()) {
            int i2 = ((it3) ((uv4) it.next()).f.e(xv4.F)).g.c;
            List list = it3.i;
            if (list.indexOf(Integer.valueOf(i)) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
        }
        if (i != -1) {
            m40Var.R = i;
        }
        Size size = nmVar.a;
        Iterator it2 = v15Var.R.iterator();
        while (it2.hasNext()) {
            it3 it3VarC = et3.d(((uv4) it2.next()).f, size).c();
            n40 n40Var = it3VarC.g;
            m40Var.a(n40Var.d);
            List<m10> list2 = it3VarC.e;
            ArrayList arrayList = et3VarD.e;
            for (m10 m10Var : list2) {
                m40Var.b(m10Var);
                if (!arrayList.contains(m10Var)) {
                    arrayList.add(m10Var);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : it3VarC.d) {
                ArrayList arrayList2 = et3VarD.d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : it3VarC.c) {
                ArrayList arrayList3 = et3VarD.c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            m40Var.c(n40Var.b);
        }
        k54Var.getClass();
        a96.a();
        k54Var.a();
        n26.f("Consumer can only be linked once.", !k54Var.j);
        k54Var.j = true;
        et3VarD.b(k54Var.l, nmVar.b, -1);
        m40Var.b(v15Var.Y);
        gg0 gg0Var = nmVar.d;
        if (gg0Var != null) {
            m40Var.c(gg0Var);
        }
        return et3VarD;
    }

    @Override // defpackage.uv4
    public final xv4 e(boolean z, aw4 aw4Var) {
        l14 l14Var = this.o;
        gg0 gg0VarA = aw4Var.a(l14Var.x(), 1);
        if (z) {
            gg0VarA = gg0.t(gg0VarA, l14Var.R);
        }
        if (gg0VarA == null) {
            return null;
        }
        return ((x30) j(gg0VarA)).e();
    }

    @Override // defpackage.uv4
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.uv4
    public final wv4 j(gg0 gg0Var) {
        return new x30(co2.k(gg0Var));
    }

    @Override // defpackage.uv4
    public final void p() {
        v15 v15Var = this.p;
        for (uv4 uv4Var : v15Var.R) {
            u15 u15Var = (u15) v15Var.T.get(uv4Var);
            Objects.requireNonNull(u15Var);
            uv4Var.a(u15Var, null, null, uv4Var.e(true, v15Var.V));
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0186  */
    @Override // defpackage.uv4
    public final xv4 r(v20 v20Var, wv4 wv4Var) {
        e01 e01Var;
        Object objE;
        gg0 gg0VarA = wv4Var.a();
        v15 v15Var = this.p;
        HashSet hashSet = v15Var.Z;
        xk3 xk3Var = v15Var.b0;
        List listJ = xk3Var.f.j(34);
        HashSet hashSet2 = xk3Var.d;
        Iterator it = hashSet2.iterator();
        while (true) {
            e01Var = null;
            if (!it.hasNext()) {
                break;
            }
            xv4 xv4Var = (xv4) it.next();
            if (!((Boolean) xv4Var.b(xv4.M, Boolean.FALSE)).booleanValue() && (xv4Var instanceof us1)) {
            }
        }
        pl plVar = us1.u;
        mv2 mv2Var = (mv2) gg0VarA;
        mv2Var.getClass();
        try {
            objE = mv2Var.e(plVar);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        List list = (List) objE;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    listJ = new ArrayList();
                    break;
                }
                Pair pair = (Pair) it2.next();
                if (((Integer) pair.first).equals(34)) {
                    listJ = Arrays.asList((Size[]) pair.second);
                    break;
                }
            }
        }
        Rational rational = xk3Var.c;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet3 = new HashSet();
        Iterator it3 = hashSet2.iterator();
        while (it3.hasNext()) {
            hashSet3.addAll(xk3Var.b((xv4) it3.next()));
        }
        Iterator it4 = hashSet3.iterator();
        while (it4.hasNext()) {
            if (!ch.a(rational, (Size) it4.next())) {
                arrayList.addAll(xk3Var.f(xk3Var.b, listJ, false));
                break;
            }
        }
        arrayList.addAll(xk3Var.f(rational, listJ, false));
        arrayList.addAll(xk3Var.e(listJ, false));
        if (arrayList.isEmpty()) {
            ej5.h("ResolutionsMerger");
            arrayList.addAll(xk3Var.e(listJ, true));
        }
        arrayList.toString();
        ej5.a("ResolutionsMerger");
        co2 co2Var = (co2) gg0VarA;
        co2Var.m(us1.w, arrayList);
        pl plVar2 = xv4.J;
        Iterator it5 = hashSet.iterator();
        int iMax = 0;
        while (it5.hasNext()) {
            iMax = Math.max(iMax, ((Integer) ((xv4) it5.next()).b(xv4.J, 0)).intValue());
        }
        co2Var.m(plVar2, Integer.valueOf(iMax));
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = hashSet.iterator();
        while (it6.hasNext()) {
            e01 e01Var2 = (e01) ((xv4) it6.next()).b(ss1.m, e01.c);
            e01Var2.getClass();
            arrayList2.add(e01Var2);
        }
        if (!arrayList2.isEmpty()) {
            e01 e01Var3 = (e01) arrayList2.get(0);
            Integer numValueOf = Integer.valueOf(e01Var3.a);
            Integer numValueOf2 = Integer.valueOf(e01Var3.b);
            int i = 1;
            while (true) {
                if (i >= arrayList2.size()) {
                    e01Var = new e01(numValueOf.intValue(), numValueOf2.intValue());
                    break;
                }
                e01 e01Var4 = (e01) arrayList2.get(i);
                Integer numValueOf3 = Integer.valueOf(e01Var4.a);
                if (numValueOf.equals(0)) {
                    numValueOf = numValueOf3;
                } else if (!numValueOf3.equals(0)) {
                    if (numValueOf.equals(2) && !numValueOf3.equals(1)) {
                        numValueOf = numValueOf3;
                    } else if ((!numValueOf3.equals(2) || numValueOf.equals(1)) && !numValueOf.equals(numValueOf3)) {
                        numValueOf = null;
                    }
                }
                Integer numValueOf4 = Integer.valueOf(e01Var4.b);
                if (numValueOf2.equals(0)) {
                    numValueOf2 = numValueOf4;
                } else if (!numValueOf4.equals(0) && !numValueOf2.equals(numValueOf4)) {
                    numValueOf2 = null;
                }
                if (numValueOf == null || numValueOf2 == null) {
                    break;
                }
                i++;
            }
        }
        if (e01Var == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        co2Var.m(ss1.m, e01Var);
        for (uv4 uv4Var : v15Var.R) {
            xv4 xv4Var2 = uv4Var.f;
            pl plVar3 = xv4.P;
            if (((Integer) xv4Var2.b(plVar3, 0)).intValue() != 0) {
                Integer num = (Integer) uv4Var.f.b(plVar3, 0);
                num.intValue();
                co2Var.m(plVar3, num);
            }
            if (uv4Var.f.B() != 0) {
                co2Var.m(xv4.O, Integer.valueOf(uv4Var.f.B()));
            }
        }
        return wv4Var.e();
    }

    @Override // defpackage.uv4
    public final void s() {
        for (uv4 uv4Var : this.p.R) {
            uv4Var.s();
            uv4Var.q();
        }
    }

    @Override // defpackage.uv4
    public final void t() {
        Iterator it = this.p.R.iterator();
        while (it.hasNext()) {
            ((uv4) it.next()).t();
        }
    }

    @Override // defpackage.uv4
    public final nm u(gg0 gg0Var) {
        this.y.a(gg0Var);
        Object[] objArr = {this.y.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        A(Collections.unmodifiableList(arrayList));
        qc0 qc0VarA = this.g.a();
        qc0VarA.V = gg0Var;
        return qc0VarA.c();
    }

    @Override // defpackage.uv4
    public final nm v(nm nmVar, nm nmVar2) {
        A(C(d(), h() == null ? null : h().n().b(), this.f, nmVar, nmVar2));
        m();
        return nmVar;
    }

    @Override // defpackage.uv4
    public final void w() {
        B();
        v15 v15Var = this.p;
        for (uv4 uv4Var : v15Var.R) {
            u15 u15Var = (u15) v15Var.T.get(uv4Var);
            Objects.requireNonNull(u15Var);
            uv4Var.z(u15Var);
        }
    }
}
