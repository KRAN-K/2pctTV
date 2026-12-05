package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q23 implements v9 {
    public int a;
    public int b;
    public String c;

    @Override // defpackage.v9
    public final void a(u9 u9Var, Exception exc) {
        bz2.a.b("AUDIO DECODER ERROR " + exc.getClass().getSimpleName() + ": " + exc.getMessage());
    }

    @Override // defpackage.v9
    public final void b(u9 u9Var, Exception exc) {
        bz2.a.b("SOUND OUTPUT ERROR " + exc.getClass().getSimpleName() + ": " + exc.getMessage());
    }

    @Override // defpackage.v9
    public final void f(u9 u9Var, int i) {
        int i2 = this.b;
        int i3 = i + i2;
        this.b = i3;
        if (i2 / 100 != i3 / 100) {
            bz2.a.b("dropped frames: " + i3);
        }
    }

    @Override // defpackage.v9
    public final void g(u9 u9Var, mc1 mc1Var) {
        xv1.f(mc1Var, "format");
        bz2 bz2Var = bz2.a;
        String str = mc1Var.j;
        if (str == null) {
            str = mc1Var.m;
        }
        int i = mc1Var.A;
        int i2 = mc1Var.B;
        StringBuilder sbM = sc0.m("audio ", str, " ", "ch ", i);
        sbM.append(i2);
        sbM.append("Hz");
        bz2Var.b(sbM.toString());
    }

    @Override // defpackage.v9
    public final void i(u9 u9Var, Exception exc) {
        bz2.a.b("VIDEO DECODER ERROR " + exc.getClass().getSimpleName() + ": " + exc.getMessage());
    }

    @Override // defpackage.v9
    public final void j(u9 u9Var, mc1 mc1Var) {
        xv1.f(mc1Var, "format");
        bz2 bz2Var = bz2.a;
        int i = mc1Var.s;
        int i2 = mc1Var.t;
        String str = mc1Var.j;
        if (str == null) {
            str = mc1Var.m;
        }
        int i3 = mc1Var.i / 1000;
        StringBuilder sbK = sc0.k(i, i2, "video ", "x", " ");
        sbK.append(str);
        sbK.append(" ");
        sbK.append(i3);
        sbK.append("kbps");
        bz2Var.b(sbK.toString());
    }

    @Override // defpackage.v9
    public final void k(u9 u9Var, String str, long j) {
        xv1.f(str, "decoderName");
        bz2.a.b("audio decoder " + str + " (" + j + " ms)");
    }

    @Override // defpackage.v9
    public final void l(u9 u9Var) {
        int i = this.a + 1;
        this.a = i;
        if (i == 1 || i % 25 == 0) {
            bz2.a.b("sound underruns: " + i);
        }
    }

    @Override // defpackage.v9
    public final void q(u9 u9Var, mj4 mj4Var) {
        xv1.f(mj4Var, "tracks");
        st1 st1Var = mj4Var.a;
        xv1.e(st1Var, "getGroups(...)");
        ArrayList arrayList = new ArrayList();
        int size = st1Var.size();
        int i = 0;
        while (i < size) {
            Object obj = st1Var.get(i);
            i++;
            if (((lj4) obj).b.c == 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            lj4 lj4Var = (lj4) obj2;
            mv1 mv1VarH = q46.h(0, lj4Var.a);
            ArrayList arrayList3 = new ArrayList(kc0.B(mv1VarH, 10));
            Iterator it = mv1VarH.iterator();
            while (true) {
                lv1 lv1Var = (lv1) it;
                if (lv1Var.T) {
                    int iNextInt = lv1Var.nextInt();
                    mc1 mc1VarA = lj4Var.a(iNextInt);
                    xv1.e(mc1VarA, "getTrackFormat(...)");
                    String str = mc1VarA.j;
                    if (str == null) {
                        str = mc1VarA.m;
                    }
                    arrayList3.add(str + " " + mc1VarA.A + "ch " + lw4.v(lj4Var.d[iNextInt]) + (lj4Var.e[iNextInt] ? " *" : ""));
                }
            }
            oc0.F(arrayList3, arrayList2);
        }
        String strA0 = ic0.a0(arrayList2, ", ", null, null, null, 62);
        if (strA0.equals(this.c)) {
            return;
        }
        this.c = strA0;
        bz2 bz2Var = bz2.a;
        if (strA0.length() == 0) {
            strA0 = "none";
        }
        bz2Var.b("audio tracks: " + ((Object) strA0));
    }

    @Override // defpackage.v9
    public final void r(u9 u9Var, String str, long j) {
        xv1.f(str, "decoderName");
        bz2.a.b("video decoder " + str + " (" + j + " ms)");
    }

    @Override // defpackage.v9
    public final void s(u9 u9Var, ez2 ez2Var) {
        xv1.f(ez2Var, "error");
        String strJ = as3.j(as3.n(as3.i(ez2Var.getCause(), jn1.e0), 3), " <- ", jn1.f0, 30);
        bz2.a.b("PLAYER ERROR " + ez2Var.a() + ": " + strJ);
    }
}
