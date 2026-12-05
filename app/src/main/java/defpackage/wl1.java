package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wl1 extends ma2 {
    public static final AtomicInteger C0 = new AtomicInteger();
    public boolean A0;
    public boolean B0;
    public final int b0;
    public final int c0;
    public final Uri d0;
    public final boolean e0;
    public final int f0;
    public final bn0 g0;
    public final in0 h0;
    public final dy i0;
    public final boolean j0;
    public final boolean k0;
    public final xb4 l0;
    public final tl1 m0;
    public final List n0;
    public final ly0 o0;
    public final nr1 p0;
    public final jx2 q0;
    public final boolean r0;
    public final boolean s0;
    public dy t0;
    public wm1 u0;
    public int v0;
    public boolean w0;
    public volatile boolean x0;
    public boolean y0;
    public st1 z0;

    public wl1(tl1 tl1Var, bn0 bn0Var, in0 in0Var, mc1 mc1Var, boolean z, bn0 bn0Var2, in0 in0Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, xb4 xb4Var, ly0 ly0Var, dy dyVar, nr1 nr1Var, jx2 jx2Var, boolean z6, c73 c73Var) {
        super(bn0Var, in0Var, mc1Var, i, obj, j, j2, j3);
        this.r0 = z;
        this.f0 = i2;
        this.B0 = z3;
        this.c0 = i3;
        this.h0 = in0Var2;
        this.g0 = bn0Var2;
        this.w0 = in0Var2 != null;
        this.s0 = z2;
        this.d0 = uri;
        this.j0 = z5;
        this.l0 = xb4Var;
        this.k0 = z4;
        this.m0 = tl1Var;
        this.n0 = list;
        this.o0 = ly0Var;
        this.i0 = dyVar;
        this.p0 = nr1Var;
        this.q0 = jx2Var;
        this.e0 = z6;
        qt1 qt1Var = st1.S;
        this.z0 = dj3.V;
        this.b0 = C0.getAndIncrement();
    }

    public static byte[] d(String str) {
        if (p26.b(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // defpackage.ma2
    public final boolean b() {
        throw null;
    }

    public final void c(bn0 bn0Var, in0 in0Var, boolean z, boolean z2) {
        in0 in0VarC;
        long j;
        boolean z3 = false;
        if (z) {
            z3 = this.v0 != 0;
            in0VarC = in0Var;
        } else {
            in0VarC = in0Var.c(this.v0);
        }
        try {
            mq0 mq0VarF = f(bn0Var, in0VarC, z2);
            if (z3) {
                mq0VarF.s(this.v0);
            }
            while (!this.x0 && ((u71) this.t0.b).d(mq0VarF, dy.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.U.f & 16384) == 0) {
                            throw e;
                        }
                        ((u71) this.t0.b).g(0L, 0L);
                        j = mq0VarF.U;
                    }
                } catch (Throwable th) {
                    this.v0 = (int) (mq0VarF.U - in0Var.e);
                    throw th;
                }
            }
            j = mq0VarF.U;
            this.v0 = (int) (j - in0Var.e);
            q86.c(bn0Var);
        } catch (Throwable th2) {
            q86.c(bn0Var);
            throw th2;
        }
    }

    @Override // defpackage.x52
    public final void cancelLoad() {
        this.x0 = true;
    }

    public final int e(int i) {
        r26.g(!this.e0);
        if (i >= this.z0.size()) {
            return 0;
        }
        return ((Integer) this.z0.get(i)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:128:0x02af  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c3  */
    public final mq0 f(bn0 bn0Var, in0 in0Var, boolean z) throws IOException {
        int i;
        long j;
        long jO;
        dy dyVar;
        xb4 xb4Var;
        u71 j2Var;
        boolean zF;
        gl0 gl0Var;
        boolean z2;
        int i2;
        o34 o34Var;
        u71 je1Var;
        List list;
        List listSingletonList;
        int i3;
        u71 en2Var;
        long jE = bn0Var.e(in0Var);
        long j2 = this.X;
        xb4 xb4Var2 = this.l0;
        if (z) {
            try {
                xb4Var2.g(j2, this.j0);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e) {
                throw new IOException(e);
            }
        }
        mq0 mq0Var = new mq0(bn0Var, in0Var.e, jE);
        if (this.t0 == null) {
            jx2 jx2Var = this.q0;
            mq0Var.W = 0;
            try {
                jx2Var.D(10);
                mq0Var.j(jx2Var.a, 0, 10, false);
                if (jx2Var.x() == 4801587) {
                    jx2Var.H(3);
                    int iT = jx2Var.t();
                    int i4 = iT + 10;
                    byte[] bArr = jx2Var.a;
                    j = -9223372036854775807L;
                    if (i4 > bArr.length) {
                        jx2Var.D(i4);
                        System.arraycopy(bArr, 0, jx2Var.a, 0, 10);
                    }
                    mq0Var.j(jx2Var.a, 10, iT, false);
                    zk2 zk2VarD = this.p0.d(iT, jx2Var.a);
                    if (zk2VarD == null) {
                        jO = j;
                        break;
                    }
                    yk2[] yk2VarArr = zk2VarD.R;
                    int length = yk2VarArr.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            jO = j;
                            break;
                        }
                        yk2 yk2Var = yk2VarArr[i5];
                        if (yk2Var instanceof va3) {
                            va3 va3Var = (va3) yk2Var;
                            if ("com.apple.streaming.transportStreamTimestamp".equals(va3Var.S)) {
                                System.arraycopy(va3Var.T, 0, jx2Var.a, 0, 8);
                                jx2Var.G(0);
                                jx2Var.F(8);
                                jO = jx2Var.o() & 8589934591L;
                                break;
                            }
                        }
                        i5++;
                    }
                } else {
                    jO = -9223372036854775807L;
                    j = -9223372036854775807L;
                }
            } catch (EOFException unused2) {
                j = -9223372036854775807L;
            }
            mq0Var.W = 0;
            dy dyVar2 = this.i0;
            if (dyVar2 == null) {
                Uri uri = in0Var.a;
                Map mapO = bn0Var.o();
                pq0 pq0Var = (pq0) this.m0;
                pq0Var.getClass();
                mc1 mc1Var = this.U;
                int iD = wa6.d(mc1Var.m);
                List list2 = (List) mapO.get("Content-Type");
                int iD2 = wa6.d((list2 == null || list2.isEmpty()) ? null : (String) list2.get(0));
                int iE = wa6.e(uri);
                ArrayList arrayList = new ArrayList(7);
                pq0.a(iD, arrayList);
                pq0.a(iD2, arrayList);
                pq0.a(iE, arrayList);
                int i6 = 0;
                for (int i7 = 7; i6 < i7; i7 = 7) {
                    pq0.a(pq0.d[i6], arrayList);
                    i6++;
                }
                mq0Var.W = 0;
                int i8 = 0;
                u71 u71Var = null;
                while (true) {
                    int size = arrayList.size();
                    xb4 xb4Var3 = this.l0;
                    if (i8 >= size) {
                        j2 = j2;
                        i = 0;
                        u71Var.getClass();
                        dyVar = new dy(u71Var, mc1Var, xb4Var3, pq0Var.b, pq0Var.c);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i8)).intValue();
                    int i9 = i8;
                    if (iIntValue == 0) {
                        xb4Var = xb4Var3;
                        j2 = j2;
                        arrayList = arrayList;
                        j2Var = new j2();
                    } else if (iIntValue == 1) {
                        xb4Var = xb4Var3;
                        j2 = j2;
                        arrayList = arrayList;
                        j2Var = new l2();
                    } else if (iIntValue == 2) {
                        xb4Var = xb4Var3;
                        j2 = j2;
                        arrayList = arrayList;
                        j2Var = new v8(0);
                    } else if (iIntValue != 7) {
                        List list3 = this.n0;
                        n34 n34Var = o34.B;
                        if (iIntValue == 8) {
                            gl0 gl0Var2 = pq0Var.b;
                            boolean z3 = pq0Var.c;
                            zk2 zk2Var = mc1Var.k;
                            if (zk2Var == null) {
                                gl0Var = gl0Var2;
                            } else {
                                int i10 = 0;
                                while (true) {
                                    yk2[] yk2VarArr2 = zk2Var.R;
                                    gl0Var = gl0Var2;
                                    if (i10 < yk2VarArr2.length) {
                                        yk2 yk2Var2 = yk2VarArr2[i10];
                                        if (yk2Var2 instanceof cn1) {
                                            z2 = !((cn1) yk2Var2).T.isEmpty();
                                            break;
                                        }
                                        i10++;
                                        gl0Var2 = gl0Var;
                                    }
                                }
                                if (z2) {
                                    i2 = 4;
                                } else {
                                    i2 = 0;
                                }
                                if (z3) {
                                    o34Var = gl0Var;
                                } else {
                                    i2 |= 32;
                                    o34Var = n34Var;
                                }
                                int i11 = i2;
                                if (list3 != null) {
                                    list = list3;
                                } else {
                                    list = dj3.V;
                                }
                                je1Var = new je1(o34Var, i11, xb4Var3, list, null);
                                xb4Var = xb4Var3;
                            }
                            z2 = false;
                            if (z2) {
                                i2 = 4;
                            } else {
                                i2 = 0;
                            }
                            if (z3) {
                                i2 |= 32;
                                o34Var = n34Var;
                            } else {
                                o34Var = gl0Var;
                            }
                            int i12 = i2;
                            if (list3 != null) {
                                list = list3;
                            } else {
                                list = dj3.V;
                            }
                            je1Var = new je1(o34Var, i12, xb4Var3, list, null);
                            xb4Var = xb4Var3;
                        } else if (iIntValue == 11) {
                            gl0 gl0Var3 = pq0Var.b;
                            boolean z4 = pq0Var.c;
                            if (list3 != null) {
                                i3 = 48;
                                listSingletonList = list3;
                            } else {
                                lc1 lc1Var = new lc1();
                                lc1Var.l = nl2.n("application/cea-608");
                                listSingletonList = Collections.singletonList(new mc1(lc1Var));
                                i3 = 16;
                            }
                            String str = mc1Var.j;
                            xb4Var = xb4Var3;
                            if (!TextUtils.isEmpty(str)) {
                                if (nl2.b(str, "audio/mp4a-latm") == null) {
                                    i3 |= 2;
                                }
                                if (nl2.b(str, "video/avc") == null) {
                                    i3 |= 4;
                                }
                            }
                            je1Var = new al4(2, !z4 ? 1 : 0, !z4 ? n34Var : gl0Var3, xb4Var, new jf4(i3, listSingletonList, 4));
                        } else if (iIntValue != 13) {
                            xb4Var = xb4Var3;
                            j2 = j2;
                            arrayList = arrayList;
                            j2Var = null;
                        } else {
                            j2 = j2;
                            arrayList = arrayList;
                            j2Var = new h45(mc1Var.d, xb4Var3, pq0Var.b, pq0Var.c);
                            xb4Var = xb4Var3;
                        }
                        j2Var = je1Var;
                    } else {
                        xb4Var = xb4Var3;
                        j2 = j2;
                        arrayList = arrayList;
                        j2Var = new en2(0L);
                    }
                    j2Var.getClass();
                    try {
                        zF = j2Var.f(mq0Var);
                        i = 0;
                        mq0Var.W = 0;
                    } catch (EOFException unused3) {
                        i = 0;
                        mq0Var.W = 0;
                        zF = false;
                    } catch (Throwable th) {
                        mq0Var.W = 0;
                        throw th;
                    }
                    if (zF) {
                        dyVar = new dy(j2Var, mc1Var, xb4Var, pq0Var.b, pq0Var.c);
                        break;
                    }
                    mc1 mc1Var2 = mc1Var;
                    if (u71Var == null && (iIntValue == iD || iIntValue == iD2 || iIntValue == iE || iIntValue == 11)) {
                        u71Var = j2Var;
                    }
                    i8 = i9 + 1;
                    mc1Var = mc1Var2;
                    arrayList = arrayList;
                    j2 = j2;
                }
            } else {
                gl0 gl0Var4 = (gl0) dyVar2.e;
                u71 u71Var2 = (u71) dyVar2.b;
                u71 u71VarB = u71Var2.b();
                r26.g(!((u71VarB instanceof al4) || (u71VarB instanceof je1)));
                r26.f("Can't recreate wrapped extractors. Outer type: " + u71Var2.getClass(), u71Var2.b() == u71Var2);
                if (u71Var2 instanceof h45) {
                    en2Var = new h45(((mc1) dyVar2.c).d, (xb4) dyVar2.d, gl0Var4, dyVar2.a);
                } else if (u71Var2 instanceof v8) {
                    en2Var = new v8(0);
                } else if (u71Var2 instanceof j2) {
                    en2Var = new j2();
                } else if (u71Var2 instanceof l2) {
                    en2Var = new l2();
                } else {
                    if (!(u71Var2 instanceof en2)) {
                        throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(u71Var2.getClass().getSimpleName()));
                    }
                    en2Var = new en2(0);
                }
                dyVar = new dy(en2Var, (mc1) dyVar2.c, (xb4) dyVar2.d, gl0Var4, dyVar2.a);
                j2 = j2;
                i = 0;
            }
            dy dyVar3 = dyVar;
            this.t0 = dyVar3;
            u71 u71VarB2 = ((u71) dyVar3.b).b();
            if ((((u71VarB2 instanceof v8) || (u71VarB2 instanceof j2) || (u71VarB2 instanceof l2) || (u71VarB2 instanceof en2)) ? 1 : i) != 0) {
                wm1 wm1Var = this.u0;
                long jB = jO != j ? xb4Var2.b(jO) : j2;
                if (wm1Var.M0 != jB) {
                    wm1Var.M0 = jB;
                    vm1[] vm1VarArr = wm1Var.m0;
                    int length2 = vm1VarArr.length;
                    for (int i13 = i; i13 < length2; i13++) {
                        vm1 vm1Var = vm1VarArr[i13];
                        if (vm1Var.F != jB) {
                            vm1Var.F = jB;
                            vm1Var.z = true;
                        }
                    }
                }
            } else {
                wm1 wm1Var2 = this.u0;
                if (wm1Var2.M0 != 0) {
                    wm1Var2.M0 = 0L;
                    vm1[] vm1VarArr2 = wm1Var2.m0;
                    int length3 = vm1VarArr2.length;
                    for (int i14 = i; i14 < length3; i14++) {
                        vm1 vm1Var2 = vm1VarArr2[i14];
                        if (vm1Var2.F != 0) {
                            vm1Var2.F = 0L;
                            vm1Var2.z = true;
                        }
                    }
                }
            }
            this.u0.o0.clear();
            ((u71) this.t0.b).l(this.u0);
        } else {
            i = 0;
        }
        wm1 wm1Var3 = this.u0;
        ly0 ly0Var = wm1Var3.N0;
        ly0 ly0Var2 = this.o0;
        if (!lw4.a(ly0Var, ly0Var2)) {
            wm1Var3.N0 = ly0Var2;
            int i15 = i;
            while (true) {
                vm1[] vm1VarArr3 = wm1Var3.m0;
                if (i15 >= vm1VarArr3.length) {
                    break;
                }
                if (wm1Var3.F0[i15]) {
                    vm1 vm1Var3 = vm1VarArr3[i15];
                    vm1Var3.I = ly0Var2;
                    vm1Var3.z = true;
                }
                i15++;
            }
        }
        return mq0Var;
    }

    @Override // defpackage.x52
    public final void load() {
        dy dyVar;
        this.u0.getClass();
        if (this.t0 == null && (dyVar = this.i0) != null) {
            u71 u71VarB = ((u71) dyVar.b).b();
            if ((u71VarB instanceof al4) || (u71VarB instanceof je1)) {
                this.t0 = this.i0;
                this.w0 = false;
            }
        }
        in0 in0Var = this.h0;
        bn0 bn0Var = this.g0;
        if (this.w0) {
            bn0Var.getClass();
            in0Var.getClass();
            c(bn0Var, in0Var, this.s0, false);
            this.v0 = 0;
            this.w0 = false;
        }
        if (this.x0) {
            return;
        }
        if (!this.k0) {
            c(this.Z, this.S, this.r0, true);
        }
        this.y0 = !this.x0;
    }
}
