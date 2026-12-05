package defpackage;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dl extends ak4 {
    public ArrayList r0;
    public boolean s0;
    public int t0;
    public boolean u0;
    public int v0;

    @Override // defpackage.ak4
    public final void A(View view) {
        super.A(view);
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            ((ak4) this.r0.get(i)).A(view);
        }
    }

    @Override // defpackage.ak4
    public final void B() {
        if (this.r0.isEmpty()) {
            I();
            o();
            return;
        }
        fk4 fk4Var = new fk4();
        fk4Var.b = this;
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ak4) obj).a(fk4Var);
        }
        this.t0 = this.r0.size();
        if (this.s0) {
            ArrayList arrayList2 = this.r0;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((ak4) obj2).B();
            }
            return;
        }
        for (int i3 = 1; i3 < this.r0.size(); i3++) {
            ((ak4) this.r0.get(i3 - 1)).a(new fk4((ak4) this.r0.get(i3)));
        }
        ak4 ak4Var = (ak4) this.r0.get(0);
        if (ak4Var != null) {
            ak4Var.B();
        }
    }

    @Override // defpackage.ak4
    public final void C(long j) {
        ArrayList arrayList;
        this.T = j;
        if (j < 0 || (arrayList = this.r0) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ak4) this.r0.get(i)).C(j);
        }
    }

    @Override // defpackage.ak4
    public final void D(n96 n96Var) {
        this.v0 |= 8;
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            ((ak4) this.r0.get(i)).D(n96Var);
        }
    }

    @Override // defpackage.ak4
    public final void E(TimeInterpolator timeInterpolator) {
        this.v0 |= 1;
        ArrayList arrayList = this.r0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ak4) this.r0.get(i)).E(timeInterpolator);
            }
        }
        this.U = timeInterpolator;
    }

    @Override // defpackage.ak4
    public final void F(n34 n34Var) {
        super.F(n34Var);
        this.v0 |= 4;
        if (this.r0 != null) {
            for (int i = 0; i < this.r0.size(); i++) {
                ((ak4) this.r0.get(i)).F(n34Var);
            }
        }
    }

    @Override // defpackage.ak4
    public final void G() {
        this.v0 |= 2;
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            ((ak4) this.r0.get(i)).G();
        }
    }

    @Override // defpackage.ak4
    public final void H(long j) {
        this.S = j;
    }

    @Override // defpackage.ak4
    public final String J(String str) {
        String strJ = super.J(str);
        for (int i = 0; i < this.r0.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strJ);
            sb.append("\n");
            sb.append(((ak4) this.r0.get(i)).J(str + "  "));
            strJ = sb.toString();
        }
        return strJ;
    }

    public final void K(ak4 ak4Var) {
        this.r0.add(ak4Var);
        ak4Var.Z = this;
        long j = this.T;
        if (j >= 0) {
            ak4Var.C(j);
        }
        if ((this.v0 & 1) != 0) {
            ak4Var.E(this.U);
        }
        if ((this.v0 & 2) != 0) {
            ak4Var.G();
        }
        if ((this.v0 & 4) != 0) {
            ak4Var.F(this.m0);
        }
        if ((this.v0 & 8) != 0) {
            ak4Var.D(null);
        }
    }

    @Override // defpackage.ak4
    public final void c(ik4 ik4Var) {
        View view = ik4Var.b;
        if (v(view)) {
            ArrayList arrayList = this.r0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ak4 ak4Var = (ak4) obj;
                if (ak4Var.v(view)) {
                    ak4Var.c(ik4Var);
                    ik4Var.c.add(ak4Var);
                }
            }
        }
    }

    @Override // defpackage.ak4
    public final void cancel() {
        super.cancel();
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            ((ak4) this.r0.get(i)).cancel();
        }
    }

    @Override // defpackage.ak4
    public final void g(ik4 ik4Var) {
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            ((ak4) this.r0.get(i)).g(ik4Var);
        }
    }

    @Override // defpackage.ak4
    public final void h(ik4 ik4Var) {
        View view = ik4Var.b;
        if (v(view)) {
            ArrayList arrayList = this.r0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ak4 ak4Var = (ak4) obj;
                if (ak4Var.v(view)) {
                    ak4Var.h(ik4Var);
                    ik4Var.c.add(ak4Var);
                }
            }
        }
    }

    @Override // defpackage.ak4
    /* JADX INFO: renamed from: l */
    public final ak4 clone() {
        dl dlVar = (dl) super.clone();
        dlVar.r0 = new ArrayList();
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            ak4 ak4VarClone = ((ak4) this.r0.get(i)).clone();
            dlVar.r0.add(ak4VarClone);
            ak4VarClone.Z = dlVar;
        }
        return dlVar;
    }

    @Override // defpackage.ak4
    public final void n(ViewGroup viewGroup, r74 r74Var, r74 r74Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.S;
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            ak4 ak4Var = (ak4) this.r0.get(i);
            if (j > 0 && (this.s0 || i == 0)) {
                long j2 = ak4Var.S;
                if (j2 > 0) {
                    ak4Var.H(j2 + j);
                } else {
                    ak4Var.H(j);
                }
            }
            ak4Var.n(viewGroup, r74Var, r74Var2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.ak4
    public final void y(View view) {
        super.y(view);
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            ((ak4) this.r0.get(i)).y(view);
        }
    }

    @Override // defpackage.ak4
    public final ak4 z(zj4 zj4Var) {
        super.z(zj4Var);
        return this;
    }
}
