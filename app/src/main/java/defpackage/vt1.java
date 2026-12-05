package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vt1 extends lt1 {
    @Override // defpackage.lt1
    public final lt1 b(Object obj) {
        obj.getClass();
        a(obj);
        return this;
    }

    public final wt1 f() {
        int i = this.b;
        if (i == 0) {
            int i2 = wt1.T;
            return jj3.a0;
        }
        if (i != 1) {
            wt1 wt1VarL = wt1.l(i, this.a);
            this.b = wt1VarL.size();
            this.c = true;
            return wt1VarL;
        }
        Object obj = this.a[0];
        Objects.requireNonNull(obj);
        int i3 = wt1.T;
        return new jw3(obj);
    }
}
