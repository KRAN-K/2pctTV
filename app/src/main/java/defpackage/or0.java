package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class or0 implements m44 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ or0(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.m44
    public final Object get() {
        switch (this.R) {
            case 0:
                try {
                    return (zi2) ((Class) this.S).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            case 1:
                return (lr0) this.S;
            case 2:
                return (pp0) this.S;
            case 3:
                return (ws0) this.S;
            case 4:
                return (rr0) this.S;
            case 5:
                return (rh) this.S;
            default:
                return Boolean.valueOf(((n71) this.S).q0);
        }
    }
}
