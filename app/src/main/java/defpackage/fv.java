package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fv extends zd {
    public BottomSheetBehavior W;
    public FrameLayout X;
    public CoordinatorLayout Y;
    public FrameLayout Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public ev d0;
    public final boolean e0;
    public l65 f0;
    public final dv g0;

    public fv(Context context) {
        TypedValue typedValue = new TypedValue();
        super(context, context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog);
        this.a0 = true;
        this.b0 = true;
        this.g0 = new dv(this);
        d().h(1);
        this.e0 = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
        this.e0 = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        h();
        super.cancel();
    }

    public final void g() {
        if (this.X == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.X = frameLayout;
            this.Y = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.X.findViewById(R.id.design_bottom_sheet);
            this.Z = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorB = BottomSheetBehavior.B(frameLayout2);
            this.W = bottomSheetBehaviorB;
            ArrayList arrayList = bottomSheetBehaviorB.N0;
            dv dvVar = this.g0;
            if (!arrayList.contains(dvVar)) {
                arrayList.add(dvVar);
            }
            this.W.I(this.a0);
            this.f0 = new l65(this.W, this.Z);
        }
    }

    public final BottomSheetBehavior h() {
        if (this.W == null) {
            g();
        }
        return this.W;
    }

    public final FrameLayout i(View view, int i, ViewGroup.LayoutParams layoutParams) {
        g();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.X.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.e0) {
            FrameLayout frameLayout = this.Z;
            m35 m35Var = new m35(this, 12);
            WeakHashMap weakHashMap = zz4.a;
            nz4.u(frameLayout, m35Var);
        }
        this.Z.removeAllViews();
        if (layoutParams == null) {
            this.Z.addView(view);
        } else {
            this.Z.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new w3(this, 2));
        zz4.m(this.Z, new zs(this, 1));
        this.Z.setOnTouchListener(new bt(1));
        return this.X;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.e0 && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.Y;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            c41.n(window, !z);
            ev evVar = this.d0;
            if (evVar != null) {
                evVar.e(window);
            }
        }
        l65 l65Var = this.f0;
        if (l65Var == null) {
            return;
        }
        View view = (View) l65Var.U;
        h92 h92Var = (h92) l65Var.S;
        if (this.a0) {
            if (h92Var != null) {
                h92Var.b((g92) l65Var.T, view, false);
            }
        } else if (h92Var != null) {
            h92Var.c(view);
        }
    }

    @Override // defpackage.zd, defpackage.af0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        h92 h92Var;
        ev evVar = this.d0;
        if (evVar != null) {
            evVar.e(null);
        }
        l65 l65Var = this.f0;
        if (l65Var == null || (h92Var = (h92) l65Var.S) == null) {
            return;
        }
        h92Var.c((View) l65Var.U);
    }

    @Override // defpackage.af0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.W;
        if (bottomSheetBehavior == null || bottomSheetBehavior.C0 != 5) {
            return;
        }
        bottomSheetBehavior.K(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        l65 l65Var;
        super.setCancelable(z);
        if (this.a0 != z) {
            this.a0 = z;
            BottomSheetBehavior bottomSheetBehavior = this.W;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.I(z);
            }
            if (getWindow() == null || (l65Var = this.f0) == null) {
                return;
            }
            View view = (View) l65Var.U;
            h92 h92Var = (h92) l65Var.S;
            if (this.a0) {
                if (h92Var != null) {
                    h92Var.b((g92) l65Var.T, view, false);
                }
            } else if (h92Var != null) {
                h92Var.c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.a0) {
            this.a0 = true;
        }
        this.b0 = z;
        this.c0 = true;
    }

    @Override // defpackage.zd, defpackage.af0, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(i(null, i, null));
    }

    @Override // defpackage.zd, defpackage.af0, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(i(view, 0, null));
    }

    @Override // defpackage.zd, defpackage.af0, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(i(view, 0, layoutParams));
    }
}
