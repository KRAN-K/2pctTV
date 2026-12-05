package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fl2 extends ms implements Handler.Callback {
    public final oi1 i0;
    public final d71 j0;
    public final Handler k0;
    public final cl2 l0;
    public w66 m0;
    public boolean n0;
    public boolean o0;
    public long p0;
    public zk2 q0;
    public long r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl2(d71 d71Var, Looper looper) {
        Handler handler;
        super(5);
        oi1 oi1Var = oi1.a0;
        this.j0 = d71Var;
        if (looper == null) {
            handler = null;
        } else {
            int i = lw4.a;
            handler = new Handler(looper, this);
        }
        this.k0 = handler;
        this.i0 = oi1Var;
        this.l0 = new cl2();
        this.r0 = -9223372036854775807L;
    }

    @Override // defpackage.ms
    public final int B(mc1 mc1Var) {
        if (this.i0.F(mc1Var)) {
            return ms.a(mc1Var.J == 0 ? 4 : 2, 0, 0, 0);
        }
        return ms.a(0, 0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    public final void D(zk2 zk2Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            yk2[] yk2VarArr = zk2Var.R;
            if (i >= yk2VarArr.length) {
                return;
            }
            mc1 mc1VarA = yk2VarArr[i].a();
            if (mc1VarA != null) {
                oi1 oi1Var = this.i0;
                if (oi1Var.F(mc1VarA)) {
                    w66 w66VarF = oi1Var.f(mc1VarA);
                    byte[] bArrC = yk2VarArr[i].c();
                    bArrC.getClass();
                    cl2 cl2Var = this.l0;
                    cl2Var.x();
                    cl2Var.z(bArrC.length);
                    cl2Var.V.put(bArrC);
                    cl2Var.A();
                    zk2 zk2VarA = w66VarF.a(cl2Var);
                    if (zk2VarA != null) {
                        D(zk2VarA, arrayList);
                    }
                } else {
                    arrayList.add(yk2VarArr[i]);
                }
            } else {
                arrayList.add(yk2VarArr[i]);
            }
            i++;
        }
    }

    public final long E(long j) {
        r26.g(j != -9223372036854775807L);
        r26.g(this.r0 != -9223372036854775807L);
        return j - this.r0;
    }

    public final void F(zk2 zk2Var) {
        d71 d71Var = this.j0;
        g71 g71Var = d71Var.R;
        bd2 bd2Var = g71Var.d1;
        e52 e52Var = g71Var.d0;
        zc2 zc2VarA = bd2Var.a();
        int i = 0;
        while (true) {
            yk2[] yk2VarArr = zk2Var.R;
            if (i >= yk2VarArr.length) {
                break;
            }
            yk2VarArr[i].b(zc2VarA);
            i++;
        }
        g71Var.d1 = new bd2(zc2VarA);
        bd2 bd2VarG1 = g71Var.g1();
        if (!bd2VarG1.equals(g71Var.E0)) {
            g71Var.E0 = bd2VarG1;
            e52Var.c(14, new l7(d71Var, 19));
        }
        e52Var.c(28, new l7(zk2Var, 20));
        e52Var.b();
    }

    @Override // defpackage.ms
    public final String g() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        F((zk2) message.obj);
        return true;
    }

    @Override // defpackage.ms
    public final boolean i() {
        return this.o0;
    }

    @Override // defpackage.ms
    public final boolean n() {
        return true;
    }

    @Override // defpackage.ms
    public final void o() {
        this.q0 = null;
        this.m0 = null;
        this.r0 = -9223372036854775807L;
    }

    @Override // defpackage.ms
    public final void q(long j, boolean z) {
        this.q0 = null;
        this.n0 = false;
        this.o0 = false;
    }

    @Override // defpackage.ms
    public final void v(mc1[] mc1VarArr, long j, long j2) {
        this.m0 = this.i0.f(mc1VarArr[0]);
        zk2 zk2Var = this.q0;
        if (zk2Var != null) {
            long j3 = zk2Var.S;
            long j4 = (this.r0 + j3) - j2;
            if (j3 != j4) {
                zk2Var = new zk2(j4, zk2Var.R);
            }
            this.q0 = zk2Var;
        }
        this.r0 = j2;
    }

    @Override // defpackage.ms
    public final void x(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.n0 && this.q0 == null) {
                cl2 cl2Var = this.l0;
                cl2Var.x();
                rt0 rt0Var = this.T;
                rt0Var.p();
                int iW = w(rt0Var, cl2Var, 0);
                if (iW == -4) {
                    if (cl2Var.c(4)) {
                        this.n0 = true;
                    } else if (cl2Var.X >= this.c0) {
                        cl2Var.b0 = this.p0;
                        cl2Var.A();
                        w66 w66Var = this.m0;
                        int i = lw4.a;
                        zk2 zk2VarA = w66Var.a(cl2Var);
                        if (zk2VarA != null) {
                            ArrayList arrayList = new ArrayList(zk2VarA.R.length);
                            D(zk2VarA, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.q0 = new zk2(E(cl2Var.X), (yk2[]) arrayList.toArray(new yk2[0]));
                            }
                        }
                    }
                } else if (iW == -5) {
                    mc1 mc1Var = (mc1) rt0Var.T;
                    mc1Var.getClass();
                    this.p0 = mc1Var.r;
                }
            }
            zk2 zk2Var = this.q0;
            if (zk2Var == null || zk2Var.S > E(j)) {
                z = false;
            } else {
                zk2 zk2Var2 = this.q0;
                Handler handler = this.k0;
                if (handler != null) {
                    handler.obtainMessage(1, zk2Var2).sendToTarget();
                } else {
                    F(zk2Var2);
                }
                this.q0 = null;
                z = true;
            }
            if (this.n0 && this.q0 == null) {
                this.o0 = true;
            }
        }
    }
}
