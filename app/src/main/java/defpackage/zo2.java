package defpackage;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zo2 implements h84 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public zo2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.g84
    public final void a(k84 k84Var) {
        xv1.f(k84Var, "tab");
        View view = k84Var.f;
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView != null) {
            textView.setTextColor(this.b);
        }
    }

    @Override // defpackage.g84
    public final void b(k84 k84Var) {
        xv1.f(k84Var, "tab");
    }

    @Override // defpackage.g84
    public final void c(k84 k84Var) {
        xv1.f(k84Var, "tab");
        View view = k84Var.f;
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView != null) {
            textView.setTextColor(this.a);
        }
    }
}
