package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y3 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ActionBarOverlayLayout S;

    public /* synthetic */ y3(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.R = i;
        this.S = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.S;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.q0 = actionBarOverlayLayout.U.animate().translationY(0.0f).setListener(actionBarOverlayLayout.r0);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.S;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.q0 = actionBarOverlayLayout2.U.animate().translationY(-actionBarOverlayLayout2.U.getHeight()).setListener(actionBarOverlayLayout2.r0);
                break;
        }
    }
}
