package defpackage;

import android.content.Context;
import android.view.View;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class np4 extends View {
    public final /* synthetic */ TvNavBar R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np4(TvNavBar tvNavBar, Context context) {
        super(context);
        this.R = tvNavBar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iResolveSize = View.resolveSize(0, i);
        int i3 = TvNavBar.C0;
        setMeasuredDimension(iResolveSize, View.resolveSize(this.R.e(1.0f), i2));
    }
}
