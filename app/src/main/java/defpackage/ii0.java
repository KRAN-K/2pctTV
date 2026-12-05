package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ii0 {
    public int A;
    public float B;
    public final int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public final oh0 I;
    public final oh0 J;
    public final oh0 K;
    public final oh0 L;
    public final oh0 M;
    public final oh0 N;
    public final oh0 O;
    public final oh0 P;
    public final oh0[] Q;
    public final ArrayList R;
    public final boolean[] S;
    public ii0 T;
    public int U;
    public int V;
    public float W;
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public r70 b;
    public int b0;
    public r70 c;
    public int c0;
    public float d0;
    public float e0;
    public View f0;
    public int g0;
    public String h0;
    public int i0;
    public String j;
    public int j0;
    public boolean k;
    public final float[] k0;
    public boolean l;
    public final ii0[] l0;
    public boolean m;
    public final ii0[] m0;
    public boolean n;
    public int n0;
    public int o;
    public int o0;
    public int p;
    public final int[] p0;
    public int q;
    public int r;
    public int s;
    public final int[] t;
    public int u;
    public int v;
    public float w;
    public int x;
    public int y;
    public float z;
    public boolean a = false;
    public hn1 d = null;
    public px4 e = null;
    public final boolean[] f = {true, true};
    public boolean g = true;
    public int h = -1;
    public int i = -1;

    public ii0() {
        new HashMap();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = new int[2];
        this.u = 0;
        this.v = 0;
        this.w = 1.0f;
        this.x = 0;
        this.y = 0;
        this.z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = Float.NaN;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        oh0 oh0Var = new oh0(this, 2);
        this.I = oh0Var;
        oh0 oh0Var2 = new oh0(this, 3);
        this.J = oh0Var2;
        oh0 oh0Var3 = new oh0(this, 4);
        this.K = oh0Var3;
        oh0 oh0Var4 = new oh0(this, 5);
        this.L = oh0Var4;
        oh0 oh0Var5 = new oh0(this, 6);
        this.M = oh0Var5;
        oh0 oh0Var6 = new oh0(this, 8);
        this.N = oh0Var6;
        oh0 oh0Var7 = new oh0(this, 9);
        this.O = oh0Var7;
        oh0 oh0Var8 = new oh0(this, 7);
        this.P = oh0Var8;
        this.Q = new oh0[]{oh0Var, oh0Var3, oh0Var2, oh0Var4, oh0Var5, oh0Var8};
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        this.S = new boolean[2];
        this.p0 = new int[]{1, 1};
        this.T = null;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        this.g0 = 0;
        this.h0 = null;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = new float[]{-1.0f, -1.0f};
        this.l0 = new ii0[]{null, null};
        this.m0 = new ii0[]{null, null};
        this.n0 = -1;
        this.o0 = -1;
        arrayList.add(oh0Var);
        arrayList.add(oh0Var2);
        arrayList.add(oh0Var3);
        arrayList.add(oh0Var4);
        arrayList.add(oh0Var6);
        arrayList.add(oh0Var7);
        arrayList.add(oh0Var8);
        arrayList.add(oh0Var5);
    }

    public static void G(int i, int i2, String str, StringBuilder sb) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public static void H(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void o(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, float f, int i6) {
        String str2;
        sb.append(str);
        sb.append(" :  {\n");
        if (i6 == 1) {
            str2 = "FIXED";
        } else if (i6 == 2) {
            str2 = "WRAP_CONTENT";
        } else if (i6 == 3) {
            str2 = "MATCH_CONSTRAINT";
        } else {
            if (i6 != 4) {
                throw null;
            }
            str2 = "MATCH_PARENT";
        }
        if (!"FIXED".equals(str2)) {
            sc0.u(sb, "      behavior", " :   ", str2, ",\n");
        }
        G(i, 0, "      size", sb);
        G(i2, 0, "      min", sb);
        G(i3, Integer.MAX_VALUE, "      max", sb);
        G(i4, 0, "      matchMin", sb);
        G(i5, 0, "      matchDef", sb);
        H(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void p(StringBuilder sb, String str, oh0 oh0Var) {
        if (oh0Var.f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(oh0Var.f);
        sb.append("'");
        if (oh0Var.h != Integer.MIN_VALUE || oh0Var.g != 0) {
            sb.append(",");
            sb.append(oh0Var.g);
            if (oh0Var.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(oh0Var.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public boolean A() {
        if (this.k) {
            return true;
        }
        return this.I.c && this.K.c;
    }

    public boolean B() {
        if (this.l) {
            return true;
        }
        return this.J.c && this.L.c;
    }

    public void C() {
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.T = null;
        this.D = Float.NaN;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        int[] iArr = this.p0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f0 = null;
        this.g0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        float[] fArr = this.k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.o = -1;
        this.p = -1;
        int[] iArr2 = this.C;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.r = 0;
        this.s = 0;
        this.w = 1.0f;
        this.z = 1.0f;
        this.v = Integer.MAX_VALUE;
        this.y = Integer.MAX_VALUE;
        this.u = 0;
        this.x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.F = false;
        boolean[] zArr2 = this.S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr3 = this.t;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.h = -1;
        this.i = -1;
    }

    public final void D() {
        ii0 ii0Var = this.T;
        if (ii0Var != null && (ii0Var instanceof ji0)) {
            ((ji0) ii0Var).getClass();
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((oh0) arrayList.get(i)).j();
        }
    }

    public final void E() {
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            oh0 oh0Var = (oh0) arrayList.get(i);
            oh0Var.c = false;
            oh0Var.b = 0;
        }
    }

    public void F(ah2 ah2Var) {
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.P.k();
        this.N.k();
        this.O.k();
    }

    public final void I(int i) {
        this.a0 = i;
        this.E = i > 0;
    }

    public final void J(int i, int i2) {
        if (this.k) {
            return;
        }
        this.I.l(i);
        this.K.l(i2);
        this.Y = i;
        this.U = i2 - i;
        this.k = true;
    }

    public final void K(int i, int i2) {
        if (this.l) {
            return;
        }
        this.J.l(i);
        this.L.l(i2);
        this.Z = i;
        this.V = i2 - i;
        if (this.E) {
            this.M.l(i + this.a0);
        }
        this.l = true;
    }

    public final void L(int i) {
        this.V = i;
        int i2 = this.c0;
        if (i < i2) {
            this.V = i2;
        }
    }

    public final void M(int i) {
        this.p0[0] = i;
    }

    public final void N(int i) {
        this.p0[1] = i;
    }

    public final void O(int i) {
        this.U = i;
        int i2 = this.b0;
        if (i < i2) {
            this.U = i2;
        }
    }

    public void P(boolean z, boolean z2) {
        int i;
        int i2;
        hn1 hn1Var = this.d;
        boolean z3 = z & hn1Var.g;
        px4 px4Var = this.e;
        boolean z4 = z2 & px4Var.g;
        int i3 = hn1Var.h.g;
        int i4 = px4Var.h.g;
        int i5 = hn1Var.i.g;
        int i6 = px4Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.Y = i3;
        }
        if (z4) {
            this.Z = i4;
        }
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.U)) {
                i8 = i2;
            }
            this.U = i8;
            int i10 = this.b0;
            if (i8 < i10) {
                this.U = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.V)) {
                i9 = i;
            }
            this.V = i9;
            int i11 = this.c0;
            if (i9 < i11) {
                this.V = i11;
            }
        }
    }

    public void Q(p32 p32Var, boolean z) {
        int i;
        int i2;
        px4 px4Var;
        hn1 hn1Var;
        p32Var.getClass();
        int iN = p32.n(this.I);
        int iN2 = p32.n(this.J);
        int iN3 = p32.n(this.K);
        int iN4 = p32.n(this.L);
        if (z && (hn1Var = this.d) != null) {
            tt0 tt0Var = hn1Var.h;
            if (tt0Var.j) {
                tt0 tt0Var2 = hn1Var.i;
                if (tt0Var2.j) {
                    iN = tt0Var.g;
                    iN3 = tt0Var2.g;
                }
            }
        }
        if (z && (px4Var = this.e) != null) {
            tt0 tt0Var3 = px4Var.h;
            if (tt0Var3.j) {
                tt0 tt0Var4 = px4Var.i;
                if (tt0Var4.j) {
                    iN2 = tt0Var3.g;
                    iN4 = tt0Var4.g;
                }
            }
        }
        int i3 = iN4 - iN2;
        if (iN3 - iN < 0 || i3 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i4 = iN3 - iN;
        int i5 = iN4 - iN2;
        this.Y = iN;
        this.Z = iN2;
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        int i6 = iArr[0];
        if (i6 == 1 && i4 < (i2 = this.U)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.V)) {
            i5 = i;
        }
        this.U = i4;
        this.V = i5;
        int i7 = this.c0;
        if (i5 < i7) {
            this.V = i7;
        }
        int i8 = this.b0;
        if (i4 < i8) {
            this.U = i8;
        }
        int i9 = this.v;
        if (i9 > 0 && i6 == 3) {
            this.U = Math.min(this.U, i9);
        }
        int i10 = this.y;
        if (i10 > 0 && iArr[1] == 3) {
            this.V = Math.min(this.V, i10);
        }
        int i11 = this.U;
        if (i4 != i11) {
            this.h = i11;
        }
        int i12 = this.V;
        if (i5 != i12) {
            this.i = i12;
        }
    }

    public final void a(ji0 ji0Var, p32 p32Var, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            lj5.a(ji0Var, p32Var, this);
            hashSet.remove(this);
            b(p32Var, ji0Var.W(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.I.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((oh0) it.next()).d.a(ji0Var, p32Var, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.K.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((oh0) it2.next()).d.a(ji0Var, p32Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.J.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((oh0) it3.next()).d.a(ji0Var, p32Var, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.L.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((oh0) it4.next()).d.a(ji0Var, p32Var, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.M.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((oh0) it5.next()).d.a(ji0Var, p32Var, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0204  */
    /* JADX WARN: Code duplicated, block: B:125:0x020c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0215  */
    /* JADX WARN: Code duplicated, block: B:130:0x021b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0226  */
    /* JADX WARN: Code duplicated, block: B:134:0x0232  */
    /* JADX WARN: Code duplicated, block: B:135:0x023b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0261  */
    /* JADX WARN: Code duplicated, block: B:157:0x028b  */
    /* JADX WARN: Code duplicated, block: B:161:0x029a  */
    /* JADX WARN: Code duplicated, block: B:164:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:168:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:170:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:187:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:250:0x03b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x03c7 A[PHI: r13
  0x03c7: PHI (r13v37 int) = (r13v22 int), (r13v22 int), (r13v34 int), (r13v22 int), (r13v22 int), (r13v22 int), (r13v22 int), (r13v22 int) binds: [B:257:0x03cf, B:258:0x03d1, B:252:0x03bb, B:239:0x0390, B:245:0x039e, B:247:0x03a2, B:248:0x03a4, B:244:0x039a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:257:0x03cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x03d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:272:0x040d  */
    /* JADX WARN: Code duplicated, block: B:274:0x0412 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x0416  */
    /* JADX WARN: Code duplicated, block: B:279:0x041a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0426  */
    /* JADX WARN: Code duplicated, block: B:287:0x042e  */
    /* JADX WARN: Code duplicated, block: B:290:0x0434  */
    /* JADX WARN: Code duplicated, block: B:292:0x0437  */
    /* JADX WARN: Code duplicated, block: B:295:0x0453  */
    /* JADX WARN: Code duplicated, block: B:314:0x049a  */
    /* JADX WARN: Code duplicated, block: B:330:0x0537  */
    /* JADX WARN: Code duplicated, block: B:346:0x058a  */
    /* JADX WARN: Code duplicated, block: B:349:0x059c  */
    /* JADX WARN: Code duplicated, block: B:352:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:374:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:376:0x05db  */
    /* JADX WARN: Code duplicated, block: B:378:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:380:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:382:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:383:0x0605  */
    /* JADX WARN: Code duplicated, block: B:389:0x0661  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    /* JADX WARN: Code duplicated, block: B:391:0x0667  */
    /* JADX WARN: Code duplicated, block: B:393:0x066e  */
    /* JADX WARN: Code duplicated, block: B:394:0x0697  */
    /* JADX WARN: Code duplicated, block: B:397:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:400:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x010f  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0129  */
    /* JADX WARN: Code duplicated, block: B:79:0x0141  */
    /* JADX WARN: Code duplicated, block: B:82:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0164  */
    /* JADX WARN: Code duplicated, block: B:89:0x016f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r58v0, types: [ii0] */
    public void b(p32 p32Var, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean[] zArr;
        int i5;
        int i6;
        boolean z2;
        HashSet hashSet;
        ii0 ii0Var;
        ji0 ji0Var;
        WeakReference weakReference;
        WeakReference weakReference2;
        ii0 ii0Var2;
        ji0 ji0Var2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        boolean[] zArr2;
        oh0 oh0Var;
        boolean[] zArr3;
        boolean z3;
        boolean z4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        boolean z5;
        int i13;
        boolean z6;
        float f;
        int i14;
        int i15;
        oh0 oh0Var2;
        int i16;
        int i17;
        int i18;
        boolean z7;
        int i19;
        boolean z8;
        boolean z9;
        oh0 oh0Var3;
        int i20;
        oh0 oh0Var4;
        ox3 ox3Var;
        ox3 ox3Var2;
        ox3 ox3Var3;
        boolean z10;
        ?? r3;
        ?? r4;
        int i21;
        ox3 ox3Var4;
        ox3 ox3Var5;
        ox3 ox3Var6;
        int i22;
        int i23;
        boolean z11;
        int i24;
        ox3 ox3Var7;
        oh0 oh0Var5;
        ?? r27;
        px4 px4Var;
        boolean z12;
        hn1 hn1Var;
        int i25;
        int i26;
        boolean zX;
        int i27;
        boolean zY;
        hn1 hn1Var2;
        px4 px4Var2;
        boolean z13;
        ArrayList arrayList;
        int size;
        int i28;
        HashSet hashSet2;
        p32 p32Var2 = p32Var;
        oh0 oh0Var6 = this.I;
        ox3 ox3VarK = p32Var2.k(oh0Var6);
        oh0 oh0Var7 = this.K;
        ox3 ox3VarK2 = p32Var2.k(oh0Var7);
        oh0 oh0Var8 = this.J;
        ox3 ox3VarK3 = p32Var2.k(oh0Var8);
        oh0 oh0Var9 = this.L;
        ox3 ox3VarK4 = p32Var2.k(oh0Var9);
        oh0 oh0Var10 = this.M;
        ox3 ox3VarK5 = p32Var2.k(oh0Var10);
        ii0 ii0Var3 = this.T;
        if (ii0Var3 != null) {
            int[] iArr2 = ii0Var3.p0;
            i = 0;
            i3 = iArr2[0] == 2 ? 1 : 0;
            int i29 = iArr2[1] == 2 ? 1 : 0;
            int i30 = this.q;
            if (i30 != 1) {
                if (i30 == 2) {
                    i3 = 0;
                } else if (i30 != 3) {
                }
                i2 = i29;
            } else {
                i2 = 0;
            }
            i4 = this.g0;
            zArr = this.S;
            i5 = i2;
            if (i4 == 8) {
                arrayList = this.R;
                size = arrayList.size();
                i6 = i3;
                i28 = i;
                while (true) {
                    if (i28 < size) {
                        if (!zArr[i] || zArr[1]) {
                            break;
                            break;
                        }
                        return;
                    }
                    int i31 = size;
                    hashSet2 = ((oh0) arrayList.get(i28)).a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        break;
                    }
                    i28++;
                    size = i31;
                }
            } else {
                i6 = i3;
            }
            z2 = this.k;
            if (z2 || this.l) {
                if (z2) {
                    p32Var2.d(ox3VarK, this.Y);
                    p32Var2.d(ox3VarK2, this.Y + this.U);
                    if (i6 != 0 && (ii0Var2 = this.T) != null) {
                        ji0Var2 = (ji0) ii0Var2;
                        weakReference3 = ji0Var2.H0;
                        if (weakReference3 != null || weakReference3.get() == null || oh0Var6.d() > ((oh0) ji0Var2.H0.get()).d()) {
                            ji0Var2.H0 = new WeakReference(oh0Var6);
                        }
                        weakReference4 = ji0Var2.J0;
                        if (weakReference4 != null || weakReference4.get() == null || oh0Var7.d() > ((oh0) ji0Var2.J0.get()).d()) {
                            ji0Var2.J0 = new WeakReference(oh0Var7);
                        }
                    }
                }
                if (this.l) {
                    p32Var2.d(ox3VarK3, this.Z);
                    p32Var2.d(ox3VarK4, this.Z + this.V);
                    hashSet = oh0Var10.a;
                    if (hashSet != null && hashSet.size() > 0) {
                        p32Var2.d(ox3VarK5, this.Z + this.a0);
                    }
                    if (i5 != 0 && (ii0Var = this.T) != null) {
                        ji0Var = (ji0) ii0Var;
                        weakReference = ji0Var.G0;
                        if (weakReference != null || weakReference.get() == null || oh0Var8.d() > ((oh0) ji0Var.G0.get()).d()) {
                            ji0Var.G0 = new WeakReference(oh0Var8);
                        }
                        weakReference2 = ji0Var.I0;
                        if (weakReference2 != null || weakReference2.get() == null || oh0Var9.d() > ((oh0) ji0Var.I0.get()).d()) {
                            ji0Var.I0 = new WeakReference(oh0Var9);
                        }
                    }
                }
                if (this.k && this.l) {
                    ?? r12 = i;
                    this.k = r12;
                    this.l = r12;
                    return;
                }
            }
            zArr2 = this.f;
            if (z || (hn1Var2 = this.d) == null || (px4Var2 = this.e) == null) {
                oh0Var = oh0Var10;
                zArr3 = zArr2;
            } else {
                oh0Var = oh0Var10;
                tt0 tt0Var = hn1Var2.h;
                zArr3 = zArr2;
                if (tt0Var.j && hn1Var2.i.j && px4Var2.h.j && px4Var2.i.j) {
                    p32Var2.d(ox3VarK, tt0Var.g);
                    p32Var2.d(ox3VarK2, this.d.i.g);
                    p32Var2.d(ox3VarK3, this.e.h.g);
                    p32Var2.d(ox3VarK4, this.e.i.g);
                    p32Var2.d(ox3VarK5, this.e.k.g);
                    if (this.T == null) {
                        z13 = false;
                    } else {
                        if (i6 != 0 && zArr3[0] && !x()) {
                            p32Var2.f(p32Var2.k(this.T.K), ox3VarK2, 0, 8);
                        }
                        if (i5 == 0 || !zArr3[1] || y()) {
                            z13 = false;
                        } else {
                            z13 = false;
                            p32Var2.f(p32Var2.k(this.T.L), ox3VarK4, 0, 8);
                        }
                    }
                    this.k = z13;
                    this.l = z13;
                    return;
                }
            }
            if (this.T != null) {
                if (w(0)) {
                    ((ji0) this.T).R(this, 0);
                    zX = true;
                    i27 = 1;
                } else {
                    zX = x();
                    i27 = 1;
                }
                if (w(i27)) {
                    ((ji0) this.T).R(this, i27);
                    zY = true;
                } else {
                    zY = y();
                }
                if (zX && i6 != 0 && this.g0 != 8 && oh0Var6.f == null && oh0Var7.f == null) {
                    p32Var2.f(p32Var2.k(this.T.K), ox3VarK2, 0, 1);
                }
                if (!zY && i5 != 0 && this.g0 != 8 && oh0Var8.f == null && oh0Var9.f == null && oh0Var == null) {
                    p32Var2.f(p32Var2.k(this.T.L), ox3VarK4, 0, 1);
                }
                z4 = zY;
                z3 = zX;
            } else {
                oh0Var6 = oh0Var6;
                z3 = false;
                z4 = false;
            }
            i7 = this.U;
            i8 = this.b0;
            if (i7 >= i8) {
                i8 = i7;
            }
            i9 = this.V;
            i10 = this.c0;
            if (i9 < i10) {
                i11 = i10;
            } else {
                i11 = i9;
            }
            iArr = this.p0;
            i12 = iArr[0];
            if (i12 != 3) {
                z5 = true;
            } else {
                z5 = false;
            }
            i13 = iArr[1];
            if (i13 != 3) {
                z6 = true;
            } else {
                z6 = false;
            }
            int i32 = this.X;
            this.A = i32;
            f = this.W;
            this.B = f;
            i14 = this.r;
            i15 = this.s;
            if (f > 0.0f) {
                oh0Var2 = oh0Var9;
                if (this.g0 != 8) {
                    if (i12 == 3 || i14 != 0) {
                        i17 = i14;
                    } else {
                        i17 = 3;
                    }
                    if (i13 == 3 || i15 != 0) {
                        i26 = i15;
                    } else {
                        i26 = 3;
                    }
                    if (i12 == 3 || i13 != 3 || i17 != 3 || i26 != 3) {
                        if (i12 != 3 && i17 == 3) {
                            this.A = 0;
                            i8 = (int) (f * i9);
                            if (i13 != 3) {
                                oh0Var = oh0Var;
                                i16 = i11;
                                i17 = 4;
                                z7 = false;
                            }
                            i18 = i26;
                            int[] iArr3 = this.t;
                            iArr3[0] = i17;
                            iArr3[1] = i18;
                            if (z7) {
                                int i33 = this.A;
                                i19 = -1;
                                if (i33 != 0) {
                                }
                                if (z7) {
                                    z8 = false;
                                } else {
                                    z8 = false;
                                }
                                if (iArr[0] == 2) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                if (z9) {
                                    i8 = 0;
                                }
                                oh0Var3 = this.P;
                                boolean z14 = !oh0Var3.h();
                                char c = '\b';
                                boolean z15 = zArr[0];
                                boolean z16 = zArr[1];
                                i20 = this.o;
                                int[] iArr4 = this.C;
                                if (i20 != 2) {
                                    oh0Var4 = oh0Var;
                                    ox3Var = ox3VarK;
                                    ox3Var2 = ox3VarK2;
                                    ox3Var3 = ox3VarK5;
                                    z10 = z3;
                                    r3 = i6;
                                    r4 = i5;
                                    i21 = i17;
                                } else {
                                    oh0Var4 = oh0Var;
                                    ox3Var = ox3VarK;
                                    ox3Var2 = ox3VarK2;
                                    ox3Var3 = ox3VarK5;
                                    z10 = z3;
                                    r3 = i6;
                                    r4 = i5;
                                    i21 = i17;
                                }
                                if (z) {
                                    ox3Var4 = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x058a: MOVE (r5v1 'ox3Var4' ox3) = (r33v0 ox3) (LINE:1419) in method: ii0.b(p32, boolean):void, file: classes.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r33v0 ox3
                                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 1912
                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.ii0.b(p32, boolean):void");
                                }

                                public boolean c() {
                                    return this.g0 != 8;
                                }

                                /* JADX WARN: Code duplicated, block: B:220:0x03c5  */
                                /* JADX WARN: Code duplicated, block: B:222:0x03c9  */
                                /* JADX WARN: Code duplicated, block: B:229:0x03dd  */
                                /* JADX WARN: Code duplicated, block: B:231:0x0402  */
                                /* JADX WARN: Code duplicated, block: B:240:0x041f  */
                                /* JADX WARN: Code duplicated, block: B:257:0x0452  */
                                /* JADX WARN: Code duplicated, block: B:259:0x0458  */
                                /* JADX WARN: Code duplicated, block: B:270:0x046d  */
                                /* JADX WARN: Code duplicated, block: B:275:0x0477  */
                                /* JADX WARN: Code duplicated, block: B:277:0x047b  */
                                /* JADX WARN: Code duplicated, block: B:278:0x047d  */
                                /* JADX WARN: Code duplicated, block: B:281:0x0485  */
                                /* JADX WARN: Code duplicated, block: B:287:0x0493 A[PHI: r3
  0x0493: PHI (r3v17 int) = (r3v16 int), (r3v21 int), (r3v21 int), (r3v21 int) binds: [B:280:0x0483, B:282:0x0489, B:283:0x048b, B:285:0x048f] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Code duplicated, block: B:290:0x04a5 A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:291:0x04a7  */
                                /* JADX WARN: Code duplicated, block: B:292:0x04ac  */
                                /* JADX WARN: Code duplicated, block: B:294:0x04af  */
                                /* JADX WARN: Code duplicated, block: B:303:0x04c6  */
                                /* JADX WARN: Code duplicated, block: B:337:0x0521  */
                                public final void d(p32 p32Var, boolean z, boolean z2, boolean z3, boolean z4, ox3 ox3Var, ox3 ox3Var2, int i, boolean z5, oh0 oh0Var, oh0 oh0Var2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f2, boolean z11) {
                                    boolean z12;
                                    boolean z13;
                                    int iMin;
                                    boolean z14;
                                    int i10;
                                    int i11;
                                    boolean z15;
                                    ox3 ox3VarK;
                                    ox3 ox3VarK2;
                                    oh0 oh0Var3;
                                    ox3 ox3Var3;
                                    int i12;
                                    int i13;
                                    boolean z16;
                                    boolean z17;
                                    boolean z18;
                                    boolean z19;
                                    ii0 ii0Var;
                                    boolean z20;
                                    int iMin2;
                                    boolean z21;
                                    int i14;
                                    int iE;
                                    int i15;
                                    int i16;
                                    HashSet hashSet;
                                    boolean z22;
                                    int i17;
                                    int i18;
                                    int i19;
                                    int i20;
                                    int i21;
                                    boolean z23;
                                    boolean z24;
                                    int i22;
                                    p32Var = p32Var;
                                    int i23 = i8;
                                    int i24 = i9;
                                    ox3 ox3VarK3 = p32Var.k(oh0Var);
                                    ox3 ox3VarK4 = p32Var.k(oh0Var2);
                                    ox3 ox3VarK5 = p32Var.k(oh0Var.f);
                                    ox3 ox3VarK6 = p32Var.k(oh0Var2.f);
                                    boolean zH = oh0Var.h();
                                    boolean zH2 = oh0Var2.h();
                                    boolean zH3 = this.P.h();
                                    int i25 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
                                    if (zH3) {
                                        i25++;
                                    }
                                    int i26 = i25;
                                    int i27 = z6 ? 3 : i6;
                                    int iB = t00.B(i);
                                    boolean z25 = (iB == 0 || iB == 1 || iB != 2 || i27 == 4) ? false : true;
                                    int i28 = this.h;
                                    if (i28 == -1 || !z) {
                                        i28 = i3;
                                        z12 = z25;
                                    } else {
                                        this.h = -1;
                                        z12 = false;
                                    }
                                    int i29 = this.i;
                                    if (i29 == -1 || z) {
                                        z13 = z12;
                                    } else {
                                        this.i = -1;
                                        i28 = i29;
                                        z13 = false;
                                    }
                                    boolean z26 = z13;
                                    if (this.g0 == 8) {
                                        z14 = false;
                                        iMin = 0;
                                    } else {
                                        iMin = i28;
                                        z14 = z26;
                                    }
                                    if (z11) {
                                        if (!zH && !zH2 && !zH3) {
                                            p32Var.d(ox3VarK3, i2);
                                        } else if (zH && !zH2) {
                                            i10 = 8;
                                            p32Var.e(ox3VarK3, ox3VarK5, oh0Var.e(), 8);
                                        }
                                        i10 = 8;
                                    } else {
                                        i10 = 8;
                                    }
                                    if (z14 != 0) {
                                        if (i26 == 2 || z6 || !(i27 == 1 || i27 == 0)) {
                                            if (i23 == -2) {
                                                i23 = iMin;
                                            }
                                            if (i24 == -2) {
                                                i24 = iMin;
                                            }
                                            if (iMin > 0 && i27 != 1) {
                                                iMin = 0;
                                            }
                                            if (i23 > 0) {
                                                p32Var.f(ox3VarK4, ox3VarK3, i23, 8);
                                                iMin = Math.max(iMin, i23);
                                            }
                                            if (i24 > 0) {
                                                if (!z2 || i27 != 1) {
                                                    p32Var.g(ox3VarK4, ox3VarK3, i24, 8);
                                                }
                                                iMin = Math.min(iMin, i24);
                                            }
                                            if (i27 == 1) {
                                                if (z2) {
                                                    p32Var.e(ox3VarK4, ox3VarK3, iMin, 8);
                                                } else if (z8) {
                                                    p32Var.e(ox3VarK4, ox3VarK3, iMin, 5);
                                                    p32Var.g(ox3VarK4, ox3VarK3, iMin, 8);
                                                } else {
                                                    p32Var.e(ox3VarK4, ox3VarK3, iMin, 5);
                                                    p32Var.g(ox3VarK4, ox3VarK3, iMin, 8);
                                                }
                                            } else if (i27 == 2) {
                                                int i30 = oh0Var.e;
                                                if (i30 == 3 || i30 == 5) {
                                                    ox3VarK = p32Var.k(this.T.i(3));
                                                    ox3VarK2 = p32Var.k(this.T.i(5));
                                                } else {
                                                    ox3VarK = p32Var.k(this.T.i(2));
                                                    ox3VarK2 = p32Var.k(this.T.i(4));
                                                }
                                                ug ugVarL = p32Var.l();
                                                int i31 = i23;
                                                ugVarL.d.g(ox3VarK4, -1.0f);
                                                ugVarL.d.g(ox3VarK3, 1.0f);
                                                ugVarL.d.g(ox3VarK2, f2);
                                                ugVarL.d.g(ox3VarK, -f2);
                                                p32Var.c(ugVarL);
                                                if (z2) {
                                                    z14 = false;
                                                }
                                                z15 = z4;
                                                i11 = i31;
                                            } else {
                                                i11 = i23;
                                                z15 = true;
                                            }
                                        } else {
                                            int iMax = Math.max(i23, iMin);
                                            if (i24 > 0) {
                                                iMax = Math.min(i24, iMax);
                                            }
                                            p32Var.e(ox3VarK4, ox3VarK3, iMax, 8);
                                            z15 = z4;
                                            i11 = i23;
                                            z14 = false;
                                        }
                                        if (z11 || z8) {
                                            boolean z27 = z15;
                                            if (i26 >= 2 && z2 && z27) {
                                                p32Var.f(ox3VarK3, ox3Var, 0, 8);
                                                oh0 oh0Var4 = this.M;
                                                boolean z28 = z || oh0Var4.f == null;
                                                if (!z && (oh0Var3 = oh0Var4.f) != null) {
                                                    ii0 ii0Var2 = oh0Var3.d;
                                                    if (ii0Var2.W != 0.0f) {
                                                        int[] iArr = ii0Var2.p0;
                                                        if (iArr[0] == 3 && iArr[1] == 3) {
                                                            z28 = true;
                                                        } else {
                                                            z28 = false;
                                                        }
                                                    } else {
                                                        z28 = false;
                                                    }
                                                }
                                                if (z28) {
                                                    p32Var.f(ox3Var2, ox3VarK4, 0, 8);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        if (zH || zH2 || zH3) {
                                            if (zH && !zH2) {
                                                oh0Var2 = oh0Var2;
                                                ox3VarK4 = ox3VarK4;
                                                z15 = z15;
                                                ox3Var3 = ox3VarK6;
                                                z20 = z2;
                                                i22 = (z2 && (oh0Var.f.d instanceof lr)) ? 8 : 5;
                                            } else if (zH || !zH2) {
                                                ox3Var3 = ox3VarK6;
                                                if (zH && zH2) {
                                                    ii0 ii0Var3 = oh0Var.f.d;
                                                    ii0 ii0Var4 = oh0Var2.f.d;
                                                    z15 = z15;
                                                    ii0 ii0Var5 = this.T;
                                                    int i32 = 6;
                                                    if (z14) {
                                                        if (i27 == 0) {
                                                            if (i24 != 0 || i11 != 0) {
                                                                i20 = 5;
                                                                i21 = 5;
                                                                z23 = true;
                                                                z24 = false;
                                                                z17 = true;
                                                            } else if (ox3VarK5.W && ox3Var3.W) {
                                                                p32Var.e(ox3VarK3, ox3VarK5, oh0Var.e(), 8);
                                                                p32Var.e(ox3VarK4, ox3Var3, -oh0Var2.e(), 8);
                                                                return;
                                                            } else {
                                                                i20 = 8;
                                                                i21 = 8;
                                                                z23 = false;
                                                                z24 = true;
                                                                z17 = false;
                                                            }
                                                            if ((ii0Var3 instanceof lr) || (ii0Var4 instanceof lr)) {
                                                                p32Var = p32Var;
                                                                i27 = i27;
                                                                ox3VarK3 = ox3VarK3;
                                                                ox3VarK4 = ox3VarK4;
                                                                z18 = z24;
                                                                ox3Var2 = ox3Var2;
                                                                i12 = i20;
                                                                ox3VarK5 = ox3VarK5;
                                                                i32 = 6;
                                                                z16 = z23;
                                                                i13 = 4;
                                                            } else {
                                                                p32Var = p32Var;
                                                                ox3VarK3 = ox3VarK3;
                                                                ox3VarK4 = ox3VarK4;
                                                                z18 = z24;
                                                                i12 = i20;
                                                                ox3VarK5 = ox3VarK5;
                                                                i32 = 6;
                                                                z16 = z23;
                                                                i13 = i21;
                                                                i27 = i27;
                                                                ox3Var2 = ox3Var2;
                                                            }
                                                        } else {
                                                            if (i27 == 2) {
                                                                if ((ii0Var3 instanceof lr) || (ii0Var4 instanceof lr)) {
                                                                    i12 = 5;
                                                                } else {
                                                                    p32Var = p32Var;
                                                                    i27 = i27;
                                                                    ox3VarK3 = ox3VarK3;
                                                                    ox3VarK4 = ox3VarK4;
                                                                    ox3VarK5 = ox3VarK5;
                                                                    i32 = 6;
                                                                    i12 = 5;
                                                                    i13 = 5;
                                                                }
                                                                z16 = true;
                                                                z17 = true;
                                                                z18 = false;
                                                                ox3Var2 = ox3Var2;
                                                            } else if (i27 == 1) {
                                                                i12 = 8;
                                                            } else if (i27 == 3) {
                                                                i27 = i27;
                                                                if (this.A != -1) {
                                                                    if (z6) {
                                                                        if (i7 == 2 || i7 == 1) {
                                                                            i18 = 5;
                                                                            i19 = 4;
                                                                        } else {
                                                                            i18 = 8;
                                                                            i19 = 5;
                                                                        }
                                                                        i13 = i19;
                                                                        z16 = true;
                                                                        z17 = true;
                                                                        z18 = true;
                                                                    } else {
                                                                        if (i24 > 0) {
                                                                            p32Var = p32Var;
                                                                            ox3Var2 = ox3Var2;
                                                                            ox3VarK3 = ox3VarK3;
                                                                            ox3VarK4 = ox3VarK4;
                                                                            ox3VarK5 = ox3VarK5;
                                                                            i32 = 6;
                                                                            i12 = 5;
                                                                        } else if (i24 != 0 || i11 != 0) {
                                                                            p32Var = p32Var;
                                                                            ox3Var2 = ox3Var2;
                                                                            ox3VarK3 = ox3VarK3;
                                                                            ox3VarK4 = ox3VarK4;
                                                                            ox3VarK5 = ox3VarK5;
                                                                            i32 = 6;
                                                                            i12 = 5;
                                                                            i13 = 4;
                                                                        } else if (z9) {
                                                                            i18 = (ii0Var3 == ii0Var5 || ii0Var4 == ii0Var5) ? 5 : 4;
                                                                            i13 = 4;
                                                                            z16 = true;
                                                                            z17 = true;
                                                                            z18 = true;
                                                                        } else {
                                                                            p32Var = p32Var;
                                                                            ox3Var2 = ox3Var2;
                                                                            ox3VarK3 = ox3VarK3;
                                                                            ox3VarK4 = ox3VarK4;
                                                                            ox3VarK5 = ox3VarK5;
                                                                            i32 = 6;
                                                                            i12 = 5;
                                                                            i13 = 8;
                                                                        }
                                                                        z16 = true;
                                                                        z17 = true;
                                                                        z18 = true;
                                                                    }
                                                                    i12 = i18;
                                                                    p32Var = p32Var;
                                                                } else if (z9) {
                                                                    p32Var = p32Var;
                                                                    ox3Var2 = ox3Var2;
                                                                    ox3VarK3 = ox3VarK3;
                                                                    ox3VarK4 = ox3VarK4;
                                                                    ox3VarK5 = ox3VarK5;
                                                                    i12 = 8;
                                                                    i32 = z2 ? 5 : 4;
                                                                } else {
                                                                    p32Var = p32Var;
                                                                    ox3Var2 = ox3Var2;
                                                                    ox3VarK3 = ox3VarK3;
                                                                    ox3VarK4 = ox3VarK4;
                                                                    ox3VarK5 = ox3VarK5;
                                                                    i12 = 8;
                                                                    i32 = 8;
                                                                }
                                                                i13 = 5;
                                                                z16 = true;
                                                                z17 = true;
                                                                z18 = true;
                                                            } else {
                                                                i12 = 5;
                                                                i13 = 4;
                                                                z16 = false;
                                                                z17 = false;
                                                            }
                                                            i13 = 4;
                                                            z16 = true;
                                                            z17 = true;
                                                            z18 = false;
                                                            ox3Var2 = ox3Var2;
                                                        }
                                                        if (z17 || ox3VarK5 != ox3Var3 || ii0Var3 == ii0Var5) {
                                                            z19 = true;
                                                        } else {
                                                            z17 = false;
                                                            z19 = false;
                                                        }
                                                        if (z16) {
                                                            if (z14 && !z7 && !z9 && ox3VarK5 == ox3Var && ox3Var3 == ox3Var2) {
                                                                i32 = 8;
                                                                z20 = false;
                                                                i17 = 8;
                                                                z22 = false;
                                                            } else {
                                                                z20 = z2;
                                                                z22 = z19;
                                                                i17 = i12;
                                                            }
                                                            ox3 ox3Var4 = ox3VarK5;
                                                            ii0Var = ii0Var4;
                                                            p32Var.b(ox3VarK3, ox3Var4, oh0Var.e(), f, ox3Var3, ox3VarK4, oh0Var2.e(), i32);
                                                            ox3VarK5 = ox3Var4;
                                                            i12 = i17;
                                                            z19 = z22;
                                                        } else {
                                                            ii0Var = ii0Var4;
                                                            z20 = z2;
                                                        }
                                                        if (this.g0 != 8 && ((hashSet = oh0Var2.a) == null || hashSet.size() <= 0)) {
                                                            return;
                                                        }
                                                        if (z17) {
                                                            if (z20 && ox3VarK5 != ox3Var3 && !z14 && ((ii0Var3 instanceof lr) || (ii0Var instanceof lr))) {
                                                                i12 = 6;
                                                            }
                                                            p32Var.f(ox3VarK3, ox3VarK5, oh0Var.e(), i12);
                                                            p32Var.g(ox3VarK4, ox3Var3, -oh0Var2.e(), i12);
                                                        }
                                                        if (z20 || !z10 || (ii0Var3 instanceof lr) || (ii0Var instanceof lr) || ii0Var == ii0Var5) {
                                                            iMin2 = i13;
                                                            z21 = z19;
                                                        } else {
                                                            iMin2 = 6;
                                                            i12 = 6;
                                                            z21 = true;
                                                        }
                                                        if (z21) {
                                                            if (z18 && (!z9 || z3)) {
                                                                if (ii0Var3 != ii0Var5 && ii0Var != ii0Var5) {
                                                                    i32 = iMin2;
                                                                }
                                                                if ((ii0Var3 instanceof fj1) || (ii0Var instanceof fj1)) {
                                                                    i32 = 5;
                                                                }
                                                                if ((ii0Var3 instanceof lr) || (ii0Var instanceof lr)) {
                                                                    i32 = 5;
                                                                }
                                                                if (z9) {
                                                                    i16 = 5;
                                                                } else {
                                                                    i16 = i32;
                                                                }
                                                                iMin2 = Math.max(i16, iMin2);
                                                            }
                                                            if (z20) {
                                                                iMin2 = Math.min(i12, iMin2);
                                                                if (z6 || z9 || !(ii0Var3 == ii0Var5 || ii0Var == ii0Var5)) {
                                                                    i15 = iMin2;
                                                                } else {
                                                                    i15 = 4;
                                                                }
                                                            } else {
                                                                i15 = iMin2;
                                                            }
                                                            p32Var.e(ox3VarK3, ox3VarK5, oh0Var.e(), i15);
                                                            p32Var.e(ox3VarK4, ox3Var3, -oh0Var2.e(), i15);
                                                        }
                                                        if (z20) {
                                                            if (ox3Var == ox3VarK5) {
                                                                iE = oh0Var.e();
                                                            } else {
                                                                iE = 0;
                                                            }
                                                            if (ox3VarK5 != ox3Var) {
                                                                p32Var.f(ox3VarK3, ox3Var, iE, 5);
                                                            }
                                                        }
                                                        if (z20 || !z14 || i4 != 0 || i11 != 0) {
                                                            i14 = 5;
                                                        } else if (z14 && i27 == 3) {
                                                            p32Var.f(ox3VarK4, ox3VarK3, 0, 8);
                                                            i14 = 5;
                                                        } else {
                                                            i14 = 5;
                                                            p32Var.f(ox3VarK4, ox3VarK3, 0, 5);
                                                        }
                                                    } else {
                                                        if (ox3VarK5.W && ox3Var3.W) {
                                                            p32Var.b(ox3VarK3, ox3VarK5, oh0Var.e(), f, ox3Var3, ox3VarK4, oh0Var2.e(), 8);
                                                            if (z2 && z15) {
                                                                int iE2 = oh0Var2.f != null ? oh0Var2.e() : 0;
                                                                if (ox3Var3 != ox3Var2) {
                                                                    p32Var.f(ox3Var2, ox3VarK4, iE2, 5);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        i12 = 5;
                                                        i13 = 4;
                                                        z16 = true;
                                                        z17 = true;
                                                    }
                                                    z18 = false;
                                                    if (z17) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = true;
                                                    }
                                                    if (z16) {
                                                        if (z14) {
                                                            z20 = z2;
                                                            z22 = z19;
                                                            i17 = i12;
                                                        } else {
                                                            z20 = z2;
                                                            z22 = z19;
                                                            i17 = i12;
                                                        }
                                                        ox3 ox3Var5 = ox3VarK5;
                                                        ii0Var = ii0Var4;
                                                        p32Var.b(ox3VarK3, ox3Var5, oh0Var.e(), f, ox3Var3, ox3VarK4, oh0Var2.e(), i32);
                                                        ox3VarK5 = ox3Var5;
                                                        i12 = i17;
                                                        z19 = z22;
                                                    } else {
                                                        ii0Var = ii0Var4;
                                                        z20 = z2;
                                                    }
                                                    if (this.g0 != 8) {
                                                    }
                                                    if (z17) {
                                                        if (z20) {
                                                            i12 = 6;
                                                        }
                                                        p32Var.f(ox3VarK3, ox3VarK5, oh0Var.e(), i12);
                                                        p32Var.g(ox3VarK4, ox3Var3, -oh0Var2.e(), i12);
                                                    }
                                                    if (z20) {
                                                        iMin2 = i13;
                                                        z21 = z19;
                                                    } else {
                                                        iMin2 = i13;
                                                        z21 = z19;
                                                    }
                                                    if (z21) {
                                                        if (z18) {
                                                            if (ii0Var3 != ii0Var5) {
                                                                i32 = iMin2;
                                                            }
                                                            if (ii0Var3 instanceof fj1) {
                                                                i32 = 5;
                                                            } else {
                                                                i32 = 5;
                                                            }
                                                            if (ii0Var3 instanceof lr) {
                                                                i32 = 5;
                                                            } else {
                                                                i32 = 5;
                                                            }
                                                            if (z9) {
                                                                i16 = 5;
                                                            } else {
                                                                i16 = i32;
                                                            }
                                                            iMin2 = Math.max(i16, iMin2);
                                                        }
                                                        if (z20) {
                                                            iMin2 = Math.min(i12, iMin2);
                                                            if (z6) {
                                                                i15 = iMin2;
                                                            } else {
                                                                i15 = iMin2;
                                                            }
                                                        } else {
                                                            i15 = iMin2;
                                                        }
                                                        p32Var.e(ox3VarK3, ox3VarK5, oh0Var.e(), i15);
                                                        p32Var.e(ox3VarK4, ox3Var3, -oh0Var2.e(), i15);
                                                    }
                                                    if (z20) {
                                                        if (ox3Var == ox3VarK5) {
                                                            iE = oh0Var.e();
                                                        } else {
                                                            iE = 0;
                                                        }
                                                        if (ox3VarK5 != ox3Var) {
                                                            p32Var.f(ox3VarK3, ox3Var, iE, 5);
                                                        }
                                                    }
                                                    if (z20) {
                                                        i14 = 5;
                                                    } else {
                                                        i14 = 5;
                                                    }
                                                }
                                                i22 = i14;
                                            } else {
                                                ox3Var3 = ox3VarK6;
                                                p32Var.e(ox3VarK4, ox3Var3, -oh0Var2.e(), 8);
                                                if (z2) {
                                                    p32Var.f(ox3VarK3, ox3Var, 0, 5);
                                                    oh0Var2 = oh0Var2;
                                                    i14 = 5;
                                                    ox3VarK4 = ox3VarK4;
                                                    z15 = z15;
                                                }
                                                z20 = z2;
                                                i22 = i14;
                                            }
                                            if (z20 || !z15) {
                                                return;
                                            }
                                            int iE3 = oh0Var2.f != null ? oh0Var2.e() : 0;
                                            if (ox3Var3 != ox3Var2) {
                                                p32Var.f(ox3Var2, ox3VarK4, iE3, i22);
                                                return;
                                            }
                                            return;
                                        }
                                        ox3Var3 = ox3VarK6;
                                        i14 = 5;
                                        z20 = z2;
                                        i22 = i14;
                                        if (z20) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    if (z5) {
                                        p32Var.e(ox3VarK4, ox3VarK3, 0, 3);
                                        if (i4 > 0) {
                                            p32Var.f(ox3VarK4, ox3VarK3, i4, i10);
                                        }
                                        if (i5 < Integer.MAX_VALUE) {
                                            p32Var.g(ox3VarK4, ox3VarK3, i5, i10);
                                        }
                                    } else {
                                        p32Var.e(ox3VarK4, ox3VarK3, iMin, i10);
                                    }
                                    z15 = z4;
                                    i11 = i23;
                                    if (z11) {
                                    }
                                    boolean z29 = z15;
                                    if (i26 >= 2) {
                                    }
                                }

                                public final void e(int i, ii0 ii0Var, int i2, int i3) {
                                    boolean z;
                                    if (i == 7) {
                                        if (i2 != 7) {
                                            if (i2 == 2 || i2 == 4) {
                                                e(2, ii0Var, i2, 0);
                                                e(4, ii0Var, i2, 0);
                                                i(7).a(ii0Var.i(i2), 0);
                                                return;
                                            } else {
                                                if (i2 == 3 || i2 == 5) {
                                                    e(3, ii0Var, i2, 0);
                                                    e(5, ii0Var, i2, 0);
                                                    i(7).a(ii0Var.i(i2), 0);
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        oh0 oh0VarI = i(2);
                                        oh0 oh0VarI2 = i(4);
                                        oh0 oh0VarI3 = i(3);
                                        oh0 oh0VarI4 = i(5);
                                        boolean z2 = true;
                                        if ((oh0VarI == null || !oh0VarI.h()) && (oh0VarI2 == null || !oh0VarI2.h())) {
                                            e(2, ii0Var, 2, 0);
                                            e(4, ii0Var, 4, 0);
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if ((oh0VarI3 == null || !oh0VarI3.h()) && (oh0VarI4 == null || !oh0VarI4.h())) {
                                            e(3, ii0Var, 3, 0);
                                            e(5, ii0Var, 5, 0);
                                        } else {
                                            z2 = false;
                                        }
                                        if (z && z2) {
                                            i(7).a(ii0Var.i(7), 0);
                                            return;
                                        } else if (z) {
                                            i(8).a(ii0Var.i(8), 0);
                                            return;
                                        } else {
                                            if (z2) {
                                                i(9).a(ii0Var.i(9), 0);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    if (i == 8 && (i2 == 2 || i2 == 4)) {
                                        oh0 oh0VarI5 = i(2);
                                        oh0 oh0VarI6 = ii0Var.i(i2);
                                        oh0 oh0VarI7 = i(4);
                                        oh0VarI5.a(oh0VarI6, 0);
                                        oh0VarI7.a(oh0VarI6, 0);
                                        i(8).a(oh0VarI6, 0);
                                        return;
                                    }
                                    if (i == 9 && (i2 == 3 || i2 == 5)) {
                                        oh0 oh0VarI8 = ii0Var.i(i2);
                                        i(3).a(oh0VarI8, 0);
                                        i(5).a(oh0VarI8, 0);
                                        i(9).a(oh0VarI8, 0);
                                        return;
                                    }
                                    if (i == 8 && i2 == 8) {
                                        i(2).a(ii0Var.i(2), 0);
                                        i(4).a(ii0Var.i(4), 0);
                                        i(8).a(ii0Var.i(i2), 0);
                                        return;
                                    }
                                    if (i == 9 && i2 == 9) {
                                        i(3).a(ii0Var.i(3), 0);
                                        i(5).a(ii0Var.i(5), 0);
                                        i(9).a(ii0Var.i(i2), 0);
                                        return;
                                    }
                                    oh0 oh0VarI9 = i(i);
                                    oh0 oh0VarI10 = ii0Var.i(i2);
                                    if (oh0VarI9.i(oh0VarI10)) {
                                        if (i == 6) {
                                            oh0 oh0VarI11 = i(3);
                                            oh0 oh0VarI12 = i(5);
                                            if (oh0VarI11 != null) {
                                                oh0VarI11.j();
                                            }
                                            if (oh0VarI12 != null) {
                                                oh0VarI12.j();
                                            }
                                        } else if (i == 3 || i == 5) {
                                            oh0 oh0VarI13 = i(6);
                                            if (oh0VarI13 != null) {
                                                oh0VarI13.j();
                                            }
                                            oh0 oh0VarI14 = i(7);
                                            if (oh0VarI14.f != oh0VarI10) {
                                                oh0VarI14.j();
                                            }
                                            oh0 oh0VarF = i(i).f();
                                            oh0 oh0VarI15 = i(9);
                                            if (oh0VarI15.h()) {
                                                oh0VarF.j();
                                                oh0VarI15.j();
                                            }
                                        } else if (i == 2 || i == 4) {
                                            oh0 oh0VarI16 = i(7);
                                            if (oh0VarI16.f != oh0VarI10) {
                                                oh0VarI16.j();
                                            }
                                            oh0 oh0VarF2 = i(i).f();
                                            oh0 oh0VarI17 = i(8);
                                            if (oh0VarI17.h()) {
                                                oh0VarF2.j();
                                                oh0VarI17.j();
                                            }
                                        }
                                        oh0VarI9.a(oh0VarI10, i3);
                                    }
                                }

                                public final void f(oh0 oh0Var, oh0 oh0Var2, int i) {
                                    if (oh0Var.d == this) {
                                        e(oh0Var.e, oh0Var2.d, oh0Var2.e, i);
                                    }
                                }

                                public final void g(p32 p32Var) {
                                    p32Var.k(this.I);
                                    p32Var.k(this.J);
                                    p32Var.k(this.K);
                                    p32Var.k(this.L);
                                    if (this.a0 > 0) {
                                        p32Var.k(this.M);
                                    }
                                }

                                public final void h() {
                                    if (this.d == null) {
                                        hn1 hn1Var = new hn1(this);
                                        hn1Var.h.e = 4;
                                        hn1Var.i.e = 5;
                                        hn1Var.f = 0;
                                        this.d = hn1Var;
                                    }
                                    if (this.e == null) {
                                        px4 px4Var = new px4(this);
                                        tt0 tt0Var = new tt0(px4Var);
                                        px4Var.k = tt0Var;
                                        px4Var.l = null;
                                        px4Var.h.e = 6;
                                        px4Var.i.e = 7;
                                        tt0Var.e = 8;
                                        px4Var.f = 1;
                                        this.e = px4Var;
                                    }
                                }

                                public oh0 i(int i) {
                                    switch (t00.B(i)) {
                                        case 0:
                                            return null;
                                        case 1:
                                            return this.I;
                                        case 2:
                                            return this.J;
                                        case 3:
                                            return this.K;
                                        case 4:
                                            return this.L;
                                        case 5:
                                            return this.M;
                                        case 6:
                                            return this.P;
                                        case 7:
                                            return this.N;
                                        case 8:
                                            return this.O;
                                        default:
                                            throw new AssertionError(sc0.v(i));
                                    }
                                }

                                public final int j(int i) {
                                    int[] iArr = this.p0;
                                    if (i == 0) {
                                        return iArr[0];
                                    }
                                    if (i == 1) {
                                        return iArr[1];
                                    }
                                    return 0;
                                }

                                public final int k() {
                                    if (this.g0 == 8) {
                                        return 0;
                                    }
                                    return this.V;
                                }

                                public final ii0 l(int i) {
                                    oh0 oh0Var;
                                    oh0 oh0Var2;
                                    if (i != 0) {
                                        if (i == 1 && (oh0Var2 = (oh0Var = this.L).f) != null && oh0Var2.f == oh0Var) {
                                            return oh0Var2.d;
                                        }
                                        return null;
                                    }
                                    oh0 oh0Var3 = this.K;
                                    oh0 oh0Var4 = oh0Var3.f;
                                    if (oh0Var4 == null || oh0Var4.f != oh0Var3) {
                                        return null;
                                    }
                                    return oh0Var4.d;
                                }

                                public final ii0 m(int i) {
                                    oh0 oh0Var;
                                    oh0 oh0Var2;
                                    if (i != 0) {
                                        if (i == 1 && (oh0Var2 = (oh0Var = this.J).f) != null && oh0Var2.f == oh0Var) {
                                            return oh0Var2.d;
                                        }
                                        return null;
                                    }
                                    oh0 oh0Var3 = this.I;
                                    oh0 oh0Var4 = oh0Var3.f;
                                    if (oh0Var4 == null || oh0Var4.f != oh0Var3) {
                                        return null;
                                    }
                                    return oh0Var4.d;
                                }

                                public void n(StringBuilder sb) {
                                    sb.append("  " + this.j + ":{\n");
                                    StringBuilder sb2 = new StringBuilder("    actualWidth:");
                                    sb2.append(this.U);
                                    sb.append(sb2.toString());
                                    sb.append("\n");
                                    sb.append("    actualHeight:" + this.V);
                                    sb.append("\n");
                                    sb.append("    actualLeft:" + this.Y);
                                    sb.append("\n");
                                    sb.append("    actualTop:" + this.Z);
                                    sb.append("\n");
                                    p(sb, "left", this.I);
                                    p(sb, "top", this.J);
                                    p(sb, "right", this.K);
                                    p(sb, "bottom", this.L);
                                    p(sb, "baseline", this.M);
                                    p(sb, "centerX", this.N);
                                    p(sb, "centerY", this.O);
                                    int i = this.U;
                                    int i2 = this.b0;
                                    int[] iArr = this.C;
                                    int i3 = iArr[0];
                                    int i4 = this.u;
                                    int i5 = this.r;
                                    float f = this.w;
                                    int[] iArr2 = this.p0;
                                    int i6 = iArr2[0];
                                    float[] fArr = this.k0;
                                    float f2 = fArr[0];
                                    o(sb, "    width", i, i2, i3, i4, i5, f, i6);
                                    int i7 = this.V;
                                    int i8 = this.c0;
                                    int i9 = iArr[1];
                                    int i10 = this.x;
                                    int i11 = this.s;
                                    float f3 = this.z;
                                    int i12 = iArr2[1];
                                    float f4 = fArr[1];
                                    o(sb, "    height", i7, i8, i9, i10, i11, f3, i12);
                                    float f5 = this.W;
                                    int i13 = this.X;
                                    if (f5 != 0.0f) {
                                        sb.append("    dimensionRatio");
                                        sb.append(" :  [");
                                        sb.append(f5);
                                        sb.append(",");
                                        sb.append(i13);
                                        sb.append("");
                                        sb.append("],\n");
                                    }
                                    H(sb, "    horizontalBias", this.d0, 0.5f);
                                    H(sb, "    verticalBias", this.e0, 0.5f);
                                    G(this.i0, 0, "    horizontalChainStyle", sb);
                                    G(this.j0, 0, "    verticalChainStyle", sb);
                                    sb.append("  }");
                                }

                                public final int q() {
                                    if (this.g0 == 8) {
                                        return 0;
                                    }
                                    return this.U;
                                }

                                public final int r() {
                                    ii0 ii0Var = this.T;
                                    return (ii0Var == null || !(ii0Var instanceof ji0)) ? this.Y : ((ji0) ii0Var).x0 + this.Y;
                                }

                                public final int s() {
                                    ii0 ii0Var = this.T;
                                    return (ii0Var == null || !(ii0Var instanceof ji0)) ? this.Z : ((ji0) ii0Var).y0 + this.Z;
                                }

                                /* JADX WARN: Code duplicated, block: B:29:0x003a A[RETURN] */
                                /* JADX WARN: Code duplicated, block: B:30:0x003b A[RETURN] */
                                public final boolean t(int i) {
                                    if (i == 0) {
                                        if ((this.I.f != null ? 1 : 0) + (this.K.f != null ? 1 : 0) < 2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    if ((this.J.f != null ? 1 : 0) + (this.L.f != null ? 1 : 0) + (this.M.f != null ? 1 : 0) < 2) {
                                        return true;
                                    }
                                    return false;
                                }

                                public String toString() {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("");
                                    sb.append(this.h0 != null ? sc0.i(new StringBuilder("id: "), this.h0, " ") : "");
                                    sb.append("(");
                                    sb.append(this.Y);
                                    sb.append(", ");
                                    sb.append(this.Z);
                                    sb.append(") - (");
                                    sb.append(this.U);
                                    sb.append(" x ");
                                    return sc0.h(sb, this.V, ")");
                                }

                                public final boolean u(int i, int i2) {
                                    oh0 oh0Var;
                                    oh0 oh0Var2;
                                    oh0 oh0Var3;
                                    oh0 oh0Var4;
                                    if (i == 0) {
                                        oh0 oh0Var5 = this.I;
                                        oh0 oh0Var6 = oh0Var5.f;
                                        if (oh0Var6 == null || !oh0Var6.c || (oh0Var4 = (oh0Var3 = this.K).f) == null || !oh0Var4.c) {
                                            return false;
                                        }
                                        return (oh0Var4.d() - oh0Var3.e()) - (oh0Var5.e() + oh0Var5.f.d()) >= i2;
                                    }
                                    oh0 oh0Var7 = this.J;
                                    oh0 oh0Var8 = oh0Var7.f;
                                    if (oh0Var8 == null || !oh0Var8.c || (oh0Var2 = (oh0Var = this.L).f) == null || !oh0Var2.c) {
                                        return false;
                                    }
                                    return (oh0Var2.d() - oh0Var.e()) - (oh0Var7.e() + oh0Var7.f.d()) >= i2;
                                }

                                public final void v(int i, int i2, int i3, int i4, ii0 ii0Var) {
                                    i(i).b(ii0Var.i(i2), i3, i4, true);
                                }

                                public final boolean w(int i) {
                                    oh0 oh0Var;
                                    oh0 oh0Var2;
                                    int i2 = i * 2;
                                    oh0[] oh0VarArr = this.Q;
                                    oh0 oh0Var3 = oh0VarArr[i2];
                                    oh0 oh0Var4 = oh0Var3.f;
                                    return (oh0Var4 == null || oh0Var4.f == oh0Var3 || (oh0Var2 = (oh0Var = oh0VarArr[i2 + 1]).f) == null || oh0Var2.f != oh0Var) ? false : true;
                                }

                                public final boolean x() {
                                    oh0 oh0Var = this.I;
                                    oh0 oh0Var2 = oh0Var.f;
                                    if (oh0Var2 != null && oh0Var2.f == oh0Var) {
                                        return true;
                                    }
                                    oh0 oh0Var3 = this.K;
                                    oh0 oh0Var4 = oh0Var3.f;
                                    return oh0Var4 != null && oh0Var4.f == oh0Var3;
                                }

                                public final boolean y() {
                                    oh0 oh0Var = this.J;
                                    oh0 oh0Var2 = oh0Var.f;
                                    if (oh0Var2 != null && oh0Var2.f == oh0Var) {
                                        return true;
                                    }
                                    oh0 oh0Var3 = this.L;
                                    oh0 oh0Var4 = oh0Var3.f;
                                    return oh0Var4 != null && oh0Var4.f == oh0Var3;
                                }

                                public final boolean z() {
                                    return this.g && this.g0 != 8;
                                }
                            }
