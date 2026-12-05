package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ty4 {
    public final ua1 a;
    public final ry4 b;
    public final sy4 c;
    public boolean d;
    public Surface e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;

    public ty4(Context context) {
        DisplayManager displayManager;
        ua1 ua1Var = new ua1();
        ua1Var.a = new ta1();
        ua1Var.b = new ta1();
        ua1Var.d = -9223372036854775807L;
        this.a = ua1Var;
        ry4 ry4Var = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new ry4(this, displayManager);
        this.b = ry4Var;
        this.c = ry4Var != null ? sy4.V : null;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.f = -1.0f;
        this.i = 1.0f;
        this.j = 0;
    }

    public static void a(ty4 ty4Var, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            ty4Var.k = refreshRate;
            ty4Var.l = (refreshRate * 80) / 100;
        } else {
            qi5.g("Unable to query display refresh rate");
            ty4Var.k = -9223372036854775807L;
            ty4Var.l = -9223372036854775807L;
        }
    }

    public final void b() {
        Surface surface;
        if (lw4.a < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE || this.h == 0.0f) {
            return;
        }
        this.h = 0.0f;
        qy4.a(surface, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    public final void c() {
        float f;
        float f2;
        if (lw4.a < 30 || this.e == null) {
            return;
        }
        ua1 ua1Var = this.a;
        if (!ua1Var.a.a()) {
            f = this.f;
        } else if (ua1Var.a.a()) {
            ta1 ta1Var = ua1Var.a;
            long j = ta1Var.e;
            f = (float) (1.0E9d / (j != 0 ? ta1Var.f / j : 0L));
        } else {
            f = -1.0f;
        }
        float f3 = this.g;
        if (f == f3) {
            return;
        }
        if (f != -1.0f && f3 != -1.0f) {
            if (ua1Var.a.a()) {
                if ((ua1Var.a.a() ? ua1Var.a.f : -9223372036854775807L) >= 5000000000L) {
                    f2 = 0.02f;
                } else {
                    f2 = 1.0f;
                }
            } else {
                f2 = 1.0f;
            }
            if (Math.abs(f - this.g) < f2) {
                return;
            }
        } else if (f == -1.0f && ua1Var.e < 30) {
            return;
        }
        this.g = f;
        d(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    public final void d(boolean z) {
        Surface surface;
        float f;
        if (lw4.a < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE) {
            return;
        }
        if (this.d) {
            float f2 = this.g;
            if (f2 != -1.0f) {
                f = f2 * this.i;
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
        }
        if (z || this.h != f) {
            this.h = f;
            qy4.a(surface, f);
        }
    }
}
