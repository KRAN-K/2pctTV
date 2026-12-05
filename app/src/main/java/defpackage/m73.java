package defpackage;

import java.io.Serializable;
import java.util.HashSet;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m73 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ m73(int i, Serializable serializable) {
        this.a = i;
        this.b = serializable;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return ((Boolean) ((n73) this.b).invoke(obj)).booleanValue();
            case 1:
                return ((HashSet) this.b).add((c11) obj);
            default:
                return ((Boolean) ((n73) this.b).invoke(obj)).booleanValue();
        }
    }
}
