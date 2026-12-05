package defpackage;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fy0 extends dc6 {
    public final int a;
    public e05 b;
    public final dp0 c = new dp0(this, 11);
    public final /* synthetic */ DrawerLayout d;

    public fy0(DrawerLayout drawerLayout, int i) {
        this.d = drawerLayout;
        this.a = i;
    }

    @Override // defpackage.dc6
    public final int a(int i, View view) {
        DrawerLayout drawerLayout = this.d;
        if (drawerLayout.b(3, view)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    @Override // defpackage.dc6
    public final int b(int i, View view) {
        return view.getTop();
    }

    @Override // defpackage.dc6
    public final int d(View view) {
        if (DrawerLayout.n(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // defpackage.dc6
    public final void g(int i, int i2) {
        int i3 = i & 1;
        DrawerLayout drawerLayout = this.d;
        View viewF = i3 == 1 ? drawerLayout.f(3) : drawerLayout.f(5);
        if (viewF == null || drawerLayout.h(viewF) != 0) {
            return;
        }
        this.b.b(i2, viewF);
    }

    @Override // defpackage.dc6
    public final void h() {
        this.d.postDelayed(this.c, 160L);
    }

    @Override // defpackage.dc6
    public final void i(int i, View view) {
        ((cy0) view.getLayoutParams()).c = false;
        int i2 = this.a == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.d;
        View viewF = drawerLayout.f(i2);
        if (viewF != null) {
            drawerLayout.c(viewF, true);
        }
    }

    @Override // defpackage.dc6
    public final void j(int i) {
        this.d.u(i, this.b.t);
    }

    @Override // defpackage.dc6
    public final void k(View view, int i, int i2) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.d;
        float width2 = (drawerLayout.b(3, view) ? i + width : drawerLayout.getWidth() - i) / width;
        drawerLayout.q(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // defpackage.dc6
    public final void l(View view, float f, float f2) {
        int i;
        int[] iArr = DrawerLayout.z0;
        float f3 = ((cy0) view.getLayoutParams()).b;
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.d;
        if (drawerLayout.b(3, view)) {
            i = (f > 0.0f || (f == 0.0f && f3 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                width2 -= width;
            }
            i = width2;
        }
        this.b.q(i, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // defpackage.dc6
    public final boolean m(int i, View view) {
        if (!DrawerLayout.n(view)) {
            return false;
        }
        int i2 = this.a;
        DrawerLayout drawerLayout = this.d;
        return drawerLayout.b(i2, view) && drawerLayout.h(view) == 0;
    }
}
