package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface u71 {
    int d(v71 v71Var, za1 za1Var);

    boolean f(v71 v71Var);

    void g(long j, long j2);

    default List h() {
        qt1 qt1Var = st1.S;
        return dj3.V;
    }

    void l(w71 w71Var);

    void release();

    default u71 b() {
        return this;
    }
}
