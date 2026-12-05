package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class q1 extends l1 implements SortedSet {
    public final /* synthetic */ un2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(un2 un2Var, SortedMap sortedMap) {
        super(un2Var, sortedMap);
        this.T = un2Var;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.R;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return d().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new q1(this.T, d().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return d().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new q1(this.T, d().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new q1(this.T, d().tailMap(obj));
    }
}
