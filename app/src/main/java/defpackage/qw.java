package defpackage;

import android.view.View;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qw extends ey0 {
    public final /* synthetic */ View a;
    public final /* synthetic */ BrowseActivity b;

    public qw(View view, BrowseActivity browseActivity) {
        this.a = view;
        this.b = browseActivity;
    }

    @Override // defpackage.ey0, defpackage.by0
    public final void c(int i) {
        BrowseActivity browseActivity = this.b;
        View view = this.a;
        if (i == 0) {
            view.setLayerType(0, null);
            x4 x4Var = browseActivity.q0;
            if (x4Var != null) {
                x4Var.g.setLayerType(0, null);
                return;
            } else {
                xv1.q("binding");
                throw null;
            }
        }
        if (i != 1) {
            return;
        }
        if (view.getLayerType() != 2) {
            view.setLayerType(2, null);
        }
        x4 x4Var2 = browseActivity.q0;
        if (x4Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        if (x4Var2.g.getLayerType() != 2) {
            x4 x4Var3 = browseActivity.q0;
            if (x4Var3 != null) {
                x4Var3.g.setLayerType(2, null);
            } else {
                xv1.q("binding");
                throw null;
            }
        }
    }
}
