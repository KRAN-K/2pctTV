package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x45 extends z16 implements z3 {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public mo0 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public w45 i;
    public w45 j;
    public v06 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public g15 s;
    public boolean t;
    public boolean u;
    public final v45 v;
    public final v45 w;
    public final ze1 x;

    public x45(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new v45(this, 0);
        this.w = new v45(this, 1);
        this.x = new ze1(this, 29);
        View decorView = activity.getWindow().getDecorView();
        t(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    @Override // defpackage.z16
    public final boolean b() {
        ei4 ei4Var;
        mo0 mo0Var = this.e;
        if (mo0Var == null || (ei4Var = ((li4) mo0Var).a.G0) == null || ei4Var.S == null) {
            return false;
        }
        ei4 ei4Var2 = ((li4) mo0Var).a.G0;
        dk2 dk2Var = ei4Var2 == null ? null : ei4Var2.S;
        if (dk2Var == null) {
            return true;
        }
        dk2Var.collapseActionView();
        return true;
    }

    @Override // defpackage.z16
    public final void c(boolean z2) {
        if (z2 == this.l) {
            return;
        }
        this.l = z2;
        ArrayList arrayList = this.m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.z16
    public final int d() {
        return ((li4) this.e).b;
    }

    @Override // defpackage.z16
    public final Context e() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(org.clipbox.player.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    @Override // defpackage.z16
    public final void h() {
        u(this.a.getResources().getBoolean(org.clipbox.player.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // defpackage.z16
    public final boolean j(int i, KeyEvent keyEvent) {
        zj2 zj2Var;
        w45 w45Var = this.i;
        if (w45Var == null || (zj2Var = w45Var.U) == null) {
            return false;
        }
        zj2Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return zj2Var.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.z16
    public final void m(boolean z2) {
        if (this.h) {
            return;
        }
        n(z2);
    }

    @Override // defpackage.z16
    public final void n(boolean z2) {
        int i = z2 ? 4 : 0;
        li4 li4Var = (li4) this.e;
        int i2 = li4Var.b;
        this.h = true;
        li4Var.a((i & 4) | (i2 & (-5)));
    }

    @Override // defpackage.z16
    public final void o() {
        li4 li4Var = (li4) this.e;
        li4Var.a(li4Var.b & (-9));
    }

    @Override // defpackage.z16
    public final void p(boolean z2) {
        g15 g15Var;
        this.t = z2;
        if (z2 || (g15Var = this.s) == null) {
            return;
        }
        g15Var.a();
    }

    @Override // defpackage.z16
    public final void q(CharSequence charSequence) {
        li4 li4Var = (li4) this.e;
        if (li4Var.g) {
            return;
        }
        Toolbar toolbar = li4Var.a;
        li4Var.h = charSequence;
        if ((li4Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (li4Var.g) {
                zz4.n(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.z16
    public final o4 r(v06 v06Var) {
        w45 w45Var = this.i;
        if (w45Var != null) {
            w45Var.a();
        }
        this.c.setHideOnContentScrollEnabled(false);
        this.f.e();
        w45 w45Var2 = new w45(this, this.f.getContext(), v06Var);
        zj2 zj2Var = w45Var2.U;
        zj2Var.w();
        try {
            boolean zJ0 = ((r74) w45Var2.V.S).j0(w45Var2, zj2Var);
            zj2Var.v();
            if (!zJ0) {
                return null;
            }
            this.i = w45Var2;
            w45Var2.g();
            this.f.c(w45Var2);
            s(true);
            return w45Var2;
        } catch (Throwable th) {
            zj2Var.v();
            throw th;
        }
    }

    public final void s(boolean z2) {
        f15 f15VarI;
        f15 f15VarI2;
        if (z2) {
            if (!this.q) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                v(false);
            }
        } else if (this.q) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            v(false);
        }
        if (!this.d.isLaidOut()) {
            if (z2) {
                ((li4) this.e).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((li4) this.e).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            li4 li4Var = (li4) this.e;
            f15VarI = zz4.a(li4Var.a);
            f15VarI.a(0.0f);
            f15VarI.c(100L);
            f15VarI.d(new ki4(li4Var, 4));
            f15VarI2 = this.f.i(0, 200L);
        } else {
            li4 li4Var2 = (li4) this.e;
            f15 f15VarA = zz4.a(li4Var2.a);
            f15VarA.a(1.0f);
            f15VarA.c(200L);
            f15VarA.d(new ki4(li4Var2, 0));
            f15VarI = this.f.i(8, 100L);
            f15VarI2 = f15VarA;
        }
        g15 g15Var = new g15();
        ArrayList arrayList = g15Var.a;
        arrayList.add(f15VarI);
        View view = (View) f15VarI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) f15VarI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(f15VarI2);
        g15Var.b();
    }

    public final void t(View view) {
        mo0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.clipbox.player.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(org.clipbox.player.R.id.action_bar);
        if (callbackFindViewById instanceof mo0) {
            wrapper = (mo0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(org.clipbox.player.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(org.clipbox.player.R.id.action_bar_container);
        this.d = actionBarContainer;
        mo0 mo0Var = this.e;
        if (mo0Var == null || this.f == null || actionBarContainer == null) {
            throw new IllegalStateException(x45.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((li4) mo0Var).a.getContext();
        this.a = context;
        if ((((li4) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        u(context.getResources().getBoolean(org.clipbox.player.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, lf3.a, org.clipbox.player.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.a0) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = zz4.a;
            nz4.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void u(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((li4) this.e).getClass();
        } else {
            ((li4) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((li4) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void v(boolean z2) {
        boolean z3 = this.p;
        boolean z4 = this.q;
        ze1 ze1Var = this.x;
        View view = this.g;
        int i = 1;
        if (!z4 && z3) {
            if (this.r) {
                this.r = false;
                g15 g15Var = this.s;
                if (g15Var != null) {
                    g15Var.a();
                }
                int i2 = this.n;
                v45 v45Var = this.v;
                if (i2 != 0 || (!this.t && !z2)) {
                    v45Var.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                g15 g15Var2 = new g15();
                float f = -this.d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                f15 f15VarA = zz4.a(this.d);
                f15VarA.e(f);
                View view2 = (View) f15VarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(ze1Var != null ? new vc(ze1Var, view2, i) : null);
                }
                boolean z5 = g15Var2.e;
                ArrayList arrayList = g15Var2.a;
                if (!z5) {
                    arrayList.add(f15VarA);
                }
                if (this.o && view != null) {
                    f15 f15VarA2 = zz4.a(view);
                    f15VarA2.e(f);
                    if (!g15Var2.e) {
                        arrayList.add(f15VarA2);
                    }
                }
                boolean z6 = g15Var2.e;
                if (!z6) {
                    g15Var2.c = y;
                }
                if (!z6) {
                    g15Var2.b = 250L;
                }
                if (!z6) {
                    g15Var2.d = v45Var;
                }
                this.s = g15Var2;
                g15Var2.b();
                return;
            }
            return;
        }
        if (this.r) {
            return;
        }
        this.r = true;
        g15 g15Var3 = this.s;
        if (g15Var3 != null) {
            g15Var3.a();
        }
        this.d.setVisibility(0);
        int i3 = this.n;
        v45 v45Var2 = this.w;
        if (i3 == 0 && (this.t || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            g15 g15Var4 = new g15();
            f15 f15VarA3 = zz4.a(this.d);
            f15VarA3.e(0.0f);
            View view3 = (View) f15VarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(ze1Var != null ? new vc(ze1Var, view3, i) : null);
            }
            boolean z7 = g15Var4.e;
            ArrayList arrayList2 = g15Var4.a;
            if (!z7) {
                arrayList2.add(f15VarA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                f15 f15VarA4 = zz4.a(view);
                f15VarA4.e(0.0f);
                if (!g15Var4.e) {
                    arrayList2.add(f15VarA4);
                }
            }
            boolean z8 = g15Var4.e;
            if (!z8) {
                g15Var4.c = z;
            }
            if (!z8) {
                g15Var4.b = 250L;
            }
            if (!z8) {
                g15Var4.d = v45Var2;
            }
            this.s = g15Var4;
            g15Var4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            v45Var2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = zz4.a;
            lz4.c(actionBarOverlayLayout);
        }
    }

    public x45(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new v45(this, 0);
        this.w = new v45(this, 1);
        this.x = new ze1(this, 29);
        t(dialog.getWindow().getDecorView());
    }
}
