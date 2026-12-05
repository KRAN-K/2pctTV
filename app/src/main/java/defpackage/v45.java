package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v45 extends qc6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ x45 b;

    public /* synthetic */ v45(x45 x45Var, int i) {
        this.a = i;
        this.b = x45Var;
    }

    @Override // defpackage.h15
    public final void c() {
        View view;
        int i = this.a;
        x45 x45Var = this.b;
        switch (i) {
            case 0:
                if (x45Var.o && (view = x45Var.g) != null) {
                    view.setTranslationY(0.0f);
                    x45Var.d.setTranslationY(0.0f);
                }
                x45Var.d.setVisibility(8);
                x45Var.d.setTransitioning(false);
                x45Var.s = null;
                v06 v06Var = x45Var.k;
                if (v06Var != null) {
                    v06Var.t(x45Var.j);
                    x45Var.j = null;
                    x45Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = x45Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = zz4.a;
                    lz4.c(actionBarOverlayLayout);
                }
                break;
            default:
                x45Var.s = null;
                x45Var.d.requestLayout();
                break;
        }
    }
}
