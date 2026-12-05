package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q05 extends yg3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q05(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.yg3
    public final void a() {
        switch (this.a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.b;
                viewPager2.V = true;
                viewPager2.f0.l = true;
                break;
            default:
                ((x05) this.b).c();
                break;
        }
    }

    @Override // defpackage.yg3
    public final void b(int i, int i2) {
        a();
    }

    @Override // defpackage.yg3
    public final void c(int i, int i2, Object obj) {
        a();
    }

    @Override // defpackage.yg3
    public final void d(int i, int i2) {
        a();
    }

    @Override // defpackage.yg3
    public final void e(int i, int i2) {
        a();
    }

    @Override // defpackage.yg3
    public final void f(int i, int i2) {
        a();
    }
}
