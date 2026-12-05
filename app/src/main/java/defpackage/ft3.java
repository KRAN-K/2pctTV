package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ft3 implements gt3 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final gt3 b;

    public ft3(gt3 gt3Var) {
        this.b = gt3Var;
    }

    @Override // defpackage.gt3
    public final void a(it3 it3Var) {
        if (this.a.get()) {
            return;
        }
        this.b.a(it3Var);
    }

    public final void b() {
        this.a.set(true);
    }
}
