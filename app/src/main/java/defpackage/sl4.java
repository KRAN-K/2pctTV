package defpackage;

import android.widget.EditText;
import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sl4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvAccountActivity S;

    public /* synthetic */ sl4(TvAccountActivity tvAccountActivity, int i) {
        this.R = i;
        this.S = tvAccountActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        TvAccountActivity tvAccountActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvAccountActivity.T0;
                xv1.f(tvAccountActivity, "this$0");
                EditText editText = tvAccountActivity.v0;
                if (editText != null) {
                    editText.requestFocus();
                    return;
                } else {
                    xv1.q("userField");
                    throw null;
                }
            default:
                int i3 = TvAccountActivity.T0;
                xv1.f(tvAccountActivity, "this$0");
                EditText editText2 = tvAccountActivity.v0;
                if (editText2 != null) {
                    editText2.requestFocus();
                    return;
                } else {
                    xv1.q("userField");
                    throw null;
                }
        }
    }
}
