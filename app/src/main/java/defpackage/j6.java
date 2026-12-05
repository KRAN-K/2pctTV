package defpackage;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j6 extends FrameLayout {
    public final /* synthetic */ q6 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(q6 q6Var, zc zcVar) {
        super(zcVar);
        this.R = q6Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMin = Math.min(View.MeasureSpec.getSize(i), this.R.e(728));
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec((iMin * 90) / 728, 1073741824));
    }
}
