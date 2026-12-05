package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sx2 extends s31 {
    public final int e;
    public EditText f;
    public final i g;

    public sx2(r31 r31Var, int i) {
        super(r31Var);
        this.e = R.drawable.design_password_eye;
        this.g = new i(this, 15);
        if (i != 0) {
            this.e = i;
        }
    }

    @Override // defpackage.s31
    public final void b() {
        p();
    }

    @Override // defpackage.s31
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // defpackage.s31
    public final int d() {
        return this.e;
    }

    @Override // defpackage.s31
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // defpackage.s31
    public final boolean j() {
        return true;
    }

    @Override // defpackage.s31
    public final boolean k() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // defpackage.s31
    public final void l(EditText editText) {
        this.f = editText;
        p();
    }

    @Override // defpackage.s31
    public final void q() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // defpackage.s31
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
