package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ji5 extends fh5 {
    public final transient Object T;

    public ji5(Object obj) {
        this.T = obj;
    }

    @Override // defpackage.kg5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.T.equals(obj);
    }

    @Override // defpackage.kg5
    public final int d(Object[] objArr) {
        objArr[0] = this.T;
        return 1;
    }

    @Override // defpackage.fh5, defpackage.kg5
    public final wg5 g() {
        pg5 pg5Var = wg5.S;
        Object[] objArr = {this.T};
        for (int i = 0; i < 1; i++) {
            if (objArr[i] == null) {
                throw new NullPointerException(cd2.l(i, "at index "));
            }
        }
        return wg5.k(1, objArr);
    }

    @Override // defpackage.fh5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.T.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new ih5(this.T);
    }

    @Override // defpackage.fh5
    public final uu4 j() {
        return new ih5(this.T);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return cd2.p("[", this.T.toString(), "]");
    }
}
