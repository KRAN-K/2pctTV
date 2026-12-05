package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface q34 {
    default x24 h(int i, byte[] bArr, int i2) {
        pt1 pt1VarL = st1.l();
        q(bArr, 0, i2, p34.c, new li2(pt1VarL, 14));
        return new ll0(pt1VarL.f());
    }

    void q(byte[] bArr, int i, int i2, p34 p34Var, ri0 ri0Var);

    int s();

    default void reset() {
    }
}
