package defpackage;

import android.graphics.RectF;
import android.view.View;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gv3 extends fv3 {
    public boolean f = false;
    public float g = 0.0f;

    public gv3(NavigationView navigationView) {
        d(navigationView);
    }

    private void d(View view) {
        view.setOutlineProvider(new k6(this, 2));
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fb  */
    @Override // defpackage.fv3
    public final void a(NavigationView navigationView) {
        boolean z;
        boolean z2;
        uu3 uu3Var;
        uu3 uu3Var2;
        RectF rectF;
        uu3 uu3Var3 = this.c;
        this.g = (uu3Var3 == null || (rectF = this.d) == null) ? 0.0f : uu3Var3.f.a(rectF);
        if (!((this.d.isEmpty() || (uu3Var2 = this.c) == null) ? false : uu3Var2.d(this.d))) {
            if (this.d.isEmpty() || (uu3Var = this.c) == null || !this.b || uu3Var.d(this.d)) {
                z2 = false;
            } else {
                uu3 uu3Var4 = this.c;
                if ((uu3Var4.a instanceof mn3) && (uu3Var4.b instanceof mn3) && (uu3Var4.d instanceof mn3) && (uu3Var4.c instanceof mn3)) {
                    float fA = uu3Var4.e.a(this.d);
                    float fA2 = this.c.f.a(this.d);
                    float fA3 = this.c.h.a(this.d);
                    float fA4 = this.c.g.a(this.d);
                    if (fA == 0.0f && fA3 == 0.0f && fA2 == fA4) {
                        RectF rectF2 = this.d;
                        rectF2.set(rectF2.left - fA2, rectF2.top, rectF2.right, rectF2.bottom);
                        this.g = fA2;
                    } else if (fA == 0.0f && fA2 == 0.0f && fA3 == fA4) {
                        RectF rectF3 = this.d;
                        rectF3.set(rectF3.left, rectF3.top - fA3, rectF3.right, rectF3.bottom);
                        this.g = fA3;
                    } else if (fA2 == 0.0f && fA4 == 0.0f && fA == fA3) {
                        RectF rectF4 = this.d;
                        rectF4.set(rectF4.left, rectF4.top, rectF4.right + fA, rectF4.bottom);
                        this.g = fA;
                    } else if (fA3 == 0.0f && fA4 == 0.0f && fA == fA2) {
                        RectF rectF5 = this.d;
                        rectF5.set(rectF5.left, rectF5.top, rectF5.right, rectF5.bottom + fA);
                        this.g = fA;
                    } else {
                        z2 = false;
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            z = z2;
        }
        this.f = z;
        navigationView.setClipToOutline(!b());
        if (b()) {
            navigationView.invalidate();
        } else {
            navigationView.invalidateOutline();
        }
    }

    @Override // defpackage.fv3
    public final boolean b() {
        return !this.f || this.a;
    }
}
