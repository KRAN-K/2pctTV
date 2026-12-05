package defpackage;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c55 extends d55 {
    public final WindowInsetsAnimation e;

    public c55(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // defpackage.d55
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.d55
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.d55
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.d55
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
