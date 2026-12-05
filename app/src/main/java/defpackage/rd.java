package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.util.List;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rd implements Window.Callback {
    public final Window.Callback R;
    public ze1 S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final /* synthetic */ xd W;

    public rd(xd xdVar, Window.Callback callback) {
        this.W = xdVar;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.R = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.T = true;
            callback.onContentChanged();
        } finally {
            this.T = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.R.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.R.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        s45.a(this.R, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.R.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.U;
        Window.Callback callback = this.R;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.W.w(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.R.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            xd xdVar = this.W;
            xdVar.C();
            z16 z16Var = xdVar.f0;
            if (z16Var == null || !z16Var.j(keyCode, keyEvent)) {
                wd wdVar = xdVar.E0;
                if (wdVar == null || !xdVar.H(wdVar, keyEvent.getKeyCode(), keyEvent)) {
                    if (xdVar.E0 == null) {
                        wd wdVarB = xdVar.B(0);
                        xdVar.I(wdVarB, keyEvent);
                        boolean zH = xdVar.H(wdVarB, keyEvent.getKeyCode(), keyEvent);
                        wdVarB.k = false;
                        if (zH) {
                        }
                    }
                    return false;
                }
                wd wdVar2 = xdVar.E0;
                if (wdVar2 != null) {
                    wdVar2.l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.R.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.R.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.R.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.R.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.R.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.R.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.T) {
            this.R.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof zj2)) {
            return this.R.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        ze1 ze1Var = this.S;
        if (ze1Var != null) {
            View view = i == 0 ? new View(((ji4) ze1Var.S).a.a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.R.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.R.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.R.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        xd xdVar = this.W;
        if (i == 108) {
            xdVar.C();
            z16 z16Var = xdVar.f0;
            if (z16Var != null) {
                z16Var.c(true);
            }
        } else {
            xdVar.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.V) {
            this.R.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        xd xdVar = this.W;
        if (i == 108) {
            xdVar.C();
            z16 z16Var = xdVar.f0;
            if (z16Var != null) {
                z16Var.c(false);
                return;
            }
            return;
        }
        if (i == 0) {
            wd wdVarB = xdVar.B(i);
            if (wdVarB.m) {
                xdVar.u(wdVarB, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        t45.a(this.R, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        zj2 zj2Var = menu instanceof zj2 ? (zj2) menu : null;
        if (i == 0 && zj2Var == null) {
            return false;
        }
        if (zj2Var != null) {
            zj2Var.o0 = true;
        }
        ze1 ze1Var = this.S;
        if (ze1Var != null && i == 0) {
            ji4 ji4Var = (ji4) ze1Var.S;
            if (!ji4Var.d) {
                ji4Var.a.l = true;
                ji4Var.d = true;
            }
        }
        boolean zOnPreparePanel = this.R.onPreparePanel(i, view, menu);
        if (zj2Var != null) {
            zj2Var.o0 = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        zj2 zj2Var = this.W.B(0).h;
        if (zj2Var != null) {
            d(list, zj2Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return r45.a(this.R, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.R.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.R.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        xd xdVar = this.W;
        if (!xdVar.q0 || i != 0) {
            return r45.b(this.R, callback, i);
        }
        Context context = xdVar.b0;
        r74 r74Var = new r74(context, callback);
        o4 o4Var = xdVar.l0;
        if (o4Var != null) {
            o4Var.a();
        }
        int i2 = 1;
        v06 v06Var = new v06(xdVar, r74Var, i2);
        xdVar.C();
        z16 z16Var = xdVar.f0;
        if (z16Var != null) {
            xdVar.l0 = z16Var.r(v06Var);
        }
        if (xdVar.l0 == null) {
            f15 f15Var = xdVar.p0;
            if (f15Var != null) {
                f15Var.b();
            }
            o4 o4Var2 = xdVar.l0;
            if (o4Var2 != null) {
                o4Var2.a();
            }
            if (xdVar.m0 == null) {
                if (xdVar.A0) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        oj0 oj0Var = new oj0(context, 0);
                        oj0Var.getTheme().setTo(themeNewTheme);
                        context = oj0Var;
                    }
                    xdVar.m0 = new ActionBarContextView(context, null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    xdVar.n0 = popupWindow;
                    u83.d(popupWindow, 2);
                    xdVar.n0.setContentView(xdVar.m0);
                    xdVar.n0.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    xdVar.m0.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    xdVar.n0.setHeight(-2);
                    xdVar.o0 = new kd(xdVar, i2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) xdVar.s0.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        xdVar.C();
                        z16 z16Var2 = xdVar.f0;
                        Context contextE = z16Var2 != null ? z16Var2.e() : null;
                        if (contextE != null) {
                            context = contextE;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        xdVar.m0 = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (xdVar.m0 != null) {
                f15 f15Var2 = xdVar.p0;
                if (f15Var2 != null) {
                    f15Var2.b();
                }
                xdVar.m0.e();
                Context context2 = xdVar.m0.getContext();
                ActionBarContextView actionBarContextView = xdVar.m0;
                sz3 sz3Var = new sz3();
                sz3Var.T = context2;
                sz3Var.U = actionBarContextView;
                sz3Var.V = v06Var;
                zj2 zj2Var = new zj2(actionBarContextView.getContext());
                zj2Var.c0 = 1;
                sz3Var.Y = zj2Var;
                zj2Var.V = sz3Var;
                if (r74Var.j0(sz3Var, zj2Var)) {
                    sz3Var.g();
                    xdVar.m0.c(sz3Var);
                    xdVar.l0 = sz3Var;
                    if (xdVar.r0 && (viewGroup = xdVar.s0) != null && viewGroup.isLaidOut()) {
                        xdVar.m0.setAlpha(0.0f);
                        f15 f15VarA = zz4.a(xdVar.m0);
                        f15VarA.a(1.0f);
                        xdVar.p0 = f15VarA;
                        f15VarA.d(new md(xdVar, i2));
                    } else {
                        xdVar.m0.setAlpha(1.0f);
                        xdVar.m0.setVisibility(0);
                        if (xdVar.m0.getParent() instanceof View) {
                            View view = (View) xdVar.m0.getParent();
                            WeakHashMap weakHashMap = zz4.a;
                            lz4.c(view);
                        }
                    }
                    if (xdVar.n0 != null) {
                        xdVar.c0.getDecorView().post(xdVar.o0);
                    }
                } else {
                    xdVar.l0 = null;
                }
            }
            xdVar.L();
            xdVar.l0 = xdVar.l0;
        }
        xdVar.L();
        o4 o4Var3 = xdVar.l0;
        if (o4Var3 != null) {
            return r74Var.M(o4Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.R.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
