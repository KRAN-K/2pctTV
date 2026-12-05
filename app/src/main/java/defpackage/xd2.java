package defpackage;

import android.view.KeyEvent;
import android.widget.SeekBar;
import androidx.mediarouter.app.d;
import androidx.mediarouter.app.e;
import java.util.Collections;
import org.clipbox.player.ui.ClipBoxCastButton;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xd2 extends kf2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ xd2(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // defpackage.kf2
    public void a() {
        switch (this.a) {
            case 0:
                ((ClipBoxCastButton) this.b).b();
                break;
        }
    }

    @Override // defpackage.kf2
    public void b() {
        switch (this.a) {
            case 0:
                ((ClipBoxCastButton) this.b).b();
                break;
        }
    }

    @Override // defpackage.kf2
    public void c() {
        switch (this.a) {
            case 0:
                ((ClipBoxCastButton) this.b).b();
                break;
        }
    }

    @Override // defpackage.kf2
    public void d(tf2 tf2Var) {
        switch (this.a) {
            case 0:
                ((ClipBoxCastButton) this.b).b();
                break;
            case 1:
                ((ce2) this.b).h();
                break;
            case 3:
                ((we2) this.b).g();
                break;
            case 4:
                ((df2) this.b).n();
                break;
        }
    }

    @Override // defpackage.kf2
    public final void e(tf2 tf2Var) {
        qd1 qd1VarB;
        ef2 ef2Var;
        switch (this.a) {
            case 0:
                ((ClipBoxCastButton) this.b).b();
                break;
            case 1:
                ((ce2) this.b).h();
                break;
            case 2:
                ((d) this.b).r(true);
                break;
            case 3:
                ((we2) this.b).g();
                break;
            default:
                df2 df2Var = (df2) this.b;
                if (tf2Var == df2Var.Z && tf2.a() != null) {
                    sf2 sf2Var = tf2Var.a;
                    sf2Var.getClass();
                    vf2.b();
                    for (tf2 tf2Var2 : Collections.unmodifiableList(sf2Var.b)) {
                        if (!Collections.unmodifiableList(df2Var.Z.u).contains(tf2Var2) && (qd1VarB = df2Var.Z.b(tf2Var2)) != null && (ef2Var = (ef2) qd1VarB.S) != null && ef2Var.d && !df2Var.b0.contains(tf2Var2)) {
                            df2Var.o();
                            df2Var.m();
                            break;
                        }
                    }
                }
                df2Var.n();
                break;
        }
    }

    @Override // defpackage.kf2
    public void f(tf2 tf2Var) {
        switch (this.a) {
            case 0:
                ((ClipBoxCastButton) this.b).b();
                break;
            case 1:
                ((ce2) this.b).h();
                break;
            case 3:
                ((we2) this.b).g();
                break;
            case 4:
                ((df2) this.b).n();
                break;
        }
    }

    @Override // defpackage.kf2
    public void g(tf2 tf2Var) {
        switch (this.a) {
            case 0:
                ((ClipBoxCastButton) this.b).b();
                break;
            case 1:
                ((ce2) this.b).dismiss();
                break;
            case 3:
                ((we2) this.b).dismiss();
                break;
            case 4:
                df2 df2Var = (df2) this.b;
                df2Var.Z = tf2Var;
                df2Var.o();
                df2Var.m();
                break;
        }
    }

    @Override // defpackage.kf2
    public void i() {
        switch (this.a) {
            case 0:
                ((ClipBoxCastButton) this.b).b();
                break;
            case 2:
                ((d) this.b).r(false);
                break;
            case 4:
                ((df2) this.b).n();
                break;
        }
    }

    @Override // defpackage.kf2
    public void k(tf2 tf2Var) {
        e eVar;
        int i = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i) {
            case 2:
                d dVar = (d) callback;
                SeekBar seekBar = (SeekBar) dVar.I0.get(tf2Var);
                int i2 = tf2Var.o;
                int i3 = d.g1;
                if (seekBar != null && dVar.D0 != tf2Var) {
                    seekBar.setProgress(i2);
                    break;
                }
                break;
            case 4:
                int i4 = df2.K0;
                df2 df2Var = (df2) callback;
                if (df2Var.n0 != tf2Var && (eVar = (e) df2Var.m0.get(tf2Var.c)) != null) {
                    int i5 = eVar.a.o;
                    eVar.b(i5 == 0);
                    eVar.c.setProgress(i5);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.kf2
    public void l(bg2 bg2Var) {
        switch (this.a) {
            case 0:
                boolean z = bg2Var != null ? bg2Var.d.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
                ClipBoxCastButton clipBoxCastButton = (ClipBoxCastButton) this.b;
                if (clipBoxCastButton.W != z) {
                    clipBoxCastButton.W = z;
                    clipBoxCastButton.refreshDrawableState();
                }
                break;
        }
    }
}
