package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class he5 extends tc5 {
    public static final he5 X = new he5(new Object[0], 0);
    public final transient Object[] V;
    public final transient int W;

    public he5(Object[] objArr, int i) {
        super(0);
        this.V = objArr;
        this.W = i;
    }

    @Override // defpackage.tc5, defpackage.ja5
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.V;
        int i = this.W;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.ja5
    public final int e() {
        return this.W;
    }

    @Override // defpackage.ja5
    public final int f() {
        return 0;
    }

    @Override // defpackage.ja5
    public final Object[] g() {
        return this.V;
    }

    @Override // java.util.List
    public final Object get(int i) {
        k06.q(i, this.W);
        Object obj = this.V[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.W;
    }
}
