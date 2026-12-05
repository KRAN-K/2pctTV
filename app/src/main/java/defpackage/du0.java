package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class du0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ LinearLayout S;

    public /* synthetic */ du0(LinearLayout linearLayout, int i) {
        this.R = i;
        this.S = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        LinearLayout linearLayout = this.S;
        switch (i) {
            case 0:
                int i2 = DetailActivity.P0;
                xn4.h(linearLayout, 10.0f, 4);
                break;
            default:
                xv1.f(linearLayout, "$container");
                int childCount = linearLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = linearLayout.getChildAt(i3);
                    if (!childAt.isFocused()) {
                        childAt.setForeground(null);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        childAt.setTranslationZ(0.0f);
                    }
                }
                break;
        }
    }
}
