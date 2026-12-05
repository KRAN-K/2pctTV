package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ei4 implements qk2 {
    public zj2 R;
    public dk2 S;
    public final /* synthetic */ Toolbar T;

    public ei4(Toolbar toolbar) {
        this.T = toolbar;
    }

    @Override // defpackage.qk2
    public final boolean b(t24 t24Var) {
        return false;
    }

    @Override // defpackage.qk2
    public final boolean c() {
        return false;
    }

    @Override // defpackage.qk2
    public final boolean e(dk2 dk2Var) {
        Toolbar toolbar = this.T;
        KeyEvent.Callback callback = toolbar.c0;
        if (callback instanceof ec0) {
            ((fk2) ((ec0) callback)).R.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.c0);
        toolbar.removeView(toolbar.b0);
        toolbar.c0 = null;
        ArrayList arrayList = toolbar.y0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.S = null;
        toolbar.requestLayout();
        dk2Var.t0 = false;
        dk2Var.e0.p(false);
        toolbar.w();
        return true;
    }

    @Override // defpackage.qk2
    public final int getId() {
        return 0;
    }

    @Override // defpackage.qk2
    public final boolean i(dk2 dk2Var) {
        Toolbar toolbar = this.T;
        toolbar.c();
        ViewParent parent = toolbar.b0.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.b0);
            }
            toolbar.addView(toolbar.b0);
        }
        View actionView = dk2Var.getActionView();
        toolbar.c0 = actionView;
        this.S = dk2Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.c0);
            }
            fi4 fi4VarH = Toolbar.h();
            fi4VarH.a = (toolbar.h0 & 112) | 8388611;
            fi4VarH.b = 2;
            toolbar.c0.setLayoutParams(fi4VarH);
            toolbar.addView(toolbar.c0);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((fi4) childAt.getLayoutParams()).b != 2 && childAt != toolbar.R) {
                toolbar.removeViewAt(childCount);
                toolbar.y0.add(childAt);
            }
        }
        toolbar.requestLayout();
        dk2Var.t0 = true;
        dk2Var.e0.p(false);
        KeyEvent.Callback callback = toolbar.c0;
        if (callback instanceof ec0) {
            ((fk2) ((ec0) callback)).R.onActionViewExpanded();
        }
        toolbar.w();
        return true;
    }

    @Override // defpackage.qk2
    public final void j() {
        if (this.S != null) {
            zj2 zj2Var = this.R;
            if (zj2Var != null) {
                int size = zj2Var.W.size();
                for (int i = 0; i < size; i++) {
                    if (this.R.getItem(i) == this.S) {
                        return;
                    }
                }
            }
            e(this.S);
        }
    }

    @Override // defpackage.qk2
    public final void l(Context context, zj2 zj2Var) {
        dk2 dk2Var;
        zj2 zj2Var2 = this.R;
        if (zj2Var2 != null && (dk2Var = this.S) != null) {
            zj2Var2.d(dk2Var);
        }
        this.R = zj2Var;
    }

    @Override // defpackage.qk2
    public final Parcelable m() {
        return null;
    }

    @Override // defpackage.qk2
    public final void g(Parcelable parcelable) {
    }

    @Override // defpackage.qk2
    public final void d(zj2 zj2Var, boolean z) {
    }
}
