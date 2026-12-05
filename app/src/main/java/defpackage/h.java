package defpackage;

import android.view.ViewTreeObserver;
import java.util.ArrayList;
import org.clipbox.player.ui.AboutActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ h(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.R;
        Object obj = this.S;
        switch (i) {
            case 0:
                int i2 = AboutActivity.q0;
                ((r) obj).invoke();
                break;
            case 1:
                int i3 = AboutActivity.q0;
                ((s) obj).invoke();
                break;
            case 2:
                ArrayList arrayList = CategoryActivity.Z0;
                ((CategoryActivity) obj).T();
                break;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) obj;
                int i4 = SettingsActivity.z0;
                xv1.f(settingsActivity, "this$0");
                settingsActivity.K();
                break;
        }
    }
}
