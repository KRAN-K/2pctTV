package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
import androidx.mediarouter.app.d;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class me2 extends dv0 {
    public final boolean Z0 = false;
    public zd a1;
    public jf2 b1;

    public me2() {
        this.P0 = true;
        Dialog dialog = this.U0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // defpackage.dv0, defpackage.ed1
    public final void A() {
        super.A();
        zd zdVar = this.a1;
        if (zdVar == null || this.Z0) {
            return;
        }
        ((d) zdVar).k(false);
    }

    @Override // defpackage.dv0
    public final Dialog J() {
        if (this.Z0) {
            df2 df2Var = new df2(h());
            this.a1 = df2Var;
            df2Var.j(this.b1);
        } else {
            this.a1 = new d(h());
        }
        return this.a1;
    }

    @Override // defpackage.ed1, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.t0 = true;
        zd zdVar = this.a1;
        if (zdVar != null) {
            if (this.Z0) {
                ((df2) zdVar).k();
            } else {
                ((d) zdVar).t();
            }
        }
    }
}
