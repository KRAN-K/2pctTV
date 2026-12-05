package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xq5 extends yq5 {
    public final transient int V;
    public final transient int W;
    public final /* synthetic */ yq5 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq5(yq5 yq5Var, int i, int i2) {
        super(1);
        this.X = yq5Var;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.ja5
    public final int e() {
        return this.X.f() + this.V + this.W;
    }

    @Override // defpackage.ja5
    public final int f() {
        return this.X.f() + this.V;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qi5.i(i, this.W);
        return this.X.get(i + this.V);
    }

    @Override // defpackage.ja5
    public final Object[] h() {
        return this.X.h();
    }

    @Override // defpackage.yq5, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final yq5 subList(int i, int i2) {
        qi5.k(i, i2, this.W);
        int i3 = this.V;
        return this.X.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.W;
    }
}
