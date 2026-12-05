package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class eu1 implements Iterable, a02 {
    public final /* synthetic */ int R = 0;
    public final Object S;

    public eu1(lt0 lt0Var) {
        this.S = lt0Var;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [bf1, u02] */
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.R) {
            case 0:
                return new ez0((Iterator) ((u02) this.S).invoke());
            default:
                return new kt0((lt0) this.S);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public eu1(bf1 bf1Var) {
        this.S = (u02) bf1Var;
    }
}
