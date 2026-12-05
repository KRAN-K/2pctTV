package defpackage;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t60 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ MaterialToolbar R;
    public final /* synthetic */ RecyclerView S;
    public final /* synthetic */ z60 T;

    public t60(MaterialToolbar materialToolbar, RecyclerView recyclerView, z60 z60Var) {
        this.R = materialToolbar;
        this.S = recyclerView;
        this.T = z60Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (this.R.getBottom() <= 0) {
            return true;
        }
        this.S.getViewTreeObserver().removeOnPreDrawListener(this);
        this.T.invoke();
        return true;
    }
}
