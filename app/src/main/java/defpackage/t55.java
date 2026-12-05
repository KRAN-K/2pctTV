package defpackage;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t55 extends s55 {
    @Override // defpackage.s55
    public final void f(boolean z) {
        Window window = this.b;
        if (!z) {
            j(16);
            return;
        }
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        i(16);
    }
}
