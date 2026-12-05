package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xu implements View.OnLayoutChangeListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ xu(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.R) {
            case 0:
                throw null;
            default:
                pi4 pi4Var = (pi4) this.S;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                pi4Var.B0 = iArr[0];
                view.getWindowVisibleDisplayFrame(pi4Var.u0);
                return;
        }
    }
}
