package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ew3 implements no3 {
    public int R;
    public boolean S;
    public final /* synthetic */ gw3 T;

    public ew3(gw3 gw3Var) {
        this.T = gw3Var;
    }

    @Override // defpackage.no3
    public final void a() throws IOException {
        gw3 gw3Var = this.T;
        if (gw3Var.b0) {
            return;
        }
        gw3Var.Z.a();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        gw3 gw3Var = this.T;
        gw3Var.V.a(nl2.h(gw3Var.a0.m), gw3Var.a0, 0, null, 0L);
        this.S = true;
    }

    @Override // defpackage.no3
    public final boolean f() {
        return this.T.c0;
    }

    @Override // defpackage.no3
    public final int k(long j) {
        b();
        if (j <= 0 || this.R == 2) {
            return 0;
        }
        this.R = 2;
        return 1;
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        b();
        gw3 gw3Var = this.T;
        boolean z = gw3Var.c0;
        if (z && gw3Var.d0 == null) {
            this.R = 2;
        }
        int i2 = this.R;
        if (i2 == 2) {
            io0Var.a(4);
            return -4;
        }
        if ((i & 2) != 0 || i2 == 0) {
            rt0Var.T = gw3Var.a0;
            this.R = 1;
            return -5;
        }
        if (!z) {
            return -3;
        }
        gw3Var.d0.getClass();
        io0Var.a(1);
        io0Var.X = 0L;
        if ((i & 4) == 0) {
            io0Var.z(gw3Var.e0);
            io0Var.V.put(gw3Var.d0, 0, gw3Var.e0);
        }
        if ((i & 1) == 0) {
            this.R = 2;
        }
        return -4;
    }
}
