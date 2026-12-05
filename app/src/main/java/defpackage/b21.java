package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b21 extends ha6 {
    public final a21 a;

    public b21(TextView textView) {
        this.a = new a21(textView);
    }

    @Override // defpackage.ha6
    public final InputFilter[] b(InputFilter[] inputFilterArr) {
        return !(n11.k != null) ? inputFilterArr : this.a.b(inputFilterArr);
    }

    @Override // defpackage.ha6
    public final boolean c() {
        return this.a.c;
    }

    @Override // defpackage.ha6
    public final void f(boolean z) {
        if (n11.k != null) {
            this.a.f(z);
        }
    }

    @Override // defpackage.ha6
    public final void g(boolean z) {
        a21 a21Var = this.a;
        if (n11.k != null) {
            a21Var.g(z);
        } else {
            a21Var.c = z;
        }
    }

    @Override // defpackage.ha6
    public final TransformationMethod j(TransformationMethod transformationMethod) {
        return !(n11.k != null) ? transformationMethod : this.a.j(transformationMethod);
    }
}
