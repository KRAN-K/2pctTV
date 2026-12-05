package defpackage;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ji4 extends z16 {
    public final li4 a;
    public final Window.Callback b;
    public final ze1 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ii4 h = new ii4(this, 0);

    public ji4(Toolbar toolbar, CharSequence charSequence, rd rdVar) {
        yb4 yb4Var = new yb4(this, 1);
        li4 li4Var = new li4(toolbar, false);
        this.a = li4Var;
        rdVar.getClass();
        this.b = rdVar;
        li4Var.k = rdVar;
        toolbar.setOnMenuItemClickListener(yb4Var);
        if (!li4Var.g) {
            li4Var.h = charSequence;
            if ((li4Var.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (li4Var.g) {
                    zz4.n(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.c = new ze1(this, 26);
    }

    @Override // defpackage.z16
    public final boolean a() {
        k4 k4Var;
        ActionMenuView actionMenuView = this.a.a.R;
        return (actionMenuView == null || (k4Var = actionMenuView.n0) == null || !k4Var.f()) ? false : true;
    }

    @Override // defpackage.z16
    public final boolean b() {
        dk2 dk2Var;
        ei4 ei4Var = this.a.a.G0;
        if (ei4Var == null || (dk2Var = ei4Var.S) == null) {
            return false;
        }
        if (ei4Var == null) {
            dk2Var = null;
        }
        if (dk2Var == null) {
            return true;
        }
        dk2Var.collapseActionView();
        return true;
    }

    @Override // defpackage.z16
    public final void c(boolean z) {
        if (z == this.f) {
            return;
        }
        this.f = z;
        ArrayList arrayList = this.g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.z16
    public final int d() {
        return this.a.b;
    }

    @Override // defpackage.z16
    public final Context e() {
        return this.a.a.getContext();
    }

    @Override // defpackage.z16
    public final boolean f() {
        li4 li4Var = this.a;
        Toolbar toolbar = li4Var.a;
        ii4 ii4Var = this.h;
        toolbar.removeCallbacks(ii4Var);
        Toolbar toolbar2 = li4Var.a;
        WeakHashMap weakHashMap = zz4.a;
        toolbar2.postOnAnimation(ii4Var);
        return true;
    }

    @Override // defpackage.z16
    public final void i() {
        this.a.a.removeCallbacks(this.h);
    }

    @Override // defpackage.z16
    public final boolean j(int i, KeyEvent keyEvent) {
        Menu menuS = s();
        if (menuS == null) {
            return false;
        }
        menuS.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuS.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.z16
    public final boolean k(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            l();
        }
        return true;
    }

    @Override // defpackage.z16
    public final boolean l() {
        return this.a.a.v();
    }

    @Override // defpackage.z16
    public final void n(boolean z) {
        li4 li4Var = this.a;
        li4Var.a((li4Var.b & (-5)) | 4);
    }

    @Override // defpackage.z16
    public final void o() {
        li4 li4Var = this.a;
        li4Var.a(li4Var.b & (-9));
    }

    @Override // defpackage.z16
    public final void q(CharSequence charSequence) {
        li4 li4Var = this.a;
        if (li4Var.g) {
            return;
        }
        Toolbar toolbar = li4Var.a;
        li4Var.h = charSequence;
        if ((li4Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (li4Var.g) {
                zz4.n(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final Menu s() {
        boolean z = this.e;
        li4 li4Var = this.a;
        if (!z) {
            ka kaVar = new ka(this);
            f34 f34Var = new f34(this, 4);
            Toolbar toolbar = li4Var.a;
            toolbar.H0 = kaVar;
            toolbar.I0 = f34Var;
            ActionMenuView actionMenuView = toolbar.R;
            if (actionMenuView != null) {
                actionMenuView.o0 = kaVar;
                actionMenuView.p0 = f34Var;
            }
            this.e = true;
        }
        return li4Var.a.getMenu();
    }

    @Override // defpackage.z16
    public final void h() {
    }

    @Override // defpackage.z16
    public final void m(boolean z) {
    }

    @Override // defpackage.z16
    public final void p(boolean z) {
    }
}
