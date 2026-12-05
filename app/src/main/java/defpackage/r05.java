package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r05 extends u05 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewPager2 b;

    public /* synthetic */ r05(ViewPager2 viewPager2, int i) {
        this.a = i;
        this.b = viewPager2;
    }

    @Override // defpackage.u05
    public void a(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b.d();
                }
                break;
        }
    }

    @Override // defpackage.u05
    public final void c(int i) {
        switch (this.a) {
            case 0:
                ViewPager2 viewPager2 = this.b;
                if (viewPager2.U != i) {
                    viewPager2.U = i;
                    viewPager2.n0.c();
                }
                break;
            default:
                ViewPager2 viewPager3 = this.b;
                viewPager3.clearFocus();
                if (viewPager3.hasFocus()) {
                    viewPager3.d0.requestFocus(2);
                }
                break;
        }
    }
}
