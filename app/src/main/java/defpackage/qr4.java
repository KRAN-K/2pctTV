package defpackage;

import android.view.View;
import android.widget.EditText;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qr4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSearchActivity S;

    public /* synthetic */ qr4(TvSearchActivity tvSearchActivity, int i) {
        this.R = i;
        this.S = tvSearchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        int i = this.R;
        TvSearchActivity tvSearchActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvSearchActivity.z1;
                xv1.f(tvSearchActivity, "this$0");
                View childAt = tvSearchActivity.X().getChildAt(0);
                if (childAt == null || (viewFindViewById = childAt.findViewById(R.id.tvCell)) == null) {
                    return;
                }
                viewFindViewById.requestFocus();
                return;
            default:
                int i3 = TvSearchActivity.z1;
                xv1.f(tvSearchActivity, "this$0");
                EditText editText = tvSearchActivity.k1;
                if (editText != null) {
                    editText.requestFocus();
                    return;
                } else {
                    xv1.q("field");
                    throw null;
                }
        }
    }
}
