package defpackage;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cw0 extends f94 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw0(Object obj, String str, int i) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.f94
    public final long a() {
        switch (this.e) {
            case 0:
                dw0 dw0Var = (dw0) this.f;
                synchronized (dw0Var) {
                    if (!dw0Var.b0 || dw0Var.c0) {
                        return -1L;
                    }
                    try {
                        dw0Var.K();
                        break;
                    } catch (IOException unused) {
                        dw0Var.d0 = true;
                    }
                    try {
                        if (dw0Var.q()) {
                            dw0Var.G();
                            dw0Var.Y = 0;
                        }
                        break;
                    } catch (IOException unused2) {
                        dw0Var.e0 = true;
                        dw0Var.W = d16.a(new mu());
                        break;
                    }
                    return -1L;
                }
            case 1:
                fp1 fp1Var = (fp1) this.f;
                fp1Var.getClass();
                try {
                    fp1Var.n0.q(2, 0, false);
                    return -1L;
                } catch (IOException e) {
                    fp1Var.a(2, 2, e);
                    return -1L;
                }
            case 2:
                jg3 jg3Var = (jg3) this.f;
                long jNanoTime = System.nanoTime();
                int i = 0;
                long j = Long.MIN_VALUE;
                ig3 ig3Var = null;
                int i2 = 0;
                for (ig3 ig3Var2 : jg3Var.e) {
                    xv1.e(ig3Var2, "connection");
                    synchronized (ig3Var2) {
                        if (jg3Var.b(ig3Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - ig3Var2.q;
                            if (j2 > j) {
                                ig3Var = ig3Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = jg3Var.b;
                if (j < j3 && i <= jg3Var.a) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                xv1.c(ig3Var);
                synchronized (ig3Var) {
                    if (!ig3Var.p.isEmpty()) {
                        return 0L;
                    }
                    if (ig3Var.q + j != jNanoTime) {
                        return 0L;
                    }
                    ig3Var.j = true;
                    jg3Var.e.remove(ig3Var);
                    Socket socket = ig3Var.d;
                    xv1.c(socket);
                    kw4.e(socket);
                    if (!jg3Var.e.isEmpty()) {
                        return 0L;
                    }
                    jg3Var.c.a();
                    return 0L;
                }
            default:
                ((bf1) this.f).invoke();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw0(String str, Object obj, int i) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }
}
