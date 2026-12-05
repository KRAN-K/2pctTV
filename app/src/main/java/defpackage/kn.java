package defpackage;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kn {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public kn(BackEvent backEvent) {
        xv1.f(backEvent, "backEvent");
        lc lcVar = lc.a;
        float fD = lcVar.d(backEvent);
        float fE = lcVar.e(backEvent);
        float fB = lcVar.b(backEvent);
        int iC = lcVar.c(backEvent);
        this.a = fD;
        this.b = fE;
        this.c = fB;
        this.d = iC;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
