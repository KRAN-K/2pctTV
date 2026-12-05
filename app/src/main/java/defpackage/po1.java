package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class po1 implements rx3 {
    public final ad1 R;
    public boolean S;
    public final /* synthetic */ vo1 T;

    public po1(vo1 vo1Var) {
        this.T = vo1Var;
        this.R = new ad1(vo1Var.c.c());
    }

    public final void a() {
        vo1 vo1Var = this.T;
        int i = vo1Var.e;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + vo1Var.e);
        }
        ad1 ad1Var = this.R;
        sb4 sb4Var = ad1Var.e;
        ad1Var.e = sb4.d;
        sb4Var.a();
        sb4Var.b();
        vo1Var.e = 6;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.R;
    }

    @Override // defpackage.rx3
    public long s(hx hxVar, long j) throws IOException {
        vo1 vo1Var = this.T;
        xv1.f(hxVar, "sink");
        try {
            return vo1Var.c.s(hxVar, j);
        } catch (IOException e) {
            vo1Var.b.k();
            a();
            throw e;
        }
    }
}
