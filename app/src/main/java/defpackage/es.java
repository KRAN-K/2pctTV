package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class es implements na2 {
    public final long R;
    public final long S;
    public long T;

    public es(long j, long j2) {
        this.R = j;
        this.S = j2;
        this.T = j - 1;
    }

    public final void a() {
        long j = this.T;
        if (j < this.R || j > this.S) {
            throw new NoSuchElementException();
        }
    }

    @Override // defpackage.na2
    public final boolean next() {
        long j = this.T + 1;
        this.T = j;
        return !(j > this.S);
    }
}
