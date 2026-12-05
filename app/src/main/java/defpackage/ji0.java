package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ji0 extends ii0 {
    public int A0;
    public q70[] B0;
    public q70[] C0;
    public int D0;
    public boolean E0;
    public boolean F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public WeakReference J0;
    public final HashSet K0;
    public final ht L0;
    public ArrayList q0 = new ArrayList();
    public final ah2 r0;
    public final st0 s0;
    public int t0;
    public yc3 u0;
    public boolean v0;
    public final p32 w0;
    public int x0;
    public int y0;
    public int z0;

    public ji0() {
        ah2 ah2Var = new ah2();
        ah2Var.T = new ArrayList();
        ah2Var.R = new ht();
        ah2Var.S = this;
        this.r0 = ah2Var;
        st0 st0Var = new st0();
        st0Var.b = true;
        st0Var.c = true;
        st0Var.e = new ArrayList();
        new ArrayList();
        st0Var.f = null;
        st0Var.g = new ht();
        st0Var.h = new ArrayList();
        st0Var.a = this;
        st0Var.d = this;
        this.s0 = st0Var;
        this.u0 = null;
        this.v0 = false;
        this.w0 = new p32();
        this.z0 = 0;
        this.A0 = 0;
        this.B0 = new q70[4];
        this.C0 = new q70[4];
        this.D0 = 257;
        this.E0 = false;
        this.F0 = false;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = new HashSet();
        this.L0 = new ht();
    }

    public static void V(ii0 ii0Var, yc3 yc3Var, ht htVar) {
        int i;
        int i2;
        if (yc3Var == null) {
            return;
        }
        int i3 = ii0Var.g0;
        int[] iArr = ii0Var.t;
        if (i3 == 8 || (ii0Var instanceof fj1) || (ii0Var instanceof lr)) {
            htVar.e = 0;
            htVar.f = 0;
            return;
        }
        int[] iArr2 = ii0Var.p0;
        htVar.a = iArr2[0];
        htVar.b = iArr2[1];
        htVar.c = ii0Var.q();
        htVar.d = ii0Var.k();
        htVar.i = false;
        htVar.j = 0;
        boolean z = htVar.a == 3;
        boolean z2 = htVar.b == 3;
        boolean z3 = z && ii0Var.W > 0.0f;
        boolean z4 = z2 && ii0Var.W > 0.0f;
        if (z && ii0Var.t(0) && ii0Var.r == 0 && !z3) {
            htVar.a = 2;
            if (z2 && ii0Var.s == 0) {
                htVar.a = 1;
            }
            z = false;
        }
        if (z2 && ii0Var.t(1) && ii0Var.s == 0 && !z4) {
            htVar.b = 2;
            if (z && ii0Var.r == 0) {
                htVar.b = 1;
            }
            z2 = false;
        }
        if (ii0Var.A()) {
            htVar.a = 1;
            z = false;
        }
        if (ii0Var.B()) {
            htVar.b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                htVar.a = 1;
            } else if (!z2) {
                if (htVar.b == 1) {
                    i2 = htVar.d;
                } else {
                    htVar.a = 2;
                    yc3Var.d(ii0Var, htVar);
                    i2 = htVar.f;
                }
                htVar.a = 1;
                htVar.c = (int) (ii0Var.W * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                htVar.b = 1;
            } else if (!z) {
                if (htVar.a == 1) {
                    i = htVar.c;
                } else {
                    htVar.b = 2;
                    yc3Var.d(ii0Var, htVar);
                    i = htVar.e;
                }
                htVar.b = 1;
                if (ii0Var.X == -1) {
                    htVar.d = (int) (i / ii0Var.W);
                } else {
                    htVar.d = (int) (ii0Var.W * i);
                }
            }
        }
        yc3Var.d(ii0Var, htVar);
        ii0Var.O(htVar.e);
        ii0Var.L(htVar.f);
        ii0Var.E = htVar.h;
        ii0Var.I(htVar.g);
        htVar.j = 0;
    }

    @Override // defpackage.ii0
    public final void C() {
        this.w0.t();
        this.x0 = 0;
        this.y0 = 0;
        this.q0.clear();
        super.C();
    }

    @Override // defpackage.ii0
    public final void F(ah2 ah2Var) {
        super.F(ah2Var);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((ii0) this.q0.get(i)).F(ah2Var);
        }
    }

    @Override // defpackage.ii0
    public final void P(boolean z, boolean z2) {
        super.P(z, z2);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((ii0) this.q0.get(i)).P(z, z2);
        }
    }

    public final void R(ii0 ii0Var, int i) {
        if (i == 0) {
            int i2 = this.z0 + 1;
            q70[] q70VarArr = this.C0;
            if (i2 >= q70VarArr.length) {
                this.C0 = (q70[]) Arrays.copyOf(q70VarArr, q70VarArr.length * 2);
            }
            q70[] q70VarArr2 = this.C0;
            int i3 = this.z0;
            q70VarArr2[i3] = new q70(ii0Var, 0, this.v0);
            this.z0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.A0 + 1;
            q70[] q70VarArr3 = this.B0;
            if (i4 >= q70VarArr3.length) {
                this.B0 = (q70[]) Arrays.copyOf(q70VarArr3, q70VarArr3.length * 2);
            }
            q70[] q70VarArr4 = this.B0;
            int i5 = this.A0;
            q70VarArr4[i5] = new q70(ii0Var, 1, this.v0);
            this.A0 = i5 + 1;
        }
    }

    public final void S(p32 p32Var) {
        ji0 ji0Var;
        p32 p32Var2;
        boolean zW = W(64);
        b(p32Var, zW);
        int size = this.q0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ii0 ii0Var = (ii0) this.q0.get(i);
            boolean[] zArr = ii0Var.S;
            zArr[0] = false;
            zArr[1] = false;
            if (ii0Var instanceof lr) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                ii0 ii0Var2 = (ii0) this.q0.get(i2);
                if (ii0Var2 instanceof lr) {
                    lr lrVar = (lr) ii0Var2;
                    for (int i3 = 0; i3 < lrVar.r0; i3++) {
                        ii0 ii0Var3 = lrVar.q0[i3];
                        if (lrVar.t0 || ii0Var3.c()) {
                            int i4 = lrVar.s0;
                            if (i4 == 0 || i4 == 1) {
                                ii0Var3.S[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                ii0Var3.S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.K0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            ii0 ii0Var4 = (ii0) this.q0.get(i5);
            ii0Var4.getClass();
            boolean z2 = ii0Var4 instanceof kb1;
            if (z2 || (ii0Var4 instanceof fj1)) {
                if (z2) {
                    hashSet.add(ii0Var4);
                } else {
                    ii0Var4.b(p32Var, zW);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                kb1 kb1Var = (kb1) ((ii0) it.next());
                for (int i6 = 0; i6 < kb1Var.r0; i6++) {
                    if (hashSet.contains(kb1Var.q0[i6])) {
                        kb1Var.b(p32Var, zW);
                        hashSet.remove(kb1Var);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((ii0) it2.next()).b(p32Var, zW);
                }
                hashSet.clear();
            }
        }
        if (p32.q) {
            HashSet<ii0> hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                ii0 ii0Var5 = (ii0) this.q0.get(i7);
                ii0Var5.getClass();
                if (!(ii0Var5 instanceof kb1) && !(ii0Var5 instanceof fj1)) {
                    hashSet2.add(ii0Var5);
                }
            }
            ji0Var = this;
            p32Var2 = p32Var;
            ji0Var.a(this, p32Var2, hashSet2, this.p0[0] == 2 ? 0 : 1, false);
            for (ii0 ii0Var6 : hashSet2) {
                lj5.a(this, p32Var2, ii0Var6);
                ii0Var6.b(p32Var2, zW);
            }
        } else {
            ji0Var = this;
            p32Var2 = p32Var;
            for (int i8 = 0; i8 < size; i8++) {
                ii0 ii0Var7 = (ii0) ji0Var.q0.get(i8);
                if (ii0Var7 instanceof ji0) {
                    int[] iArr = ii0Var7.p0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        ii0Var7.M(1);
                    }
                    if (i10 == 2) {
                        ii0Var7.N(1);
                    }
                    ii0Var7.b(p32Var2, zW);
                    if (i9 == 2) {
                        ii0Var7.M(i9);
                    }
                    if (i10 == 2) {
                        ii0Var7.N(i10);
                    }
                } else {
                    lj5.a(this, p32Var2, ii0Var7);
                    if (!(ii0Var7 instanceof kb1) && !(ii0Var7 instanceof fj1)) {
                        ii0Var7.b(p32Var2, zW);
                    }
                }
            }
        }
        if (ji0Var.z0 > 0) {
            bs3.a(this, p32Var2, null, 0);
        }
        if (ji0Var.A0 > 0) {
            bs3.a(this, p32Var2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[PHI: r16
  0x00a4: PHI (r16v3 int) = (r16v0 int), (r16v4 int) binds: [B:32:0x00a1, B:27:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean T(int i, boolean z) {
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        st0 st0Var = this.s0;
        ArrayList arrayList = st0Var.e;
        ji0 ji0Var = st0Var.a;
        int iJ = ji0Var.j(0);
        int[] iArr = ji0Var.p0;
        int iJ2 = ji0Var.j(1);
        int iR = ji0Var.r();
        int iS = ji0Var.s();
        if (z && (iJ == 2 || iJ2 == 2)) {
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z3 = z;
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                p45 p45Var = (p45) obj;
                if (p45Var.f == i && !p45Var.k()) {
                    z3 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z3 && iJ == 2) {
                    ji0Var.M(1);
                    ji0Var.O(st0Var.d(ji0Var, 0));
                    ji0Var.d.e.d(ji0Var.q());
                }
            } else if (z3 && iJ2 == 2) {
                ji0Var.N(1);
                ji0Var.L(st0Var.d(ji0Var, 1));
                ji0Var.e.e.d(ji0Var.k());
            }
        }
        if (i == 0) {
            i2 = 0;
            int i5 = iArr[0];
            if (i5 == 1 || i5 == 4) {
                int iQ = ji0Var.q() + iR;
                ji0Var.d.i.d(iQ);
                ji0Var.d.e.d(iQ - iR);
                i3 = 1;
            } else {
                i3 = i2;
            }
        } else {
            i2 = 0;
            int i6 = iArr[1];
            if (i6 == 1 || i6 == 4) {
                int iK = ji0Var.k() + iS;
                ji0Var.e.i.d(iK);
                ji0Var.e.e.d(iK - iS);
                i3 = 1;
            } else {
                i3 = i2;
            }
        }
        st0Var.g();
        int size2 = arrayList.size();
        int i7 = i2;
        while (i7 < size2) {
            Object obj2 = arrayList.get(i7);
            i7++;
            p45 p45Var2 = (p45) obj2;
            if (p45Var2.f == i && (p45Var2.b != ji0Var || p45Var2.g)) {
                p45Var2.e();
            }
        }
        int size3 = arrayList.size();
        int i8 = i2;
        while (i8 < size3) {
            Object obj3 = arrayList.get(i8);
            i8++;
            p45 p45Var3 = (p45) obj3;
            if (p45Var3.f == i && (i3 != 0 || p45Var3.b != ji0Var)) {
                if (!p45Var3.h.j || !p45Var3.i.j || (!(p45Var3 instanceof r70) && !p45Var3.e.j)) {
                    z2 = i2;
                    ji0Var.M(iJ);
                    ji0Var.N(iJ2);
                    return z2;
                }
            }
        }
        z2 = 1;
        ji0Var.M(iJ);
        ji0Var.N(iJ2);
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:339:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:341:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:349:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:350:0x0602  */
    /* JADX WARN: Code duplicated, block: B:356:0x0616  */
    /* JADX WARN: Code duplicated, block: B:362:0x062f  */
    /* JADX WARN: Code duplicated, block: B:365:0x0635  */
    /* JADX WARN: Code duplicated, block: B:367:0x063d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:370:0x064b  */
    /* JADX WARN: Code duplicated, block: B:376:0x065b  */
    /* JADX WARN: Code duplicated, block: B:380:0x0666  */
    /* JADX WARN: Code duplicated, block: B:383:0x0671 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:385:0x0677  */
    /* JADX WARN: Code duplicated, block: B:388:0x067f  */
    /* JADX WARN: Code duplicated, block: B:392:0x0686  */
    /* JADX WARN: Code duplicated, block: B:395:0x0690  */
    /* JADX WARN: Code duplicated, block: B:397:0x069c  */
    /* JADX WARN: Code duplicated, block: B:401:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:404:0x06bf A[Catch: Exception -> 0x06cd, LOOP:12: B:403:0x06bd->B:404:0x06bf, LOOP_END, TryCatch #3 {Exception -> 0x06cd, blocks: (B:402:0x06b1, B:404:0x06bf, B:407:0x06d6), top: B:538:0x06b1 }] */
    /* JADX WARN: Code duplicated, block: B:412:0x06e3 A[Catch: Exception -> 0x070c, TRY_LEAVE, TryCatch #4 {Exception -> 0x070c, blocks: (B:410:0x06dd, B:412:0x06e3), top: B:540:0x06dd }] */
    /* JADX WARN: Code duplicated, block: B:428:0x0710  */
    /* JADX WARN: Code duplicated, block: B:431:0x0718 A[Catch: Exception -> 0x0700, TryCatch #0 {Exception -> 0x0700, blocks: (B:417:0x06f9, B:429:0x0714, B:431:0x0718, B:433:0x071e, B:434:0x0738, B:436:0x073c, B:438:0x0742, B:442:0x0758, B:445:0x0763, B:447:0x0767, B:449:0x076d), top: B:532:0x06f9 }] */
    /* JADX WARN: Code duplicated, block: B:436:0x073c A[Catch: Exception -> 0x0700, TryCatch #0 {Exception -> 0x0700, blocks: (B:417:0x06f9, B:429:0x0714, B:431:0x0718, B:433:0x071e, B:434:0x0738, B:436:0x073c, B:438:0x0742, B:442:0x0758, B:445:0x0763, B:447:0x0767, B:449:0x076d), top: B:532:0x06f9 }] */
    /* JADX WARN: Code duplicated, block: B:447:0x0767 A[Catch: Exception -> 0x0700, TryCatch #0 {Exception -> 0x0700, blocks: (B:417:0x06f9, B:429:0x0714, B:431:0x0718, B:433:0x071e, B:434:0x0738, B:436:0x073c, B:438:0x0742, B:442:0x0758, B:445:0x0763, B:447:0x0767, B:449:0x076d), top: B:532:0x06f9 }] */
    /* JADX WARN: Code duplicated, block: B:461:0x0792  */
    /* JADX WARN: Code duplicated, block: B:469:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:471:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:473:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:475:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:478:0x0800  */
    /* JADX WARN: Code duplicated, block: B:480:0x0809 A[LOOP:15: B:479:0x0807->B:480:0x0809, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:484:0x081d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:489:0x082a A[LOOP:14: B:488:0x0828->B:489:0x082a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:492:0x085e  */
    /* JADX WARN: Code duplicated, block: B:494:0x0864  */
    /* JADX WARN: Code duplicated, block: B:496:0x0871  */
    /* JADX WARN: Code duplicated, block: B:501:0x0892  */
    /* JADX WARN: Code duplicated, block: B:502:0x089f  */
    /* JADX WARN: Code duplicated, block: B:505:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:506:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:508:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:510:0x08c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:513:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:516:0x08dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:522:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:524:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:525:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:529:0x090b  */
    /* JADX WARN: Code duplicated, block: B:540:0x06dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x06a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r32v0, types: [ii0, ji0] */
    /* JADX WARN: Type inference failed for: r4v55, types: [int] */
    /* JADX WARN: Type inference failed for: r5v57, types: [int] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v74, types: [int] */
    /* JADX WARN: Type inference failed for: r7v22, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [boolean] */
    public final void U() {
        ?? r22;
        int i;
        int i2;
        int i3;
        int i4;
        oh0 oh0Var;
        oh0 oh0Var2;
        int i5;
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        int i6;
        int i7;
        boolean zW;
        ?? r12;
        int i8;
        boolean z4;
        boolean z5;
        int i9;
        oh0 oh0Var3;
        boolean z6;
        boolean z7;
        boolean[] zArr;
        boolean[] zArr2;
        int i10;
        boolean z8;
        int iMax;
        ?? r8;
        ?? r18;
        boolean z9;
        int iMax2;
        ?? r0;
        boolean z10;
        boolean z11;
        ?? r1;
        boolean z12;
        ?? r2;
        boolean z13;
        boolean z14;
        ?? r3;
        int i11;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        boolean zW2;
        int size;
        int i12;
        boolean z15;
        ii0 ii0Var;
        boolean z16;
        int i13;
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        oh0 oh0Var4;
        ii0 ii0Var2;
        int i14;
        int i15;
        int i16;
        int i17;
        char c2;
        o45 o45Var;
        o45 o45Var2;
        int i18;
        int iQ;
        int i19;
        int iK;
        int size2;
        int i20;
        int i21;
        o45 o45Var3;
        int iB;
        int iB2;
        o45 o45Var4;
        o45 o45Var5;
        int i22;
        boolean z17;
        this.Y = 0;
        this.Z = 0;
        this.E0 = false;
        this.F0 = false;
        int size3 = this.q0.size();
        int iMax7 = Math.max(0, q());
        int iMax8 = Math.max(0, k());
        int[] iArr = this.p0;
        int i23 = iArr[1];
        int i24 = iArr[0];
        int i25 = this.t0;
        oh0 oh0Var5 = this.J;
        oh0 oh0Var6 = this.I;
        if (i25 == 0 && lj5.b(this.D0, 1)) {
            yc3 yc3Var = this.u0;
            int i26 = iArr[0];
            int i27 = iArr[1];
            E();
            ArrayList arrayList = this.q0;
            int size4 = arrayList.size();
            for (int i28 = 0; i28 < size4; i28++) {
                ((ii0) arrayList.get(i28)).E();
            }
            boolean z18 = this.v0;
            if (i26 == 1) {
                J(0, q());
            } else {
                oh0Var6.l(0);
                this.Y = 0;
            }
            int i29 = 0;
            boolean z19 = false;
            boolean z20 = false;
            while (i29 < size4) {
                int[] iArr2 = iArr;
                ii0 ii0Var3 = (ii0) arrayList.get(i29);
                int i30 = i29;
                if (ii0Var3 instanceof fj1) {
                    fj1 fj1Var = (fj1) ii0Var3;
                    z17 = z19;
                    if (fj1Var.u0 == 1) {
                        int i31 = fj1Var.r0;
                        if (i31 != -1) {
                            fj1Var.R(i31);
                        } else if (fj1Var.s0 != -1 && A()) {
                            fj1Var.R(q() - fj1Var.s0);
                        } else if (A()) {
                            fj1Var.R((int) ((fj1Var.q0 * q()) + 0.5f));
                        }
                        z17 = true;
                    }
                } else {
                    z17 = z19;
                    if ((ii0Var3 instanceof lr) && ((lr) ii0Var3).U() == 0) {
                        z19 = z17;
                        z20 = true;
                    }
                    i29 = i30 + 1;
                    iArr = iArr2;
                }
                z19 = z17;
                i29 = i30 + 1;
                iArr = iArr2;
            }
            r22 = iArr;
            if (z19) {
                for (int i32 = 0; i32 < size4; i32 = i22 + 1) {
                    ii0 ii0Var4 = (ii0) arrayList.get(i32);
                    if (ii0Var4 instanceof fj1) {
                        fj1 fj1Var2 = (fj1) ii0Var4;
                        i22 = i32;
                        if (fj1Var2.u0 == 1) {
                            qw4.c(0, fj1Var2, yc3Var, z18);
                        }
                    } else {
                        i22 = i32;
                    }
                }
            }
            qw4.c(0, this, yc3Var, z18);
            if (z20) {
                for (int i33 = 0; i33 < size4; i33++) {
                    ii0 ii0Var5 = (ii0) arrayList.get(i33);
                    if (ii0Var5 instanceof lr) {
                        lr lrVar = (lr) ii0Var5;
                        if (lrVar.U() == 0 && lrVar.T()) {
                            qw4.c(1, lrVar, yc3Var, z18);
                        }
                    }
                }
            }
            if (i27 == 1) {
                K(0, k());
            } else {
                oh0Var5.l(0);
                this.Z = 0;
            }
            int i34 = 0;
            boolean z21 = false;
            boolean z22 = false;
            while (i34 < size4) {
                ii0 ii0Var6 = (ii0) arrayList.get(i34);
                int i35 = i34;
                if (ii0Var6 instanceof fj1) {
                    fj1 fj1Var3 = (fj1) ii0Var6;
                    if (fj1Var3.u0 == 0) {
                        int i36 = fj1Var3.r0;
                        if (i36 != -1) {
                            fj1Var3.R(i36);
                        } else if (fj1Var3.s0 != -1 && B()) {
                            fj1Var3.R(k() - fj1Var3.s0);
                        } else if (B()) {
                            fj1Var3.R((int) ((fj1Var3.q0 * k()) + 0.5f));
                        }
                        z21 = true;
                    }
                } else if ((ii0Var6 instanceof lr) && ((lr) ii0Var6).U() == 1) {
                    z22 = true;
                }
                i34 = i35 + 1;
            }
            if (z21) {
                for (int i37 = 0; i37 < size4; i37++) {
                    ii0 ii0Var7 = (ii0) arrayList.get(i37);
                    if (ii0Var7 instanceof fj1) {
                        fj1 fj1Var4 = (fj1) ii0Var7;
                        if (fj1Var4.u0 == 0) {
                            qw4.m(1, fj1Var4, yc3Var);
                        }
                    }
                }
            }
            qw4.m(0, this, yc3Var);
            if (z22) {
                for (int i38 = 0; i38 < size4; i38++) {
                    ii0 ii0Var8 = (ii0) arrayList.get(i38);
                    if (ii0Var8 instanceof lr) {
                        lr lrVar2 = (lr) ii0Var8;
                        if (lrVar2.U() == 1 && lrVar2.T()) {
                            qw4.m(1, lrVar2, yc3Var);
                        }
                    }
                }
            }
            for (int i39 = 0; i39 < size4; i39++) {
                ii0 ii0Var9 = (ii0) arrayList.get(i39);
                if (ii0Var9.z() && qw4.a(ii0Var9)) {
                    V(ii0Var9, yc3Var, qw4.a);
                    if (!(ii0Var9 instanceof fj1)) {
                        qw4.c(0, ii0Var9, yc3Var, z18);
                        qw4.m(0, ii0Var9, yc3Var);
                    } else if (((fj1) ii0Var9).u0 == 0) {
                        qw4.m(0, ii0Var9, yc3Var);
                    } else {
                        qw4.c(0, ii0Var9, yc3Var, z18);
                    }
                }
            }
            for (int i40 = 0; i40 < size3; i40++) {
                ii0 ii0Var10 = (ii0) this.q0.get(i40);
                if (ii0Var10.z() && !(ii0Var10 instanceof fj1) && !(ii0Var10 instanceof lr) && !(ii0Var10 instanceof kb1) && !ii0Var10.F) {
                    int iJ = ii0Var10.j(0);
                    int iJ2 = ii0Var10.j(1);
                    if (iJ != 3 || ii0Var10.r == 1 || iJ2 != 3 || ii0Var10.s == 1) {
                        V(ii0Var10, this.u0, new ht());
                    }
                }
            }
        } else {
            r22 = iArr;
        }
        p32 p32Var = this.w0;
        if (size3 <= 2 || !((i24 == 2 || i23 == 2) && lj5.b(this.D0, 1024))) {
            i = size3;
            i2 = iMax8;
            i3 = i23;
            i4 = i24;
            oh0Var = oh0Var5;
            oh0Var2 = oh0Var6;
            i5 = iMax7;
        } else {
            yc3 yc3Var2 = this.u0;
            ArrayList arrayList2 = this.q0;
            int size5 = arrayList2.size();
            int i41 = 0;
            while (true) {
                if (i41 < size5) {
                    ii0 ii0Var11 = (ii0) arrayList2.get(i41);
                    ?? r5 = r22[0];
                    ?? r6 = r22[1];
                    int i42 = i41;
                    int[] iArr3 = ii0Var11.p0;
                    oh0Var2 = oh0Var6;
                    if (pc6.b(r5, r6, iArr3[0], iArr3[1]) && !(ii0Var11 instanceof kb1)) {
                        i41 = i42 + 1;
                        oh0Var6 = oh0Var2;
                    } else {
                        i14 = iMax7;
                        i = size3;
                        i15 = iMax8;
                        i16 = i23;
                        i17 = i24;
                        oh0Var = oh0Var5;
                    }
                } else {
                    oh0Var2 = oh0Var6;
                    i = size3;
                    oh0Var = oh0Var5;
                    int i43 = 0;
                    ArrayList arrayList3 = null;
                    ArrayList arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i43 < size5) {
                        int i44 = i43;
                        ii0 ii0Var12 = (ii0) arrayList2.get(i43);
                        int i45 = iMax8;
                        ?? r4 = r22[0];
                        int i46 = i23;
                        ?? r7 = r22[1];
                        int i47 = iMax7;
                        int[] iArr4 = ii0Var12.p0;
                        int i48 = i24;
                        if (!pc6.b(r4, r7, iArr4[0], iArr4[1])) {
                            V(ii0Var12, yc3Var2, this.L0);
                        }
                        boolean z23 = ii0Var12 instanceof fj1;
                        if (z23) {
                            fj1 fj1Var5 = (fj1) ii0Var12;
                            if (fj1Var5.u0 == 0) {
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(fj1Var5);
                            }
                            if (fj1Var5.u0 == 1) {
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(fj1Var5);
                            }
                        }
                        if (ii0Var12 instanceof xk1) {
                            if (ii0Var12 instanceof lr) {
                                lr lrVar3 = (lr) ii0Var12;
                                if (lrVar3.U() == 0) {
                                    if (arrayList5 == null) {
                                        arrayList5 = new ArrayList();
                                    }
                                    arrayList5.add(lrVar3);
                                }
                                if (lrVar3.U() == 1) {
                                    if (arrayList8 == null) {
                                        arrayList8 = new ArrayList();
                                    }
                                    arrayList8.add(lrVar3);
                                }
                            } else {
                                xk1 xk1Var = (xk1) ii0Var12;
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(xk1Var);
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                }
                                arrayList8.add(xk1Var);
                            }
                        }
                        if (ii0Var12.I.f == null && ii0Var12.K.f == null && !z23 && !(ii0Var12 instanceof lr)) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(ii0Var12);
                        }
                        if (ii0Var12.J.f == null && ii0Var12.L.f == null && ii0Var12.M.f == null && !z23 && !(ii0Var12 instanceof lr)) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(ii0Var12);
                        }
                        i43 = i44 + 1;
                        iMax8 = i45;
                        i23 = i46;
                        iMax7 = i47;
                        i24 = i48;
                    }
                    i14 = iMax7;
                    i15 = iMax8;
                    i16 = i23;
                    i17 = i24;
                    ArrayList arrayList9 = new ArrayList();
                    if (arrayList4 != null) {
                        int size6 = arrayList4.size();
                        int i49 = 0;
                        while (i49 < size6) {
                            Object obj = arrayList4.get(i49);
                            i49++;
                            pc6.a((fj1) obj, 0, arrayList9, null);
                        }
                    }
                    if (arrayList5 != null) {
                        int size7 = arrayList5.size();
                        int i50 = 0;
                        while (i50 < size7) {
                            Object obj2 = arrayList5.get(i50);
                            i50++;
                            xk1 xk1Var2 = (xk1) obj2;
                            o45 o45VarA = pc6.a(xk1Var2, 0, arrayList9, null);
                            xk1Var2.R(0, o45VarA, arrayList9);
                            o45VarA.a(arrayList9);
                        }
                    }
                    HashSet hashSet = i(2).a;
                    if (hashSet != null) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            pc6.a(((oh0) it.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet2 = i(4).a;
                    if (hashSet2 != null) {
                        Iterator it2 = hashSet2.iterator();
                        while (it2.hasNext()) {
                            pc6.a(((oh0) it2.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet3 = i(7).a;
                    if (hashSet3 != null) {
                        Iterator it3 = hashSet3.iterator();
                        while (it3.hasNext()) {
                            pc6.a(((oh0) it3.next()).d, 0, arrayList9, null);
                        }
                    }
                    if (arrayList6 != null) {
                        int size8 = arrayList6.size();
                        int i51 = 0;
                        while (i51 < size8) {
                            Object obj3 = arrayList6.get(i51);
                            i51++;
                            pc6.a((ii0) obj3, 0, arrayList9, null);
                        }
                    }
                    if (arrayList7 != null) {
                        int size9 = arrayList7.size();
                        int i52 = 0;
                        while (i52 < size9) {
                            Object obj4 = arrayList7.get(i52);
                            i52++;
                            pc6.a((fj1) obj4, 1, arrayList9, null);
                        }
                    }
                    if (arrayList8 != null) {
                        int size10 = arrayList8.size();
                        int i53 = 0;
                        while (i53 < size10) {
                            Object obj5 = arrayList8.get(i53);
                            i53++;
                            xk1 xk1Var3 = (xk1) obj5;
                            o45 o45VarA2 = pc6.a(xk1Var3, 1, arrayList9, null);
                            xk1Var3.R(1, o45VarA2, arrayList9);
                            o45VarA2.a(arrayList9);
                        }
                    }
                    HashSet hashSet4 = i(3).a;
                    if (hashSet4 != null) {
                        Iterator it4 = hashSet4.iterator();
                        while (it4.hasNext()) {
                            pc6.a(((oh0) it4.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet5 = i(6).a;
                    if (hashSet5 != null) {
                        Iterator it5 = hashSet5.iterator();
                        while (it5.hasNext()) {
                            pc6.a(((oh0) it5.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet6 = i(5).a;
                    if (hashSet6 != null) {
                        Iterator it6 = hashSet6.iterator();
                        while (it6.hasNext()) {
                            pc6.a(((oh0) it6.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet7 = i(7).a;
                    if (hashSet7 != null) {
                        Iterator it7 = hashSet7.iterator();
                        while (it7.hasNext()) {
                            pc6.a(((oh0) it7.next()).d, 1, arrayList9, null);
                        }
                    }
                    if (arrayList3 != null) {
                        int size11 = arrayList3.size();
                        int i54 = 0;
                        while (i54 < size11) {
                            Object obj6 = arrayList3.get(i54);
                            i54++;
                            pc6.a((ii0) obj6, 1, arrayList9, null);
                        }
                    }
                    char c3 = 1;
                    int i55 = 0;
                    while (i55 < size5) {
                        ii0 ii0Var13 = (ii0) arrayList2.get(i55);
                        int[] iArr5 = ii0Var13.p0;
                        if (iArr5[0] == 3 && iArr5[c3] == 3) {
                            int i56 = ii0Var13.n0;
                            int size12 = arrayList9.size();
                            int i57 = 0;
                            while (true) {
                                if (i57 >= size12) {
                                    o45Var4 = null;
                                    break;
                                }
                                o45Var4 = (o45) arrayList9.get(i57);
                                if (i56 == o45Var4.b) {
                                    break;
                                } else {
                                    i57++;
                                }
                            }
                            int i58 = ii0Var13.o0;
                            int size13 = arrayList9.size();
                            int i59 = 0;
                            while (true) {
                                if (i59 >= size13) {
                                    o45Var5 = null;
                                    break;
                                }
                                o45Var5 = (o45) arrayList9.get(i59);
                                if (i58 == o45Var5.b) {
                                    break;
                                } else {
                                    i59++;
                                }
                            }
                            if (o45Var4 != null && o45Var5 != null) {
                                o45Var4.c(0, o45Var5);
                                o45Var5.c = 2;
                                arrayList9.remove(o45Var4);
                            }
                        }
                        i55++;
                        c3 = 1;
                    }
                    if (arrayList9.size() > 1) {
                        if (r22[0] == 2) {
                            int size14 = arrayList9.size();
                            int i60 = 0;
                            int i61 = 0;
                            o45Var = null;
                            while (i61 < size14) {
                                Object obj7 = arrayList9.get(i61);
                                i61++;
                                o45 o45Var6 = (o45) obj7;
                                if (o45Var6.c != 1 && (iB2 = o45Var6.b(p32Var, 0)) > i60) {
                                    o45Var = o45Var6;
                                    i60 = iB2;
                                }
                            }
                            c2 = 1;
                            if (o45Var != null) {
                                M(1);
                                O(i60);
                            }
                            if (r22[c2] == 2) {
                                size2 = arrayList9.size();
                                i20 = 0;
                                i21 = 0;
                                o45Var2 = null;
                                while (i21 < size2) {
                                    Object obj8 = arrayList9.get(i21);
                                    i21++;
                                    o45Var3 = (o45) obj8;
                                    if (o45Var3.c != 0 && (iB = o45Var3.b(p32Var, 1)) > i20) {
                                        o45Var2 = o45Var3;
                                        i20 = iB;
                                    }
                                }
                                if (o45Var2 != null) {
                                    N(1);
                                    L(i20);
                                } else {
                                    o45Var2 = null;
                                }
                            } else {
                                o45Var2 = null;
                            }
                            if (o45Var == null || o45Var2 != null) {
                                i4 = i17;
                                if (i4 == 2) {
                                    i18 = i14;
                                    if (i18 < q() || i18 <= 0) {
                                        iQ = q();
                                    } else {
                                        O(i18);
                                        this.E0 = true;
                                    }
                                    i3 = i16;
                                    if (i3 == 2) {
                                        i19 = i15;
                                        if (i19 < k() || i19 <= 0) {
                                            iK = k();
                                        } else {
                                            L(i19);
                                            this.F0 = true;
                                        }
                                        i2 = iK;
                                        i5 = iQ;
                                        z = true;
                                    } else {
                                        i19 = i15;
                                    }
                                    iK = i19;
                                    i2 = iK;
                                    i5 = iQ;
                                    z = true;
                                } else {
                                    i18 = i14;
                                }
                                iQ = i18;
                                i3 = i16;
                                if (i3 == 2) {
                                    i19 = i15;
                                    if (i19 < k()) {
                                    }
                                    iK = k();
                                    i2 = iK;
                                    i5 = iQ;
                                    z = true;
                                } else {
                                    i19 = i15;
                                }
                                iK = i19;
                                i2 = iK;
                                i5 = iQ;
                                z = true;
                            }
                            if (!W(64) || W(128)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            p32Var.getClass();
                            p32Var.h = false;
                            if (this.D0 == 0 && z2) {
                                c = 1;
                                p32Var.h = true;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList10 = this.q0;
                            if (r22[0] != 2 || r22[c] == 2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.z0 = 0;
                            this.A0 = 0;
                            i6 = i;
                            for (i7 = 0; i7 < i6; i7++) {
                                ii0Var2 = (ii0) this.q0.get(i7);
                                if (ii0Var2 instanceof ji0) {
                                    ((ji0) ii0Var2).U();
                                }
                            }
                            zW = W(64);
                            r12 = z;
                            i8 = 0;
                            z4 = true;
                            while (z4) {
                                i9 = i8 + 1;
                                try {
                                    p32Var.t();
                                    this.z0 = 0;
                                    this.A0 = 0;
                                    g(p32Var);
                                    for (i13 = 0; i13 < i6; i13++) {
                                        ((ii0) this.q0.get(i13)).g(p32Var);
                                    }
                                    S(p32Var);
                                    try {
                                        weakReference = this.G0;
                                        if (weakReference != null) {
                                            try {
                                                if (weakReference.get() != null) {
                                                    oh0Var3 = oh0Var;
                                                    try {
                                                        try {
                                                            z6 = z3;
                                                            try {
                                                                p32Var.f(p32Var.k((oh0) this.G0.get()), p32Var.k(oh0Var3), 0, 5);
                                                                this.G0 = null;
                                                            } catch (Exception e) {
                                                                e = e;
                                                                z16 = true;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                z7 = z16;
                                                                zArr = lj5.a;
                                                                if (z7) {
                                                                    zArr[2] = false;
                                                                    zW2 = W(64);
                                                                    Q(p32Var, zW2);
                                                                    size = this.q0.size();
                                                                    i12 = 0;
                                                                    z15 = false;
                                                                    while (i12 < size) {
                                                                        ii0Var = (ii0) this.q0.get(i12);
                                                                        ii0Var.Q(p32Var, zW2);
                                                                        boolean[] zArr3 = zArr;
                                                                        boolean z24 = zW2;
                                                                        if (ii0Var.h == -1) {
                                                                            z15 = true;
                                                                        } else {
                                                                            z15 = true;
                                                                        }
                                                                        i12++;
                                                                        zArr = zArr3;
                                                                        zW2 = z24;
                                                                        z15 = z15;
                                                                    }
                                                                    zArr2 = zArr;
                                                                    z8 = z15;
                                                                } else {
                                                                    zArr2 = zArr;
                                                                    Q(p32Var, zW);
                                                                    for (i10 = 0; i10 < i6; i10++) {
                                                                        ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                                                    }
                                                                    z8 = false;
                                                                }
                                                                if (z6) {
                                                                    iMax3 = 0;
                                                                    iMax4 = 0;
                                                                    for (i11 = 0; i11 < i6; i11++) {
                                                                        ii0 ii0Var14 = (ii0) this.q0.get(i11);
                                                                        iMax3 = Math.max(iMax3, ii0Var14.q() + ii0Var14.Y);
                                                                        iMax4 = Math.max(iMax4, ii0Var14.k() + ii0Var14.Z);
                                                                    }
                                                                    iMax5 = Math.max(this.b0, iMax3);
                                                                    iMax6 = Math.max(this.c0, iMax4);
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    if (i4 == 2) {
                                                                        z8 = z8;
                                                                        r12 = r12;
                                                                        if (q() < iMax5) {
                                                                            O(iMax5);
                                                                            r22[0] = 2;
                                                                            z8 = true;
                                                                            r12 = 1;
                                                                        }
                                                                    }
                                                                    if (i3 == 2) {
                                                                        L(iMax6);
                                                                        r22[1] = 2;
                                                                        z8 = true;
                                                                        r12 = 1;
                                                                    }
                                                                }
                                                                iMax = Math.max(this.b0, q());
                                                                if (iMax > q()) {
                                                                    O(iMax);
                                                                    r8 = 1;
                                                                    r22[0] = 1;
                                                                    z9 = true;
                                                                    r18 = 1;
                                                                } else {
                                                                    r8 = 1;
                                                                    r18 = r12;
                                                                    z9 = z8;
                                                                }
                                                                iMax2 = Math.max(this.c0, k());
                                                                if (iMax2 > k()) {
                                                                    L(iMax2);
                                                                    r22[r8] = r8;
                                                                    ?? r9 = r8;
                                                                    z10 = r9 == true ? 1 : 0;
                                                                    r0 = r9;
                                                                } else {
                                                                    r0 = r18;
                                                                    z10 = z9;
                                                                }
                                                                if (r0 == 0) {
                                                                    r3 = r0;
                                                                    r3 = r0;
                                                                    z14 = z10;
                                                                    z14 = z10;
                                                                    if (r22[0] == 2) {
                                                                        r3 = r0;
                                                                        z14 = z10;
                                                                        if (q() > i5) {
                                                                            this.E0 = r8;
                                                                            r22[0] = r8;
                                                                            O(i5);
                                                                            ?? r10 = r8;
                                                                            z14 = r10 == true ? 1 : 0;
                                                                            r3 = r10;
                                                                        }
                                                                    }
                                                                    r1 = r3;
                                                                    r1 = r3;
                                                                    z11 = z14;
                                                                    z11 = z14;
                                                                    if (r22[r8] != 2) {
                                                                    }
                                                                    if (i9 > 8) {
                                                                        z13 = false;
                                                                    } else {
                                                                        z13 = z12;
                                                                    }
                                                                    r12 = r2;
                                                                    i8 = i9;
                                                                    z3 = z6;
                                                                    oh0Var = oh0Var3;
                                                                    z4 = z13;
                                                                } else {
                                                                    r1 = r0;
                                                                    z11 = z10;
                                                                }
                                                                z12 = z11;
                                                                r2 = r1;
                                                                if (i9 > 8) {
                                                                    z13 = false;
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                r12 = r2;
                                                                i8 = i9;
                                                                z3 = z6;
                                                                oh0Var = oh0Var3;
                                                                z4 = z13;
                                                            }
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            z6 = z3;
                                                            z16 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            z7 = z16;
                                                            zArr = lj5.a;
                                                            if (z7) {
                                                                zArr[2] = false;
                                                                zW2 = W(64);
                                                                Q(p32Var, zW2);
                                                                size = this.q0.size();
                                                                i12 = 0;
                                                                z15 = false;
                                                                while (i12 < size) {
                                                                    ii0Var = (ii0) this.q0.get(i12);
                                                                    ii0Var.Q(p32Var, zW2);
                                                                    boolean[] zArr4 = zArr;
                                                                    boolean z25 = zW2;
                                                                    if (ii0Var.h == -1) {
                                                                        z15 = true;
                                                                    } else {
                                                                        z15 = true;
                                                                    }
                                                                    i12++;
                                                                    zArr = zArr4;
                                                                    zW2 = z25;
                                                                    z15 = z15;
                                                                }
                                                                zArr2 = zArr;
                                                                z8 = z15;
                                                            } else {
                                                                zArr2 = zArr;
                                                                Q(p32Var, zW);
                                                                while (i10 < i6) {
                                                                    ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                                                }
                                                                z8 = false;
                                                            }
                                                            if (z6) {
                                                                iMax3 = 0;
                                                                iMax4 = 0;
                                                                while (i11 < i6) {
                                                                    ii0 ii0Var15 = (ii0) this.q0.get(i11);
                                                                    iMax3 = Math.max(iMax3, ii0Var15.q() + ii0Var15.Y);
                                                                    iMax4 = Math.max(iMax4, ii0Var15.k() + ii0Var15.Z);
                                                                }
                                                                iMax5 = Math.max(this.b0, iMax3);
                                                                iMax6 = Math.max(this.c0, iMax4);
                                                                z8 = z8;
                                                                r12 = r12;
                                                                if (i4 == 2) {
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    if (q() < iMax5) {
                                                                        O(iMax5);
                                                                        r22[0] = 2;
                                                                        z8 = true;
                                                                        r12 = 1;
                                                                    }
                                                                }
                                                                if (i3 == 2) {
                                                                    L(iMax6);
                                                                    r22[1] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                            }
                                                            iMax = Math.max(this.b0, q());
                                                            if (iMax > q()) {
                                                                O(iMax);
                                                                r8 = 1;
                                                                r22[0] = 1;
                                                                z9 = true;
                                                                r18 = 1;
                                                            } else {
                                                                r8 = 1;
                                                                r18 = r12;
                                                                z9 = z8;
                                                            }
                                                            iMax2 = Math.max(this.c0, k());
                                                            if (iMax2 > k()) {
                                                                L(iMax2);
                                                                r22[r8] = r8;
                                                                ?? r11 = r8;
                                                                z10 = r11 == true ? 1 : 0;
                                                                r0 = r11;
                                                            } else {
                                                                r0 = r18;
                                                                z10 = z9;
                                                            }
                                                            if (r0 == 0) {
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z14 = z10;
                                                                z14 = z10;
                                                                if (r22[0] == 2) {
                                                                    r3 = r0;
                                                                    z14 = z10;
                                                                    if (q() > i5) {
                                                                        this.E0 = r8;
                                                                        r22[0] = r8;
                                                                        O(i5);
                                                                        ?? r13 = r8;
                                                                        z14 = r13 == true ? 1 : 0;
                                                                        r3 = r13;
                                                                    }
                                                                }
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z11 = z14;
                                                                z11 = z14;
                                                                if (r22[r8] != 2) {
                                                                }
                                                                if (i9 > 8) {
                                                                    z13 = false;
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                r12 = r2;
                                                                i8 = i9;
                                                                z3 = z6;
                                                                oh0Var = oh0Var3;
                                                                z4 = z13;
                                                            } else {
                                                                r1 = r0;
                                                                z11 = z10;
                                                            }
                                                            z12 = z11;
                                                            r2 = r1;
                                                            if (i9 > 8) {
                                                                z13 = false;
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            r12 = r2;
                                                            i8 = i9;
                                                            z3 = z6;
                                                            oh0Var = oh0Var3;
                                                            z4 = z13;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                    }
                                                } else {
                                                    oh0Var3 = oh0Var;
                                                    z6 = z3;
                                                }
                                                weakReference2 = this.I0;
                                                if (weakReference2 != null && weakReference2.get() != null) {
                                                    p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                                    this.I0 = null;
                                                }
                                                weakReference3 = this.H0;
                                                if (weakReference3 != null && weakReference3.get() != null) {
                                                    oh0Var4 = oh0Var2;
                                                    try {
                                                        oh0Var2 = oh0Var4;
                                                        p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                                        this.H0 = null;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        oh0Var2 = oh0Var4;
                                                        z16 = true;
                                                        e.printStackTrace();
                                                        System.out.println("EXCEPTION : " + e);
                                                        z7 = z16;
                                                        zArr = lj5.a;
                                                        if (z7) {
                                                            zArr[2] = false;
                                                            zW2 = W(64);
                                                            Q(p32Var, zW2);
                                                            size = this.q0.size();
                                                            i12 = 0;
                                                            z15 = false;
                                                            while (i12 < size) {
                                                                ii0Var = (ii0) this.q0.get(i12);
                                                                ii0Var.Q(p32Var, zW2);
                                                                boolean[] zArr5 = zArr;
                                                                boolean z26 = zW2;
                                                                if (ii0Var.h == -1) {
                                                                    z15 = true;
                                                                } else {
                                                                    z15 = true;
                                                                }
                                                                i12++;
                                                                zArr = zArr5;
                                                                zW2 = z26;
                                                                z15 = z15;
                                                            }
                                                            zArr2 = zArr;
                                                            z8 = z15;
                                                        } else {
                                                            zArr2 = zArr;
                                                            Q(p32Var, zW);
                                                            while (i10 < i6) {
                                                                ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                                            }
                                                            z8 = false;
                                                        }
                                                        if (z6) {
                                                            iMax3 = 0;
                                                            iMax4 = 0;
                                                            while (i11 < i6) {
                                                                ii0 ii0Var16 = (ii0) this.q0.get(i11);
                                                                iMax3 = Math.max(iMax3, ii0Var16.q() + ii0Var16.Y);
                                                                iMax4 = Math.max(iMax4, ii0Var16.k() + ii0Var16.Z);
                                                            }
                                                            iMax5 = Math.max(this.b0, iMax3);
                                                            iMax6 = Math.max(this.c0, iMax4);
                                                            z8 = z8;
                                                            r12 = r12;
                                                            if (i4 == 2) {
                                                                z8 = z8;
                                                                r12 = r12;
                                                                if (q() < iMax5) {
                                                                    O(iMax5);
                                                                    r22[0] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                            }
                                                            if (i3 == 2) {
                                                                L(iMax6);
                                                                r22[1] = 2;
                                                                z8 = true;
                                                                r12 = 1;
                                                            }
                                                        }
                                                        iMax = Math.max(this.b0, q());
                                                        if (iMax > q()) {
                                                            O(iMax);
                                                            r8 = 1;
                                                            r22[0] = 1;
                                                            z9 = true;
                                                            r18 = 1;
                                                        } else {
                                                            r8 = 1;
                                                            r18 = r12;
                                                            z9 = z8;
                                                        }
                                                        iMax2 = Math.max(this.c0, k());
                                                        if (iMax2 > k()) {
                                                            L(iMax2);
                                                            r22[r8] = r8;
                                                            ?? r14 = r8;
                                                            z10 = r14 == true ? 1 : 0;
                                                            r0 = r14;
                                                        } else {
                                                            r0 = r18;
                                                            z10 = z9;
                                                        }
                                                        if (r0 == 0) {
                                                            r3 = r0;
                                                            r3 = r0;
                                                            z14 = z10;
                                                            z14 = z10;
                                                            if (r22[0] == 2) {
                                                                r3 = r0;
                                                                z14 = z10;
                                                                if (q() > i5) {
                                                                    this.E0 = r8;
                                                                    r22[0] = r8;
                                                                    O(i5);
                                                                    ?? r15 = r8;
                                                                    z14 = r15 == true ? 1 : 0;
                                                                    r3 = r15;
                                                                }
                                                            }
                                                            r1 = r3;
                                                            r1 = r3;
                                                            z11 = z14;
                                                            z11 = z14;
                                                            if (r22[r8] != 2) {
                                                            }
                                                            if (i9 > 8) {
                                                                z13 = false;
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            r12 = r2;
                                                            i8 = i9;
                                                            z3 = z6;
                                                            oh0Var = oh0Var3;
                                                            z4 = z13;
                                                        } else {
                                                            r1 = r0;
                                                            z11 = z10;
                                                        }
                                                        z12 = z11;
                                                        r2 = r1;
                                                        if (i9 > 8) {
                                                            z13 = false;
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        r12 = r2;
                                                        i8 = i9;
                                                        z3 = z6;
                                                        oh0Var = oh0Var3;
                                                        z4 = z13;
                                                    }
                                                }
                                                weakReference4 = this.J0;
                                                if (weakReference4 == null && weakReference4.get() != null) {
                                                    try {
                                                        try {
                                                            p32Var.f(p32Var.k(this.K), p32Var.k((oh0) this.J0.get()), 0, 5);
                                                            try {
                                                                this.J0 = null;
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                z16 = true;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                z7 = z16;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            z16 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            z7 = z16;
                                                            zArr = lj5.a;
                                                            if (z7) {
                                                                zArr[2] = false;
                                                                zW2 = W(64);
                                                                Q(p32Var, zW2);
                                                                size = this.q0.size();
                                                                i12 = 0;
                                                                z15 = false;
                                                                while (i12 < size) {
                                                                    ii0Var = (ii0) this.q0.get(i12);
                                                                    ii0Var.Q(p32Var, zW2);
                                                                    boolean[] zArr6 = zArr;
                                                                    boolean z27 = zW2;
                                                                    if (ii0Var.h == -1) {
                                                                        z15 = true;
                                                                    } else {
                                                                        z15 = true;
                                                                    }
                                                                    i12++;
                                                                    zArr = zArr6;
                                                                    zW2 = z27;
                                                                    z15 = z15;
                                                                }
                                                                zArr2 = zArr;
                                                                z8 = z15;
                                                            } else {
                                                                zArr2 = zArr;
                                                                Q(p32Var, zW);
                                                                while (i10 < i6) {
                                                                    ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                                                }
                                                                z8 = false;
                                                            }
                                                            if (z6) {
                                                                iMax3 = 0;
                                                                iMax4 = 0;
                                                                while (i11 < i6) {
                                                                    ii0 ii0Var17 = (ii0) this.q0.get(i11);
                                                                    iMax3 = Math.max(iMax3, ii0Var17.q() + ii0Var17.Y);
                                                                    iMax4 = Math.max(iMax4, ii0Var17.k() + ii0Var17.Z);
                                                                }
                                                                iMax5 = Math.max(this.b0, iMax3);
                                                                iMax6 = Math.max(this.c0, iMax4);
                                                                z8 = z8;
                                                                r12 = r12;
                                                                if (i4 == 2) {
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    if (q() < iMax5) {
                                                                        O(iMax5);
                                                                        r22[0] = 2;
                                                                        z8 = true;
                                                                        r12 = 1;
                                                                    }
                                                                }
                                                                if (i3 == 2) {
                                                                    L(iMax6);
                                                                    r22[1] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                            }
                                                            iMax = Math.max(this.b0, q());
                                                            if (iMax > q()) {
                                                                O(iMax);
                                                                r8 = 1;
                                                                r22[0] = 1;
                                                                z9 = true;
                                                                r18 = 1;
                                                            } else {
                                                                r8 = 1;
                                                                r18 = r12;
                                                                z9 = z8;
                                                            }
                                                            iMax2 = Math.max(this.c0, k());
                                                            if (iMax2 > k()) {
                                                                L(iMax2);
                                                                r22[r8] = r8;
                                                                ?? r16 = r8;
                                                                z10 = r16 == true ? 1 : 0;
                                                                r0 = r16;
                                                            } else {
                                                                r0 = r18;
                                                                z10 = z9;
                                                            }
                                                            if (r0 == 0) {
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z14 = z10;
                                                                z14 = z10;
                                                                if (r22[0] == 2) {
                                                                    r3 = r0;
                                                                    z14 = z10;
                                                                    if (q() > i5) {
                                                                        this.E0 = r8;
                                                                        r22[0] = r8;
                                                                        O(i5);
                                                                        ?? r17 = r8;
                                                                        z14 = r17 == true ? 1 : 0;
                                                                        r3 = r17;
                                                                    }
                                                                }
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z11 = z14;
                                                                z11 = z14;
                                                                if (r22[r8] != 2) {
                                                                }
                                                                if (i9 > 8) {
                                                                    z13 = false;
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                r12 = r2;
                                                                i8 = i9;
                                                                z3 = z6;
                                                                oh0Var = oh0Var3;
                                                                z4 = z13;
                                                            } else {
                                                                r1 = r0;
                                                                z11 = z10;
                                                            }
                                                            z12 = z11;
                                                            r2 = r1;
                                                            if (i9 > 8) {
                                                                z13 = false;
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            r12 = r2;
                                                            i8 = i9;
                                                            z3 = z6;
                                                            oh0Var = oh0Var3;
                                                            z4 = z13;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                    }
                                                }
                                                p32Var.p();
                                                z7 = true;
                                            } catch (Exception e8) {
                                                e = e8;
                                                oh0Var3 = oh0Var;
                                            }
                                        } else {
                                            oh0Var3 = oh0Var;
                                            z6 = z3;
                                            weakReference2 = this.I0;
                                            if (weakReference2 != null) {
                                                p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                                this.I0 = null;
                                            }
                                            weakReference3 = this.H0;
                                            if (weakReference3 != null) {
                                                oh0Var4 = oh0Var2;
                                                oh0Var2 = oh0Var4;
                                                p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                                this.H0 = null;
                                            }
                                            weakReference4 = this.J0;
                                            if (weakReference4 == null) {
                                            }
                                            p32Var.p();
                                            z7 = true;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        oh0Var3 = oh0Var;
                                        z6 = z3;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    oh0Var3 = oh0Var;
                                    z6 = z3;
                                    z16 = z4;
                                }
                                zArr = lj5.a;
                                if (z7) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(p32Var, zW2);
                                    size = this.q0.size();
                                    i12 = 0;
                                    z15 = false;
                                    while (i12 < size) {
                                        ii0Var = (ii0) this.q0.get(i12);
                                        ii0Var.Q(p32Var, zW2);
                                        boolean[] zArr7 = zArr;
                                        boolean z28 = zW2;
                                        if (ii0Var.h == -1 || ii0Var.i != -1) {
                                            z15 = true;
                                        }
                                        i12++;
                                        zArr = zArr7;
                                        zW2 = z28;
                                        z15 = z15;
                                    }
                                    zArr2 = zArr;
                                    z8 = z15;
                                } else {
                                    zArr2 = zArr;
                                    Q(p32Var, zW);
                                    while (i10 < i6) {
                                        ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                    }
                                    z8 = false;
                                }
                                if (z6 && i9 < 8 && zArr2[2]) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i11 < i6) {
                                        ii0 ii0Var18 = (ii0) this.q0.get(i11);
                                        iMax3 = Math.max(iMax3, ii0Var18.q() + ii0Var18.Y);
                                        iMax4 = Math.max(iMax4, ii0Var18.k() + ii0Var18.Z);
                                    }
                                    iMax5 = Math.max(this.b0, iMax3);
                                    iMax6 = Math.max(this.c0, iMax4);
                                    z8 = z8;
                                    r12 = r12;
                                    if (i4 == 2) {
                                        z8 = z8;
                                        r12 = r12;
                                        if (q() < iMax5) {
                                            O(iMax5);
                                            r22[0] = 2;
                                            z8 = true;
                                            r12 = 1;
                                        }
                                    }
                                    if (i3 == 2 && k() < iMax6) {
                                        L(iMax6);
                                        r22[1] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                iMax = Math.max(this.b0, q());
                                if (iMax > q()) {
                                    O(iMax);
                                    r8 = 1;
                                    r22[0] = 1;
                                    z9 = true;
                                    r18 = 1;
                                } else {
                                    r8 = 1;
                                    r18 = r12;
                                    z9 = z8;
                                }
                                iMax2 = Math.max(this.c0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    r22[r8] = r8;
                                    ?? r19 = r8;
                                    z10 = r19 == true ? 1 : 0;
                                    r0 = r19;
                                } else {
                                    r0 = r18;
                                    z10 = z9;
                                }
                                if (r0 == 0) {
                                    r3 = r0;
                                    r3 = r0;
                                    z14 = z10;
                                    z14 = z10;
                                    if (r22[0] == 2 && i5 > 0) {
                                        r3 = r0;
                                        z14 = z10;
                                        if (q() > i5) {
                                            this.E0 = r8;
                                            r22[0] = r8;
                                            O(i5);
                                            ?? r110 = r8;
                                            z14 = r110 == true ? 1 : 0;
                                            r3 = r110;
                                        }
                                    }
                                    r1 = r3;
                                    r1 = r3;
                                    z11 = z14;
                                    z11 = z14;
                                    if (r22[r8] != 2 && i2 > 0) {
                                        r1 = r3;
                                        z11 = z14;
                                        if (k() > i2) {
                                            this.F0 = r8;
                                            r22[r8] = r8;
                                            L(i2);
                                            r2 = 1;
                                            z12 = true;
                                        }
                                    }
                                    if (i9 > 8) {
                                        z13 = false;
                                    } else {
                                        z13 = z12;
                                    }
                                    r12 = r2;
                                    i8 = i9;
                                    z3 = z6;
                                    oh0Var = oh0Var3;
                                    z4 = z13;
                                } else {
                                    r1 = r0;
                                    z11 = z10;
                                }
                                z12 = z11;
                                r2 = r1;
                                if (i9 > 8) {
                                    z13 = false;
                                } else {
                                    z13 = z12;
                                }
                                r12 = r2;
                                i8 = i9;
                                z3 = z6;
                                oh0Var = oh0Var3;
                                z4 = z13;
                            }
                            z5 = r12 == true ? 1 : 0;
                            this.q0 = arrayList10;
                            if (z5) {
                                r22[0] = i4;
                                r22[1] = i3;
                            }
                            F(p32Var.m);
                        }
                        c2 = 1;
                        o45Var = null;
                        if (r22[c2] == 2) {
                            size2 = arrayList9.size();
                            i20 = 0;
                            i21 = 0;
                            o45Var2 = null;
                            while (i21 < size2) {
                                Object obj9 = arrayList9.get(i21);
                                i21++;
                                o45Var3 = (o45) obj9;
                                if (o45Var3.c != 0) {
                                    o45Var2 = o45Var3;
                                    i20 = iB;
                                }
                            }
                            if (o45Var2 != null) {
                                N(1);
                                L(i20);
                            } else {
                                o45Var2 = null;
                            }
                        } else {
                            o45Var2 = null;
                        }
                        if (o45Var == null) {
                        }
                        i4 = i17;
                        if (i4 == 2) {
                            i18 = i14;
                            if (i18 < q()) {
                            }
                            iQ = q();
                            i3 = i16;
                            if (i3 == 2) {
                                i19 = i15;
                                if (i19 < k()) {
                                }
                                iK = k();
                                i2 = iK;
                                i5 = iQ;
                                z = true;
                                if (W(64)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                p32Var.getClass();
                                p32Var.h = false;
                                if (this.D0 == 0) {
                                    c = 1;
                                } else {
                                    c = 1;
                                }
                                ArrayList arrayList11 = this.q0;
                                if (r22[0] != 2) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                this.z0 = 0;
                                this.A0 = 0;
                                i6 = i;
                                while (i7 < i6) {
                                    ii0Var2 = (ii0) this.q0.get(i7);
                                    if (ii0Var2 instanceof ji0) {
                                        ((ji0) ii0Var2).U();
                                    }
                                }
                                zW = W(64);
                                r12 = z;
                                i8 = 0;
                                z4 = true;
                                while (z4) {
                                    i9 = i8 + 1;
                                    p32Var.t();
                                    this.z0 = 0;
                                    this.A0 = 0;
                                    g(p32Var);
                                    while (i13 < i6) {
                                        ((ii0) this.q0.get(i13)).g(p32Var);
                                    }
                                    S(p32Var);
                                    weakReference = this.G0;
                                    if (weakReference != null) {
                                        if (weakReference.get() != null) {
                                            oh0Var3 = oh0Var;
                                            z6 = z3;
                                            p32Var.f(p32Var.k((oh0) this.G0.get()), p32Var.k(oh0Var3), 0, 5);
                                            this.G0 = null;
                                        } else {
                                            oh0Var3 = oh0Var;
                                            z6 = z3;
                                        }
                                        weakReference2 = this.I0;
                                        if (weakReference2 != null) {
                                            p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                            this.I0 = null;
                                        }
                                        weakReference3 = this.H0;
                                        if (weakReference3 != null) {
                                            oh0Var4 = oh0Var2;
                                            oh0Var2 = oh0Var4;
                                            p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                            this.H0 = null;
                                        }
                                        weakReference4 = this.J0;
                                        if (weakReference4 == null) {
                                        }
                                        p32Var.p();
                                        z7 = true;
                                    } else {
                                        oh0Var3 = oh0Var;
                                        z6 = z3;
                                        weakReference2 = this.I0;
                                        if (weakReference2 != null) {
                                            p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                            this.I0 = null;
                                        }
                                        weakReference3 = this.H0;
                                        if (weakReference3 != null) {
                                            oh0Var4 = oh0Var2;
                                            oh0Var2 = oh0Var4;
                                            p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                            this.H0 = null;
                                        }
                                        weakReference4 = this.J0;
                                        if (weakReference4 == null) {
                                        }
                                        p32Var.p();
                                        z7 = true;
                                    }
                                    zArr = lj5.a;
                                    if (z7) {
                                        zArr[2] = false;
                                        zW2 = W(64);
                                        Q(p32Var, zW2);
                                        size = this.q0.size();
                                        i12 = 0;
                                        z15 = false;
                                        while (i12 < size) {
                                            ii0Var = (ii0) this.q0.get(i12);
                                            ii0Var.Q(p32Var, zW2);
                                            boolean[] zArr8 = zArr;
                                            boolean z29 = zW2;
                                            if (ii0Var.h == -1) {
                                                z15 = true;
                                            } else {
                                                z15 = true;
                                            }
                                            i12++;
                                            zArr = zArr8;
                                            zW2 = z29;
                                            z15 = z15;
                                        }
                                        zArr2 = zArr;
                                        z8 = z15;
                                    } else {
                                        zArr2 = zArr;
                                        Q(p32Var, zW);
                                        while (i10 < i6) {
                                            ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                        }
                                        z8 = false;
                                    }
                                    if (z6) {
                                        iMax3 = 0;
                                        iMax4 = 0;
                                        while (i11 < i6) {
                                            ii0 ii0Var19 = (ii0) this.q0.get(i11);
                                            iMax3 = Math.max(iMax3, ii0Var19.q() + ii0Var19.Y);
                                            iMax4 = Math.max(iMax4, ii0Var19.k() + ii0Var19.Z);
                                        }
                                        iMax5 = Math.max(this.b0, iMax3);
                                        iMax6 = Math.max(this.c0, iMax4);
                                        z8 = z8;
                                        r12 = r12;
                                        if (i4 == 2) {
                                            z8 = z8;
                                            r12 = r12;
                                            if (q() < iMax5) {
                                                O(iMax5);
                                                r22[0] = 2;
                                                z8 = true;
                                                r12 = 1;
                                            }
                                        }
                                        if (i3 == 2) {
                                            L(iMax6);
                                            r22[1] = 2;
                                            z8 = true;
                                            r12 = 1;
                                        }
                                    }
                                    iMax = Math.max(this.b0, q());
                                    if (iMax > q()) {
                                        O(iMax);
                                        r8 = 1;
                                        r22[0] = 1;
                                        z9 = true;
                                        r18 = 1;
                                    } else {
                                        r8 = 1;
                                        r18 = r12;
                                        z9 = z8;
                                    }
                                    iMax2 = Math.max(this.c0, k());
                                    if (iMax2 > k()) {
                                        L(iMax2);
                                        r22[r8] = r8;
                                        ?? r111 = r8;
                                        z10 = r111 == true ? 1 : 0;
                                        r0 = r111;
                                    } else {
                                        r0 = r18;
                                        z10 = z9;
                                    }
                                    if (r0 == 0) {
                                        r3 = r0;
                                        r3 = r0;
                                        z14 = z10;
                                        z14 = z10;
                                        if (r22[0] == 2) {
                                            r3 = r0;
                                            z14 = z10;
                                            if (q() > i5) {
                                                this.E0 = r8;
                                                r22[0] = r8;
                                                O(i5);
                                                ?? r112 = r8;
                                                z14 = r112 == true ? 1 : 0;
                                                r3 = r112;
                                            }
                                        }
                                        r1 = r3;
                                        r1 = r3;
                                        z11 = z14;
                                        z11 = z14;
                                        if (r22[r8] != 2) {
                                        }
                                        if (i9 > 8) {
                                            z13 = false;
                                        } else {
                                            z13 = z12;
                                        }
                                        r12 = r2;
                                        i8 = i9;
                                        z3 = z6;
                                        oh0Var = oh0Var3;
                                        z4 = z13;
                                    } else {
                                        r1 = r0;
                                        z11 = z10;
                                    }
                                    z12 = z11;
                                    r2 = r1;
                                    if (i9 > 8) {
                                        z13 = false;
                                    } else {
                                        z13 = z12;
                                    }
                                    r12 = r2;
                                    i8 = i9;
                                    z3 = z6;
                                    oh0Var = oh0Var3;
                                    z4 = z13;
                                }
                                z5 = r12 == true ? 1 : 0;
                                this.q0 = arrayList11;
                                if (z5) {
                                    r22[0] = i4;
                                    r22[1] = i3;
                                }
                                F(p32Var.m);
                            }
                            i19 = i15;
                            iK = i19;
                            i2 = iK;
                            i5 = iQ;
                            z = true;
                            if (W(64)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            p32Var.getClass();
                            p32Var.h = false;
                            if (this.D0 == 0) {
                                c = 1;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList12 = this.q0;
                            if (r22[0] != 2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            this.z0 = 0;
                            this.A0 = 0;
                            i6 = i;
                            while (i7 < i6) {
                                ii0Var2 = (ii0) this.q0.get(i7);
                                if (ii0Var2 instanceof ji0) {
                                    ((ji0) ii0Var2).U();
                                }
                            }
                            zW = W(64);
                            r12 = z;
                            i8 = 0;
                            z4 = true;
                            while (z4) {
                                i9 = i8 + 1;
                                p32Var.t();
                                this.z0 = 0;
                                this.A0 = 0;
                                g(p32Var);
                                while (i13 < i6) {
                                    ((ii0) this.q0.get(i13)).g(p32Var);
                                }
                                S(p32Var);
                                weakReference = this.G0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        oh0Var3 = oh0Var;
                                        z6 = z3;
                                        p32Var.f(p32Var.k((oh0) this.G0.get()), p32Var.k(oh0Var3), 0, 5);
                                        this.G0 = null;
                                    } else {
                                        oh0Var3 = oh0Var;
                                        z6 = z3;
                                    }
                                    weakReference2 = this.I0;
                                    if (weakReference2 != null) {
                                        p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                        this.I0 = null;
                                    }
                                    weakReference3 = this.H0;
                                    if (weakReference3 != null) {
                                        oh0Var4 = oh0Var2;
                                        oh0Var2 = oh0Var4;
                                        p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference4 = this.J0;
                                    if (weakReference4 == null) {
                                    }
                                    p32Var.p();
                                    z7 = true;
                                } else {
                                    oh0Var3 = oh0Var;
                                    z6 = z3;
                                    weakReference2 = this.I0;
                                    if (weakReference2 != null) {
                                        p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                        this.I0 = null;
                                    }
                                    weakReference3 = this.H0;
                                    if (weakReference3 != null) {
                                        oh0Var4 = oh0Var2;
                                        oh0Var2 = oh0Var4;
                                        p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference4 = this.J0;
                                    if (weakReference4 == null) {
                                    }
                                    p32Var.p();
                                    z7 = true;
                                }
                                zArr = lj5.a;
                                if (z7) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(p32Var, zW2);
                                    size = this.q0.size();
                                    i12 = 0;
                                    z15 = false;
                                    while (i12 < size) {
                                        ii0Var = (ii0) this.q0.get(i12);
                                        ii0Var.Q(p32Var, zW2);
                                        boolean[] zArr9 = zArr;
                                        boolean z210 = zW2;
                                        if (ii0Var.h == -1) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        i12++;
                                        zArr = zArr9;
                                        zW2 = z210;
                                        z15 = z15;
                                    }
                                    zArr2 = zArr;
                                    z8 = z15;
                                } else {
                                    zArr2 = zArr;
                                    Q(p32Var, zW);
                                    while (i10 < i6) {
                                        ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                    }
                                    z8 = false;
                                }
                                if (z6) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i11 < i6) {
                                        ii0 ii0Var110 = (ii0) this.q0.get(i11);
                                        iMax3 = Math.max(iMax3, ii0Var110.q() + ii0Var110.Y);
                                        iMax4 = Math.max(iMax4, ii0Var110.k() + ii0Var110.Z);
                                    }
                                    iMax5 = Math.max(this.b0, iMax3);
                                    iMax6 = Math.max(this.c0, iMax4);
                                    z8 = z8;
                                    r12 = r12;
                                    if (i4 == 2) {
                                        z8 = z8;
                                        r12 = r12;
                                        if (q() < iMax5) {
                                            O(iMax5);
                                            r22[0] = 2;
                                            z8 = true;
                                            r12 = 1;
                                        }
                                    }
                                    if (i3 == 2) {
                                        L(iMax6);
                                        r22[1] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                iMax = Math.max(this.b0, q());
                                if (iMax > q()) {
                                    O(iMax);
                                    r8 = 1;
                                    r22[0] = 1;
                                    z9 = true;
                                    r18 = 1;
                                } else {
                                    r8 = 1;
                                    r18 = r12;
                                    z9 = z8;
                                }
                                iMax2 = Math.max(this.c0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    r22[r8] = r8;
                                    ?? r113 = r8;
                                    z10 = r113 == true ? 1 : 0;
                                    r0 = r113;
                                } else {
                                    r0 = r18;
                                    z10 = z9;
                                }
                                if (r0 == 0) {
                                    r3 = r0;
                                    r3 = r0;
                                    z14 = z10;
                                    z14 = z10;
                                    if (r22[0] == 2) {
                                        r3 = r0;
                                        z14 = z10;
                                        if (q() > i5) {
                                            this.E0 = r8;
                                            r22[0] = r8;
                                            O(i5);
                                            ?? r114 = r8;
                                            z14 = r114 == true ? 1 : 0;
                                            r3 = r114;
                                        }
                                    }
                                    r1 = r3;
                                    r1 = r3;
                                    z11 = z14;
                                    z11 = z14;
                                    if (r22[r8] != 2) {
                                    }
                                    if (i9 > 8) {
                                        z13 = false;
                                    } else {
                                        z13 = z12;
                                    }
                                    r12 = r2;
                                    i8 = i9;
                                    z3 = z6;
                                    oh0Var = oh0Var3;
                                    z4 = z13;
                                } else {
                                    r1 = r0;
                                    z11 = z10;
                                }
                                z12 = z11;
                                r2 = r1;
                                if (i9 > 8) {
                                    z13 = false;
                                } else {
                                    z13 = z12;
                                }
                                r12 = r2;
                                i8 = i9;
                                z3 = z6;
                                oh0Var = oh0Var3;
                                z4 = z13;
                            }
                            z5 = r12 == true ? 1 : 0;
                            this.q0 = arrayList12;
                            if (z5) {
                                r22[0] = i4;
                                r22[1] = i3;
                            }
                            F(p32Var.m);
                        }
                        i18 = i14;
                        iQ = i18;
                        i3 = i16;
                        if (i3 == 2) {
                            i19 = i15;
                            if (i19 < k()) {
                            }
                            iK = k();
                            i2 = iK;
                            i5 = iQ;
                            z = true;
                            if (W(64)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            p32Var.getClass();
                            p32Var.h = false;
                            if (this.D0 == 0) {
                                c = 1;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList13 = this.q0;
                            if (r22[0] != 2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            this.z0 = 0;
                            this.A0 = 0;
                            i6 = i;
                            while (i7 < i6) {
                                ii0Var2 = (ii0) this.q0.get(i7);
                                if (ii0Var2 instanceof ji0) {
                                    ((ji0) ii0Var2).U();
                                }
                            }
                            zW = W(64);
                            r12 = z;
                            i8 = 0;
                            z4 = true;
                            while (z4) {
                                i9 = i8 + 1;
                                p32Var.t();
                                this.z0 = 0;
                                this.A0 = 0;
                                g(p32Var);
                                while (i13 < i6) {
                                    ((ii0) this.q0.get(i13)).g(p32Var);
                                }
                                S(p32Var);
                                weakReference = this.G0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        oh0Var3 = oh0Var;
                                        z6 = z3;
                                        p32Var.f(p32Var.k((oh0) this.G0.get()), p32Var.k(oh0Var3), 0, 5);
                                        this.G0 = null;
                                    } else {
                                        oh0Var3 = oh0Var;
                                        z6 = z3;
                                    }
                                    weakReference2 = this.I0;
                                    if (weakReference2 != null) {
                                        p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                        this.I0 = null;
                                    }
                                    weakReference3 = this.H0;
                                    if (weakReference3 != null) {
                                        oh0Var4 = oh0Var2;
                                        oh0Var2 = oh0Var4;
                                        p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference4 = this.J0;
                                    if (weakReference4 == null) {
                                    }
                                    p32Var.p();
                                    z7 = true;
                                } else {
                                    oh0Var3 = oh0Var;
                                    z6 = z3;
                                    weakReference2 = this.I0;
                                    if (weakReference2 != null) {
                                        p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                        this.I0 = null;
                                    }
                                    weakReference3 = this.H0;
                                    if (weakReference3 != null) {
                                        oh0Var4 = oh0Var2;
                                        oh0Var2 = oh0Var4;
                                        p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference4 = this.J0;
                                    if (weakReference4 == null) {
                                    }
                                    p32Var.p();
                                    z7 = true;
                                }
                                zArr = lj5.a;
                                if (z7) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(p32Var, zW2);
                                    size = this.q0.size();
                                    i12 = 0;
                                    z15 = false;
                                    while (i12 < size) {
                                        ii0Var = (ii0) this.q0.get(i12);
                                        ii0Var.Q(p32Var, zW2);
                                        boolean[] zArr10 = zArr;
                                        boolean z211 = zW2;
                                        if (ii0Var.h == -1) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        i12++;
                                        zArr = zArr10;
                                        zW2 = z211;
                                        z15 = z15;
                                    }
                                    zArr2 = zArr;
                                    z8 = z15;
                                } else {
                                    zArr2 = zArr;
                                    Q(p32Var, zW);
                                    while (i10 < i6) {
                                        ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                    }
                                    z8 = false;
                                }
                                if (z6) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i11 < i6) {
                                        ii0 ii0Var111 = (ii0) this.q0.get(i11);
                                        iMax3 = Math.max(iMax3, ii0Var111.q() + ii0Var111.Y);
                                        iMax4 = Math.max(iMax4, ii0Var111.k() + ii0Var111.Z);
                                    }
                                    iMax5 = Math.max(this.b0, iMax3);
                                    iMax6 = Math.max(this.c0, iMax4);
                                    z8 = z8;
                                    r12 = r12;
                                    if (i4 == 2) {
                                        z8 = z8;
                                        r12 = r12;
                                        if (q() < iMax5) {
                                            O(iMax5);
                                            r22[0] = 2;
                                            z8 = true;
                                            r12 = 1;
                                        }
                                    }
                                    if (i3 == 2) {
                                        L(iMax6);
                                        r22[1] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                iMax = Math.max(this.b0, q());
                                if (iMax > q()) {
                                    O(iMax);
                                    r8 = 1;
                                    r22[0] = 1;
                                    z9 = true;
                                    r18 = 1;
                                } else {
                                    r8 = 1;
                                    r18 = r12;
                                    z9 = z8;
                                }
                                iMax2 = Math.max(this.c0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    r22[r8] = r8;
                                    ?? r115 = r8;
                                    z10 = r115 == true ? 1 : 0;
                                    r0 = r115;
                                } else {
                                    r0 = r18;
                                    z10 = z9;
                                }
                                if (r0 == 0) {
                                    r3 = r0;
                                    r3 = r0;
                                    z14 = z10;
                                    z14 = z10;
                                    if (r22[0] == 2) {
                                        r3 = r0;
                                        z14 = z10;
                                        if (q() > i5) {
                                            this.E0 = r8;
                                            r22[0] = r8;
                                            O(i5);
                                            ?? r116 = r8;
                                            z14 = r116 == true ? 1 : 0;
                                            r3 = r116;
                                        }
                                    }
                                    r1 = r3;
                                    r1 = r3;
                                    z11 = z14;
                                    z11 = z14;
                                    if (r22[r8] != 2) {
                                    }
                                    if (i9 > 8) {
                                        z13 = false;
                                    } else {
                                        z13 = z12;
                                    }
                                    r12 = r2;
                                    i8 = i9;
                                    z3 = z6;
                                    oh0Var = oh0Var3;
                                    z4 = z13;
                                } else {
                                    r1 = r0;
                                    z11 = z10;
                                }
                                z12 = z11;
                                r2 = r1;
                                if (i9 > 8) {
                                    z13 = false;
                                } else {
                                    z13 = z12;
                                }
                                r12 = r2;
                                i8 = i9;
                                z3 = z6;
                                oh0Var = oh0Var3;
                                z4 = z13;
                            }
                            z5 = r12 == true ? 1 : 0;
                            this.q0 = arrayList13;
                            if (z5) {
                                r22[0] = i4;
                                r22[1] = i3;
                            }
                            F(p32Var.m);
                        }
                        i19 = i15;
                        iK = i19;
                        i2 = iK;
                        i5 = iQ;
                        z = true;
                        if (W(64)) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        p32Var.getClass();
                        p32Var.h = false;
                        if (this.D0 == 0) {
                            c = 1;
                        } else {
                            c = 1;
                        }
                        ArrayList arrayList14 = this.q0;
                        if (r22[0] != 2) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        this.z0 = 0;
                        this.A0 = 0;
                        i6 = i;
                        while (i7 < i6) {
                            ii0Var2 = (ii0) this.q0.get(i7);
                            if (ii0Var2 instanceof ji0) {
                                ((ji0) ii0Var2).U();
                            }
                        }
                        zW = W(64);
                        r12 = z;
                        i8 = 0;
                        z4 = true;
                        while (z4) {
                            i9 = i8 + 1;
                            p32Var.t();
                            this.z0 = 0;
                            this.A0 = 0;
                            g(p32Var);
                            while (i13 < i6) {
                                ((ii0) this.q0.get(i13)).g(p32Var);
                            }
                            S(p32Var);
                            weakReference = this.G0;
                            if (weakReference != null) {
                                if (weakReference.get() != null) {
                                    oh0Var3 = oh0Var;
                                    z6 = z3;
                                    p32Var.f(p32Var.k((oh0) this.G0.get()), p32Var.k(oh0Var3), 0, 5);
                                    this.G0 = null;
                                } else {
                                    oh0Var3 = oh0Var;
                                    z6 = z3;
                                }
                                weakReference2 = this.I0;
                                if (weakReference2 != null) {
                                    p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                    this.I0 = null;
                                }
                                weakReference3 = this.H0;
                                if (weakReference3 != null) {
                                    oh0Var4 = oh0Var2;
                                    oh0Var2 = oh0Var4;
                                    p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                    this.H0 = null;
                                }
                                weakReference4 = this.J0;
                                if (weakReference4 == null) {
                                }
                                p32Var.p();
                                z7 = true;
                            } else {
                                oh0Var3 = oh0Var;
                                z6 = z3;
                                weakReference2 = this.I0;
                                if (weakReference2 != null) {
                                    p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                                    this.I0 = null;
                                }
                                weakReference3 = this.H0;
                                if (weakReference3 != null) {
                                    oh0Var4 = oh0Var2;
                                    oh0Var2 = oh0Var4;
                                    p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                                    this.H0 = null;
                                }
                                weakReference4 = this.J0;
                                if (weakReference4 == null) {
                                }
                                p32Var.p();
                                z7 = true;
                            }
                            zArr = lj5.a;
                            if (z7) {
                                zArr[2] = false;
                                zW2 = W(64);
                                Q(p32Var, zW2);
                                size = this.q0.size();
                                i12 = 0;
                                z15 = false;
                                while (i12 < size) {
                                    ii0Var = (ii0) this.q0.get(i12);
                                    ii0Var.Q(p32Var, zW2);
                                    boolean[] zArr11 = zArr;
                                    boolean z212 = zW2;
                                    if (ii0Var.h == -1) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    i12++;
                                    zArr = zArr11;
                                    zW2 = z212;
                                    z15 = z15;
                                }
                                zArr2 = zArr;
                                z8 = z15;
                            } else {
                                zArr2 = zArr;
                                Q(p32Var, zW);
                                while (i10 < i6) {
                                    ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                                }
                                z8 = false;
                            }
                            if (z6) {
                                iMax3 = 0;
                                iMax4 = 0;
                                while (i11 < i6) {
                                    ii0 ii0Var112 = (ii0) this.q0.get(i11);
                                    iMax3 = Math.max(iMax3, ii0Var112.q() + ii0Var112.Y);
                                    iMax4 = Math.max(iMax4, ii0Var112.k() + ii0Var112.Z);
                                }
                                iMax5 = Math.max(this.b0, iMax3);
                                iMax6 = Math.max(this.c0, iMax4);
                                z8 = z8;
                                r12 = r12;
                                if (i4 == 2) {
                                    z8 = z8;
                                    r12 = r12;
                                    if (q() < iMax5) {
                                        O(iMax5);
                                        r22[0] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                if (i3 == 2) {
                                    L(iMax6);
                                    r22[1] = 2;
                                    z8 = true;
                                    r12 = 1;
                                }
                            }
                            iMax = Math.max(this.b0, q());
                            if (iMax > q()) {
                                O(iMax);
                                r8 = 1;
                                r22[0] = 1;
                                z9 = true;
                                r18 = 1;
                            } else {
                                r8 = 1;
                                r18 = r12;
                                z9 = z8;
                            }
                            iMax2 = Math.max(this.c0, k());
                            if (iMax2 > k()) {
                                L(iMax2);
                                r22[r8] = r8;
                                ?? r117 = r8;
                                z10 = r117 == true ? 1 : 0;
                                r0 = r117;
                            } else {
                                r0 = r18;
                                z10 = z9;
                            }
                            if (r0 == 0) {
                                r3 = r0;
                                r3 = r0;
                                z14 = z10;
                                z14 = z10;
                                if (r22[0] == 2) {
                                    r3 = r0;
                                    z14 = z10;
                                    if (q() > i5) {
                                        this.E0 = r8;
                                        r22[0] = r8;
                                        O(i5);
                                        ?? r118 = r8;
                                        z14 = r118 == true ? 1 : 0;
                                        r3 = r118;
                                    }
                                }
                                r1 = r3;
                                r1 = r3;
                                z11 = z14;
                                z11 = z14;
                                if (r22[r8] != 2) {
                                }
                                if (i9 > 8) {
                                    z13 = false;
                                } else {
                                    z13 = z12;
                                }
                                r12 = r2;
                                i8 = i9;
                                z3 = z6;
                                oh0Var = oh0Var3;
                                z4 = z13;
                            } else {
                                r1 = r0;
                                z11 = z10;
                            }
                            z12 = z11;
                            r2 = r1;
                            if (i9 > 8) {
                                z13 = false;
                            } else {
                                z13 = z12;
                            }
                            r12 = r2;
                            i8 = i9;
                            z3 = z6;
                            oh0Var = oh0Var3;
                            z4 = z13;
                        }
                        z5 = r12 == true ? 1 : 0;
                        this.q0 = arrayList14;
                        if (z5) {
                            r22[0] = i4;
                            r22[1] = i3;
                        }
                        F(p32Var.m);
                    }
                }
                i2 = i15;
                i3 = i16;
                i5 = i14;
                i4 = i17;
            }
        }
        z = false;
        if (W(64)) {
            z2 = true;
        } else {
            z2 = true;
        }
        p32Var.getClass();
        p32Var.h = false;
        if (this.D0 == 0) {
            c = 1;
        } else {
            c = 1;
        }
        ArrayList arrayList15 = this.q0;
        if (r22[0] != 2) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.z0 = 0;
        this.A0 = 0;
        i6 = i;
        while (i7 < i6) {
            ii0Var2 = (ii0) this.q0.get(i7);
            if (ii0Var2 instanceof ji0) {
                ((ji0) ii0Var2).U();
            }
        }
        zW = W(64);
        r12 = z;
        i8 = 0;
        z4 = true;
        while (z4) {
            i9 = i8 + 1;
            p32Var.t();
            this.z0 = 0;
            this.A0 = 0;
            g(p32Var);
            while (i13 < i6) {
                ((ii0) this.q0.get(i13)).g(p32Var);
            }
            S(p32Var);
            weakReference = this.G0;
            if (weakReference != null) {
                if (weakReference.get() != null) {
                    oh0Var3 = oh0Var;
                    z6 = z3;
                    p32Var.f(p32Var.k((oh0) this.G0.get()), p32Var.k(oh0Var3), 0, 5);
                    this.G0 = null;
                } else {
                    oh0Var3 = oh0Var;
                    z6 = z3;
                }
                weakReference2 = this.I0;
                if (weakReference2 != null) {
                    p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                    this.I0 = null;
                }
                weakReference3 = this.H0;
                if (weakReference3 != null) {
                    oh0Var4 = oh0Var2;
                    oh0Var2 = oh0Var4;
                    p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                    this.H0 = null;
                }
                weakReference4 = this.J0;
                if (weakReference4 == null) {
                }
                p32Var.p();
                z7 = true;
            } else {
                oh0Var3 = oh0Var;
                z6 = z3;
                weakReference2 = this.I0;
                if (weakReference2 != null) {
                    p32Var.f(p32Var.k(this.L), p32Var.k((oh0) this.I0.get()), 0, 5);
                    this.I0 = null;
                }
                weakReference3 = this.H0;
                if (weakReference3 != null) {
                    oh0Var4 = oh0Var2;
                    oh0Var2 = oh0Var4;
                    p32Var.f(p32Var.k((oh0) this.H0.get()), p32Var.k(oh0Var4), 0, 5);
                    this.H0 = null;
                }
                weakReference4 = this.J0;
                if (weakReference4 == null) {
                }
                p32Var.p();
                z7 = true;
            }
            zArr = lj5.a;
            if (z7) {
                zArr[2] = false;
                zW2 = W(64);
                Q(p32Var, zW2);
                size = this.q0.size();
                i12 = 0;
                z15 = false;
                while (i12 < size) {
                    ii0Var = (ii0) this.q0.get(i12);
                    ii0Var.Q(p32Var, zW2);
                    boolean[] zArr12 = zArr;
                    boolean z213 = zW2;
                    if (ii0Var.h == -1) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    i12++;
                    zArr = zArr12;
                    zW2 = z213;
                    z15 = z15;
                }
                zArr2 = zArr;
                z8 = z15;
            } else {
                zArr2 = zArr;
                Q(p32Var, zW);
                while (i10 < i6) {
                    ((ii0) this.q0.get(i10)).Q(p32Var, zW);
                }
                z8 = false;
            }
            if (z6) {
                iMax3 = 0;
                iMax4 = 0;
                while (i11 < i6) {
                    ii0 ii0Var113 = (ii0) this.q0.get(i11);
                    iMax3 = Math.max(iMax3, ii0Var113.q() + ii0Var113.Y);
                    iMax4 = Math.max(iMax4, ii0Var113.k() + ii0Var113.Z);
                }
                iMax5 = Math.max(this.b0, iMax3);
                iMax6 = Math.max(this.c0, iMax4);
                z8 = z8;
                r12 = r12;
                if (i4 == 2) {
                    z8 = z8;
                    r12 = r12;
                    if (q() < iMax5) {
                        O(iMax5);
                        r22[0] = 2;
                        z8 = true;
                        r12 = 1;
                    }
                }
                if (i3 == 2) {
                    L(iMax6);
                    r22[1] = 2;
                    z8 = true;
                    r12 = 1;
                }
            }
            iMax = Math.max(this.b0, q());
            if (iMax > q()) {
                O(iMax);
                r8 = 1;
                r22[0] = 1;
                z9 = true;
                r18 = 1;
            } else {
                r8 = 1;
                r18 = r12;
                z9 = z8;
            }
            iMax2 = Math.max(this.c0, k());
            if (iMax2 > k()) {
                L(iMax2);
                r22[r8] = r8;
                ?? r119 = r8;
                z10 = r119 == true ? 1 : 0;
                r0 = r119;
            } else {
                r0 = r18;
                z10 = z9;
            }
            if (r0 == 0) {
                r3 = r0;
                r3 = r0;
                z14 = z10;
                z14 = z10;
                if (r22[0] == 2) {
                    r3 = r0;
                    z14 = z10;
                    if (q() > i5) {
                        this.E0 = r8;
                        r22[0] = r8;
                        O(i5);
                        ?? r1110 = r8;
                        z14 = r1110 == true ? 1 : 0;
                        r3 = r1110;
                    }
                }
                r1 = r3;
                r1 = r3;
                z11 = z14;
                z11 = z14;
                if (r22[r8] != 2) {
                }
                if (i9 > 8) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                r12 = r2;
                i8 = i9;
                z3 = z6;
                oh0Var = oh0Var3;
                z4 = z13;
            } else {
                r1 = r0;
                z11 = z10;
            }
            z12 = z11;
            r2 = r1;
            if (i9 > 8) {
                z13 = false;
            } else {
                z13 = z12;
            }
            r12 = r2;
            i8 = i9;
            z3 = z6;
            oh0Var = oh0Var3;
            z4 = z13;
        }
        z5 = r12 == true ? 1 : 0;
        this.q0 = arrayList15;
        if (z5) {
            r22[0] = i4;
            r22[1] = i3;
        }
        F(p32Var.m);
    }

    public final boolean W(int i) {
        return (this.D0 & i) == i;
    }

    @Override // defpackage.ii0
    public final void n(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.V);
        sb.append("\n");
        ArrayList arrayList = this.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ii0) obj).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
