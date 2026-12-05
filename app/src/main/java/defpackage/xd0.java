package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xd0 extends zd0 {
    public static zd0 f(int i) {
        if (i < 0) {
            return zd0.b;
        }
        return i > 0 ? zd0.c : zd0.a;
    }

    @Override // defpackage.zd0
    public final zd0 a(int i, int i2) {
        int i3;
        if (i < i2) {
            i3 = -1;
        } else {
            i3 = i > i2 ? 1 : 0;
        }
        return f(i3);
    }

    @Override // defpackage.zd0
    public final zd0 b(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // defpackage.zd0
    public final zd0 c(boolean z, boolean z2) {
        int i;
        if (z == z2) {
            i = 0;
        } else {
            i = z ? 1 : -1;
        }
        return f(i);
    }

    @Override // defpackage.zd0
    public final zd0 d(boolean z, boolean z2) {
        int i;
        if (z2 == z) {
            i = 0;
        } else {
            i = z2 ? 1 : -1;
        }
        return f(i);
    }

    @Override // defpackage.zd0
    public final int e() {
        return 0;
    }
}
