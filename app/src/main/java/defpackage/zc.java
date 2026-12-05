package defpackage;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zc extends ye0 implements bd {
    public boolean m0;
    public boolean n0;
    public xd p0;
    public final qk5 k0 = new qk5(new gd1(this), 29);
    public final f32 l0 = new f32(this);
    public boolean o0 = true;

    public zc() {
        ((t65) this.U.S).p("android:support:lifecycle", new pe0(this, 1));
        final int i = 0;
        g(new si0(this) { // from class: fd1
            public final /* synthetic */ zc b;

            {
                this.b = this;
            }

            @Override // defpackage.si0
            public final void accept(Object obj) {
                switch (i) {
                    case 0:
                        this.b.k0.z();
                        break;
                    default:
                        this.b.k0.z();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.c0.add(new si0(this) { // from class: fd1
            public final /* synthetic */ zc b;

            {
                this.b = this;
            }

            @Override // defpackage.si0
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        this.b.k0.z();
                        break;
                    default:
                        this.b.k0.z();
                        break;
                }
            }
        });
        h(new qe0(this, 1));
        ((t65) this.U.S).p("androidx:appcompat", new xc(this));
        h(new yc(this));
    }

    public static boolean o(ud1 ud1Var) {
        r22 r22Var = r22.R;
        boolean zO = false;
        for (ed1 ed1Var : ud1Var.c.T()) {
            if (ed1Var != null) {
                gd1 gd1Var = ed1Var.j0;
                if ((gd1Var == null ? null : gd1Var.V) != null) {
                    zO |= o(ed1Var.g());
                }
                ge1 ge1Var = ed1Var.E0;
                if (ge1Var != null) {
                    ge1Var.f();
                    if (ge1Var.T.d.compareTo(r22.U) >= 0) {
                        ed1Var.E0.T.g();
                        zO = true;
                    }
                }
                if (ed1Var.D0.d.compareTo(r22.U) >= 0) {
                    ed1Var.D0.g();
                    zO = true;
                }
            }
        }
        return zO;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        j();
        xd xdVar = (xd) l();
        xdVar.y();
        ((ViewGroup) xdVar.s0.findViewById(R.id.content)).addView(view, layoutParams);
        xdVar.d0.a(xdVar.c0.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:124:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0109  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:70:0x0120  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0154  */
    /* JADX WARN: Code duplicated, block: B:79:0x0163  */
    /* JADX WARN: Code duplicated, block: B:82:0x016e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x017e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0186  */
    /* JADX WARN: Code duplicated, block: B:92:0x0189  */
    /* JADX WARN: Code duplicated, block: B:96:0x019f  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ad  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        Configuration configuration3;
        oj0 oj0Var;
        Resources.Theme theme;
        Method method;
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        xd xdVar = (xd) l();
        xdVar.G0 = true;
        int i38 = xdVar.K0;
        if (i38 == -100) {
            i38 = jd.S;
        }
        int iE = xdVar.E(context, i38);
        if (jd.d(context)) {
            jd.o(context);
        }
        j62 j62VarR = xd.r(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(xd.v(context, iE, j62VarR, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof oj0) {
                    try {
                        ((oj0) context).a(xd.v(context, iE, j62VarR, null, false));
                    } catch (IllegalStateException unused2) {
                        if (xd.b1) {
                            Configuration configuration4 = new Configuration();
                            configuration4.uiMode = -1;
                            configuration4.fontScale = 0.0f;
                            configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                            configuration2 = context.getResources().getConfiguration();
                            configuration.uiMode = configuration2.uiMode;
                            if (configuration.equals(configuration2)) {
                                configuration3 = null;
                            } else {
                                configuration3 = new Configuration();
                                configuration3.fontScale = 0.0f;
                                if (configuration.diff(configuration2) != 0) {
                                    f = configuration.fontScale;
                                    f2 = configuration2.fontScale;
                                    if (f != f2) {
                                        configuration3.fontScale = f2;
                                    }
                                    i = configuration.mcc;
                                    i2 = configuration2.mcc;
                                    if (i != i2) {
                                        configuration3.mcc = i2;
                                    }
                                    i3 = configuration.mnc;
                                    i4 = configuration2.mnc;
                                    if (i3 != i4) {
                                        configuration3.mnc = i4;
                                    }
                                    i5 = Build.VERSION.SDK_INT;
                                    od.a(configuration, configuration2, configuration3);
                                    i6 = configuration.touchscreen;
                                    i7 = configuration2.touchscreen;
                                    if (i6 != i7) {
                                        configuration3.touchscreen = i7;
                                    }
                                    i8 = configuration.keyboard;
                                    i9 = configuration2.keyboard;
                                    if (i8 != i9) {
                                        configuration3.keyboard = i9;
                                    }
                                    i10 = configuration.keyboardHidden;
                                    i11 = configuration2.keyboardHidden;
                                    if (i10 != i11) {
                                        configuration3.keyboardHidden = i11;
                                    }
                                    i12 = configuration.navigation;
                                    i13 = configuration2.navigation;
                                    if (i12 != i13) {
                                        configuration3.navigation = i13;
                                    }
                                    i14 = configuration.navigationHidden;
                                    i15 = configuration2.navigationHidden;
                                    if (i14 != i15) {
                                        configuration3.navigationHidden = i15;
                                    }
                                    i16 = configuration.orientation;
                                    i17 = configuration2.orientation;
                                    if (i16 != i17) {
                                        configuration3.orientation = i17;
                                    }
                                    i18 = configuration.screenLayout & 15;
                                    i19 = configuration2.screenLayout & 15;
                                    if (i18 != i19) {
                                        configuration3.screenLayout |= i19;
                                    }
                                    i20 = configuration.screenLayout & 192;
                                    i21 = configuration2.screenLayout & 192;
                                    if (i20 != i21) {
                                        configuration3.screenLayout |= i21;
                                    }
                                    i22 = configuration.screenLayout & 48;
                                    i23 = configuration2.screenLayout & 48;
                                    if (i22 != i23) {
                                        configuration3.screenLayout |= i23;
                                    }
                                    i24 = configuration.screenLayout & 768;
                                    i25 = configuration2.screenLayout & 768;
                                    if (i24 != i25) {
                                        configuration3.screenLayout |= i25;
                                    }
                                    if (i5 >= 26) {
                                        if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                            configuration3.colorMode |= configuration2.colorMode & 3;
                                        }
                                        if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                            configuration3.colorMode |= configuration2.colorMode & 12;
                                        }
                                    }
                                    i26 = configuration.uiMode & 15;
                                    i27 = configuration2.uiMode & 15;
                                    if (i26 != i27) {
                                        configuration3.uiMode |= i27;
                                    }
                                    i28 = configuration.uiMode & 48;
                                    i29 = configuration2.uiMode & 48;
                                    if (i28 != i29) {
                                        configuration3.uiMode |= i29;
                                    }
                                    i30 = configuration.screenWidthDp;
                                    i31 = configuration2.screenWidthDp;
                                    if (i30 != i31) {
                                        configuration3.screenWidthDp = i31;
                                    }
                                    i32 = configuration.screenHeightDp;
                                    i33 = configuration2.screenHeightDp;
                                    if (i32 != i33) {
                                        configuration3.screenHeightDp = i33;
                                    }
                                    i34 = configuration.smallestScreenWidthDp;
                                    i35 = configuration2.smallestScreenWidthDp;
                                    if (i34 != i35) {
                                        configuration3.smallestScreenWidthDp = i35;
                                    }
                                    i36 = configuration.densityDpi;
                                    i37 = configuration2.densityDpi;
                                    if (i36 != i37) {
                                        configuration3.densityDpi = i37;
                                    }
                                }
                            }
                            Configuration configurationV = xd.v(context, iE, j62VarR, configuration3, true);
                            oj0Var = new oj0(context, org.clipbox.player.R.style.Theme_AppCompat_Empty);
                            oj0Var.a(configurationV);
                            try {
                                if (context.getTheme() != null) {
                                    theme = oj0Var.getTheme();
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        pl3.a(theme);
                                    } else {
                                        synchronized (uj5.a) {
                                            if (!uj5.c) {
                                                try {
                                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                                    uj5.b = declaredMethod;
                                                    declaredMethod.setAccessible(true);
                                                } catch (NoSuchMethodException unused3) {
                                                }
                                                uj5.c = true;
                                            }
                                            method = uj5.b;
                                            if (method != null) {
                                                try {
                                                    method.invoke(theme, null);
                                                } catch (IllegalAccessException | InvocationTargetException unused4) {
                                                    uj5.b = null;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (NullPointerException unused5) {
                            }
                            context = oj0Var;
                        }
                    }
                } else if (xd.b1) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f = configuration.fontScale;
                            f2 = configuration2.fontScale;
                            if (f != f2) {
                                configuration3.fontScale = f2;
                            }
                            i = configuration.mcc;
                            i2 = configuration2.mcc;
                            if (i != i2) {
                                configuration3.mcc = i2;
                            }
                            i3 = configuration.mnc;
                            i4 = configuration2.mnc;
                            if (i3 != i4) {
                                configuration3.mnc = i4;
                            }
                            i5 = Build.VERSION.SDK_INT;
                            od.a(configuration, configuration2, configuration3);
                            i6 = configuration.touchscreen;
                            i7 = configuration2.touchscreen;
                            if (i6 != i7) {
                                configuration3.touchscreen = i7;
                            }
                            i8 = configuration.keyboard;
                            i9 = configuration2.keyboard;
                            if (i8 != i9) {
                                configuration3.keyboard = i9;
                            }
                            i10 = configuration.keyboardHidden;
                            i11 = configuration2.keyboardHidden;
                            if (i10 != i11) {
                                configuration3.keyboardHidden = i11;
                            }
                            i12 = configuration.navigation;
                            i13 = configuration2.navigation;
                            if (i12 != i13) {
                                configuration3.navigation = i13;
                            }
                            i14 = configuration.navigationHidden;
                            i15 = configuration2.navigationHidden;
                            if (i14 != i15) {
                                configuration3.navigationHidden = i15;
                            }
                            i16 = configuration.orientation;
                            i17 = configuration2.orientation;
                            if (i16 != i17) {
                                configuration3.orientation = i17;
                            }
                            i18 = configuration.screenLayout & 15;
                            i19 = configuration2.screenLayout & 15;
                            if (i18 != i19) {
                                configuration3.screenLayout |= i19;
                            }
                            i20 = configuration.screenLayout & 192;
                            i21 = configuration2.screenLayout & 192;
                            if (i20 != i21) {
                                configuration3.screenLayout |= i21;
                            }
                            i22 = configuration.screenLayout & 48;
                            i23 = configuration2.screenLayout & 48;
                            if (i22 != i23) {
                                configuration3.screenLayout |= i23;
                            }
                            i24 = configuration.screenLayout & 768;
                            i25 = configuration2.screenLayout & 768;
                            if (i24 != i25) {
                                configuration3.screenLayout |= i25;
                            }
                            if (i5 >= 26) {
                                if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                    configuration3.colorMode |= configuration2.colorMode & 3;
                                }
                                if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                    configuration3.colorMode |= configuration2.colorMode & 12;
                                }
                            }
                            i26 = configuration.uiMode & 15;
                            i27 = configuration2.uiMode & 15;
                            if (i26 != i27) {
                                configuration3.uiMode |= i27;
                            }
                            i28 = configuration.uiMode & 48;
                            i29 = configuration2.uiMode & 48;
                            if (i28 != i29) {
                                configuration3.uiMode |= i29;
                            }
                            i30 = configuration.screenWidthDp;
                            i31 = configuration2.screenWidthDp;
                            if (i30 != i31) {
                                configuration3.screenWidthDp = i31;
                            }
                            i32 = configuration.screenHeightDp;
                            i33 = configuration2.screenHeightDp;
                            if (i32 != i33) {
                                configuration3.screenHeightDp = i33;
                            }
                            i34 = configuration.smallestScreenWidthDp;
                            i35 = configuration2.smallestScreenWidthDp;
                            if (i34 != i35) {
                                configuration3.smallestScreenWidthDp = i35;
                            }
                            i36 = configuration.densityDpi;
                            i37 = configuration2.densityDpi;
                            if (i36 != i37) {
                                configuration3.densityDpi = i37;
                            }
                        }
                    } else {
                        configuration3 = null;
                    }
                    Configuration configurationV2 = xd.v(context, iE, j62VarR, configuration3, true);
                    oj0Var = new oj0(context, org.clipbox.player.R.style.Theme_AppCompat_Empty);
                    oj0Var.a(configurationV2);
                    if (context.getTheme() != null) {
                        theme = oj0Var.getTheme();
                        if (Build.VERSION.SDK_INT >= 29) {
                            pl3.a(theme);
                        } else {
                            synchronized (uj5.a) {
                                if (!uj5.c) {
                                    Method declaredMethod2 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    uj5.b = declaredMethod2;
                                    declaredMethod2.setAccessible(true);
                                    uj5.c = true;
                                }
                                method = uj5.b;
                                if (method != null) {
                                    method.invoke(theme, null);
                                }
                            }
                        }
                    }
                    context = oj0Var;
                }
            }
        } else if (context instanceof oj0) {
            ((oj0) context).a(xd.v(context, iE, j62VarR, null, false));
        } else if (xd.b1) {
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f = configuration.fontScale;
                    f2 = configuration2.fontScale;
                    if (f != f2) {
                        configuration3.fontScale = f2;
                    }
                    i = configuration.mcc;
                    i2 = configuration2.mcc;
                    if (i != i2) {
                        configuration3.mcc = i2;
                    }
                    i3 = configuration.mnc;
                    i4 = configuration2.mnc;
                    if (i3 != i4) {
                        configuration3.mnc = i4;
                    }
                    i5 = Build.VERSION.SDK_INT;
                    od.a(configuration, configuration2, configuration3);
                    i6 = configuration.touchscreen;
                    i7 = configuration2.touchscreen;
                    if (i6 != i7) {
                        configuration3.touchscreen = i7;
                    }
                    i8 = configuration.keyboard;
                    i9 = configuration2.keyboard;
                    if (i8 != i9) {
                        configuration3.keyboard = i9;
                    }
                    i10 = configuration.keyboardHidden;
                    i11 = configuration2.keyboardHidden;
                    if (i10 != i11) {
                        configuration3.keyboardHidden = i11;
                    }
                    i12 = configuration.navigation;
                    i13 = configuration2.navigation;
                    if (i12 != i13) {
                        configuration3.navigation = i13;
                    }
                    i14 = configuration.navigationHidden;
                    i15 = configuration2.navigationHidden;
                    if (i14 != i15) {
                        configuration3.navigationHidden = i15;
                    }
                    i16 = configuration.orientation;
                    i17 = configuration2.orientation;
                    if (i16 != i17) {
                        configuration3.orientation = i17;
                    }
                    i18 = configuration.screenLayout & 15;
                    i19 = configuration2.screenLayout & 15;
                    if (i18 != i19) {
                        configuration3.screenLayout |= i19;
                    }
                    i20 = configuration.screenLayout & 192;
                    i21 = configuration2.screenLayout & 192;
                    if (i20 != i21) {
                        configuration3.screenLayout |= i21;
                    }
                    i22 = configuration.screenLayout & 48;
                    i23 = configuration2.screenLayout & 48;
                    if (i22 != i23) {
                        configuration3.screenLayout |= i23;
                    }
                    i24 = configuration.screenLayout & 768;
                    i25 = configuration2.screenLayout & 768;
                    if (i24 != i25) {
                        configuration3.screenLayout |= i25;
                    }
                    if (i5 >= 26) {
                        if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                            configuration3.colorMode |= configuration2.colorMode & 3;
                        }
                        if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                            configuration3.colorMode |= configuration2.colorMode & 12;
                        }
                    }
                    i26 = configuration.uiMode & 15;
                    i27 = configuration2.uiMode & 15;
                    if (i26 != i27) {
                        configuration3.uiMode |= i27;
                    }
                    i28 = configuration.uiMode & 48;
                    i29 = configuration2.uiMode & 48;
                    if (i28 != i29) {
                        configuration3.uiMode |= i29;
                    }
                    i30 = configuration.screenWidthDp;
                    i31 = configuration2.screenWidthDp;
                    if (i30 != i31) {
                        configuration3.screenWidthDp = i31;
                    }
                    i32 = configuration.screenHeightDp;
                    i33 = configuration2.screenHeightDp;
                    if (i32 != i33) {
                        configuration3.screenHeightDp = i33;
                    }
                    i34 = configuration.smallestScreenWidthDp;
                    i35 = configuration2.smallestScreenWidthDp;
                    if (i34 != i35) {
                        configuration3.smallestScreenWidthDp = i35;
                    }
                    i36 = configuration.densityDpi;
                    i37 = configuration2.densityDpi;
                    if (i36 != i37) {
                        configuration3.densityDpi = i37;
                    }
                }
            } else {
                configuration3 = null;
            }
            Configuration configurationV3 = xd.v(context, iE, j62VarR, configuration3, true);
            oj0Var = new oj0(context, org.clipbox.player.R.style.Theme_AppCompat_Empty);
            oj0Var.a(configurationV3);
            if (context.getTheme() != null) {
                theme = oj0Var.getTheme();
                if (Build.VERSION.SDK_INT >= 29) {
                    pl3.a(theme);
                } else {
                    synchronized (uj5.a) {
                        if (!uj5.c) {
                            Method declaredMethod3 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            uj5.b = declaredMethod3;
                            declaredMethod3.setAccessible(true);
                            uj5.c = true;
                        }
                        method = uj5.b;
                        if (method != null) {
                            method.invoke(theme, null);
                        }
                    }
                }
            }
            context = oj0Var;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        z16 z16VarM = m();
        if (getWindow().hasFeature(0)) {
            if (z16VarM == null || !z16VarM.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // defpackage.xe0, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        z16 z16VarM = m();
        if (keyCode == 82 && z16VarM != null && z16VarM.k(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                        return;
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            return;
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            return;
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                        return;
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                        return;
                    }
                    break;
            }
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.m0);
        printWriter.print(" mResumed=");
        printWriter.print(this.n0);
        printWriter.print(" mStopped=");
        printWriter.print(this.o0);
        if (getApplication() != null) {
            xx3 xx3Var = ((c62) new hn3(b(), c62.c).t(c62.class)).b;
            if (xx3Var.T > 0) {
                printWriter.print(str3);
                printWriter.println("Loaders:");
                if (xx3Var.T > 0) {
                    if (xx3Var.S[0] != null) {
                        throw new ClassCastException();
                    }
                    printWriter.print(str3);
                    printWriter.print("  #");
                    printWriter.print(xx3Var.R[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        ((gd1) this.k0.S).U.v(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        xd xdVar = (xd) l();
        xdVar.y();
        return xdVar.c0.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        xd xdVar = (xd) l();
        if (xdVar.g0 == null) {
            xdVar.C();
            z16 z16Var = xdVar.f0;
            xdVar.g0 = new u44(z16Var != null ? z16Var.e() : xdVar.b0);
        }
        return xdVar.g0;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = hx4.a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        l().c();
    }

    public final jd l() {
        if (this.p0 == null) {
            id idVar = jd.R;
            this.p0 = new xd(this, null, this, this);
        }
        return this.p0;
    }

    public final z16 m() {
        xd xdVar = (xd) l();
        xdVar.C();
        return xdVar.f0;
    }

    public final vd1 n() {
        return ((gd1) this.k0.S).U;
    }

    @Override // defpackage.ye0, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.k0.z();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.ye0, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        xd xdVar = (xd) l();
        if (xdVar.x0 && xdVar.r0) {
            xdVar.C();
            z16 z16Var = xdVar.f0;
            if (z16Var != null) {
                z16Var.h();
            }
        }
        ae aeVarA = ae.a();
        Context context = xdVar.b0;
        synchronized (aeVarA) {
            jl3 jl3Var = aeVarA.a;
            synchronized (jl3Var) {
                h72 h72Var = (h72) jl3Var.b.get(context);
                if (h72Var != null) {
                    h72Var.a();
                }
            }
        }
        xdVar.J0 = new Configuration(xdVar.b0.getResources().getConfiguration());
        xdVar.p(false, false);
    }

    @Override // defpackage.ye0, defpackage.xe0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.l0.d(q22.ON_CREATE);
        ((gd1) this.k0.S).U.j();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((gd1) this.k0.S).U.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        p();
        l().f();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.ye0, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (q(i, menuItem)) {
            return true;
        }
        z16 z16VarM = m();
        if (menuItem.getItemId() != 16908332 || z16VarM == null || (z16VarM.d() & 4) == 0) {
            return false;
        }
        return u();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.n0 = false;
        ((gd1) this.k0.S).U.u(5);
        this.l0.d(q22.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((xd) l()).y();
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        r();
        xd xdVar = (xd) l();
        xdVar.C();
        z16 z16Var = xdVar.f0;
        if (z16Var != null) {
            z16Var.p(true);
        }
    }

    @Override // defpackage.ye0, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.k0.z();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        qk5 qk5Var = this.k0;
        qk5Var.z();
        super.onResume();
        this.n0 = true;
        ((gd1) qk5Var.S).U.y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        s();
        ((xd) l()).p(true, false);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.k0.z();
    }

    @Override // android.app.Activity
    public void onStop() {
        t();
        xd xdVar = (xd) l();
        xdVar.C();
        z16 z16Var = xdVar.f0;
        if (z16Var != null) {
            z16Var.p(false);
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        l().n(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        z16 z16VarM = m();
        if (getWindow().hasFeature(0)) {
            if (z16VarM == null || !z16VarM.l()) {
                super.openOptionsMenu();
            }
        }
    }

    public final void p() {
        super.onDestroy();
        ((gd1) this.k0.S).U.l();
        this.l0.d(q22.ON_DESTROY);
    }

    public final boolean q(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((gd1) this.k0.S).U.i();
        }
        return false;
    }

    public final void r() {
        super.onPostResume();
        this.l0.d(q22.ON_RESUME);
        vd1 vd1Var = ((gd1) this.k0.S).U;
        vd1Var.F = false;
        vd1Var.G = false;
        vd1Var.M.g = false;
        vd1Var.u(7);
    }

    public final void s() {
        qk5 qk5Var = this.k0;
        qk5Var.z();
        gd1 gd1Var = (gd1) qk5Var.S;
        super.onStart();
        this.o0 = false;
        if (!this.m0) {
            this.m0 = true;
            vd1 vd1Var = gd1Var.U;
            vd1Var.F = false;
            vd1Var.G = false;
            vd1Var.M.g = false;
            vd1Var.u(4);
        }
        gd1Var.U.y(true);
        this.l0.d(q22.ON_START);
        vd1 vd1Var2 = gd1Var.U;
        vd1Var2.F = false;
        vd1Var2.G = false;
        vd1Var2.M.g = false;
        vd1Var2.u(5);
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        j();
        l().k(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((xd) l()).L0 = i;
    }

    public final void t() {
        vd1 vd1VarN;
        super.onStop();
        this.o0 = true;
        do {
            vd1VarN = n();
            r22 r22Var = r22.R;
        } while (o(vd1VarN));
        vd1 vd1Var = ((gd1) this.k0.S).U;
        vd1Var.G = true;
        vd1Var.M.g = true;
        vd1Var.u(4);
        this.l0.d(q22.ON_STOP);
    }

    public boolean u() {
        Intent intentA = q06.a(this);
        if (intentA == null) {
            return false;
        }
        if (!shouldUpRecreateTask(intentA)) {
            navigateUpTo(intentA);
            return true;
        }
        ArrayList arrayList = new ArrayList();
        Intent intentA2 = q06.a(this);
        if (intentA2 == null) {
            intentA2 = q06.a(this);
        }
        if (intentA2 != null) {
            ComponentName component = intentA2.getComponent();
            if (component == null) {
                component = intentA2.resolveActivity(getPackageManager());
            }
            int size = arrayList.size();
            try {
                Intent intentB = q06.b(this, component);
                while (intentB != null) {
                    arrayList.add(size, intentB);
                    intentB = q06.b(this, intentB.getComponent());
                }
                arrayList.add(intentA2);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e);
            }
        }
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        startActivities(intentArr, null);
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public final void v(Toolbar toolbar) {
        xd xdVar = (xd) l();
        if (xdVar.a0 instanceof Activity) {
            xdVar.C();
            z16 z16Var = xdVar.f0;
            if (z16Var instanceof x45) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            xdVar.g0 = null;
            if (z16Var != null) {
                z16Var.i();
            }
            xdVar.f0 = null;
            Object obj = xdVar.a0;
            ji4 ji4Var = new ji4(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : xdVar.h0, xdVar.d0);
            xdVar.f0 = ji4Var;
            xdVar.d0.S = ji4Var.c;
            toolbar.setBackInvokedCallbackEnabled(true);
            xdVar.c();
        }
    }

    @Override // defpackage.ye0, android.app.Activity
    public void setContentView(View view) {
        j();
        l().l(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        j();
        l().m(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((gd1) this.k0.S).U.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }
}
