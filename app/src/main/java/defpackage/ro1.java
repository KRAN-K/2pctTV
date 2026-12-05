package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ro1 extends po1 {
    public final cq1 U;
    public long V;
    public boolean W;
    public final /* synthetic */ vo1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro1(vo1 vo1Var, cq1 cq1Var) {
        super(vo1Var);
        xv1.f(cq1Var, "url");
        this.X = vo1Var;
        this.U = cq1Var;
        this.V = -1L;
        this.W = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zT;
        if (this.S) {
            return;
        }
        if (this.W) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = kw4.a;
            xv1.f(timeUnit, "timeUnit");
            try {
                zT = kw4.t(this, 100);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                this.X.b.k();
                a();
            }
        }
        this.S = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r11.W == false) goto L34;
     */
    @Override // defpackage.po1, defpackage.rx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long s(defpackage.hx r12, long r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro1.s(hx, long):long");
    }
}
