package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ap1 extends f94 {
    public final /* synthetic */ int e;
    public final /* synthetic */ fp1 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap1(String str, fp1 fp1Var, int i, int i2, int i3) {
        super(str, true);
        this.e = i3;
        this.f = fp1Var;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.f94
    public final long a() {
        switch (this.e) {
            case 0:
                fp1 fp1Var = this.f;
                try {
                    fp1Var.n0.q(this.g, this.h, true);
                    return -1L;
                } catch (IOException e) {
                    fp1Var.a(2, 2, e);
                    return -1L;
                }
            case 1:
                oi1 oi1Var = this.f.b0;
                int i = this.h;
                oi1Var.getClass();
                sc0.o(i, "errorCode");
                synchronized (this.f) {
                    this.f.p0.remove(Integer.valueOf(this.g));
                }
                return -1L;
            default:
                fp1 fp1Var2 = this.f;
                try {
                    int i2 = this.g;
                    int i3 = this.h;
                    sc0.o(i3, "statusCode");
                    fp1Var2.n0.r(i2, i3);
                    return -1L;
                } catch (IOException e2) {
                    fp1Var2.a(2, 2, e2);
                    return -1L;
                }
        }
    }
}
