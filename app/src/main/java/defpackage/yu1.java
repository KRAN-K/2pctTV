package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yu1 implements vm0 {
    public final b96 a;

    public yu1(b96 b96Var) {
        this.a = b96Var;
    }

    @Override // defpackage.vm0
    public final Class a() {
        return InputStream.class;
    }

    @Override // defpackage.vm0
    public final wm0 b(Object obj) {
        return new ze1((InputStream) obj, this.a);
    }
}
