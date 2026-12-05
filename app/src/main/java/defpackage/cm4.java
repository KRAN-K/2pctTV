package defpackage;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cm4 {
    public static final WeakHashMap a = new WeakHashMap();

    public static View a(ye0 ye0Var) {
        View view;
        xv1.f(ye0Var, "activity");
        WeakReference weakReference = (WeakReference) a.get(ye0Var);
        if (weakReference == null || (view = (View) weakReference.get()) == null || !view.isAttachedToWindow()) {
            return null;
        }
        return view;
    }

    public static void b(ye0 ye0Var) {
        View viewFindViewById;
        ViewGroup viewGroup = (ViewGroup) ye0Var.findViewById(R.id.content);
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(org.clipbox.player.R.id.tvBusyRoot)) == null) {
            return;
        }
        Object tag = viewFindViewById.getTag(org.clipbox.player.R.id.tv_busy_back);
        yt2 yt2Var = tag instanceof yt2 ? (yt2) tag : null;
        if (yt2Var != null) {
            yt2Var.c(false);
            yt2Var.b();
        }
        ha6.e(viewFindViewById);
        viewGroup.removeView(viewFindViewById);
        WeakReference weakReference = (WeakReference) a.remove(ye0Var);
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (ye0Var.getCurrentFocus() == null && view != null && view.isAttachedToWindow() && view.isShown()) {
            view.post(new my3(ye0Var, view, 6));
        }
    }

    public static void c(ye0 ye0Var) {
        ViewGroup viewGroup = (ViewGroup) ye0Var.findViewById(R.id.content);
        if (viewGroup != null && viewGroup.findViewById(org.clipbox.player.R.id.tvBusyRoot) == null) {
            View viewInflate = LayoutInflater.from(ye0Var).inflate(org.clipbox.player.R.layout.tv_busy, viewGroup, false);
            bm4 bm4Var = new bm4(true);
            hu2 hu2VarI = ye0Var.i();
            hu2VarI.getClass();
            hu2VarI.b(bm4Var);
            viewInflate.setTag(org.clipbox.player.R.id.tv_busy_back, bm4Var);
            a.put(ye0Var, new WeakReference(ye0Var.getCurrentFocus()));
            viewGroup.addView(viewInflate);
            ha6.i(viewGroup, viewInflate);
            if (viewInflate.getVisibility() == 0 && viewInflate.getAlpha() >= 1.0f && xv1.a(viewInflate.getTag(org.clipbox.player.R.id.tv_reveal_faded), Boolean.TRUE)) {
                return;
            }
            viewInflate.setTag(org.clipbox.player.R.id.tv_reveal_faded, Boolean.TRUE);
            viewInflate.setAlpha(0.0f);
            viewInflate.setVisibility(0);
            viewInflate.animate().cancel();
            viewInflate.animate().alpha(1.0f).setDuration(160L).start();
        }
    }
}
