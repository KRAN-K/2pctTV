package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jk2 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ jk2(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        switch (this.R) {
            case 0:
                ((kk2) this.S).c();
                break;
            default:
                ((t83) this.S).getClass();
                break;
        }
    }
}
