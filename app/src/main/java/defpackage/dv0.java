package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class dv0 extends ed1 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public final av0 L0;
    public final bv0 M0;
    public int N0;
    public int O0;
    public boolean P0;
    public boolean Q0;
    public int R0;
    public boolean S0;
    public final hn3 T0;
    public Dialog U0;
    public boolean V0;
    public boolean W0;
    public boolean X0;
    public boolean Y0;

    public dv0() {
        new s4(this, 6);
        this.L0 = new av0(this, 0);
        this.M0 = new bv0(this);
        this.N0 = 0;
        this.O0 = 0;
        this.P0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.T0 = new hn3(this, 28);
        this.Y0 = false;
    }

    @Override // defpackage.ed1
    public void A() {
        this.t0 = true;
        Dialog dialog = this.U0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.ed1
    public final void B(Bundle bundle) {
        Bundle bundle2;
        this.t0 = true;
        if (this.U0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.U0.onRestoreInstanceState(bundle2);
    }

    @Override // defpackage.ed1
    public final void C(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.C(layoutInflater, viewGroup, bundle);
        if (this.v0 != null || this.U0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.U0.onRestoreInstanceState(bundle2);
    }

    public Dialog J() {
        if (ud1.F(3)) {
            toString();
        }
        return new af0(F(), this.O0);
    }

    @Override // defpackage.ed1
    public final ac6 d() {
        return new cv0(this, new cd1(this));
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.V0) {
            return;
        }
        if (ud1.F(3)) {
            toString();
        }
        if (this.W0) {
            return;
        }
        this.W0 = true;
        this.X0 = false;
        Dialog dialog = this.U0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.U0.dismiss();
        }
        this.V0 = true;
        if (this.R0 >= 0) {
            ud1 ud1VarJ = j();
            int i = this.R0;
            if (i < 0) {
                throw new IllegalArgumentException(cd2.l(i, "Bad id: "));
            }
            ud1VarJ.w(new td1(ud1VarJ, i), true);
            this.R0 = -1;
            return;
        }
        ln lnVar = new ln(j());
        lnVar.q = true;
        ud1 ud1Var = this.i0;
        if (ud1Var == null || ud1Var == lnVar.r) {
            lnVar.b(new fe1(3, this));
            lnVar.d(true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    @Override // defpackage.ed1
    public final void p() {
        this.t0 = true;
    }

    @Override // defpackage.ed1
    public final void r(Context context) {
        super.r(context);
        this.F0.d(this.T0);
        if (this.X0) {
            return;
        }
        this.W0 = false;
    }

    @Override // defpackage.ed1
    public void s(Bundle bundle) {
        super.s(bundle);
        new Handler();
        this.Q0 = this.n0 == 0;
        if (bundle != null) {
            this.N0 = bundle.getInt("android:style", 0);
            this.O0 = bundle.getInt("android:theme", 0);
            this.P0 = bundle.getBoolean("android:cancelable", true);
            this.Q0 = bundle.getBoolean("android:showsDialog", this.Q0);
            this.R0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // defpackage.ed1
    public final void v() {
        this.t0 = true;
        Dialog dialog = this.U0;
        if (dialog != null) {
            this.V0 = true;
            dialog.setOnDismissListener(null);
            this.U0.dismiss();
            if (!this.W0) {
                onDismiss(this.U0);
            }
            this.U0 = null;
            this.Y0 = false;
        }
    }

    @Override // defpackage.ed1
    public final void w() {
        this.t0 = true;
        if (!this.X0 && !this.W0) {
            this.W0 = true;
        }
        this.F0.g(this.T0);
    }

    @Override // defpackage.ed1
    public final LayoutInflater x(Bundle bundle) {
        LayoutInflater layoutInflaterX = super.x(bundle);
        boolean z = this.Q0;
        if (z && !this.S0) {
            if (z && !this.Y0) {
                try {
                    this.S0 = true;
                    Dialog dialogJ = J();
                    this.U0 = dialogJ;
                    if (this.Q0) {
                        int i = this.N0;
                        if (i == 1 || i == 2) {
                            dialogJ.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogJ.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogJ.requestWindowFeature(1);
                        }
                        Context contextH = h();
                        if (contextH != null) {
                            this.U0.setOwnerActivity((Activity) contextH);
                        }
                        this.U0.setCancelable(this.P0);
                        this.U0.setOnCancelListener(this.L0);
                        this.U0.setOnDismissListener(this.M0);
                        this.Y0 = true;
                    } else {
                        this.U0 = null;
                    }
                    this.S0 = false;
                } catch (Throwable th) {
                    this.S0 = false;
                    throw th;
                }
            }
            if (ud1.F(2)) {
                toString();
            }
            Dialog dialog = this.U0;
            if (dialog != null) {
                return layoutInflaterX.cloneInContext(dialog.getContext());
            }
        } else if (ud1.F(2)) {
            toString();
        }
        return layoutInflaterX;
    }

    @Override // defpackage.ed1
    public void y(Bundle bundle) {
        Dialog dialog = this.U0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.N0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.O0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.P0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.Q0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.R0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.ed1
    public void z() {
        this.t0 = true;
        Dialog dialog = this.U0;
        if (dialog != null) {
            this.V0 = false;
            dialog.show();
            View decorView = this.U0.getWindow().getDecorView();
            xv1.f(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
