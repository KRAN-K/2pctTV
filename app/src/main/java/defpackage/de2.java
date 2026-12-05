package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class de2 extends dv0 {
    public final boolean Z0 = false;
    public zd a1;
    public jf2 b1;

    public de2() {
        this.P0 = true;
        Dialog dialog = this.U0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // defpackage.dv0
    public final Dialog J() {
        if (this.Z0) {
            we2 we2Var = new we2(h());
            this.a1 = we2Var;
            K();
            we2Var.h(this.b1);
        } else {
            ce2 ce2Var = new ce2(h());
            this.a1 = ce2Var;
            K();
            ce2Var.i(this.b1);
        }
        return this.a1;
    }

    public final void K() {
        if (this.b1 == null) {
            Bundle bundle = this.W;
            if (bundle != null) {
                this.b1 = jf2.b(bundle.getBundle("selector"));
            }
            if (this.b1 == null) {
                this.b1 = jf2.c;
            }
        }
    }

    @Override // defpackage.ed1, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.t0 = true;
        zd zdVar = this.a1;
        if (zdVar == null) {
            return;
        }
        if (!this.Z0) {
            ce2 ce2Var = (ce2) zdVar;
            ce2Var.getWindow().setLayout(ik5.a(ce2Var.getContext()), -2);
        } else {
            we2 we2Var = (we2) zdVar;
            Context context = we2Var.Y;
            we2Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : ik5.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
