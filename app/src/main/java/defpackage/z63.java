package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z63 implements dj4 {
    public final mo3 a;
    public final rt0 b = new rt0(9, false);
    public final cl2 c = new cl2();
    public long d = -9223372036854775807L;
    public final /* synthetic */ a73 e;

    public z63(a73 a73Var, p9 p9Var) {
        this.e = a73Var;
        this.a = new mo3(p9Var, null, null);
    }

    @Override // defpackage.dj4
    public final void a(long j, int i, int i2, int i3, cj4 cj4Var) {
        long jE;
        long jT;
        this.a.a(j, i, i2, i3, cj4Var);
        while (this.a.q(false)) {
            cl2 cl2Var = this.c;
            cl2Var.x();
            if (this.a.v(this.b, cl2Var, 0, false) == -4) {
                cl2Var.A();
            } else {
                cl2Var = null;
            }
            if (cl2Var != null) {
                long j2 = cl2Var.X;
                zk2 zk2VarA = this.e.T.a(cl2Var);
                if (zk2VarA != null) {
                    n51 n51Var = (n51) zk2VarA.R[0];
                    String str = n51Var.R;
                    String str2 = n51Var.S;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            jT = lw4.T(lw4.m(n51Var.V));
                        } catch (nx2 unused) {
                            jT = -9223372036854775807L;
                        }
                        if (jT != -9223372036854775807L) {
                            y63 y63Var = new y63(j2, jT);
                            Handler handler = this.e.U;
                            handler.sendMessage(handler.obtainMessage(1, y63Var));
                        }
                    }
                }
            }
        }
        mo3 mo3Var = this.a;
        jo3 jo3Var = mo3Var.a;
        synchronized (mo3Var) {
            int i4 = mo3Var.s;
            jE = i4 == 0 ? -1L : mo3Var.e(i4);
        }
        jo3Var.b(jE);
    }

    @Override // defpackage.dj4
    public final void b(jx2 jx2Var, int i, int i2) {
        this.a.b(jx2Var, i, 0);
    }

    @Override // defpackage.dj4
    public final int c(um0 um0Var, int i, boolean z) {
        return this.a.c(um0Var, i, z);
    }

    @Override // defpackage.dj4
    public final void d(mc1 mc1Var) {
        this.a.d(mc1Var);
    }
}
