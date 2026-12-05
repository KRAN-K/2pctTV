package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wn4 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int R;

    public /* synthetic */ wn4(int i) {
        this.R = i;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.R) {
            case 0:
                xv1.f(view, "v");
                boolean z = xn4.a;
                xn4.y(view);
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = zz4.a;
                lz4.c(view);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.R) {
            case 0:
                xv1.f(view, "v");
                break;
        }
    }

    private final void a(View view) {
    }
}
