package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.g;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u53 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ VerticalGridView S;
    public final /* synthetic */ int T;

    public /* synthetic */ u53(VerticalGridView verticalGridView, int i, int i2) {
        this.R = i2;
        this.S = verticalGridView;
        this.T = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        int height;
        switch (this.R) {
            case 0:
                g gVarI = this.S.I(this.T);
                if (gVarI != null && (view = gVarI.itemView) != null) {
                    view.requestFocus();
                    break;
                }
                break;
            default:
                VerticalGridView verticalGridView = this.S;
                xv1.f(verticalGridView, "$list");
                View childAt = verticalGridView.getChildAt(0);
                if (childAt != null && (height = childAt.getHeight()) > 0) {
                    int height2 = verticalGridView.getHeight();
                    Integer numValueOf = Integer.valueOf(height2);
                    if (height2 <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        int paddingBottom = verticalGridView.getPaddingBottom() + verticalGridView.getPaddingTop() + (height * this.T);
                        if (paddingBottom < iIntValue) {
                            ViewGroup.LayoutParams layoutParams = verticalGridView.getLayoutParams();
                            layoutParams.height = paddingBottom;
                            verticalGridView.setLayoutParams(layoutParams);
                            verticalGridView.requestLayout();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
