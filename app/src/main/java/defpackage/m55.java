package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class m55 extends l55 {
    public m55(r55 r55Var, WindowInsets windowInsets) {
        super(r55Var, windowInsets);
    }

    @Override // defpackage.p55
    public r55 a() {
        return r55.h(null, this.c.consumeDisplayCutout());
    }

    @Override // defpackage.p55
    public lw0 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new lw0(displayCutout);
    }

    @Override // defpackage.k55, defpackage.p55
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m55)) {
            return false;
        }
        m55 m55Var = (m55) obj;
        return Objects.equals(this.c, m55Var.c) && Objects.equals(this.g, m55Var.g);
    }

    @Override // defpackage.p55
    public int hashCode() {
        return this.c.hashCode();
    }
}
