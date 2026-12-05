package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o45 {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                o45 o45Var = (o45) arrayList.get(i);
                if (this.e == o45Var.b) {
                    c(this.c, o45Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(p32 p32Var, int i) {
        int iN;
        int iN2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        ji0 ji0Var = (ji0) ((ii0) arrayList.get(0)).T;
        p32Var.t();
        ji0Var.b(p32Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ii0) arrayList.get(i2)).b(p32Var, false);
        }
        if (i == 0 && ji0Var.z0 > 0) {
            bs3.a(ji0Var, p32Var, arrayList, 0);
        }
        if (i == 1 && ji0Var.A0 > 0) {
            bs3.a(ji0Var, p32Var, arrayList, 1);
        }
        try {
            p32Var.p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ii0 ii0Var = (ii0) arrayList.get(i3);
            t14 t14Var = new t14(10);
            new WeakReference(ii0Var);
            p32.n(ii0Var.I);
            p32.n(ii0Var.J);
            p32.n(ii0Var.K);
            p32.n(ii0Var.L);
            p32.n(ii0Var.M);
            this.d.add(t14Var);
        }
        if (i == 0) {
            iN = p32.n(ji0Var.I);
            iN2 = p32.n(ji0Var.K);
            p32Var.t();
        } else {
            iN = p32.n(ji0Var.J);
            iN2 = p32.n(ji0Var.L);
            p32Var.t();
        }
        return iN2 - iN;
    }

    public final void c(int i, o45 o45Var) {
        int i2 = o45Var.b;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ii0 ii0Var = (ii0) obj;
            ArrayList arrayList2 = o45Var.a;
            if (!arrayList2.contains(ii0Var)) {
                arrayList2.add(ii0Var);
            }
            if (i == 0) {
                ii0Var.n0 = i2;
            } else {
                ii0Var.o0 = i2;
            }
        }
        this.e = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = i == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String strH = sc0.h(sb, this.b, "] <");
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            strH = strH + " " + ((ii0) obj).h0;
        }
        return t00.p(strH, " >");
    }
}
