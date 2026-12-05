package defpackage;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ev extends av {
    public final Boolean a;
    public final r55 b;
    public Window c;
    public boolean d;

    public ev(View view, r55 r55Var) {
        ColorStateList colorStateListG;
        this.b = r55Var;
        da2 da2Var = BottomSheetBehavior.B(view).Z;
        if (da2Var != null) {
            colorStateListG = da2Var.R.c;
        } else {
            WeakHashMap weakHashMap = zz4.a;
            colorStateListG = nz4.g(view);
        }
        if (colorStateListG != null) {
            this.a = Boolean.valueOf(sj5.e(colorStateListG.getDefaultColor()));
            return;
        }
        ColorStateList colorStateListA = n96.a(view.getBackground());
        Integer numValueOf = colorStateListA != null ? Integer.valueOf(colorStateListA.getDefaultColor()) : null;
        if (numValueOf != null) {
            this.a = Boolean.valueOf(sj5.e(numValueOf.intValue()));
        } else {
            this.a = null;
        }
    }

    @Override // defpackage.av
    public final void a(View view) {
        d(view);
    }

    @Override // defpackage.av
    public final void b(View view) {
        d(view);
    }

    @Override // defpackage.av
    public final void c(int i, View view) {
        d(view);
    }

    public final void d(View view) {
        s55 t55Var;
        s55 t55Var2;
        int top = view.getTop();
        r55 r55Var = this.b;
        if (top < r55Var.d()) {
            Window window = this.c;
            if (window != null) {
                Boolean bool = this.a;
                boolean zBooleanValue = bool == null ? this.d : bool.booleanValue();
                b11 b11Var = new b11(window.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    t55Var2 = new s55(window.getInsetsController(), b11Var);
                    t55Var2.b = window;
                } else {
                    t55Var2 = i >= 26 ? new t55(window, b11Var) : new s55(window, b11Var);
                }
                t55Var2.h(zBooleanValue);
            }
            view.setPadding(view.getPaddingLeft(), r55Var.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.c;
            if (window2 != null) {
                boolean z = this.d;
                b11 b11Var2 = new b11(window2.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    t55Var = new s55(window2.getInsetsController(), b11Var2);
                    t55Var.b = window2;
                } else {
                    t55Var = i2 >= 26 ? new t55(window2, b11Var2) : new s55(window2, b11Var2);
                }
                t55Var.h(z);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    public final void e(Window window) {
        s55 t55Var;
        if (this.c == window) {
            return;
        }
        this.c = window;
        if (window != null) {
            b11 b11Var = new b11(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                t55Var = new s55(window.getInsetsController(), b11Var);
                t55Var.b = window;
            } else {
                t55Var = i >= 26 ? new t55(window, b11Var) : new s55(window, b11Var);
            }
            switch (t55Var.a) {
                case 0:
                    boolean z = (t55Var.b.getDecorView().getSystemUiVisibility() & 8192) != 0;
                    this.d = z;
                default:
                    ((WindowInsetsController) t55Var.c).setSystemBarsAppearance(0, 0);
                    if ((((WindowInsetsController) t55Var.c).getSystemBarsAppearance() & 8) != 0) {
                    }
                    this.d = z;
            }
            this.d = z;
        }
    }
}
