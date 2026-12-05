package defpackage;

import androidx.viewpager2.widget.ViewPager2;
import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yo2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ MyListActivity S;

    public /* synthetic */ yo2(MyListActivity myListActivity, int i) {
        this.R = i;
        this.S = myListActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        MyListActivity myListActivity = this.S;
        switch (i) {
            case 0:
                xv1.f(myListActivity, "this$0");
                int i2 = MyListActivity.G0;
                myListActivity.D();
                return;
            case 1:
                xv1.f(myListActivity, "this$0");
                int i3 = MyListActivity.G0;
                myListActivity.D();
                return;
            case 2:
                ViewPager2 viewPager2 = myListActivity.q0;
                if (viewPager2 != null) {
                    viewPager2.b(4);
                    return;
                } else {
                    xv1.q("viewPager");
                    throw null;
                }
            default:
                xv1.f(myListActivity, "this$0");
                int i4 = MyListActivity.G0;
                myListActivity.D();
                return;
        }
    }
}
