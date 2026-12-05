package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n83 extends m83 {
    public final Object T;

    public n83(int i) {
        super(i);
        this.T = new Object();
    }

    @Override // defpackage.m83, defpackage.l83
    public final boolean a(Object obj) {
        boolean zA;
        xv1.f(obj, "instance");
        synchronized (this.T) {
            zA = super.a(obj);
        }
        return zA;
    }

    @Override // defpackage.m83, defpackage.l83
    public final Object c() {
        Object objC;
        synchronized (this.T) {
            objC = super.c();
        }
        return objC;
    }
}
