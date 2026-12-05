package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n80 implements Iterable, a02 {
    public final char R;
    public final char S;
    public final int T = 1;

    public n80(char c, char c2) {
        this.R = c;
        this.S = (char) a36.b(c, c2, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new o80(this.R, this.S, this.T);
    }
}
