package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface m05 {
    default j05 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default j05 d(Class cls, ao2 ao2Var) {
        return a(cls);
    }

    default j05 f(xa0 xa0Var, ao2 ao2Var) {
        return d(mh5.a(xa0Var), ao2Var);
    }
}
