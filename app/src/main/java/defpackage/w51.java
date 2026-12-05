package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w51 extends ys4 {
    public ys4 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ jj d;
    public final /* synthetic */ gt4 e;
    public final /* synthetic */ x51 f;

    public w51(x51 x51Var, boolean z, boolean z2, jj jjVar, gt4 gt4Var) {
        this.f = x51Var;
        this.b = z;
        this.c = z2;
        this.d = jjVar;
        this.e = gt4Var;
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) throws IOException {
        if (this.b) {
            jz1Var.h0();
            return null;
        }
        ys4 ys4VarG = this.a;
        if (ys4VarG == null) {
            ys4VarG = this.d.g(this.f, this.e);
            this.a = ys4VarG;
        }
        return ys4VarG.read(jz1Var);
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        if (this.c) {
            tz1Var.z();
            return;
        }
        ys4 ys4VarG = this.a;
        if (ys4VarG == null) {
            ys4VarG = this.d.g(this.f, this.e);
            this.a = ys4VarG;
        }
        ys4VarG.write(tz1Var, obj);
    }
}
