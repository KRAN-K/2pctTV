package defpackage;

import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f7 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ v7 S;

    public /* synthetic */ f7(v7 v7Var, int i) {
        this.R = i;
        this.S = v7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                v7 v7Var = this.S;
                xv1.f(v7Var, "this$0");
                v7Var.g();
                break;
            case 1:
                v7 v7Var2 = this.S;
                xv1.f(v7Var2, "this$0");
                TextView textView = v7Var2.j;
                if (textView != null) {
                    textView.setText(R.string.ad_blocked_note);
                    textView.setTextColor(-1);
                    textView.setMaxLines(3);
                }
                break;
            case 2:
                v7 v7Var3 = this.S;
                LinearLayout linearLayout = v7Var3.t;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                FrameLayout frameLayout = v7Var3.A;
                if (frameLayout != null) {
                    frameLayout.requestFocus();
                }
                break;
            case 3:
                v7 v7Var4 = this.S;
                LinearLayout linearLayout2 = v7Var4.t;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                FrameLayout frameLayout2 = v7Var4.A;
                if (frameLayout2 != null) {
                    frameLayout2.requestFocus();
                }
                break;
            default:
                v7 v7Var5 = this.S;
                xv1.f(v7Var5, "this$0");
                v7Var5.d(true);
                break;
        }
    }
}
