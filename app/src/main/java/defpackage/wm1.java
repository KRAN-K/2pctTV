package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wm1 implements u52, y52, zr3, w71, lo3 {
    public static final Set P0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public Set A0;
    public int[] B0;
    public int C0;
    public boolean D0;
    public boolean[] E0;
    public boolean[] F0;
    public long G0;
    public long H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public boolean L0;
    public long M0;
    public ly0 N0;
    public wl1 O0;
    public final String R;
    public final int S;
    public final b11 T;
    public final ql1 U;
    public final p9 V;
    public final mc1 W;
    public final uy0 X;
    public final qy0 Y;
    public final q52 Z;
    public final a62 a0 = new a62("Loader:HlsSampleStreamWrapper");
    public final fj2 b0;
    public final int c0;
    public final ea d0;
    public final ArrayList e0;
    public final List f0;
    public final tm1 g0;
    public final tm1 h0;
    public final Handler i0;
    public final ArrayList j0;
    public final Map k0;
    public o90 l0;
    public vm1[] m0;
    public int[] n0;
    public final HashSet o0;
    public final SparseIntArray p0;
    public um1 q0;
    public int r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public int v0;
    public mc1 w0;
    public mc1 x0;
    public boolean y0;
    public bj4 z0;

    /* JADX WARN: Type inference failed for: r1v12, types: [tm1] */
    /* JADX WARN: Type inference failed for: r1v13, types: [tm1] */
    public wm1(String str, int i, b11 b11Var, ql1 ql1Var, Map map, p9 p9Var, long j, mc1 mc1Var, uy0 uy0Var, qy0 qy0Var, q52 q52Var, fj2 fj2Var, int i2) {
        this.R = str;
        this.S = i;
        this.T = b11Var;
        this.U = ql1Var;
        this.k0 = map;
        this.V = p9Var;
        this.W = mc1Var;
        this.X = uy0Var;
        this.Y = qy0Var;
        this.Z = q52Var;
        this.b0 = fj2Var;
        this.c0 = i2;
        ea eaVar = new ea(5);
        eaVar.T = null;
        final int i3 = 0;
        eaVar.S = false;
        eaVar.U = null;
        this.d0 = eaVar;
        this.n0 = new int[0];
        Set set = P0;
        this.o0 = new HashSet(set.size());
        this.p0 = new SparseIntArray(set.size());
        this.m0 = new vm1[0];
        this.F0 = new boolean[0];
        this.E0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.f0 = Collections.unmodifiableList(arrayList);
        this.j0 = new ArrayList();
        this.g0 = new Runnable(this) { // from class: tm1
            public final /* synthetic */ wm1 S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.S.y();
                        break;
                    default:
                        wm1 wm1Var = this.S;
                        wm1Var.t0 = true;
                        wm1Var.y();
                        break;
                }
            }
        };
        final int i4 = 1;
        this.h0 = new Runnable(this) { // from class: tm1
            public final /* synthetic */ wm1 S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        this.S.y();
                        break;
                    default:
                        wm1 wm1Var = this.S;
                        wm1Var.t0 = true;
                        wm1Var.y();
                        break;
                }
            }
        };
        this.i0 = lw4.l(null);
        this.G0 = j;
        this.H0 = j;
    }

    public static sv0 k(int i, int i2) {
        qi5.g("Unmapped track with id " + i + " of type " + i2);
        return new sv0();
    }

    public static mc1 s(mc1 mc1Var, mc1 mc1Var2, boolean z) {
        String strB;
        if (mc1Var == null) {
            return mc1Var2;
        }
        String str = mc1Var.j;
        String strD = mc1Var2.m;
        int iH = nl2.h(strD);
        if (lw4.q(iH, str) == 1) {
            strB = lw4.r(iH, str);
            strD = nl2.d(strB);
        } else {
            strB = nl2.b(str, strD);
        }
        lc1 lc1VarA = mc1Var2.a();
        lc1VarA.a = mc1Var.a;
        lc1VarA.b = mc1Var.b;
        lc1VarA.c = st1.m(mc1Var.c);
        lc1VarA.d = mc1Var.d;
        lc1VarA.e = mc1Var.e;
        lc1VarA.f = mc1Var.f;
        lc1VarA.g = z ? mc1Var.g : -1;
        lc1VarA.h = z ? mc1Var.h : -1;
        lc1VarA.i = strB;
        if (iH == 2) {
            lc1VarA.r = mc1Var.s;
            lc1VarA.s = mc1Var.t;
            lc1VarA.t = mc1Var.u;
        }
        if (strD != null) {
            lc1VarA.l = nl2.n(strD);
        }
        int i = mc1Var.A;
        if (i != -1 && iH == 1) {
            lc1VarA.z = i;
        }
        zk2 zk2VarE = mc1Var.k;
        if (zk2VarE != null) {
            zk2 zk2Var = mc1Var2.k;
            if (zk2Var != null) {
                zk2VarE = zk2Var.e(zk2VarE);
            }
            lc1VarA.j = zk2VarE;
        }
        return new mc1(lc1VarA);
    }

    public static int w(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public final void B() throws IOException {
        this.a0.a();
        ql1 ql1Var = this.U;
        rt rtVar = ql1Var.n;
        if (rtVar != null) {
            throw rtVar;
        }
        Uri uri = ql1Var.o;
        if (uri == null || !ql1Var.s) {
            return;
        }
        rq0 rq0Var = (rq0) ql1Var.g.U.get(uri);
        rq0Var.S.a();
        IOException iOException = rq0Var.a0;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void C(aj4[] aj4VarArr, int... iArr) {
        this.z0 = l(aj4VarArr);
        this.A0 = new HashSet();
        for (int i : iArr) {
            this.A0.add(this.z0.a(i));
        }
        this.C0 = 0;
        this.i0.post(new dp0(this.T, 20));
        this.u0 = true;
    }

    public final void D() {
        for (vm1 vm1Var : this.m0) {
            vm1Var.w(this.I0);
        }
        this.I0 = false;
    }

    public final boolean E(long j, boolean z) {
        wl1 wl1Var;
        boolean z2;
        this.G0 = j;
        if (x()) {
            this.H0 = j;
            return true;
        }
        boolean z3 = this.U.p;
        ArrayList arrayList = this.e0;
        if (!z3) {
            wl1Var = null;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                wl1Var = null;
                break;
            }
            wl1Var = (wl1) arrayList.get(i);
            if (wl1Var.X == j) {
                break;
            }
            i++;
        }
        if (this.t0 && !z) {
            int length = this.m0.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = true;
                    break;
                }
                vm1 vm1Var = this.m0[i2];
                if (!(wl1Var != null ? vm1Var.x(wl1Var.e(i2)) : vm1Var.y(j, false)) && (this.F0[i2] || !this.D0)) {
                    z2 = false;
                    break;
                }
                i2++;
            }
            if (z2) {
                return false;
            }
        }
        this.H0 = j;
        this.K0 = false;
        arrayList.clear();
        a62 a62Var = this.a0;
        if (!a62Var.d()) {
            a62Var.c = null;
            D();
            return true;
        }
        if (this.t0) {
            for (vm1 vm1Var2 : this.m0) {
                vm1Var2.g();
            }
        }
        a62Var.b();
        return true;
    }

    @Override // defpackage.lo3
    public final void a() {
        this.i0.post(this.g0);
    }

    @Override // defpackage.y52
    public final void b() {
        for (vm1 vm1Var : this.m0) {
            vm1Var.w(true);
            ny0 ny0Var = vm1Var.h;
            if (ny0Var != null) {
                ny0Var.d(vm1Var.e);
                vm1Var.h = null;
                vm1Var.g = null;
            }
        }
    }

    @Override // defpackage.zr3
    public final long d() {
        if (x()) {
            return this.H0;
        }
        if (this.K0) {
            return Long.MIN_VALUE;
        }
        return v().Y;
    }

    public final void f() {
        r26.g(this.u0);
        this.z0.getClass();
        this.A0.getClass();
    }

    @Override // defpackage.zr3
    public final boolean h() {
        return this.a0.d();
    }

    public final bj4 l(aj4[] aj4VarArr) {
        for (int i = 0; i < aj4VarArr.length; i++) {
            aj4 aj4Var = aj4VarArr[i];
            mc1[] mc1VarArr = new mc1[aj4Var.a];
            for (int i2 = 0; i2 < aj4Var.a; i2++) {
                mc1 mc1Var = aj4Var.d[i2];
                int iE = this.X.e(mc1Var);
                lc1 lc1VarA = mc1Var.a();
                lc1VarA.I = iE;
                mc1VarArr[i2] = new mc1(lc1VarA);
            }
            aj4VarArr[i] = new aj4(aj4Var.b, mc1VarArr);
        }
        return new bj4(aj4VarArr);
    }

    @Override // defpackage.u52
    public final void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
        o90 o90Var = (o90) x52Var;
        this.l0 = null;
        long j3 = o90Var.R;
        k04 k04Var = o90Var.Z;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        this.Z.getClass();
        this.b0.c(r52Var, o90Var.T, this.S, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
        if (z) {
            return;
        }
        if (x() || this.v0 == 0) {
            D();
        }
        if (this.v0 > 0) {
            this.T.s(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u52
    public final void onLoadCompleted(x52 x52Var, long j, long j2) {
        o90 o90Var = (o90) x52Var;
        this.l0 = null;
        if (o90Var instanceof ml1) {
            ml1 ml1Var = (ml1) o90Var;
            byte[] bArr = ml1Var.a0;
            ql1 ql1Var = this.U;
            ql1Var.m = bArr;
            ze1 ze1Var = ql1Var.j;
            Uri uri = ml1Var.S.a;
            byte[] bArr2 = ml1Var.c0;
            bArr2.getClass();
            ye1 ye1Var = (ye1) ze1Var.S;
            uri.getClass();
        }
        long j3 = o90Var.R;
        k04 k04Var = o90Var.Z;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        this.Z.getClass();
        this.b0.e(r52Var, o90Var.T, this.S, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
        if (this.u0) {
            this.T.s(this);
            return;
        }
        d62 d62Var = new d62();
        d62Var.a = this.G0;
        p(new e62(d62Var));
    }

    @Override // defpackage.u52
    public final v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        boolean zP;
        v52 v52Var;
        int i2;
        o90 o90Var = (o90) x52Var;
        boolean z = o90Var instanceof wl1;
        if (z && !((wl1) o90Var).B0 && (iOException instanceof rp1) && ((i2 = ((rp1) iOException).V) == 410 || i2 == 404)) {
            return a62.d;
        }
        long j3 = o90Var.Z.S;
        long j4 = o90Var.R;
        k04 k04Var = o90Var.Z;
        r52 r52Var = new r52(j4, k04Var.T, k04Var.U, j2, j3);
        lw4.e0(o90Var.X);
        lw4.e0(o90Var.Y);
        jf4 jf4Var = new jf4(iOException, i, 7);
        ql1 ql1Var = this.U;
        o52 o52VarA = m96.a(ql1Var.q);
        q52 q52Var = this.Z;
        p52 p52VarO = ((im0) q52Var).o(o52VarA, jf4Var);
        if (p52VarO == null || p52VarO.a != 2) {
            zP = false;
        } else {
            long j5 = p52VarO.b;
            p71 p71Var = ql1Var.q;
            zP = p71Var.p(p71Var.u(ql1Var.h.a(o90Var.U)), j5);
        }
        if (zP) {
            if (z && j3 == 0) {
                ArrayList arrayList = this.e0;
                r26.g(((wl1) arrayList.remove(arrayList.size() - 1)) == o90Var);
                if (arrayList.isEmpty()) {
                    this.H0 = this.G0;
                } else {
                    ((wl1) ft4.e(arrayList)).A0 = true;
                }
            }
            v52Var = a62.e;
        } else {
            long j6 = q52Var.j(jf4Var);
            v52Var = j6 != -9223372036854775807L ? new v52(0, j6) : a62.f;
        }
        v52 v52Var2 = v52Var;
        boolean zA = v52Var2.a();
        this.b0.g(r52Var, o90Var.T, this.S, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y, iOException, !zA);
        if (!zA) {
            this.l0 = null;
            q52Var.getClass();
        }
        if (zP) {
            if (!this.u0) {
                d62 d62Var = new d62();
                d62Var.a = this.G0;
                p(new e62(d62Var));
                return v52Var2;
            }
            this.T.s(this);
        }
        return v52Var2;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02be  */
    /* JADX WARN: Code duplicated, block: B:129:0x02cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:148:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:152:0x0307 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0329  */
    /* JADX WARN: Code duplicated, block: B:157:0x0334  */
    /* JADX WARN: Code duplicated, block: B:159:0x0346  */
    /* JADX WARN: Code duplicated, block: B:160:0x0348  */
    /* JADX WARN: Code duplicated, block: B:163:0x036b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0372  */
    /* JADX WARN: Code duplicated, block: B:168:0x038f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0392  */
    /* JADX WARN: Code duplicated, block: B:171:0x0396  */
    /* JADX WARN: Code duplicated, block: B:172:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:174:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:180:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:182:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:188:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:190:0x0402  */
    /* JADX WARN: Code duplicated, block: B:193:0x0417  */
    /* JADX WARN: Code duplicated, block: B:195:0x041b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0436  */
    /* JADX WARN: Code duplicated, block: B:206:0x043f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0445  */
    /* JADX WARN: Code duplicated, block: B:212:0x044c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0459  */
    /* JADX WARN: Code duplicated, block: B:221:0x0461  */
    /* JADX WARN: Code duplicated, block: B:224:0x0489  */
    /* JADX WARN: Code duplicated, block: B:228:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:230:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:232:0x04cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:235:0x04e7 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:238:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:240:0x050e A[LOOP:1: B:239:0x050c->B:240:0x050e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x052d  */
    /* JADX WARN: Code duplicated, block: B:245:0x053b  */
    /* JADX WARN: Code duplicated, block: B:254:0x053e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x024e  */
    /* JADX WARN: Instruction removed from duplicated block: B:238:0x04ef, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        long jMax;
        List list;
        ze1 ze1Var;
        long j;
        sq0 sq0Var;
        ea eaVar;
        ea eaVar2;
        ql1 ql1Var;
        int iIntValue;
        Uri uri;
        int i;
        pl1 pl1Var;
        boolean z;
        bm1 bm1Var;
        am1 am1Var;
        long j2;
        Uri uriH;
        ml1 ml1VarD;
        String str;
        Uri uriH2;
        ml1 ml1VarD2;
        boolean z2;
        bn0 bn0Var;
        ze1 ze1Var2;
        byte[] bArr;
        byte[] bArr2;
        Map map;
        int i2;
        boolean z3;
        byte[] bArrD;
        bn0 x8Var;
        am1 am1Var2;
        in0 in0Var;
        bn0 bn0Var2;
        boolean z4;
        int i3;
        nr1 nr1Var;
        jx2 jx2Var;
        dy dyVar;
        SparseArray sparseArray;
        xb4 xb4Var;
        in0 in0Var2;
        boolean z5;
        boolean z6;
        dy dyVar2;
        boolean z7;
        byte[] bArrD2;
        bn0 x8Var2;
        String str2;
        boolean z8;
        o90 o90Var;
        Uri uri2;
        wl1 wl1Var;
        pt1 pt1VarL;
        int i4;
        int i5;
        if (!this.K0) {
            a62 a62Var = this.a0;
            if (!a62Var.d() && !a62Var.c()) {
                if (x()) {
                    list = Collections.EMPTY_LIST;
                    jMax = this.H0;
                    for (vm1 vm1Var : this.m0) {
                        vm1Var.t = this.H0;
                    }
                } else {
                    wl1 wl1VarV = v();
                    jMax = wl1VarV.y0 ? wl1VarV.Y : Math.max(this.G0, wl1VarV.X);
                    list = this.f0;
                }
                List list2 = list;
                ea eaVar3 = this.d0;
                eaVar3.T = null;
                eaVar3.S = false;
                eaVar3.U = null;
                boolean z9 = this.u0 || !list2.isEmpty();
                ql1 ql1Var2 = this.U;
                ze1 ze1Var3 = ql1Var2.j;
                Uri[] uriArr = ql1Var2.e;
                sq0 sq0Var2 = ql1Var2.g;
                wl1 wl1Var2 = list2.isEmpty() ? null : (wl1) ft4.e(list2);
                int iA = wl1Var2 == null ? -1 : ql1Var2.h.a(wl1Var2.U);
                long j3 = e62Var.a;
                long jMax2 = jMax - j3;
                int i6 = iA;
                long j4 = ql1Var2.r;
                long jMax3 = j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L;
                if (wl1Var2 == null || ql1Var2.p) {
                    ze1Var = ze1Var3;
                    j = j3;
                    sq0Var = sq0Var2;
                    eaVar = eaVar3;
                } else {
                    eaVar = eaVar3;
                    ze1Var = ze1Var3;
                    j = j3;
                    long j5 = wl1Var2.Y - wl1Var2.X;
                    sq0Var = sq0Var2;
                    jMax2 = Math.max(0L, jMax2 - j5);
                    if (jMax3 != -9223372036854775807L) {
                        jMax3 = Math.max(0L, jMax3 - j5);
                    }
                }
                na2[] na2VarArrA = ql1Var2.a(wl1Var2, jMax);
                long j6 = jMax;
                wl1 wl1Var3 = wl1Var2;
                ze1 ze1Var4 = ze1Var;
                sq0 sq0Var3 = sq0Var;
                ql1Var2.q.b(j, jMax2, jMax3, list2, na2VarArrA);
                int iM = ql1Var2.q.m();
                boolean z10 = i6 != iM;
                Uri uri3 = uriArr[iM];
                if (sq0Var3.c(uri3)) {
                    eaVar2 = eaVar;
                    dm1 dm1VarA = sq0Var3.a(uri3, true);
                    dm1VarA.getClass();
                    long j7 = dm1VarA.h;
                    ql1Var2.p = dm1VarA.c;
                    ql1Var2.r = dm1VarA.o ? -9223372036854775807L : (dm1VarA.u + j7) - sq0Var3.e0;
                    boolean z11 = z10;
                    dm1 dm1Var = dm1VarA;
                    long j8 = j7 - sq0Var3.e0;
                    Pair pairC = ql1Var2.c(wl1Var3, z11, dm1Var, j8, j6);
                    long jLongValue = ((Long) pairC.first).longValue();
                    int iIntValue2 = ((Integer) pairC.second).intValue();
                    if (jLongValue >= dm1Var.k || wl1Var3 == null || !z11) {
                        ql1Var = ql1Var2;
                        iIntValue = iIntValue2;
                        uri = uri3;
                        i = iM;
                    } else {
                        uri = uriArr[i6];
                        dm1 dm1VarA2 = sq0Var3.a(uri, true);
                        dm1VarA2.getClass();
                        j8 = dm1VarA2.h - sq0Var3.e0;
                        dm1Var = dm1VarA2;
                        ql1Var = ql1Var2;
                        Pair pairC2 = ql1Var.c(wl1Var3, false, dm1Var, j8, j6);
                        jLongValue = ((Long) pairC2.first).longValue();
                        iIntValue = ((Integer) pairC2.second).intValue();
                        i = i6;
                    }
                    long j9 = j8;
                    dm1 dm1Var2 = dm1Var;
                    long j10 = jLongValue;
                    st1 st1Var = dm1Var2.r;
                    long j11 = dm1Var2.k;
                    String str3 = dm1Var2.a;
                    boolean z12 = dm1Var2.c;
                    if (i != i6 && i6 != -1) {
                        rq0 rq0Var = (rq0) sq0Var3.U.get(uriArr[i6]);
                        if (rq0Var != null) {
                            rq0Var.b0 = false;
                        }
                    }
                    if (j10 >= j11) {
                        st1 st1Var2 = dm1Var2.s;
                        int i7 = (int) (j10 - j11);
                        if (i7 == st1Var.size()) {
                            if (iIntValue == -1) {
                                iIntValue = 0;
                            }
                            if (iIntValue < st1Var2.size()) {
                                pl1Var = new pl1((bm1) st1Var2.get(iIntValue), j10, iIntValue);
                            } else {
                                pl1Var = null;
                            }
                        } else {
                            am1 am1Var3 = (am1) st1Var.get(i7);
                            if (iIntValue == -1) {
                                pl1Var = new pl1(am1Var3, j10, -1);
                            } else if (iIntValue < am1Var3.d0.size()) {
                                pl1Var = new pl1((bm1) am1Var3.d0.get(iIntValue), j10, iIntValue);
                            } else {
                                int i8 = i7 + 1;
                                if (i8 < st1Var.size()) {
                                    pl1Var = new pl1((bm1) st1Var.get(i8), j10 + 1, -1);
                                } else if (st1Var2.isEmpty()) {
                                    pl1Var = null;
                                } else {
                                    pl1Var = new pl1((bm1) st1Var2.get(0), j10 + 1, 0);
                                }
                            }
                        }
                        if (pl1Var != null) {
                            z = pl1Var.d;
                            bm1Var = pl1Var.a;
                            ql1Var.s = false;
                            ql1Var.o = null;
                            SystemClock.elapsedRealtime();
                            am1Var = bm1Var.S;
                            j2 = bm1Var.V;
                            if (am1Var != null || (str2 = am1Var.X) == null) {
                                uriH = null;
                            } else {
                                uriH = wb6.h(str3, str2);
                            }
                            ml1VarD = ql1Var.d(uriH, i, true);
                            eaVar2.T = ml1VarD;
                            if (ml1VarD == null) {
                                str = bm1Var.X;
                                if (str == null) {
                                    uriH2 = null;
                                } else {
                                    uriH2 = wb6.h(str3, str);
                                }
                                ml1VarD2 = ql1Var.d(uriH2, i, false);
                                eaVar2.T = ml1VarD2;
                                if (ml1VarD2 == null) {
                                    if (wl1Var3 == null) {
                                        AtomicInteger atomicInteger = wl1.C0;
                                    } else {
                                        if (uri.equals(wl1Var3.d0) || !wl1Var3.y0) {
                                            long j12 = j9 + j2;
                                            if (bm1Var instanceof yl1) {
                                                if (!((yl1) bm1Var).c0 || (pl1Var.c == 0 && z12)) {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                            }
                                            z2 = z12 || j12 < wl1Var3.Y;
                                        }
                                        if (z2 || !z) {
                                            tl1 tl1Var = ql1Var.a;
                                            bn0Var = ql1Var.b;
                                            mc1 mc1Var = ql1Var.f[i];
                                            List list3 = ql1Var.i;
                                            int iO = ql1Var.q.o();
                                            Object objR = ql1Var.q.r();
                                            boolean z13 = ql1Var.l;
                                            yb4 yb4Var = ql1Var.d;
                                            if (uriH2 == null) {
                                                ze1Var4.getClass();
                                                bArr = null;
                                                ze1Var2 = ze1Var4;
                                            } else {
                                                ze1Var2 = ze1Var4;
                                                bArr = (byte[]) ((ye1) ze1Var2.S).get(uriH2);
                                            }
                                            if (uriH == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = (byte[]) ((ye1) ze1Var2.S).get(uriH);
                                            }
                                            c73 c73Var = ql1Var.k;
                                            AtomicInteger atomicInteger2 = wl1.C0;
                                            map = Collections.EMPTY_MAP;
                                            String str4 = bm1Var.R;
                                            long j13 = bm1Var.T;
                                            Uri uriH3 = wb6.h(str3, str4);
                                            long j14 = bm1Var.Z;
                                            long j15 = bm1Var.a0;
                                            if (z) {
                                                i2 = 8;
                                            } else {
                                                i2 = 0;
                                            }
                                            r26.i(uriH3, "The uri must be set.");
                                            in0 in0Var3 = new in0(uriH3, 1, null, map, j14, j15, null, i2);
                                            if (bArr != null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                String str5 = bm1Var.Y;
                                                str5.getClass();
                                                bArrD = wl1.d(str5);
                                            } else {
                                                bArrD = null;
                                            }
                                            if (bArr != null) {
                                                bArrD.getClass();
                                                x8Var = new x8(bn0Var, bArr, bArrD);
                                            } else {
                                                x8Var = bn0Var;
                                            }
                                            am1Var2 = bm1Var.S;
                                            if (am1Var2 != null) {
                                                if (bArr2 != null) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                if (z7) {
                                                    String str6 = am1Var2.Y;
                                                    str6.getClass();
                                                    bArrD2 = wl1.d(str6);
                                                } else {
                                                    bArrD2 = null;
                                                }
                                                Uri uriH4 = wb6.h(str3, am1Var2.R);
                                                boolean z14 = z7;
                                                long j16 = am1Var2.Z;
                                                long j17 = am1Var2.a0;
                                                r26.i(uriH4, "The uri must be set.");
                                                in0 in0Var4 = new in0(uriH4, 1, null, map, j16, j17, null, 0);
                                                if (bArr2 != null) {
                                                    bArrD2.getClass();
                                                    x8Var2 = new x8(bn0Var, bArr2, bArrD2);
                                                } else {
                                                    x8Var2 = bn0Var;
                                                }
                                                z4 = z14;
                                                bn0Var2 = x8Var2;
                                                in0Var = in0Var4;
                                            } else {
                                                in0Var = null;
                                                bn0Var2 = null;
                                                z4 = false;
                                            }
                                            long j18 = j9 + j2;
                                            long j19 = j18 + j13;
                                            i3 = dm1Var2.j + bm1Var.U;
                                            if (wl1Var3 != null) {
                                                in0Var2 = wl1Var3.h0;
                                                if (in0Var != in0Var2 || (in0Var != null && in0Var2 != null && in0Var.a.equals(in0Var2.a) && in0Var.e == in0Var2.e)) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                if (uri.equals(wl1Var3.d0) || !wl1Var3.y0) {
                                                    z6 = false;
                                                } else {
                                                    z6 = true;
                                                }
                                                nr1Var = wl1Var3.p0;
                                                jx2Var = wl1Var3.q0;
                                                if (z5 || !z6 || wl1Var3.A0 || wl1Var3.c0 != i3) {
                                                    dyVar2 = null;
                                                } else {
                                                    dyVar2 = wl1Var3.t0;
                                                }
                                                dyVar = dyVar2;
                                            } else {
                                                nr1Var = new nr1(null);
                                                jx2Var = new jx2(10);
                                                dyVar = null;
                                            }
                                            nr1 nr1Var2 = nr1Var;
                                            jx2 jx2Var2 = jx2Var;
                                            long j20 = pl1Var.b;
                                            int i9 = pl1Var.c;
                                            boolean z15 = !z;
                                            boolean z16 = bm1Var.b0;
                                            sparseArray = (SparseArray) yb4Var.S;
                                            xb4Var = (xb4) sparseArray.get(i3);
                                            if (xb4Var == null) {
                                                xb4Var = new xb4(9223372036854775806L);
                                                sparseArray.put(i3, xb4Var);
                                            }
                                            eaVar2.T = new wl1(tl1Var, x8Var, in0Var3, mc1Var, z3, bn0Var2, in0Var, z4, uri, list3, iO, objR, j18, j19, j20, i9, z15, i3, z16, z13, xb4Var, bm1Var.W, dyVar, nr1Var2, jx2Var2, z2, c73Var);
                                        }
                                    }
                                    if (z2) {
                                    }
                                    tl1 tl1Var2 = ql1Var.a;
                                    bn0Var = ql1Var.b;
                                    mc1 mc1Var2 = ql1Var.f[i];
                                    List list4 = ql1Var.i;
                                    int iO2 = ql1Var.q.o();
                                    Object objR2 = ql1Var.q.r();
                                    boolean z17 = ql1Var.l;
                                    yb4 yb4Var2 = ql1Var.d;
                                    if (uriH2 == null) {
                                        ze1Var4.getClass();
                                        bArr = null;
                                        ze1Var2 = ze1Var4;
                                    } else {
                                        ze1Var2 = ze1Var4;
                                        bArr = (byte[]) ((ye1) ze1Var2.S).get(uriH2);
                                    }
                                    if (uriH == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((ye1) ze1Var2.S).get(uriH);
                                    }
                                    c73 c73Var2 = ql1Var.k;
                                    AtomicInteger atomicInteger3 = wl1.C0;
                                    map = Collections.EMPTY_MAP;
                                    String str7 = bm1Var.R;
                                    long j110 = bm1Var.T;
                                    Uri uriH5 = wb6.h(str3, str7);
                                    long j111 = bm1Var.Z;
                                    long j112 = bm1Var.a0;
                                    if (z) {
                                        i2 = 8;
                                    } else {
                                        i2 = 0;
                                    }
                                    r26.i(uriH5, "The uri must be set.");
                                    in0 in0Var5 = new in0(uriH5, 1, null, map, j111, j112, null, i2);
                                    if (bArr != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        String str8 = bm1Var.Y;
                                        str8.getClass();
                                        bArrD = wl1.d(str8);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        x8Var = new x8(bn0Var, bArr, bArrD);
                                    } else {
                                        x8Var = bn0Var;
                                    }
                                    am1Var2 = bm1Var.S;
                                    if (am1Var2 != null) {
                                        if (bArr2 != null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            String str9 = am1Var2.Y;
                                            str9.getClass();
                                            bArrD2 = wl1.d(str9);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriH6 = wb6.h(str3, am1Var2.R);
                                        boolean z18 = z7;
                                        long j113 = am1Var2.Z;
                                        long j114 = am1Var2.a0;
                                        r26.i(uriH6, "The uri must be set.");
                                        in0 in0Var6 = new in0(uriH6, 1, null, map, j113, j114, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            x8Var2 = new x8(bn0Var, bArr2, bArrD2);
                                        } else {
                                            x8Var2 = bn0Var;
                                        }
                                        z4 = z18;
                                        bn0Var2 = x8Var2;
                                        in0Var = in0Var6;
                                    } else {
                                        in0Var = null;
                                        bn0Var2 = null;
                                        z4 = false;
                                    }
                                    long j115 = j9 + j2;
                                    long j116 = j115 + j110;
                                    i3 = dm1Var2.j + bm1Var.U;
                                    if (wl1Var3 != null) {
                                        in0Var2 = wl1Var3.h0;
                                        if (in0Var != in0Var2) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        if (uri.equals(wl1Var3.d0)) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        nr1Var = wl1Var3.p0;
                                        jx2Var = wl1Var3.q0;
                                        if (z5) {
                                            dyVar2 = null;
                                        } else {
                                            dyVar2 = null;
                                        }
                                        dyVar = dyVar2;
                                    } else {
                                        nr1Var = new nr1(null);
                                        jx2Var = new jx2(10);
                                        dyVar = null;
                                    }
                                    nr1 nr1Var3 = nr1Var;
                                    jx2 jx2Var3 = jx2Var;
                                    long j21 = pl1Var.b;
                                    int i10 = pl1Var.c;
                                    boolean z19 = !z;
                                    boolean z110 = bm1Var.b0;
                                    sparseArray = (SparseArray) yb4Var2.S;
                                    xb4Var = (xb4) sparseArray.get(i3);
                                    if (xb4Var == null) {
                                        xb4Var = new xb4(9223372036854775806L);
                                        sparseArray.put(i3, xb4Var);
                                    }
                                    eaVar2.T = new wl1(tl1Var2, x8Var, in0Var5, mc1Var2, z3, bn0Var2, in0Var, z4, uri, list4, iO2, objR2, j115, j116, j21, i10, z19, i3, z110, z17, xb4Var, bm1Var.W, dyVar, nr1Var3, jx2Var3, z2, c73Var2);
                                }
                            }
                        } else if (!dm1Var2.o) {
                            eaVar2.U = uri;
                            ql1Var.s &= uri.equals(ql1Var.o);
                            ql1Var.o = uri;
                        } else if (z9 || st1Var.isEmpty()) {
                            eaVar2.S = true;
                        } else {
                            pl1Var = new pl1((bm1) ft4.e(st1Var), (j11 + ((long) st1Var.size())) - 1, -1);
                            z = pl1Var.d;
                            bm1Var = pl1Var.a;
                            ql1Var.s = false;
                            ql1Var.o = null;
                            SystemClock.elapsedRealtime();
                            am1Var = bm1Var.S;
                            j2 = bm1Var.V;
                            if (am1Var != null) {
                                uriH = null;
                            } else {
                                uriH = null;
                            }
                            ml1VarD = ql1Var.d(uriH, i, true);
                            eaVar2.T = ml1VarD;
                            if (ml1VarD == null) {
                                str = bm1Var.X;
                                if (str == null) {
                                    uriH2 = null;
                                } else {
                                    uriH2 = wb6.h(str3, str);
                                }
                                ml1VarD2 = ql1Var.d(uriH2, i, false);
                                eaVar2.T = ml1VarD2;
                                if (ml1VarD2 == null) {
                                    if (wl1Var3 == null) {
                                        AtomicInteger atomicInteger4 = wl1.C0;
                                    } else {
                                        if (uri.equals(wl1Var3.d0)) {
                                            long j117 = j9 + j2;
                                            if (bm1Var instanceof yl1) {
                                                if (((yl1) bm1Var).c0) {
                                                    z12 = true;
                                                } else {
                                                    z12 = true;
                                                }
                                            }
                                            if (z12) {
                                            }
                                        } else {
                                            long j118 = j9 + j2;
                                            if (bm1Var instanceof yl1) {
                                                if (((yl1) bm1Var).c0) {
                                                    z12 = true;
                                                } else {
                                                    z12 = true;
                                                }
                                            }
                                            if (z12) {
                                            }
                                        }
                                        if (z2) {
                                        }
                                        tl1 tl1Var3 = ql1Var.a;
                                        bn0Var = ql1Var.b;
                                        mc1 mc1Var3 = ql1Var.f[i];
                                        List list5 = ql1Var.i;
                                        int iO3 = ql1Var.q.o();
                                        Object objR3 = ql1Var.q.r();
                                        boolean z111 = ql1Var.l;
                                        yb4 yb4Var3 = ql1Var.d;
                                        if (uriH2 == null) {
                                            ze1Var4.getClass();
                                            bArr = null;
                                            ze1Var2 = ze1Var4;
                                        } else {
                                            ze1Var2 = ze1Var4;
                                            bArr = (byte[]) ((ye1) ze1Var2.S).get(uriH2);
                                        }
                                        if (uriH == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((ye1) ze1Var2.S).get(uriH);
                                        }
                                        c73 c73Var3 = ql1Var.k;
                                        AtomicInteger atomicInteger5 = wl1.C0;
                                        map = Collections.EMPTY_MAP;
                                        String str10 = bm1Var.R;
                                        long j119 = bm1Var.T;
                                        Uri uriH7 = wb6.h(str3, str10);
                                        long j1110 = bm1Var.Z;
                                        long j1111 = bm1Var.a0;
                                        if (z) {
                                            i2 = 8;
                                        } else {
                                            i2 = 0;
                                        }
                                        r26.i(uriH7, "The uri must be set.");
                                        in0 in0Var7 = new in0(uriH7, 1, null, map, j1110, j1111, null, i2);
                                        if (bArr != null) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            String str11 = bm1Var.Y;
                                            str11.getClass();
                                            bArrD = wl1.d(str11);
                                        } else {
                                            bArrD = null;
                                        }
                                        if (bArr != null) {
                                            bArrD.getClass();
                                            x8Var = new x8(bn0Var, bArr, bArrD);
                                        } else {
                                            x8Var = bn0Var;
                                        }
                                        am1Var2 = bm1Var.S;
                                        if (am1Var2 != null) {
                                            if (bArr2 != null) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                String str12 = am1Var2.Y;
                                                str12.getClass();
                                                bArrD2 = wl1.d(str12);
                                            } else {
                                                bArrD2 = null;
                                            }
                                            Uri uriH8 = wb6.h(str3, am1Var2.R);
                                            boolean z112 = z7;
                                            long j1112 = am1Var2.Z;
                                            long j1113 = am1Var2.a0;
                                            r26.i(uriH8, "The uri must be set.");
                                            in0 in0Var8 = new in0(uriH8, 1, null, map, j1112, j1113, null, 0);
                                            if (bArr2 != null) {
                                                bArrD2.getClass();
                                                x8Var2 = new x8(bn0Var, bArr2, bArrD2);
                                            } else {
                                                x8Var2 = bn0Var;
                                            }
                                            z4 = z112;
                                            bn0Var2 = x8Var2;
                                            in0Var = in0Var8;
                                        } else {
                                            in0Var = null;
                                            bn0Var2 = null;
                                            z4 = false;
                                        }
                                        long j1114 = j9 + j2;
                                        long j1115 = j1114 + j119;
                                        i3 = dm1Var2.j + bm1Var.U;
                                        if (wl1Var3 != null) {
                                            in0Var2 = wl1Var3.h0;
                                            if (in0Var != in0Var2) {
                                                z5 = true;
                                            } else {
                                                z5 = true;
                                            }
                                            if (uri.equals(wl1Var3.d0)) {
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                            }
                                            nr1Var = wl1Var3.p0;
                                            jx2Var = wl1Var3.q0;
                                            if (z5) {
                                                dyVar2 = null;
                                            } else {
                                                dyVar2 = null;
                                            }
                                            dyVar = dyVar2;
                                        } else {
                                            nr1Var = new nr1(null);
                                            jx2Var = new jx2(10);
                                            dyVar = null;
                                        }
                                        nr1 nr1Var4 = nr1Var;
                                        jx2 jx2Var4 = jx2Var;
                                        long j22 = pl1Var.b;
                                        int i11 = pl1Var.c;
                                        boolean z113 = !z;
                                        boolean z114 = bm1Var.b0;
                                        sparseArray = (SparseArray) yb4Var3.S;
                                        xb4Var = (xb4) sparseArray.get(i3);
                                        if (xb4Var == null) {
                                            xb4Var = new xb4(9223372036854775806L);
                                            sparseArray.put(i3, xb4Var);
                                        }
                                        eaVar2.T = new wl1(tl1Var3, x8Var, in0Var7, mc1Var3, z3, bn0Var2, in0Var, z4, uri, list5, iO3, objR3, j1114, j1115, j22, i11, z113, i3, z114, z111, xb4Var, bm1Var.W, dyVar, nr1Var4, jx2Var4, z2, c73Var3);
                                    }
                                    if (z2) {
                                    }
                                    tl1 tl1Var4 = ql1Var.a;
                                    bn0Var = ql1Var.b;
                                    mc1 mc1Var4 = ql1Var.f[i];
                                    List list6 = ql1Var.i;
                                    int iO4 = ql1Var.q.o();
                                    Object objR4 = ql1Var.q.r();
                                    boolean z115 = ql1Var.l;
                                    yb4 yb4Var4 = ql1Var.d;
                                    if (uriH2 == null) {
                                        ze1Var4.getClass();
                                        bArr = null;
                                        ze1Var2 = ze1Var4;
                                    } else {
                                        ze1Var2 = ze1Var4;
                                        bArr = (byte[]) ((ye1) ze1Var2.S).get(uriH2);
                                    }
                                    if (uriH == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((ye1) ze1Var2.S).get(uriH);
                                    }
                                    c73 c73Var4 = ql1Var.k;
                                    AtomicInteger atomicInteger6 = wl1.C0;
                                    map = Collections.EMPTY_MAP;
                                    String str13 = bm1Var.R;
                                    long j1116 = bm1Var.T;
                                    Uri uriH9 = wb6.h(str3, str13);
                                    long j1117 = bm1Var.Z;
                                    long j1118 = bm1Var.a0;
                                    if (z) {
                                        i2 = 8;
                                    } else {
                                        i2 = 0;
                                    }
                                    r26.i(uriH9, "The uri must be set.");
                                    in0 in0Var9 = new in0(uriH9, 1, null, map, j1117, j1118, null, i2);
                                    if (bArr != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        String str14 = bm1Var.Y;
                                        str14.getClass();
                                        bArrD = wl1.d(str14);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        x8Var = new x8(bn0Var, bArr, bArrD);
                                    } else {
                                        x8Var = bn0Var;
                                    }
                                    am1Var2 = bm1Var.S;
                                    if (am1Var2 != null) {
                                        if (bArr2 != null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            String str15 = am1Var2.Y;
                                            str15.getClass();
                                            bArrD2 = wl1.d(str15);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriH10 = wb6.h(str3, am1Var2.R);
                                        boolean z116 = z7;
                                        long j1119 = am1Var2.Z;
                                        long j11110 = am1Var2.a0;
                                        r26.i(uriH10, "The uri must be set.");
                                        in0 in0Var10 = new in0(uriH10, 1, null, map, j1119, j11110, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            x8Var2 = new x8(bn0Var, bArr2, bArrD2);
                                        } else {
                                            x8Var2 = bn0Var;
                                        }
                                        z4 = z116;
                                        bn0Var2 = x8Var2;
                                        in0Var = in0Var10;
                                    } else {
                                        in0Var = null;
                                        bn0Var2 = null;
                                        z4 = false;
                                    }
                                    long j11111 = j9 + j2;
                                    long j11112 = j11111 + j1116;
                                    i3 = dm1Var2.j + bm1Var.U;
                                    if (wl1Var3 != null) {
                                        in0Var2 = wl1Var3.h0;
                                        if (in0Var != in0Var2) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        if (uri.equals(wl1Var3.d0)) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        nr1Var = wl1Var3.p0;
                                        jx2Var = wl1Var3.q0;
                                        if (z5) {
                                            dyVar2 = null;
                                        } else {
                                            dyVar2 = null;
                                        }
                                        dyVar = dyVar2;
                                    } else {
                                        nr1Var = new nr1(null);
                                        jx2Var = new jx2(10);
                                        dyVar = null;
                                    }
                                    nr1 nr1Var5 = nr1Var;
                                    jx2 jx2Var5 = jx2Var;
                                    long j23 = pl1Var.b;
                                    int i12 = pl1Var.c;
                                    boolean z117 = !z;
                                    boolean z118 = bm1Var.b0;
                                    sparseArray = (SparseArray) yb4Var4.S;
                                    xb4Var = (xb4) sparseArray.get(i3);
                                    if (xb4Var == null) {
                                        xb4Var = new xb4(9223372036854775806L);
                                        sparseArray.put(i3, xb4Var);
                                    }
                                    eaVar2.T = new wl1(tl1Var4, x8Var, in0Var9, mc1Var4, z3, bn0Var2, in0Var, z4, uri, list6, iO4, objR4, j11111, j11112, j23, i12, z117, i3, z118, z115, xb4Var, bm1Var.W, dyVar, nr1Var5, jx2Var5, z2, c73Var4);
                                }
                            }
                        }
                        z8 = eaVar2.S;
                        o90Var = (o90) eaVar2.T;
                        uri2 = (Uri) eaVar2.U;
                        if (z8) {
                            this.H0 = -9223372036854775807L;
                            this.K0 = true;
                            return true;
                        }
                        if (o90Var == null) {
                            if (uri2 != null) {
                                return false;
                            }
                            ((rq0) ((xl1) this.T.S).S.U.get(uri2)).c(true);
                            return false;
                        }
                        if (o90Var instanceof wl1) {
                            wl1Var = (wl1) o90Var;
                            this.O0 = wl1Var;
                            this.w0 = wl1Var.U;
                            this.H0 = -9223372036854775807L;
                            this.e0.add(wl1Var);
                            pt1VarL = st1.l();
                            for (vm1 vm1Var2 : this.m0) {
                                pt1VarL.a(Integer.valueOf(vm1Var2.q + vm1Var2.p));
                            }
                            dj3 dj3VarF = pt1VarL.f();
                            wl1Var.u0 = this;
                            wl1Var.z0 = dj3VarF;
                            for (vm1 vm1Var3 : this.m0) {
                                vm1Var3.getClass();
                                vm1Var3.C = wl1Var.b0;
                                if (wl1Var.e0) {
                                    vm1Var3.G = true;
                                }
                            }
                        }
                        this.l0 = o90Var;
                        a62Var.f(o90Var, this, this.Z.m(o90Var.T));
                        this.b0.j(new r52(o90Var.R, o90Var.S), o90Var.T, this.S, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
                        return true;
                    }
                    ql1Var.n = new rt();
                } else {
                    eaVar2 = eaVar;
                    eaVar2.U = uri3;
                    ql1Var2.s &= uri3.equals(ql1Var2.o);
                    ql1Var2.o = uri3;
                }
                z8 = eaVar2.S;
                o90Var = (o90) eaVar2.T;
                uri2 = (Uri) eaVar2.U;
                if (z8) {
                    this.H0 = -9223372036854775807L;
                    this.K0 = true;
                    return true;
                }
                if (o90Var == null) {
                    if (uri2 != null) {
                        return false;
                    }
                    ((rq0) ((xl1) this.T.S).S.U.get(uri2)).c(true);
                    return false;
                }
                if (o90Var instanceof wl1) {
                    wl1Var = (wl1) o90Var;
                    this.O0 = wl1Var;
                    this.w0 = wl1Var.U;
                    this.H0 = -9223372036854775807L;
                    this.e0.add(wl1Var);
                    pt1VarL = st1.l();
                    while (i4 < r5) {
                        pt1VarL.a(Integer.valueOf(vm1Var2.q + vm1Var2.p));
                    }
                    dj3 dj3VarF2 = pt1VarL.f();
                    wl1Var.u0 = this;
                    wl1Var.z0 = dj3VarF2;
                    while (i5 < r4) {
                        vm1Var3.getClass();
                        vm1Var3.C = wl1Var.b0;
                        if (wl1Var.e0) {
                            vm1Var3.G = true;
                        }
                    }
                }
                this.l0 = o90Var;
                a62Var.f(o90Var, this, this.Z.m(o90Var.T));
                this.b0.j(new r52(o90Var.R, o90Var.S), o90Var.T, this.S, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.zr3
    public final long q() {
        long j;
        ArrayList arrayList = this.e0;
        if (this.K0) {
            return Long.MIN_VALUE;
        }
        if (x()) {
            return this.H0;
        }
        long jMax = this.G0;
        wl1 wl1VarV = v();
        if (!wl1VarV.y0) {
            wl1VarV = arrayList.size() > 1 ? (wl1) t00.h(2, arrayList) : null;
        }
        if (wl1VarV != null) {
            jMax = Math.max(jMax, wl1VarV.Y);
        }
        if (this.t0) {
            for (vm1 vm1Var : this.m0) {
                synchronized (vm1Var) {
                    j = vm1Var.v;
                }
                jMax = Math.max(jMax, j);
            }
        }
        return jMax;
    }

    @Override // defpackage.w71
    public final void r() {
        this.L0 = true;
        this.i0.post(this.h0);
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        a62 a62Var = this.a0;
        if (a62Var.c() || x()) {
            return;
        }
        boolean zD = a62Var.d();
        ql1 ql1Var = this.U;
        List list = this.f0;
        if (zD) {
            this.l0.getClass();
            if (ql1Var.n != null ? false : ql1Var.q.f(j, this.l0, list)) {
                a62Var.b();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && ql1Var.b((wl1) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            u(size);
        }
        int size2 = (ql1Var.n != null || ql1Var.q.length() < 2) ? list.size() : ql1Var.q.k(j, list);
        if (size2 < this.e0.size()) {
            u(size2);
        }
    }

    public final void u(int i) {
        ArrayList arrayList;
        r26.g(!this.a0.d());
        int i2 = i;
        loop0: while (true) {
            arrayList = this.e0;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            }
            int i3 = i2;
            while (true) {
                if (i3 >= arrayList.size()) {
                    wl1 wl1Var = (wl1) arrayList.get(i2);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= this.m0.length) {
                            break loop0;
                        }
                        if (this.m0[i4].m() > wl1Var.e(i4)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                } else if (((wl1) arrayList.get(i3)).e0) {
                    break;
                } else {
                    i3++;
                }
            }
            i2++;
        }
        if (i2 == -1) {
            return;
        }
        long j = v().Y;
        wl1 wl1Var2 = (wl1) arrayList.get(i2);
        lw4.V(arrayList, i2, arrayList.size());
        for (int i5 = 0; i5 < this.m0.length; i5++) {
            this.m0[i5].i(wl1Var2.e(i5));
        }
        if (arrayList.isEmpty()) {
            this.H0 = this.G0;
        } else {
            ((wl1) ft4.e(arrayList)).A0 = true;
        }
        this.K0 = false;
        int i6 = this.r0;
        long j2 = wl1Var2.X;
        fj2 fj2Var = this.b0;
        fj2Var.getClass();
        fj2Var.l(new xc2(1, i6, null, 3, null, lw4.e0(j2), lw4.e0(j)));
    }

    public final wl1 v() {
        return (wl1) t00.h(1, this.e0);
    }

    public final boolean x() {
        return this.H0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y() {
        int i;
        if (!this.y0 && this.B0 == null && this.t0) {
            int i2 = 0;
            for (vm1 vm1Var : this.m0) {
                if (vm1Var.p() == null) {
                    return;
                }
            }
            bj4 bj4Var = this.z0;
            if (bj4Var != null) {
                int i3 = bj4Var.a;
                int[] iArr = new int[i3];
                this.B0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        vm1[] vm1VarArr = this.m0;
                        if (i5 >= vm1VarArr.length) {
                            break;
                        }
                        mc1 mc1VarP = vm1VarArr[i5].p();
                        r26.h(mc1VarP);
                        mc1 mc1Var = this.z0.a(i4).d[0];
                        String str = mc1VarP.m;
                        String str2 = mc1Var.m;
                        int iH = nl2.h(str);
                        if (iH != 3) {
                            if (iH == nl2.h(str2)) {
                                this.B0[i4] = i5;
                                break;
                            }
                            i5++;
                        } else {
                            if (lw4.a(str, str2) && (!("application/cea-608".equals(str) || "application/cea-708".equals(str)) || mc1VarP.F == mc1Var.F)) {
                                this.B0[i4] = i5;
                                break;
                                break;
                            }
                            i5++;
                        }
                    }
                }
                ArrayList arrayList = this.j0;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((sm1) obj).b();
                }
                return;
            }
            int length = this.m0.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                mc1 mc1VarP2 = this.m0[i6].p();
                r26.h(mc1VarP2);
                String str3 = mc1VarP2.m;
                if (nl2.m(str3)) {
                    i9 = 2;
                } else if (!nl2.j(str3)) {
                    i9 = nl2.l(str3) ? 3 : -2;
                }
                if (w(i9) > w(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            aj4 aj4Var = this.U.h;
            int i10 = aj4Var.a;
            this.C0 = -1;
            this.B0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.B0[i11] = i11;
            }
            aj4[] aj4VarArr = new aj4[length];
            int i12 = 0;
            while (i12 < length) {
                mc1 mc1VarP3 = this.m0[i12].p();
                r26.h(mc1VarP3);
                String str4 = this.R;
                mc1 mc1Var2 = this.W;
                if (i12 == i7) {
                    mc1[] mc1VarArr = new mc1[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        mc1 mc1VarD = aj4Var.d[i13];
                        if (i8 == 1 && mc1Var2 != null) {
                            mc1VarD = mc1VarD.d(mc1Var2);
                        }
                        mc1VarArr[i13] = i10 == 1 ? mc1VarP3.d(mc1VarD) : s(mc1VarD, mc1VarP3, true);
                    }
                    aj4VarArr[i12] = new aj4(str4, mc1VarArr);
                    this.C0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !nl2.j(mc1VarP3.m)) {
                        mc1Var2 = null;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(":muxed:");
                    sb.append(i12 < i7 ? i12 : i12 - 1);
                    i = 0;
                    aj4VarArr[i12] = new aj4(sb.toString(), s(mc1Var2, mc1VarP3, false));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.z0 = l(aj4VarArr);
            r26.g(this.A0 == null ? 1 : i14);
            this.A0 = Collections.EMPTY_SET;
            this.u0 = true;
            this.T.D();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [vm1[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [vm1[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dj4] */
    /* JADX WARN: Type inference failed for: r5v4, types: [mo3, vm1] */
    /* JADX WARN: Type inference failed for: r5v6, types: [sv0] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // defpackage.w71
    public final dj4 z(int i, int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        Set set = P0;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.o0;
        SparseIntArray sparseIntArray = this.p0;
        ?? vm1Var = 0;
        vm1Var = 0;
        if (zContains) {
            r26.c(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.n0[i3] = i;
                }
                vm1Var = this.n0[i3] == i ? this.m0[i3] : k(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.m0;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.n0[i4] == i) {
                    vm1Var = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (vm1Var == 0) {
            if (this.L0) {
                return k(i, i2);
            }
            int length = this.m0.length;
            boolean z = i2 == 1 || i2 == 2;
            vm1Var = new vm1(this.V, this.X, this.Y, this.k0);
            vm1Var.t = this.G0;
            if (z) {
                vm1Var.I = this.N0;
                vm1Var.z = true;
            }
            long j = this.M0;
            if (vm1Var.F != j) {
                vm1Var.F = j;
                vm1Var.z = true;
            }
            wl1 wl1Var = this.O0;
            if (wl1Var != null) {
                vm1Var.C = wl1Var.b0;
            }
            vm1Var.f = this;
            int i5 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.n0, i5);
            this.n0 = iArrCopyOf;
            iArrCopyOf[length] = i;
            vm1[] vm1VarArr = this.m0;
            int i6 = lw4.a;
            ?? CopyOf = Arrays.copyOf(vm1VarArr, vm1VarArr.length + 1);
            CopyOf[vm1VarArr.length] = vm1Var;
            this.m0 = (vm1[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.F0, i5);
            this.F0 = zArrCopyOf;
            zArrCopyOf[length] = z;
            this.D0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (w(i2) > w(this.r0)) {
                this.s0 = length;
                this.r0 = i2;
            }
            this.E0 = Arrays.copyOf(this.E0, i5);
        }
        if (i2 != 5) {
            return vm1Var;
        }
        if (this.q0 == null) {
            this.q0 = new um1(vm1Var, this.c0);
        }
        return this.q0;
    }

    @Override // defpackage.w71
    public final void A(vq3 vq3Var) {
    }
}
