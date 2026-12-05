package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class p1 extends k1 implements SortedMap {
    public SortedSet V;
    public final /* synthetic */ un2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(un2 un2Var, SortedMap sortedMap) {
        super(un2Var, sortedMap);
        this.W = un2Var;
    }

    public SortedSet b() {
        return new q1(this.W, d());
    }

    @Override // defpackage.k1, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.V;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.V = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.T;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new p1(this.W, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new p1(this.W, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new p1(this.W, d().tailMap(obj));
    }
}
