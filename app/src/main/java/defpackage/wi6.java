package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wi6 extends AbstractList implements RandomAccess, sg6 {
    public final qg6 R;

    public wi6(qg6 qg6Var) {
        this.R = qg6Var;
    }

    @Override // defpackage.sg6
    public final Object b(int i) {
        return this.R.S.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return this.R.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new bd5(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new ad5(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R.S.size();
    }

    @Override // defpackage.sg6
    public final List zzh() {
        return Collections.unmodifiableList(this.R.S);
    }

    @Override // defpackage.sg6
    public final sg6 zzd() {
        return this;
    }
}
