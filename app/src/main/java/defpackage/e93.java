package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e93 implements d93, Serializable {
    public final List R;

    public e93(List list) {
        this.R = list;
    }

    @Override // defpackage.d93
    public final boolean apply(Object obj) {
        int i = 0;
        while (true) {
            List list = this.R;
            if (i >= list.size()) {
                return true;
            }
            if (!((d93) list.get(i)).apply(obj)) {
                return false;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e93) {
            return this.R.equals(((e93) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return this.R.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.R) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
