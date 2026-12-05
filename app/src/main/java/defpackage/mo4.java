package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import android.widget.ImageView;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvHomeActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mo4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvHomeActivity S;

    public /* synthetic */ mo4(TvHomeActivity tvHomeActivity, int i) {
        this.R = i;
        this.S = tvHomeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        View viewFindViewById;
        Drawable background;
        int i = this.R;
        TvHomeActivity tvHomeActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvHomeActivity.V0;
                xv1.f(tvHomeActivity, "this$0");
                VerticalGridView verticalGridView = tvHomeActivity.r0;
                if (verticalGridView == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                g gVarI = verticalGridView.I(1);
                if (gVarI == null || (view = gVarI.itemView) == null || (viewFindViewById = view.findViewById(R.id.tvRailList)) == null) {
                    return;
                }
                viewFindViewById.requestFocus();
                return;
            case 1:
                int i3 = TvHomeActivity.V0;
                if (wa6.b(tvHomeActivity)) {
                    j93 j93Var = j93.a;
                    SharedPreferences sharedPreferencesV = j93.v(tvHomeActivity);
                    if (sharedPreferencesV.getBoolean("tv_scale_offered", false)) {
                        return;
                    }
                    sharedPreferencesV.edit().putBoolean("tv_scale_offered", true).putInt("tv_whatsnew_version", 1632).apply();
                    qw2 qw2Var = pr4.a;
                    j93.v(tvHomeActivity).edit().putBoolean("tv_scale_setup_due", true).apply();
                    pr4.c(tvHomeActivity);
                    return;
                }
                return;
            case 2:
                int i4 = TvHomeActivity.V0;
                if (tvHomeActivity.isFinishing() || tvHomeActivity.isDestroyed()) {
                    return;
                }
                pr4.c(tvHomeActivity);
                return;
            case 3:
                int i5 = TvHomeActivity.V0;
                xv1.f(tvHomeActivity, "this$0");
                View viewFindViewById2 = tvHomeActivity.findViewById(R.id.tvHomeRoot);
                ImageView imageView = tvHomeActivity.t0;
                if (imageView == null) {
                    xv1.q("backdrop");
                    throw null;
                }
                if (viewFindViewById2 != null && imageView.getVisibility() == 0 && imageView.getAlpha() >= 1.0f && (background = viewFindViewById2.getBackground()) != null) {
                    viewFindViewById2.setTag(R.id.tv_overdraw_saved_bg, background);
                    viewFindViewById2.setBackground(null);
                    return;
                }
                return;
            case 4:
                int i6 = TvHomeActivity.V0;
                xv1.f(tvHomeActivity, "this$0");
                ImageView imageView2 = tvHomeActivity.t0;
                if (imageView2 == null) {
                    xv1.q("backdrop");
                    throw null;
                }
                ImageView imageView3 = tvHomeActivity.u0;
                if (imageView3 == null) {
                    xv1.q("backdropNext");
                    throw null;
                }
                imageView2.setImageDrawable(imageView3.getDrawable());
                ImageView imageView4 = tvHomeActivity.t0;
                if (imageView4 == null) {
                    xv1.q("backdrop");
                    throw null;
                }
                imageView4.setAlpha(1.0f);
                ImageView imageView5 = tvHomeActivity.u0;
                if (imageView5 == null) {
                    xv1.q("backdropNext");
                    throw null;
                }
                imageView5.setAlpha(0.0f);
                ImageView imageView6 = tvHomeActivity.u0;
                if (imageView6 != null) {
                    imageView6.setImageDrawable(null);
                    return;
                } else {
                    xv1.q("backdropNext");
                    throw null;
                }
            case 5:
                int i7 = TvHomeActivity.V0;
                if (tvHomeActivity.isFinishing()) {
                    return;
                }
                List list = tb3.a;
                tb3.h(tvHomeActivity);
                return;
            case 6:
                int i8 = TvHomeActivity.V0;
                if (tvHomeActivity.isFinishing() || tvHomeActivity.isDestroyed()) {
                    return;
                }
                VerticalGridView verticalGridView2 = tvHomeActivity.r0;
                if (verticalGridView2 == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                final RecyclerView recyclerView = (RecyclerView) as3.g(as3.l(ic0.L(q46.h(0, verticalGridView2.getChildCount())), new uo4(tvHomeActivity, 5)));
                if (recyclerView == null) {
                    return;
                }
                VerticalGridView verticalGridView3 = tvHomeActivity.r0;
                if (verticalGridView3 == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                c adapter = verticalGridView3.getAdapter();
                final lr4 lr4Var = adapter instanceof lr4 ? (lr4) adapter : null;
                if (lr4Var != null) {
                    Context context = recyclerView.getContext();
                    xv1.e(context, "getContext(...)");
                    final rq4 rq4Var = new rq4(j21.R, pa6.b(context), null, uc4.e0, uc4.f0, 4);
                    final wh3 wh3Var = new wh3();
                    Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: hr4
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            hh3 hh3Var = lr4Var.g;
                            RecyclerView recyclerView2 = recyclerView;
                            if (recyclerView2.n0) {
                                wh3 wh3Var2 = wh3Var;
                                if (wh3Var2.R < 30 && hh3Var.a(0).a.size() < 30) {
                                    hh3Var.b(rq4Var.createViewHolder(recyclerView2, 0));
                                    wh3Var2.R++;
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    return;
                }
                return;
            default:
                if (tvHomeActivity.isFinishing() || tvHomeActivity.isDestroyed()) {
                    return;
                }
                v01.D(tvHomeActivity);
                return;
        }
    }
}
