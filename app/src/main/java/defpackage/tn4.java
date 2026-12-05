package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tn4 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Drawable b;
    public final /* synthetic */ View.OnFocusChangeListener c;

    public /* synthetic */ tn4(Drawable drawable, View.OnFocusChangeListener onFocusChangeListener, int i) {
        this.a = i;
        this.b = drawable;
        this.c = onFocusChangeListener;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        switch (this.a) {
            case 0:
                Drawable drawable = this.b;
                xv1.f(drawable, "$outline");
                if (!z) {
                    drawable = null;
                }
                view.setForeground(drawable);
                View.OnFocusChangeListener onFocusChangeListener = this.c;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(view, z);
                }
                break;
            default:
                Drawable drawable2 = this.b;
                xv1.f(drawable2, "$outline");
                if (!z) {
                    drawable2 = null;
                }
                view.setForeground(drawable2);
                View.OnFocusChangeListener onFocusChangeListener2 = this.c;
                if (onFocusChangeListener2 != null) {
                    onFocusChangeListener2.onFocusChange(view, z);
                }
                break;
        }
    }
}
