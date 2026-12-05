package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xd extends jd implements xj2, LayoutInflater.Factory2 {
    public static final vv3 Z0 = new vv3();
    public static final int[] a1 = {R.attr.windowBackground};
    public static final boolean b1 = !"robolectric".equals(Build.FINGERPRINT);
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public wd[] D0;
    public wd E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public boolean I0;
    public Configuration J0;
    public final int K0;
    public int L0;
    public int M0;
    public boolean N0;
    public sd O0;
    public sd P0;
    public boolean Q0;
    public int R0;
    public boolean T0;
    public Rect U0;
    public Rect V0;
    public rf W0;
    public OnBackInvokedDispatcher X0;
    public OnBackInvokedCallback Y0;
    public final Object a0;
    public final Context b0;
    public Window c0;
    public rd d0;
    public final Object e0;
    public z16 f0;
    public u44 g0;
    public CharSequence h0;
    public lo0 i0;
    public m35 j0;
    public ld k0;
    public o4 l0;
    public ActionBarContextView m0;
    public PopupWindow n0;
    public kd o0;
    public boolean r0;
    public ViewGroup s0;
    public TextView t0;
    public View u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;
    public f15 p0 = null;
    public final boolean q0 = true;
    public final kd S0 = new kd(this, 0);

    public xd(Context context, Window window, bd bdVar, Object obj) {
        zc zcVar;
        this.K0 = -100;
        this.b0 = context;
        this.e0 = bdVar;
        this.a0 = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof zc) {
                        zcVar = (zc) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                zcVar = null;
                break;
            }
            if (zcVar != null) {
                this.K0 = ((xd) zcVar.l()).K0;
            }
        }
        if (this.K0 == -100) {
            String name = this.a0.getClass().getName();
            vv3 vv3Var = Z0;
            Integer num = (Integer) vv3Var.getOrDefault(name, null);
            if (num != null) {
                this.K0 = num.intValue();
                vv3Var.remove(this.a0.getClass().getName());
            }
        }
        if (window != null) {
            q(window);
        }
        ae.d();
    }

    public static j62 r(Context context) {
        j62 j62Var;
        j62 j62Var2;
        if (Build.VERSION.SDK_INT >= 33 || (j62Var = jd.T) == null) {
            return null;
        }
        j62 j62VarB = od.b(context.getApplicationContext().getResources().getConfiguration());
        if (j62Var.a.a.isEmpty()) {
            j62Var2 = j62.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < j62VarB.c() + j62Var.c()) {
                Locale localeB = i < j62Var.c() ? j62Var.b(i) : j62VarB.b(i - j62Var.c());
                if (localeB != null) {
                    linkedHashSet.add(localeB);
                }
                i++;
            }
            j62Var2 = new j62(new k62(i62.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return j62Var2.a.a.isEmpty() ? j62VarB : j62Var2;
    }

    public static Configuration v(Context context, int i, j62 j62Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (j62Var != null) {
            od.d(configuration2, j62Var);
        }
        return configuration2;
    }

    public final ud A(Context context) {
        if (this.O0 == null) {
            if (ah2.Y == null) {
                Context applicationContext = context.getApplicationContext();
                LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
                ah2 ah2Var = new ah2();
                ah2Var.T = new p34();
                ah2Var.R = applicationContext;
                ah2Var.S = locationManager;
                ah2.Y = ah2Var;
            }
            this.O0 = new sd(this, ah2.Y);
        }
        return this.O0;
    }

    public final wd B(int i) {
        wd[] wdVarArr = this.D0;
        if (wdVarArr == null || wdVarArr.length <= i) {
            wd[] wdVarArr2 = new wd[i + 1];
            if (wdVarArr != null) {
                System.arraycopy(wdVarArr, 0, wdVarArr2, 0, wdVarArr.length);
            }
            this.D0 = wdVarArr2;
            wdVarArr = wdVarArr2;
        }
        wd wdVar = wdVarArr[i];
        if (wdVar != null) {
            return wdVar;
        }
        wd wdVar2 = new wd();
        wdVar2.a = i;
        wdVar2.n = false;
        wdVarArr[i] = wdVar2;
        return wdVar2;
    }

    public final void C() {
        y();
        if (this.x0 && this.f0 == null) {
            Object obj = this.a0;
            if (obj instanceof Activity) {
                this.f0 = new x45((Activity) obj, this.y0);
            } else if (obj instanceof Dialog) {
                this.f0 = new x45((Dialog) obj);
            }
            z16 z16Var = this.f0;
            if (z16Var != null) {
                z16Var.m(this.T0);
            }
        }
    }

    public final void D(int i) {
        this.R0 = (1 << i) | this.R0;
        if (this.Q0) {
            return;
        }
        View decorView = this.c0.getDecorView();
        WeakHashMap weakHashMap = zz4.a;
        decorView.postOnAnimation(this.S0);
        this.Q0 = true;
    }

    public final int E(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.P0 == null) {
                            this.P0 = new sd(this, context);
                        }
                        return this.P0.f();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return A(context).f();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean F() {
        boolean z = this.F0;
        this.F0 = false;
        wd wdVarB = B(0);
        if (!wdVarB.m) {
            o4 o4Var = this.l0;
            if (o4Var != null) {
                o4Var.a();
                return true;
            }
            C();
            z16 z16Var = this.f0;
            if (z16Var == null || !z16Var.b()) {
                return false;
            }
        } else if (!z) {
            u(wdVarB, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0175, code lost:
    
        if (r2.W.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(defpackage.wd r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd.G(wd, android.view.KeyEvent):void");
    }

    public final boolean H(wd wdVar, int i, KeyEvent keyEvent) {
        zj2 zj2Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((wdVar.k || I(wdVar, keyEvent)) && (zj2Var = wdVar.h) != null) {
            return zj2Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0107  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    public final boolean I(wd wdVar, KeyEvent keyEvent) {
        zj2 zj2Var;
        lo0 lo0Var;
        lo0 lo0Var2;
        Resources.Theme themeNewTheme;
        lo0 lo0Var3;
        lo0 lo0Var4;
        if (!this.I0) {
            boolean z = wdVar.k;
            int i = wdVar.a;
            if (z) {
                return true;
            }
            wd wdVar2 = this.E0;
            if (wdVar2 != null && wdVar2 != wdVar) {
                u(wdVar2, false);
            }
            Window.Callback callback = this.c0.getCallback();
            if (callback != null) {
                wdVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (lo0Var4 = this.i0) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) lo0Var4;
                actionBarOverlayLayout.k();
                ((li4) actionBarOverlayLayout.V).l = true;
            }
            if (wdVar.g == null && (!z2 || !(this.f0 instanceof ji4))) {
                zj2 zj2Var2 = wdVar.h;
                if (zj2Var2 == null || wdVar.o) {
                    if (zj2Var2 == null) {
                        Context context = this.b0;
                        if ((i == 0 || i == 108) && this.i0 != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(org.clipbox.player.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(org.clipbox.player.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(org.clipbox.player.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                oj0 oj0Var = new oj0(context, 0);
                                oj0Var.getTheme().setTo(themeNewTheme);
                                context = oj0Var;
                            }
                        }
                        zj2 zj2Var3 = new zj2(context);
                        zj2Var3.V = this;
                        zj2 zj2Var4 = wdVar.h;
                        if (zj2Var3 != zj2Var4) {
                            if (zj2Var4 != null) {
                                zj2Var4.r(wdVar.i);
                            }
                            wdVar.h = zj2Var3;
                            f42 f42Var = wdVar.i;
                            if (f42Var != null) {
                                zj2Var3.b(f42Var, zj2Var3.R);
                            }
                        }
                        if (wdVar.h != null) {
                            if (z2 && (lo0Var2 = this.i0) != null) {
                                if (this.j0 == null) {
                                    this.j0 = new m35(this, 7);
                                }
                                ((ActionBarOverlayLayout) lo0Var2).l(wdVar.h, this.j0);
                            }
                            wdVar.h.w();
                            if (callback.onCreatePanelMenu(i, wdVar.h)) {
                                wdVar.o = false;
                            } else {
                                zj2Var = wdVar.h;
                                if (zj2Var != null) {
                                    if (zj2Var != null) {
                                        zj2Var.r(wdVar.i);
                                    }
                                    wdVar.h = null;
                                }
                                if (z2 && (lo0Var = this.i0) != null) {
                                    ((ActionBarOverlayLayout) lo0Var).l(null, this.j0);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.j0 == null) {
                                this.j0 = new m35(this, 7);
                            }
                            ((ActionBarOverlayLayout) lo0Var2).l(wdVar.h, this.j0);
                        }
                        wdVar.h.w();
                        if (callback.onCreatePanelMenu(i, wdVar.h)) {
                            zj2Var = wdVar.h;
                            if (zj2Var != null) {
                                if (zj2Var != null) {
                                    zj2Var.r(wdVar.i);
                                }
                                wdVar.h = null;
                            }
                            if (z2) {
                                ((ActionBarOverlayLayout) lo0Var).l(null, this.j0);
                            }
                        } else {
                            wdVar.o = false;
                        }
                    }
                }
                wdVar.h.w();
                Bundle bundle = wdVar.p;
                if (bundle != null) {
                    wdVar.h.s(bundle);
                    wdVar.p = null;
                }
                if (!callback.onPreparePanel(0, wdVar.g, wdVar.h)) {
                    if (z2 && (lo0Var3 = this.i0) != null) {
                        ((ActionBarOverlayLayout) lo0Var3).l(null, this.j0);
                    }
                    wdVar.h.v();
                    return false;
                }
                wdVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                wdVar.h.v();
            }
            wdVar.k = true;
            wdVar.l = false;
            this.E0 = wdVar;
            return true;
        }
        return false;
    }

    public final void J() {
        if (this.r0) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.k() != false) goto L20;
     */
    @Override // defpackage.xj2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(defpackage.zj2 r6) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd.K(zj2):void");
    }

    public final void L() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.X0 != null && (B(0).m || this.l0 != null)) {
                z = true;
            }
            if (z && this.Y0 == null) {
                this.Y0 = qd.b(this.X0, this);
            } else {
                if (z || (onBackInvokedCallback = this.Y0) == null) {
                    return;
                }
                qd.c(this.X0, onBackInvokedCallback);
                this.Y0 = null;
            }
        }
    }

    @Override // defpackage.jd
    public final void c() {
        if (this.f0 != null) {
            C();
            if (this.f0.f()) {
                return;
            }
            D(0);
        }
    }

    @Override // defpackage.jd
    public final void e() {
        String strC;
        this.G0 = true;
        p(false, true);
        z();
        Object obj = this.a0;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = q06.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                z16 z16Var = this.f0;
                if (z16Var == null) {
                    this.T0 = true;
                } else {
                    z16Var.m(true);
                }
            }
            synchronized (jd.Y) {
                jd.g(this);
                jd.X.add(new WeakReference(this));
            }
        }
        this.J0 = new Configuration(this.b0.getResources().getConfiguration());
        this.H0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // defpackage.jd
    public final void f() {
        if (this.a0 instanceof Activity) {
            synchronized (jd.Y) {
                jd.g(this);
            }
        }
        if (this.Q0) {
            this.c0.getDecorView().removeCallbacks(this.S0);
        }
        this.I0 = true;
        if (this.K0 != -100) {
            Object obj = this.a0;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                Z0.put(this.a0.getClass().getName(), Integer.valueOf(this.K0));
            } else {
                Z0.remove(this.a0.getClass().getName());
            }
        } else {
            Z0.remove(this.a0.getClass().getName());
        }
        z16 z16Var = this.f0;
        if (z16Var != null) {
            z16Var.i();
        }
        sd sdVar = this.O0;
        if (sdVar != null) {
            sdVar.c();
        }
        sd sdVar2 = this.P0;
        if (sdVar2 != null) {
            sdVar2.c();
        }
    }

    @Override // defpackage.jd
    public final boolean h(int i) {
        if (i == 8) {
            i = 108;
        } else if (i == 9) {
            i = 109;
        }
        if (this.B0 && i == 108) {
            return false;
        }
        if (this.x0 && i == 1) {
            this.x0 = false;
        }
        if (i == 1) {
            J();
            this.B0 = true;
            return true;
        }
        if (i == 2) {
            J();
            this.v0 = true;
            return true;
        }
        if (i == 5) {
            J();
            this.w0 = true;
            return true;
        }
        if (i == 10) {
            J();
            this.z0 = true;
            return true;
        }
        if (i == 108) {
            J();
            this.x0 = true;
            return true;
        }
        if (i != 109) {
            return this.c0.requestFeature(i);
        }
        J();
        this.y0 = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // defpackage.xj2
    public final boolean j(zj2 zj2Var, MenuItem menuItem) {
        wd wdVar;
        Window.Callback callback = this.c0.getCallback();
        if (callback != null && !this.I0) {
            zj2 zj2VarK = zj2Var.k();
            wd[] wdVarArr = this.D0;
            int length = wdVarArr != null ? wdVarArr.length : 0;
            for (int i = 0; i < length; i++) {
                wdVar = wdVarArr[i];
                if (wdVar != null && wdVar.h == zj2VarK) {
                    if (wdVar != null) {
                        return callback.onMenuItemSelected(wdVar.a, menuItem);
                    }
                }
            }
            wdVar = null;
            if (wdVar != null) {
                return callback.onMenuItemSelected(wdVar.a, menuItem);
            }
        }
        return false;
    }

    @Override // defpackage.jd
    public final void k(int i) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.s0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.b0).inflate(i, viewGroup);
        this.d0.a(this.c0.getCallback());
    }

    @Override // defpackage.jd
    public final void l(View view) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.s0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.d0.a(this.c0.getCallback());
    }

    @Override // defpackage.jd
    public final void m(View view, ViewGroup.LayoutParams layoutParams) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.s0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.d0.a(this.c0.getCallback());
    }

    @Override // defpackage.jd
    public final void n(CharSequence charSequence) {
        this.h0 = charSequence;
        lo0 lo0Var = this.i0;
        if (lo0Var != null) {
            lo0Var.setWindowTitle(charSequence);
            return;
        }
        z16 z16Var = this.f0;
        if (z16Var != null) {
            z16Var.q(charSequence);
            return;
        }
        TextView textView = this.t0;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View jeVar;
        View view2 = null;
        if (this.W0 == null) {
            int[] iArr = lf3.j;
            Context context2 = this.b0;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.W0 = new rf();
            } else {
                try {
                    this.W0 = (rf) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.W0 = new rf();
                }
            }
        }
        rf rfVar = this.W0;
        int i = hx4.a;
        rfVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, lf3.y, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        typedArrayObtainStyledAttributes2.recycle();
        Context oj0Var = (resourceId == 0 || ((context instanceof oj0) && ((oj0) context).a == resourceId)) ? context : new oj0(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                jeVar = new je(oj0Var, attributeSet);
                break;
            case 1:
                jeVar = new dd(oj0Var, attributeSet);
                break;
            case 2:
                jeVar = new ge(oj0Var, attributeSet);
                break;
            case 3:
                jeVar = rfVar.e(oj0Var, attributeSet);
                break;
            case 4:
                jeVar = new ee(oj0Var, attributeSet, org.clipbox.player.R.attr.imageButtonStyle);
                break;
            case 5:
                jeVar = new le(oj0Var, attributeSet);
                break;
            case 6:
                jeVar = new xe(oj0Var, attributeSet);
                break;
            case 7:
                jeVar = rfVar.d(oj0Var, attributeSet);
                break;
            case 8:
                jeVar = new pf(oj0Var, attributeSet);
                break;
            case 9:
                jeVar = new fe(oj0Var, attributeSet, 0);
                break;
            case 10:
                jeVar = rfVar.a(oj0Var, attributeSet);
                break;
            case 11:
                jeVar = rfVar.c(oj0Var, attributeSet);
                break;
            case 12:
                jeVar = new ce(oj0Var, attributeSet);
                break;
            case 13:
                jeVar = rfVar.b(oj0Var, attributeSet);
                break;
            default:
                jeVar = null;
                break;
        }
        if (jeVar != null || context == oj0Var) {
            view2 = jeVar;
        } else {
            Object[] objArr = rfVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = oj0Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = rf.g;
                        if (i2 < 3) {
                            View viewF = rfVar.f(oj0Var, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = rfVar.f(oj0Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused2) {
                objArr[0] = view2;
                objArr[1] = view2;
            } catch (Throwable th) {
                objArr[0] = view2;
                objArr[1] = view2;
                throw th;
            }
        }
        if (view2 != null) {
            Context context3 = view2.getContext();
            if ((context3 instanceof ContextWrapper) && view2.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, rf.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    view2.setOnClickListener(new qf(view2, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = oj0Var.obtainStyledAttributes(attributeSet, rf.d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = zz4.a;
                    new jz4(org.clipbox.player.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).f(view2, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = oj0Var.obtainStyledAttributes(attributeSet, rf.e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    zz4.n(view2, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = oj0Var.obtainStyledAttributes(attributeSet, rf.f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = zz4.a;
                    new jz4(org.clipbox.player.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).f(view2, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return view2;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00ef  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean p(boolean z, boolean z2) {
        int i;
        boolean z3;
        Object obj;
        Object obj2;
        int i2 = 0;
        if (this.I0) {
            return false;
        }
        int i3 = this.K0;
        if (i3 == -100) {
            i3 = jd.S;
        }
        Context context = this.b0;
        int iE = E(context, i3);
        int i4 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        j62 j62VarR = i4 < 33 ? r(context) : null;
        if (!z2 && j62VarR != null) {
            j62VarR = od.b(context.getResources().getConfiguration());
        }
        Configuration configurationV = v(context, iE, j62VarR, null, false);
        boolean z4 = this.N0;
        boolean z5 = true;
        Object obj3 = this.a0;
        if (z4 || !(obj3 instanceof Activity)) {
            this.N0 = true;
            i = this.M0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i4 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.M0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    this.M0 = 0;
                }
                this.N0 = true;
                i = this.M0;
            }
        }
        Configuration configuration = this.J0;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i5 = configuration.uiMode & 48;
        int i6 = configurationV.uiMode & 48;
        j62 j62VarB = od.b(configuration);
        j62 j62VarB2 = j62VarR == null ? null : od.b(configurationV);
        int i7 = i5 != i6 ? 512 : 0;
        if (j62VarB2 != null && !j62VarB.equals(j62VarB2)) {
            i7 |= 8196;
        }
        if (((~i) & i7) != 0 && z && this.G0 && ((b1 || this.H0) && (obj3 instanceof Activity))) {
            Activity activity = (Activity) obj3;
            if (activity.isChild()) {
                z3 = false;
            } else {
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 31 && (i7 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationV.getLayoutDirection());
                }
                if (i8 >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new y4(activity, i2));
                }
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i7 == 0) {
            z5 = z3;
        } else {
            i2 = (i7 & i) == i7 ? 1 : 0;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i6;
            if (j62VarB2 != null) {
                od.d(configuration2, j62VarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i9 = Build.VERSION.SDK_INT;
            if (i9 < 26 && i9 < 28) {
                if (!j56.h) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        j56.g = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException e) {
                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                    }
                    j56.h = true;
                }
                Field field = j56.g;
                if (field != null) {
                    try {
                        obj = field.get(resources);
                    } catch (IllegalAccessException e2) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                        obj = null;
                    }
                    if (obj != null) {
                        if (!j56.b) {
                            try {
                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                j56.a = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException e3) {
                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                            }
                            j56.b = true;
                        }
                        Field field2 = j56.a;
                        if (field2 != null) {
                            try {
                                obj2 = field2.get(obj);
                            } catch (IllegalAccessException e4) {
                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                obj2 = null;
                            }
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!j56.d) {
                                try {
                                    j56.c = Class.forName("android.content.res.ThemedResourceCache");
                                } catch (ClassNotFoundException e5) {
                                    Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e5);
                                }
                                j56.d = true;
                            }
                            Class cls = j56.c;
                            if (cls != null) {
                                if (!j56.f) {
                                    try {
                                        Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                        j56.e = declaredField3;
                                        declaredField3.setAccessible(true);
                                    } catch (NoSuchFieldException e6) {
                                        Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e6);
                                    }
                                    j56.f = true;
                                }
                                Field field3 = j56.e;
                                if (field3 != null) {
                                    try {
                                        longSparseArray = (LongSparseArray) field3.get(obj2);
                                    } catch (IllegalAccessException e7) {
                                        Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e7);
                                    }
                                    if (longSparseArray != null) {
                                        longSparseArray.clear();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i10 = this.L0;
            if (i10 != 0) {
                context.setTheme(i10);
                context.getTheme().applyStyle(this.L0, true);
            }
            if (i2 != 0 && (obj3 instanceof Activity)) {
                Activity activity2 = (Activity) obj3;
                if (activity2 instanceof d32) {
                    if (((d32) activity2).e().d.compareTo(r22.T) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.H0 && !this.I0) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (j62VarB2 != null) {
            od.c(od.b(context.getResources().getConfiguration()));
        }
        if (i3 == 0) {
            A(context).i();
        } else {
            sd sdVar = this.O0;
            if (sdVar != null) {
                sdVar.c();
            }
        }
        if (i3 == 3) {
            if (this.P0 == null) {
                this.P0 = new sd(this, context);
            }
            this.P0.i();
        } else {
            sd sdVar2 = this.P0;
            if (sdVar2 != null) {
                sdVar2.c();
            }
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    public final void q(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.c0 != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof rd) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        rd rdVar = new rd(this, callback);
        this.d0 = rdVar;
        window.setCallback(rdVar);
        l65 l65VarD = l65.D(this.b0, null, a1);
        Drawable drawableO = l65VarD.o(0);
        if (drawableO != null) {
            window.setBackgroundDrawable(drawableO);
        }
        l65VarD.G();
        this.c0 = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.X0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.Y0) != null) {
            qd.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.Y0 = null;
        }
        Object obj = this.a0;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.X0 = qd.a(activity);
            } else {
                this.X0 = null;
            }
        } else {
            this.X0 = null;
        }
        L();
    }

    public final void s(int i, wd wdVar, zj2 zj2Var) {
        if (zj2Var == null) {
            if (wdVar == null && i >= 0) {
                wd[] wdVarArr = this.D0;
                if (i < wdVarArr.length) {
                    wdVar = wdVarArr[i];
                }
            }
            if (wdVar != null) {
                zj2Var = wdVar.h;
            }
        }
        if ((wdVar == null || wdVar.m) && !this.I0) {
            rd rdVar = this.d0;
            Window.Callback callback = this.c0.getCallback();
            rdVar.getClass();
            try {
                rdVar.V = true;
                callback.onPanelClosed(i, zj2Var);
            } finally {
                rdVar.V = false;
            }
        }
    }

    public final void t(zj2 zj2Var) {
        k4 k4Var;
        if (this.C0) {
            return;
        }
        this.C0 = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.i0;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((li4) actionBarOverlayLayout.V).a.R;
        if (actionMenuView != null && (k4Var = actionMenuView.n0) != null) {
            k4Var.f();
            f4 f4Var = k4Var.l0;
            if (f4Var != null && f4Var.b()) {
                f4Var.i.dismiss();
            }
        }
        Window.Callback callback = this.c0.getCallback();
        if (callback != null && !this.I0) {
            callback.onPanelClosed(108, zj2Var);
        }
        this.C0 = false;
    }

    public final void u(wd wdVar, boolean z) {
        vd vdVar;
        lo0 lo0Var;
        if (z && wdVar.a == 0 && (lo0Var = this.i0) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) lo0Var;
            actionBarOverlayLayout.k();
            if (((li4) actionBarOverlayLayout.V).a.p()) {
                t(wdVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.b0.getSystemService("window");
        if (windowManager != null && wdVar.m && (vdVar = wdVar.e) != null) {
            windowManager.removeView(vdVar);
            if (z) {
                s(wdVar.a, wdVar, null);
            }
        }
        wdVar.k = false;
        wdVar.l = false;
        wdVar.m = false;
        wdVar.f = null;
        wdVar.n = true;
        if (this.E0 == wdVar) {
            this.E0 = null;
        }
        if (wdVar.a == 0) {
            L();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x012d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0134 A[RETURN] */
    public final boolean w(KeyEvent keyEvent) {
        View decorView;
        int keyCode;
        wd wdVarB;
        lo0 lo0Var;
        boolean z;
        boolean zV;
        boolean zI;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        k4 k4Var;
        wd wdVarB2;
        Object obj = this.a0;
        if ((!(obj instanceof k02) && !(obj instanceof zd)) || (decorView = this.c0.getDecorView()) == null || !rh5.a(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                rd rdVar = this.d0;
                Window.Callback callback = this.c0.getCallback();
                rdVar.getClass();
                try {
                    rdVar.U = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    rdVar.U = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.F0 = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    wdVarB2 = B(0);
                                    if (!wdVarB2.m) {
                                        I(wdVarB2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.l0 == null) {
                                    wdVarB = B(0);
                                    lo0Var = this.i0;
                                    Context context = this.b0;
                                    if (lo0Var != null) {
                                        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) lo0Var;
                                        actionBarOverlayLayout.k();
                                        toolbar = ((li4) actionBarOverlayLayout.V).a;
                                        if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.R) == null || !actionMenuView.m0 || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                            z = wdVarB.m;
                                            if (!z || wdVarB.l) {
                                                u(wdVarB, true);
                                                zV = z;
                                            } else {
                                                if (wdVarB.k) {
                                                    if (wdVarB.o) {
                                                        wdVarB.k = false;
                                                        zI = I(wdVarB, keyEvent);
                                                    } else {
                                                        zI = true;
                                                    }
                                                    if (zI) {
                                                        G(wdVarB, keyEvent);
                                                        zV = true;
                                                    }
                                                }
                                                zV = false;
                                            }
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.i0;
                                            actionBarOverlayLayout2.k();
                                            if (((li4) actionBarOverlayLayout2.V).a.p()) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.i0;
                                                actionBarOverlayLayout3.k();
                                                ActionMenuView actionMenuView2 = ((li4) actionBarOverlayLayout3.V).a.R;
                                                if (actionMenuView2 != null && (k4Var = actionMenuView2.n0) != null && k4Var.f()) {
                                                    zV = true;
                                                }
                                            } else if (!this.I0 && I(wdVarB, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.i0;
                                                actionBarOverlayLayout4.k();
                                                zV = ((li4) actionBarOverlayLayout4.V).a.v();
                                            }
                                            zV = false;
                                        }
                                    } else {
                                        z = wdVarB.m;
                                        if (z) {
                                        }
                                        u(wdVarB, true);
                                        zV = z;
                                    }
                                    if (zV && (audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio")) != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (F()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    rdVar.U = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.F0 = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            wdVarB2 = B(0);
                            if (!wdVarB2.m) {
                                I(wdVarB2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.l0 == null) {
                            wdVarB = B(0);
                            lo0Var = this.i0;
                            Context context2 = this.b0;
                            if (lo0Var != null) {
                                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) lo0Var;
                                actionBarOverlayLayout5.k();
                                toolbar = ((li4) actionBarOverlayLayout5.V).a;
                                if (toolbar.getVisibility() == 0) {
                                    z = wdVarB.m;
                                    if (z) {
                                    }
                                    u(wdVarB, true);
                                    zV = z;
                                } else {
                                    z = wdVarB.m;
                                    if (z) {
                                    }
                                    u(wdVarB, true);
                                    zV = z;
                                }
                            } else {
                                z = wdVarB.m;
                                if (z) {
                                }
                                u(wdVarB, true);
                                zV = z;
                            }
                            if (zV) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (F()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void x(int i) {
        wd wdVarB = B(i);
        if (wdVarB.h != null) {
            Bundle bundle = new Bundle();
            wdVarB.h.t(bundle);
            if (bundle.size() > 0) {
                wdVarB.p = bundle;
            }
            wdVarB.h.w();
            wdVarB.h.clear();
        }
        wdVarB.o = true;
        wdVarB.n = true;
        if ((i == 108 || i == 0) && this.i0 != null) {
            wd wdVarB2 = B(0);
            wdVarB2.k = false;
            I(wdVarB2, null);
        }
    }

    public final void y() {
        ViewGroup viewGroup;
        if (this.r0) {
            return;
        }
        Context context = this.b0;
        int[] iArr = lf3.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            h(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            h(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            h(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            h(10);
        }
        this.A0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        z();
        this.c0.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.B0) {
            viewGroup = this.z0 ? (ViewGroup) layoutInflaterFrom.inflate(org.clipbox.player.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(org.clipbox.player.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.A0) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(org.clipbox.player.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.y0 = false;
            this.x0 = false;
        } else if (this.x0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(org.clipbox.player.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new oj0(context, typedValue.resourceId) : context).inflate(org.clipbox.player.R.layout.abc_screen_toolbar, (ViewGroup) null);
            lo0 lo0Var = (lo0) viewGroup.findViewById(org.clipbox.player.R.id.decor_content_parent);
            this.i0 = lo0Var;
            lo0Var.setWindowCallback(this.c0.getCallback());
            if (this.y0) {
                ((ActionBarOverlayLayout) this.i0).j(109);
            }
            if (this.v0) {
                ((ActionBarOverlayLayout) this.i0).j(2);
            }
            if (this.w0) {
                ((ActionBarOverlayLayout) this.i0).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.x0);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.y0);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.A0);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.z0);
            sb.append(", windowNoTitle: ");
            throw new IllegalArgumentException(t00.q(" }", sb, this.B0));
        }
        ld ldVar = new ld(this);
        WeakHashMap weakHashMap = zz4.a;
        nz4.u(viewGroup, ldVar);
        if (this.i0 == null) {
            this.t0 = (TextView) viewGroup.findViewById(org.clipbox.player.R.id.title);
        }
        boolean z = l15.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(org.clipbox.player.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.c0.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.c0.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new hn3(this, 6));
        this.s0 = viewGroup;
        Object obj = this.a0;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.h0;
        if (!TextUtils.isEmpty(title)) {
            lo0 lo0Var2 = this.i0;
            if (lo0Var2 != null) {
                lo0Var2.setWindowTitle(title);
            } else {
                z16 z16Var = this.f0;
                if (z16Var != null) {
                    z16Var.q(title);
                } else {
                    TextView textView = this.t0;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.s0.findViewById(R.id.content);
        View decorView = this.c0.getDecorView();
        contentFrameLayout2.a0.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.r0 = true;
        wd wdVarB = B(0);
        if (this.I0 || wdVarB.h != null) {
            return;
        }
        D(108);
    }

    public final void z() {
        if (this.c0 == null) {
            Object obj = this.a0;
            if (obj instanceof Activity) {
                q(((Activity) obj).getWindow());
            }
        }
        if (this.c0 == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
