package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k4 implements qk2 {
    public final Context R;
    public Context S;
    public zj2 T;
    public final LayoutInflater U;
    public pk2 V;
    public sk2 Y;
    public int Z;
    public h4 a0;
    public Drawable b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public int h0;
    public boolean i0;
    public f4 k0;
    public f4 l0;
    public kg1 m0;
    public g4 n0;
    public int p0;
    public final int W = R.layout.abc_action_menu_layout;
    public final int X = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray j0 = new SparseBooleanArray();
    public final m35 o0 = new m35(this, 3);

    public k4(Context context) {
        this.R = context;
        this.U = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(dk2 dk2Var, View view, ViewGroup viewGroup) {
        View actionView = dk2Var.getActionView();
        if (actionView == null || dk2Var.e()) {
            rk2 rk2Var = view instanceof rk2 ? (rk2) view : (rk2) this.U.inflate(this.X, viewGroup, false);
            rk2Var.c(dk2Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) rk2Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.Y);
            if (this.n0 == null) {
                this.n0 = new g4(this);
            }
            actionMenuItemView.setPopupCallback(this.n0);
            actionView = (View) rk2Var;
        }
        actionView.setVisibility(dk2Var.t0 ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof m4)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qk2
    public final boolean b(t24 t24Var) {
        boolean z;
        if (t24Var.hasVisibleItems()) {
            t24 t24Var2 = t24Var;
            while (true) {
                zj2 zj2Var = t24Var2.q0;
                if (zj2Var == this.T) {
                    break;
                }
                t24Var2 = (t24) zj2Var;
            }
            dk2 dk2Var = t24Var2.r0;
            ViewGroup viewGroup = (ViewGroup) this.Y;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof rk2) && ((rk2) childAt).getItemData() == dk2Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.p0 = t24Var.r0.R;
                int size = t24Var.W.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = t24Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                f4 f4Var = new f4(this, this.S, t24Var, view);
                this.l0 = f4Var;
                f4Var.g = z;
                ik2 ik2Var = f4Var.i;
                if (ik2Var != null) {
                    ik2Var.q(z);
                }
                f4 f4Var2 = this.l0;
                if (!f4Var2.b()) {
                    if (f4Var2.e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    f4Var2.d(0, 0, false, false);
                }
                pk2 pk2Var = this.V;
                if (pk2Var != null) {
                    pk2Var.F(t24Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qk2
    public final boolean c() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        k4 k4Var = this;
        zj2 zj2Var = k4Var.T;
        if (zj2Var != null) {
            arrayListL = zj2Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = k4Var.h0;
        int i3 = k4Var.g0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) k4Var.Y;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            dk2 dk2Var = (dk2) arrayListL.get(i4);
            int i7 = dk2Var.p0;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (k4Var.i0 && dk2Var.t0) {
                i2 = 0;
            }
            i4++;
        }
        if (k4Var.d0 && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = k4Var.j0;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            dk2 dk2Var2 = (dk2) arrayListL.get(i9);
            int i11 = dk2Var2.p0;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = dk2Var2.S;
            if (z3) {
                View viewA = k4Var.a(dk2Var2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                dk2Var2.g(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = k4Var.a(dk2Var2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            dk2 dk2Var3 = (dk2) arrayListL.get(i13);
                            if (dk2Var3.S == i12) {
                                if ((dk2Var3.o0 & 32) == 32) {
                                    i8++;
                                }
                                dk2Var3.g(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    dk2Var2.g(z5);
                } else {
                    dk2Var2.g(false);
                }
                i9++;
                i = 2;
                k4Var = this;
                z = true;
            }
            i9++;
            i = 2;
            k4Var = this;
            z = true;
        }
        return z;
    }

    @Override // defpackage.qk2
    public final void d(zj2 zj2Var, boolean z) {
        f();
        f4 f4Var = this.l0;
        if (f4Var != null && f4Var.b()) {
            f4Var.i.dismiss();
        }
        pk2 pk2Var = this.V;
        if (pk2Var != null) {
            pk2Var.d(zj2Var, z);
        }
    }

    @Override // defpackage.qk2
    public final boolean e(dk2 dk2Var) {
        return false;
    }

    public final boolean f() {
        Object obj;
        kg1 kg1Var = this.m0;
        if (kg1Var != null && (obj = this.Y) != null) {
            ((View) obj).removeCallbacks(kg1Var);
            this.m0 = null;
            return true;
        }
        f4 f4Var = this.k0;
        if (f4Var == null) {
            return false;
        }
        if (f4Var.b()) {
            f4Var.i.dismiss();
        }
        return true;
    }

    @Override // defpackage.qk2
    public final void g(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof j4) && (i = ((j4) parcelable).R) > 0 && (menuItemFindItem = this.T.findItem(i)) != null) {
            b((t24) menuItemFindItem.getSubMenu());
        }
    }

    @Override // defpackage.qk2
    public final int getId() {
        return this.Z;
    }

    @Override // defpackage.qk2
    public final void h(pk2 pk2Var) {
        throw null;
    }

    @Override // defpackage.qk2
    public final boolean i(dk2 dk2Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qk2
    public final void j() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.Y;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            zj2 zj2Var = this.T;
            if (zj2Var != null) {
                zj2Var.i();
                ArrayList arrayListL = this.T.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    dk2 dk2Var = (dk2) arrayListL.get(i2);
                    if ((dk2Var.o0 & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        dk2 itemData = childAt instanceof rk2 ? ((rk2) childAt).getItemData() : null;
                        View viewA = a(dk2Var, childAt, viewGroup);
                        if (dk2Var != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.Y).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.a0) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.Y).requestLayout();
        zj2 zj2Var2 = this.T;
        if (zj2Var2 != null) {
            zj2Var2.i();
            ArrayList arrayList2 = zj2Var2.Z;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ek2 ek2Var = ((dk2) arrayList2.get(i3)).r0;
            }
        }
        zj2 zj2Var3 = this.T;
        if (zj2Var3 != null) {
            zj2Var3.i();
            arrayList = zj2Var3.a0;
        }
        if (this.d0 && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((dk2) arrayList.get(0)).t0;
            } else if (size3 > 0) {
                z = true;
            }
        }
        if (z) {
            if (this.a0 == null) {
                this.a0 = new h4(this, this.R);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.a0.getParent();
            if (viewGroup3 != this.Y) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.a0);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.Y;
                h4 h4Var = this.a0;
                actionMenuView.getClass();
                m4 m4VarJ = ActionMenuView.j();
                m4VarJ.a = true;
                actionMenuView.addView(h4Var, m4VarJ);
            }
        } else {
            h4 h4Var2 = this.a0;
            if (h4Var2 != null) {
                Object parent = h4Var2.getParent();
                Object obj = this.Y;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.a0);
                }
            }
        }
        ((ActionMenuView) this.Y).setOverflowReserved(this.d0);
    }

    public final boolean k() {
        f4 f4Var = this.k0;
        return f4Var != null && f4Var.b();
    }

    @Override // defpackage.qk2
    public final void l(Context context, zj2 zj2Var) {
        this.S = context;
        LayoutInflater.from(context);
        this.T = zj2Var;
        Resources resources = context.getResources();
        if (!this.e0) {
            this.d0 = true;
        }
        int i = 2;
        this.f0 = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.h0 = i;
        int measuredWidth = this.f0;
        if (this.d0) {
            if (this.a0 == null) {
                h4 h4Var = new h4(this, this.R);
                this.a0 = h4Var;
                if (this.c0) {
                    h4Var.setImageDrawable(this.b0);
                    this.b0 = null;
                    this.c0 = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.a0.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.a0.getMeasuredWidth();
        } else {
            this.a0 = null;
        }
        this.g0 = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    @Override // defpackage.qk2
    public final Parcelable m() {
        j4 j4Var = new j4();
        j4Var.R = this.p0;
        return j4Var;
    }

    public final boolean n() {
        zj2 zj2Var;
        if (!this.d0 || k() || (zj2Var = this.T) == null || this.Y == null || this.m0 != null) {
            return false;
        }
        zj2Var.i();
        if (zj2Var.a0.isEmpty()) {
            return false;
        }
        kg1 kg1Var = new kg1(1, this, new f4(this, this.S, this.T, this.a0), false);
        this.m0 = kg1Var;
        ((View) this.Y).post(kg1Var);
        return true;
    }
}
