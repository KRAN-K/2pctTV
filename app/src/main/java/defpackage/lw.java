package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.navigation.NavigationView;
import java.util.Objects;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lw extends ey0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ ViewGroup b;

    public lw(NavigationView navigationView) {
        this.b = navigationView;
    }

    @Override // defpackage.ey0, defpackage.by0
    public final void a(View view) {
        switch (this.a) {
            case 0:
                xv1.f(view, "drawerView");
                View viewN = BrowseActivity.N(view);
                if (viewN != null) {
                    viewN.setFocusableInTouchMode(true);
                    if (viewN.requestFocus()) {
                    }
                }
                view.requestFocus(130);
                break;
            default:
                NavigationView navigationView = (NavigationView) this.b;
                if (view == navigationView) {
                    l65 l65Var = navigationView.p0;
                    Objects.requireNonNull(l65Var);
                    view.post(new dp0(l65Var, 24));
                }
                break;
        }
    }

    @Override // defpackage.ey0, defpackage.by0
    public final void b(View view) {
        switch (this.a) {
            case 0:
                xv1.f(view, "drawerView");
                ((LinearLayout) this.b).requestFocus();
                break;
            default:
                NavigationView navigationView = (NavigationView) this.b;
                if (view == navigationView) {
                    l65 l65Var = navigationView.p0;
                    h92 h92Var = (h92) l65Var.S;
                    if (h92Var != null) {
                        h92Var.c((View) l65Var.U);
                    }
                    if (navigationView.l0 && navigationView.k0 != 0) {
                        navigationView.k0 = 0;
                        navigationView.g(navigationView.getWidth(), navigationView.getHeight());
                        break;
                    }
                }
                break;
        }
    }

    public lw(BrowseActivity browseActivity, LinearLayout linearLayout) {
        this.b = linearLayout;
    }
}
