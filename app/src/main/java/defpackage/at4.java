package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class at4 implements zs4 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ ys4 T;

    public /* synthetic */ at4(Object obj, ys4 ys4Var, int i) {
        this.R = i;
        this.S = obj;
        this.T = ys4Var;
    }

    @Override // defpackage.zs4
    public final ys4 a(jj jjVar, gt4 gt4Var) {
        switch (this.R) {
            case 0:
                if (gt4Var.getRawType() == ((Class) this.S)) {
                    return this.T;
                }
                return null;
            case 1:
                Class<?> rawType = gt4Var.getRawType();
                if (((Class) this.S).isAssignableFrom(rawType)) {
                    return new xg(this, rawType);
                }
                return null;
            default:
                if (gt4Var.equals((gt4) this.S)) {
                    return this.T;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.R) {
            case 0:
                return "Factory[type=" + ((Class) this.S).getName() + ",adapter=" + this.T + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) this.S).getName() + ",adapter=" + this.T + "]";
            default:
                return super.toString();
        }
    }
}
