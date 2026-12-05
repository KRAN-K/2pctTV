package defpackage;

import android.view.View;
import android.widget.TextView;
import org.clipbox.player.tv.widget.MaxHeightScrollView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l84 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ View S;
    public final /* synthetic */ View T;

    public l84(MaxHeightScrollView maxHeightScrollView, TextView textView) {
        this.S = maxHeightScrollView;
        this.T = textView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.R) {
            case 0:
                View view2 = this.S;
                if (view2.getVisibility() == 0) {
                    ((m84) this.T).d(view2);
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                df6.d((MaxHeightScrollView) this.S, (TextView) this.T);
                break;
        }
    }

    public l84(m84 m84Var, View view) {
        this.T = m84Var;
        this.S = view;
    }
}
