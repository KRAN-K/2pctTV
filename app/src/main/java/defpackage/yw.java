package defpackage;

import android.widget.LinearLayout;
import com.google.android.material.navigation.NavigationView;
import java.util.WeakHashMap;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yw extends u02 implements bf1 {
    public final /* synthetic */ BrowseActivity R;
    public final /* synthetic */ LinearLayout S;
    public final /* synthetic */ float T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw(BrowseActivity browseActivity, LinearLayout linearLayout, float f) {
        super(0);
        this.R = browseActivity;
        this.S = linearLayout;
        this.T = f;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        bv1 bv1VarF;
        x4 x4Var = this.R.q0;
        if (x4Var == null) {
            xv1.q("binding");
            throw null;
        }
        NavigationView navigationView = x4Var.g;
        WeakHashMap weakHashMap = zz4.a;
        r55 r55VarA = oz4.a(navigationView);
        int i = (r55VarA == null || (bv1VarF = r55VarA.a.f(7)) == null) ? 0 : bv1VarF.d;
        float f = this.T;
        int i2 = (int) (22 * f);
        int i3 = (int) (10 * f);
        int iMax = Math.max(i2, i + i3);
        LinearLayout linearLayout = this.S;
        if (linearLayout.getPaddingBottom() != iMax) {
            linearLayout.setPadding(0, i3, 0, iMax);
        }
        return pu4.a;
    }
}
