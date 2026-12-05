package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vn4 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ View.OnFocusChangeListener b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vn4(View.OnFocusChangeListener onFocusChangeListener, bf1 bf1Var, EditText editText) {
        this.b = onFocusChangeListener;
        this.c = bf1Var;
        this.d = editText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        switch (this.a) {
            case 0:
                View view2 = (View) this.c;
                Drawable drawable = (Drawable) this.d;
                xv1.f(view2, "$host");
                xv1.f(drawable, "$outline");
                if (!z) {
                    drawable = null;
                }
                view2.setForeground(drawable);
                View.OnFocusChangeListener onFocusChangeListener = this.b;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(view, z);
                }
                break;
            default:
                bf1 bf1Var = (bf1) this.c;
                EditText editText = (EditText) this.d;
                xv1.f(bf1Var, "$next");
                xv1.f(editText, "$field");
                View.OnFocusChangeListener onFocusChangeListener2 = this.b;
                if (onFocusChangeListener2 != null) {
                    onFocusChangeListener2.onFocusChange(view, z);
                }
                if (z) {
                    editText.setImeOptions((bf1Var.invoke() != null ? 5 : 6) | (editText.getImeOptions() & (-256)));
                }
                break;
        }
    }

    public /* synthetic */ vn4(View view, Drawable drawable, View.OnFocusChangeListener onFocusChangeListener) {
        this.c = view;
        this.d = drawable;
        this.b = onFocusChangeListener;
    }
}
