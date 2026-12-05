package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ss5 extends kr5 {
    public final transient Object W;

    public ss5(Object obj) {
        super(1);
        this.W = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.W.equals(obj);
    }

    @Override // defpackage.ja5
    public final int d(Object[] objArr) {
        objArr[0] = this.W;
        return 1;
    }

    @Override // defpackage.kr5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.W.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new nr5(this.W);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return cd2.p("[", this.W.toString(), "]");
    }
}
