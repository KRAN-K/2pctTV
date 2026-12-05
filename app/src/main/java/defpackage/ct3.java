package defpackage;

import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ct3 {
    public static final String b;
    public final wt1 a;

    static {
        new ct3(new HashSet());
        int i = lw4.a;
        b = Integer.toString(0, 36);
    }

    public ct3(HashSet hashSet) {
        this.a = wt1.m(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ct3) {
            return this.a.equals(((ct3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
