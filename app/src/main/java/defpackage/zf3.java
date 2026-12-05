package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface zf3 extends gg0 {
    @Override // defpackage.gg0
    default void a(p00 p00Var) {
        n().a(p00Var);
    }

    @Override // defpackage.gg0
    default Object b(pl plVar, Object obj) {
        return n().b(plVar, obj);
    }

    @Override // defpackage.gg0
    default Set c() {
        return n().c();
    }

    @Override // defpackage.gg0
    default Object e(pl plVar) {
        return n().e(plVar);
    }

    @Override // defpackage.gg0
    default Set f(pl plVar) {
        return n().f(plVar);
    }

    @Override // defpackage.gg0
    default Object g(pl plVar, fg0 fg0Var) {
        return n().g(plVar, fg0Var);
    }

    @Override // defpackage.gg0
    default boolean h(pl plVar) {
        return n().h(plVar);
    }

    @Override // defpackage.gg0
    default fg0 i(pl plVar) {
        return n().i(plVar);
    }

    gg0 n();
}
