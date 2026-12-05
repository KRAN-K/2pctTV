package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nm0 implements sm0, pm0 {
    public final List R;
    public final un0 S;
    public final rm0 T;
    public int U = -1;
    public h02 V;
    public List W;
    public int X;
    public volatile gm2 Y;
    public File Z;

    public nm0(List list, un0 un0Var, rm0 rm0Var) {
        this.R = list;
        this.S = un0Var;
        this.T = rm0Var;
    }

    @Override // defpackage.sm0
    public final boolean a() {
        while (true) {
            List list = this.W;
            boolean z = false;
            if (list != null && this.X < list.size()) {
                this.Y = null;
                while (!z && this.X < this.W.size()) {
                    List list2 = this.W;
                    int i = this.X;
                    this.X = i + 1;
                    hm2 hm2Var = (hm2) list2.get(i);
                    File file = this.Z;
                    un0 un0Var = this.S;
                    this.Y = hm2Var.b(file, un0Var.e, un0Var.f, un0Var.i);
                    if (this.Y != null && this.S.c(this.Y.c.a()) != null) {
                        this.Y.c.d(this.S.o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.U + 1;
            this.U = i2;
            if (i2 >= this.R.size()) {
                return false;
            }
            h02 h02Var = (h02) this.R.get(this.U);
            un0 un0Var2 = this.S;
            File fileI = un0Var2.h.b().i(new om0(h02Var, un0Var2.n));
            this.Z = fileI;
            if (fileI != null) {
                this.V = h02Var;
                this.W = this.S.c.b.f(fileI);
                this.X = 0;
            }
        }
    }

    @Override // defpackage.sm0
    public final void cancel() {
        gm2 gm2Var = this.Y;
        if (gm2Var != null) {
            gm2Var.c.cancel();
        }
    }

    @Override // defpackage.pm0
    public final void f(Exception exc) {
        this.T.c(this.V, exc, this.Y.c, 3);
    }

    @Override // defpackage.pm0
    public final void g(Object obj) {
        this.T.b(this.V, obj, this.Y.c, 3, this.V);
    }
}
