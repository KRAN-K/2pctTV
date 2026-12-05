package defpackage;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fq4 {
    public final PlayerActivity a;
    public final String b;
    public final int c;
    public final fv d;
    public View e;
    public u02 f;
    public View g;
    public boolean h;

    public fq4(PlayerActivity playerActivity, String str, boolean z, int i) {
        this.a = playerActivity;
        this.b = str;
        this.c = i;
        this.d = z ? null : new fv(playerActivity);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [bf1, u02] */
    public final void a() {
        fv fvVar = this.d;
        if (fvVar != null) {
            fvVar.dismiss();
            return;
        }
        if (this.h) {
            return;
        }
        this.h = true;
        ra6.c(this.a, this.g);
        ?? r0 = this.f;
        if (r0 != 0) {
            r0.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [bf1, u02] */
    public final void b() {
        Object objA;
        View childAt;
        PlayerActivity playerActivity = this.a;
        fv fvVar = this.d;
        if (fvVar != null) {
            if (c96.c(playerActivity)) {
                fvVar.setOnKeyListener(new o7(this, 1));
            }
            if (playerActivity.isFinishing() || playerActivity.isDestroyed()) {
                return;
            }
            try {
                fvVar.show();
                objA = pu4.a;
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            Throwable thA = em3.a(objA);
            if (thA != null) {
                thA.getMessage();
                ?? r0 = this.f;
                if (r0 != 0) {
                    r0.invoke();
                    return;
                }
                return;
            }
            return;
        }
        View view = this.e;
        if (view == null) {
            return;
        }
        String str = this.b;
        int i = this.c;
        a7 a7Var = new a7(this, 23);
        ViewGroup viewGroup = (ViewGroup) playerActivity.findViewById(R.id.content);
        View view2 = null;
        if (viewGroup != null) {
            View currentFocus = playerActivity.getCurrentFocus();
            if (currentFocus == null) {
                WeakHashMap weakHashMap = cm4.a;
                currentFocus = cm4.a(playerActivity);
            }
            View viewInflate = LayoutInflater.from(playerActivity).inflate(org.clipbox.player.R.layout.tv_sheet, viewGroup, false);
            ((TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvSheetTitle)).setText(str);
            la6.b(hj0.a(playerActivity, org.clipbox.player.R.color.tv_dialog_surface), viewInflate);
            if (i > 0) {
                ViewGroup viewGroup2 = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
                if (viewGroup2 != null && (childAt = viewGroup2.getChildAt(0)) != null) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = (int) (i * playerActivity.getResources().getDisplayMetrics().density);
                    childAt.setLayoutParams(layoutParams);
                }
            }
            FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(org.clipbox.player.R.id.tvSheetContent);
            ViewParent parent = view.getParent();
            ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(view);
            }
            view.setBackground(null);
            View viewFindViewById = view.findViewById(org.clipbox.player.R.id.serverSheetHandle);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = view.findViewById(org.clipbox.player.R.id.episodeSheetHandle);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            frameLayout.addView(view);
            boolean z = xn4.a;
            xn4.r(frameLayout);
            vm4 vm4Var = new vm4(playerActivity, viewInflate, a7Var, 2);
            hu2 hu2VarI = playerActivity.i();
            hu2VarI.getClass();
            hu2VarI.b(vm4Var);
            viewInflate.setTag(org.clipbox.player.R.id.tv_sheet_back, vm4Var);
            viewInflate.setTag(org.clipbox.player.R.id.tv_sheet_restore, currentFocus);
            viewInflate.setTag(org.clipbox.player.R.id.tv_sheet_dismiss, a7Var);
            viewGroup.addView(viewInflate);
            ha6.i(viewGroup, viewInflate);
            oa6.c(viewInflate, null);
            viewInflate.post(new w5(24, view));
            viewInflate.postDelayed(new rk3(playerActivity, viewInflate, viewGroup, 7), 120L);
            view2 = viewInflate;
        }
        this.g = view2;
    }
}
