package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class un2 extends g1 {
    public transient tn2 W;

    @Override // defpackage.g1
    public final k1 c() {
        Map map = this.U;
        if (map instanceof NavigableMap) {
            return new m1(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new p1(this, (SortedMap) map) : new k1(this, map);
    }

    @Override // defpackage.g1
    public final Collection d() {
        return (List) this.W.get();
    }

    @Override // defpackage.g1
    public final l1 e() {
        Map map = this.U;
        if (map instanceof NavigableMap) {
            return new n1(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new q1(this, (SortedMap) map) : new l1(this, map);
    }
}
