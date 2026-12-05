package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bp1 implements bf1 {
    public final ip1 R;
    public final /* synthetic */ fp1 S;

    public bp1(fp1 fp1Var, ip1 ip1Var) {
        this.S = fp1Var;
        this.R = ip1Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        fp1 fp1Var = this.S;
        ip1 ip1Var = this.R;
        try {
            if (!ip1Var.a(true, this)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            while (ip1Var.a(false, this)) {
            }
            fp1Var.a(1, 9, null);
            kw4.d(ip1Var);
            return pu4.a;
        } catch (IOException e) {
            fp1Var.a(2, 2, e);
        } catch (Throwable th) {
            fp1Var.a(3, 3, null);
            kw4.d(ip1Var);
            throw th;
        }
    }
}
