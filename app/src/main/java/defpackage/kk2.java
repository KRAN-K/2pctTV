package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class kk2 {
    public final Context a;
    public final zj2 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public pk2 h;
    public ik2 i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final jk2 k = new jk2(this, 0);

    public kk2(Context context, zj2 zj2Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = zj2Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final ik2 a() {
        ik2 wz3Var;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                wz3Var = new e50(context, this.e, this.d, this.c);
            } else {
                wz3Var = new wz3(this.a, this.b, this.e, this.d, this.c);
            }
            wz3Var.n(this.b);
            wz3Var.t(this.k);
            wz3Var.p(this.e);
            wz3Var.h(this.h);
            wz3Var.q(this.g);
            wz3Var.r(this.f);
            this.i = wz3Var;
        }
        return this.i;
    }

    public final boolean b() {
        ik2 ik2Var = this.i;
        return ik2Var != null && ik2Var.a();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        ik2 ik2VarA = a();
        ik2VarA.u(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            ik2VarA.s(i);
            ik2VarA.v(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            ik2VarA.R = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        ik2VarA.f();
    }
}
