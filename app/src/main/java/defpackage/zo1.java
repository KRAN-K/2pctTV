package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zo1 extends f94 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo1(String str, Object obj, Object obj2, int i) {
        super(str, true);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.f94
    public final long a() {
        long jA;
        int i;
        mp1[] mp1VarArr;
        switch (this.e) {
            case 0:
                fp1 fp1Var = (fp1) this.f;
                fp1Var.R.a(fp1Var, (gu3) ((yh3) this.g).R);
                return -1L;
            case 1:
                try {
                    ((fp1) this.f).R.b((mp1) this.g);
                    break;
                } catch (IOException e) {
                    yy2 yy2Var = yy2.a;
                    yy2 yy2Var2 = yy2.a;
                    String str = "Http2Connection.Listener failure for " + ((fp1) this.f).T;
                    yy2Var2.getClass();
                    yy2.i(str, 4, e);
                    try {
                        ((mp1) this.g).c(2, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                bp1 bp1Var = (bp1) this.f;
                gu3 gu3Var = (gu3) this.g;
                yh3 yh3Var = new yh3();
                fp1 fp1Var2 = bp1Var.S;
                synchronized (fp1Var2.n0) {
                    try {
                        synchronized (fp1Var2) {
                            try {
                                gu3 gu3Var2 = fp1Var2.h0;
                                gu3 gu3Var3 = new gu3();
                                gu3Var3.b(gu3Var2);
                                gu3Var3.b(gu3Var);
                                yh3Var.R = gu3Var3;
                                jA = ((long) gu3Var3.a()) - ((long) gu3Var2.a());
                                i = 0;
                                mp1VarArr = (jA == 0 || fp1Var2.S.isEmpty()) ? null : (mp1[]) fp1Var2.S.values().toArray(new mp1[0]);
                                gu3 gu3Var4 = (gu3) yh3Var.R;
                                xv1.f(gu3Var4, "<set-?>");
                                fp1Var2.h0 = gu3Var4;
                                fp1Var2.a0.c(new zo1(fp1Var2.T + " onSettings", fp1Var2, yh3Var, i), 0L);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        try {
                            fp1Var2.n0.a((gu3) yh3Var.R);
                        } catch (IOException e2) {
                            fp1Var2.a(2, 2, e2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (mp1VarArr != null) {
                    int length = mp1VarArr.length;
                    while (i < length) {
                        mp1 mp1Var = mp1VarArr[i];
                        synchronized (mp1Var) {
                            mp1Var.f += jA;
                            if (jA > 0) {
                                mp1Var.notifyAll();
                            }
                            break;
                        }
                        i++;
                    }
                }
                return -1L;
        }
    }
}
