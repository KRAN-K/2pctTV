package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class me0 {
    public final Set a;
    public final Set b;
    public final int c;
    public final int d;
    public final cf0 e;
    public final Set f;

    public me0(HashSet hashSet, HashSet hashSet2, int i, int i2, cf0 cf0Var, HashSet hashSet3) {
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = i;
        this.d = i2;
        this.e = cf0Var;
        this.f = Collections.unmodifiableSet(hashSet3);
    }

    public static b96 a(Class cls) {
        return new b96(cls, new Class[0]);
    }

    public static me0 b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            m26.a(cls2, "Null interface");
        }
        Collections.addAll(hashSet, clsArr);
        return new me0(new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new le0(obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.a.toArray()) + ">{" + this.c + ", type=" + this.d + ", deps=" + Arrays.toString(this.b.toArray()) + "}";
    }
}
