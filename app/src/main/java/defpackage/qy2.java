package defpackage;

import android.view.View;
import android.widget.GridLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qy2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ GridLayout S;

    public /* synthetic */ qy2(GridLayout gridLayout, int i) {
        this.R = i;
        this.S = gridLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                View childAt = this.S.getChildAt(0);
                if (childAt != null) {
                    childAt.requestFocus();
                }
                break;
            default:
                View childAt2 = this.S.getChildAt(0);
                if (childAt2 != null) {
                    childAt2.requestFocus();
                }
                break;
        }
    }
}
