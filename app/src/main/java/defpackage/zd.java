package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zd extends af0 implements bd {
    public xd U;
    public final yd V;

    /* JADX WARN: Type inference failed for: r2v2, types: [yd] */
    public zd(Context context, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(context, i2);
        this.V = new k02() { // from class: yd
            @Override // defpackage.k02
            public final boolean d(KeyEvent keyEvent) {
                return this.R.f(keyEvent);
            }
        };
        jd jdVarD = d();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((xd) jdVarD).L0 = i;
        jdVarD.e();
    }

    @Override // defpackage.af0, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        xd xdVar = (xd) d();
        xdVar.y();
        ((ViewGroup) xdVar.s0.findViewById(android.R.id.content)).addView(view, layoutParams);
        xdVar.d0.a(xdVar.c0.getCallback());
    }

    public final jd d() {
        if (this.U == null) {
            id idVar = jd.R;
            this.U = new xd(getContext(), getWindow(), this, this);
        }
        return this.U;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        d().f();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return rh5.b(this.V, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean f(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        xd xdVar = (xd) d();
        xdVar.y();
        return xdVar.c0.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        d().c();
    }

    @Override // defpackage.af0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        xd xdVar = (xd) d();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(xdVar.b0);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(xdVar);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        super.onCreate(bundle);
        d().e();
    }

    @Override // defpackage.af0, android.app.Dialog
    public final void onStop() {
        super.onStop();
        xd xdVar = (xd) d();
        xdVar.C();
        z16 z16Var = xdVar.f0;
        if (z16Var != null) {
            z16Var.p(false);
        }
    }

    @Override // defpackage.af0, android.app.Dialog
    public void setContentView(int i) {
        b();
        d().k(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().n(charSequence);
    }

    @Override // defpackage.af0, android.app.Dialog
    public void setContentView(View view) {
        b();
        d().l(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        d().n(getContext().getString(i));
    }

    @Override // defpackage.af0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        d().m(view, layoutParams);
    }
}
