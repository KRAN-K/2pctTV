package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nt extends rh0 {
    public final /* synthetic */ int b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt(fi0 fi0Var, int i) {
        super(fi0Var);
        this.b = i;
        switch (i) {
            case 2:
                xv1.f(fi0Var, "tracker");
                super(fi0Var);
                this.c = 7;
                break;
            case 3:
                xv1.f(fi0Var, "tracker");
                super(fi0Var);
                this.c = 7;
                break;
            case 4:
                xv1.f(fi0Var, "tracker");
                super(fi0Var);
                this.c = 9;
                break;
            default:
                xv1.f(fi0Var, "tracker");
                this.c = 6;
                break;
        }
    }

    @Override // defpackage.rh0
    public final int a() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.c;
    }

    @Override // defpackage.rh0
    public final boolean b(q65 q65Var) {
        switch (this.b) {
            case 0:
                return q65Var.j.b;
            case 1:
                return q65Var.j.d;
            case 2:
                return q65Var.j.a == 2;
            case 3:
                int i = q65Var.j.a;
                return i == 3 || (Build.VERSION.SDK_INT >= 30 && i == 6);
            default:
                return q65Var.j.e;
        }
    }

    @Override // defpackage.rh0
    public final boolean c(Object obj) {
        boolean zBooleanValue;
        switch (this.b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                kq2 kq2Var = (kq2) obj;
                xv1.f(kq2Var, "value");
                boolean z = kq2Var.a;
                return Build.VERSION.SDK_INT < 26 ? !z : !(z && kq2Var.b);
            case 3:
                kq2 kq2Var2 = (kq2) obj;
                xv1.f(kq2Var2, "value");
                return !kq2Var2.a || kq2Var2.c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt(ot otVar) {
        super(otVar);
        this.b = 1;
        xv1.f(otVar, "tracker");
        this.c = 5;
    }
}
