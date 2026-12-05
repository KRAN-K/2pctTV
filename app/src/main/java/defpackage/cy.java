package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cy implements w71, p90 {
    public static final pq0 a0;
    public static final za1 b0;
    public final u71 R;
    public final int S;
    public final mc1 T;
    public final SparseArray U = new SparseArray();
    public boolean V;
    public sp5 W;
    public long X;
    public vq3 Y;
    public mc1[] Z;

    static {
        pq0 pq0Var = new pq0();
        pq0Var.b = new gl0(3);
        a0 = pq0Var;
        b0 = new za1();
    }

    public cy(u71 u71Var, int i, mc1 mc1Var) {
        this.R = u71Var;
        this.S = i;
        this.T = mc1Var;
    }

    @Override // defpackage.w71
    public final void A(vq3 vq3Var) {
        this.Y = vq3Var;
    }

    public final void a(sp5 sp5Var, long j, long j2) {
        this.W = sp5Var;
        this.X = j2;
        boolean z = this.V;
        u71 u71Var = this.R;
        if (!z) {
            u71Var.l(this);
            if (j != -9223372036854775807L) {
                u71Var.g(0L, j);
            }
            this.V = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        u71Var.g(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.U;
            if (i >= sparseArray.size()) {
                return;
            }
            ay ayVar = (ay) sparseArray.valueAt(i);
            if (sp5Var == null) {
                ayVar.e = ayVar.c;
            } else {
                ayVar.f = j2;
                dj4 dj4VarN = sp5Var.n(ayVar.a);
                ayVar.e = dj4VarN;
                mc1 mc1Var = ayVar.d;
                if (mc1Var != null) {
                    dj4VarN.d(mc1Var);
                }
            }
            i++;
        }
    }

    @Override // defpackage.w71
    public final void r() {
        SparseArray sparseArray = this.U;
        mc1[] mc1VarArr = new mc1[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            mc1 mc1Var = ((ay) sparseArray.valueAt(i)).d;
            r26.h(mc1Var);
            mc1VarArr[i] = mc1Var;
        }
        this.Z = mc1VarArr;
    }

    @Override // defpackage.w71
    public final dj4 z(int i, int i2) {
        SparseArray sparseArray = this.U;
        ay ayVar = (ay) sparseArray.get(i);
        if (ayVar == null) {
            r26.g(this.Z == null);
            ayVar = new ay(i, i2, i2 == this.S ? this.T : null);
            sp5 sp5Var = this.W;
            long j = this.X;
            if (sp5Var == null) {
                ayVar.e = ayVar.c;
            } else {
                ayVar.f = j;
                dj4 dj4VarN = sp5Var.n(i2);
                ayVar.e = dj4VarN;
                mc1 mc1Var = ayVar.d;
                if (mc1Var != null) {
                    dj4VarN.d(mc1Var);
                }
            }
            sparseArray.put(i, ayVar);
        }
        return ayVar;
    }
}
