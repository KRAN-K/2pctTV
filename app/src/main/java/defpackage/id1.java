package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class id1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public id1(jd1 jd1Var, ce1 ce1Var) {
        this.T = jd1Var;
        this.S = ce1Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.R) {
            case 0:
                ce1 ce1Var = (ce1) this.S;
                ed1 ed1Var = ce1Var.c;
                ce1Var.k();
                es0.f((ViewGroup) ed1Var.v0.getParent(), ((jd1) this.T).R.E()).e();
                break;
            default:
                xv1.f(view, "v");
                TextView textView = (TextView) this.S;
                k93 k93Var = (k93) this.T;
                textView.removeCallbacks(k93Var);
                textView.post(k93Var);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.R) {
            case 0:
                break;
            default:
                xv1.f(view, "v");
                ((TextView) this.S).removeCallbacks((k93) this.T);
                break;
        }
    }

    public id1(TextView textView, k93 k93Var) {
        this.S = textView;
        this.T = k93Var;
    }

    private final void a(View view) {
    }
}
