package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class au3 extends zt3 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.R).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.R.iterator();
        it.getClass();
        d93 d93Var = this.S;
        d93Var.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (d93Var.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new au3(((SortedSet) this.R).headSet(obj), this.S);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.R;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.S.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new au3(((SortedSet) this.R).subSet(obj, obj2), this.S);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new au3(((SortedSet) this.R).tailSet(obj), this.S);
    }
}
