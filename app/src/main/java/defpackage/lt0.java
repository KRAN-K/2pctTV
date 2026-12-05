package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lt0 implements vr3 {
    public final CharSequence a;
    public final int b;
    public final u02 c;

    /* JADX WARN: Multi-variable type inference failed */
    public lt0(CharSequence charSequence, int i, rf1 rf1Var) {
        xv1.f(charSequence, "input");
        this.a = charSequence;
        this.b = i;
        this.c = (u02) rf1Var;
    }

    @Override // defpackage.vr3
    public final Iterator iterator() {
        return new kt0(this);
    }
}
