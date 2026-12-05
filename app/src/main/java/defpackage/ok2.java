package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ok2 extends n42 implements ck2 {
    public static final Method u0;
    public hn3 t0;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                u0 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // defpackage.ck2
    public final void c(zj2 zj2Var, MenuItem menuItem) {
        hn3 hn3Var = this.t0;
        if (hn3Var != null) {
            hn3Var.c(zj2Var, menuItem);
        }
    }

    @Override // defpackage.ck2
    public final void j(zj2 zj2Var, dk2 dk2Var) {
        hn3 hn3Var = this.t0;
        if (hn3Var != null) {
            hn3Var.j(zj2Var, dk2Var);
        }
    }

    @Override // defpackage.n42
    public final dz0 q(Context context, boolean z) {
        nk2 nk2Var = new nk2(context, z);
        nk2Var.setHoverListener(this);
        return nk2Var;
    }
}
