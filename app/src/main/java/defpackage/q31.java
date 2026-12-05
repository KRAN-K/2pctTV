package defpackage;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q31 {
    public final /* synthetic */ r31 a;

    public q31(r31 r31Var) {
        this.a = r31Var;
    }

    public final void a(TextInputLayout textInputLayout) {
        r31 r31Var = this.a;
        p31 p31Var = r31Var.p0;
        if (r31Var.m0 == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = r31Var.m0;
        if (editText != null) {
            editText.removeTextChangedListener(p31Var);
            if (r31Var.m0.getOnFocusChangeListener() == r31Var.b().e()) {
                r31Var.m0.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        r31Var.m0 = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(p31Var);
        }
        r31Var.b().l(r31Var.m0);
        r31Var.j(r31Var.b());
    }
}
