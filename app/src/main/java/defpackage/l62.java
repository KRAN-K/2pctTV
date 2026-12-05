package defpackage;

import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import org.clipbox.player.ui.LockActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l62 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ LockActivity S;

    public /* synthetic */ l62(LockActivity lockActivity, int i) {
        this.R = i;
        this.S = lockActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                LockActivity lockActivity = this.S;
                int i = LockActivity.s0;
                lockActivity.w();
                return;
            default:
                LockActivity lockActivity2 = this.S;
                int i2 = LockActivity.s0;
                boolean z = xn4.a;
                qc0 qc0Var = lockActivity2.q0;
                if (qc0Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                LinearLayout linearLayout = (LinearLayout) qc0Var.S;
                xv1.e(linearLayout, "getRoot(...)");
                xn4.h(linearLayout, 0.0f, 6);
                if (c96.c(lockActivity2)) {
                    qc0 qc0Var2 = lockActivity2.q0;
                    if (qc0Var2 != null) {
                        ((MaterialButton) qc0Var2.W).requestFocus();
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
        }
    }
}
