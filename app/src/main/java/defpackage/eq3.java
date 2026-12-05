package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eq3 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ NestedScrollView R;
    public final /* synthetic */ View S;

    public /* synthetic */ eq3(View view, NestedScrollView nestedScrollView) {
        this.R = nestedScrollView;
        this.S = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        e66.b(this.S, this.R);
    }
}
