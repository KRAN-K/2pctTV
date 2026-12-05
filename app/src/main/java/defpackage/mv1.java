package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mv1 extends kv1 {
    public static final mv1 U = new mv1(1, 0, 1);

    @Override // defpackage.kv1
    public final boolean equals(Object obj) {
        if (!(obj instanceof mv1)) {
            return false;
        }
        if (isEmpty() && ((mv1) obj).isEmpty()) {
            return true;
        }
        mv1 mv1Var = (mv1) obj;
        return this.R == mv1Var.R && this.S == mv1Var.S;
    }

    @Override // defpackage.kv1
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.R * 31) + this.S;
    }

    @Override // defpackage.kv1
    public final boolean isEmpty() {
        return this.R > this.S;
    }

    @Override // defpackage.kv1
    public final String toString() {
        return this.R + ".." + this.S;
    }
}
