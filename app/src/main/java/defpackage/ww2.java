package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ww2 extends l16 {
    public final /* synthetic */ int a;
    public final String b;
    public final xj0 c;
    public final boolean d;

    public ww2(String str, xj0 xj0Var, boolean z, int i) {
        this.a = i;
        switch (i) {
            case 1:
                Objects.requireNonNull(str, "name == null");
                this.b = str;
                this.c = xj0Var;
                this.d = z;
                break;
            case 2:
                Objects.requireNonNull(str, "name == null");
                this.b = str;
                this.c = xj0Var;
                this.d = z;
                break;
            default:
                Objects.requireNonNull(str, "name == null");
                this.b = str;
                this.c = xj0Var;
                this.d = z;
                break;
        }
    }

    @Override // defpackage.l16
    public final void e(ik3 ik3Var, Object obj) {
        String str;
        String str2;
        String str3;
        switch (this.a) {
            case 0:
                if (obj != null && (str = (String) this.c.convert(obj)) != null) {
                    ik3Var.a(this.b, str, this.d);
                }
                break;
            case 1:
                if (obj != null && (str2 = (String) this.c.convert(obj)) != null) {
                    ik3Var.b(this.b, str2, this.d);
                }
                break;
            default:
                if (obj != null && (str3 = (String) this.c.convert(obj)) != null) {
                    ik3Var.d(this.b, str3, this.d);
                }
                break;
        }
    }
}
