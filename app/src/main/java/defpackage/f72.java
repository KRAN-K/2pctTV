package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f72 implements Iterable, a02 {
    public final long R;
    public final long S;
    public final long T;

    public f72(long j, long j2) {
        this.R = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.S = j2;
        this.T = 1L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f72)) {
            return false;
        }
        if (isEmpty() && ((f72) obj).isEmpty()) {
            return true;
        }
        f72 f72Var = (f72) obj;
        return this.R == f72Var.R && this.S == f72Var.S;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.R;
        long j2 = ((long) 31) * (j ^ (j >>> 32));
        long j3 = this.S;
        return (int) (j2 + (j3 ^ (j3 >>> 32)));
    }

    public final boolean isEmpty() {
        return this.R > this.S;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e72(this.R, this.S, this.T);
    }

    public final String toString() {
        return this.R + ".." + this.S;
    }
}
