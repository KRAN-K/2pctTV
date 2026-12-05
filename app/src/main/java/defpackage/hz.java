package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hz extends tg {
    public int b0;

    @Override // defpackage.vv3, java.util.Map
    public final void clear() {
        this.b0 = 0;
        super.clear();
    }

    @Override // defpackage.vv3, java.util.Map
    public final int hashCode() {
        if (this.b0 == 0) {
            this.b0 = super.hashCode();
        }
        return this.b0;
    }

    @Override // defpackage.vv3
    public final void k(tg tgVar) {
        this.b0 = 0;
        super.k(tgVar);
    }

    @Override // defpackage.vv3
    public final Object l(int i) {
        this.b0 = 0;
        return super.l(i);
    }

    @Override // defpackage.vv3
    public final Object m(int i, Object obj) {
        this.b0 = 0;
        return super.m(i, obj);
    }

    @Override // defpackage.vv3, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.b0 = 0;
        return super.put(obj, obj2);
    }
}
