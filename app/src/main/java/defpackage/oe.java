package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import androidx.mediarouter.app.d;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oe implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ oe(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Activity activity;
        switch (this.R) {
            case 0:
                xe xeVar = (xe) this.S;
                if (!xeVar.getInternalPopup().a()) {
                    xeVar.W.n(xeVar.getTextDirection(), xeVar.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = xeVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                ue ueVar = (ue) this.S;
                xe xeVar2 = ueVar.x0;
                ueVar.getClass();
                if (xeVar2.isAttachedToWindow() && xeVar2.getGlobalVisibleRect(ueVar.v0)) {
                    ueVar.s();
                    ueVar.f();
                } else {
                    ueVar.dismiss();
                }
                break;
            case 2:
                e50 e50Var = (e50) this.S;
                ArrayList arrayList = e50Var.Y;
                if (e50Var.a() && arrayList.size() > 0) {
                    int i = 0;
                    if (!((d50) arrayList.get(0)).a.p0) {
                        View view = e50Var.f0;
                        if (view == null || !view.isShown()) {
                            e50Var.dismiss();
                        } else {
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                ((d50) obj).a.f();
                            }
                        }
                    }
                    break;
                }
                break;
            case 3:
                d dVar = (d) this.S;
                dVar.v0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = dVar.y0;
                if (hashSet == null || hashSet.size() == 0) {
                    dVar.l(true);
                } else {
                    ee2 ee2Var = new ee2(dVar, 0);
                    int firstVisiblePosition = dVar.v0.getFirstVisiblePosition();
                    boolean z = false;
                    for (int i2 = 0; i2 < dVar.v0.getChildCount(); i2++) {
                        View childAt = dVar.v0.getChildAt(i2);
                        if (dVar.y0.contains((tf2) dVar.w0.getItem(firstVisiblePosition + i2))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(dVar.Z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(ee2Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                    }
                }
                break;
            case 4:
                NavigationView navigationView = (NavigationView) this.S;
                int[] iArr = navigationView.f0;
                navigationView.getLocationOnScreen(iArr);
                boolean z2 = true;
                boolean z3 = iArr[1] == 0;
                qp2 qp2Var = navigationView.c0;
                if (qp2Var.o0 != z3) {
                    qp2Var.o0 = z3;
                    int i3 = (qp2Var.S.getChildCount() <= 0 && qp2Var.o0) ? qp2Var.q0 : 0;
                    NavigationMenuView navigationMenuView = qp2Var.R;
                    navigationMenuView.setPadding(0, i3, 0, navigationMenuView.getPaddingBottom());
                }
                navigationView.setDrawTopInsetForeground(z3 && navigationView.i0);
                int i4 = iArr[0];
                navigationView.setDrawLeftInsetForeground(i4 == 0 || navigationView.getWidth() + i4 == 0);
                Context context = navigationView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    Rect rectD = kv.d(activity);
                    navigationView.setDrawBottomInsetForeground((rectD.height() - navigationView.getHeight() == iArr[1]) && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) && navigationView.j0);
                    if (rectD.width() != iArr[0] && rectD.width() - navigationView.getWidth() != iArr[0]) {
                        z2 = false;
                    }
                    navigationView.setDrawRightInsetForeground(z2);
                }
                break;
            default:
                wz3 wz3Var = (wz3) this.S;
                ok2 ok2Var = wz3Var.Y;
                if (wz3Var.a() && !ok2Var.p0) {
                    View view2 = wz3Var.d0;
                    if (view2 == null || !view2.isShown()) {
                        wz3Var.dismiss();
                    } else {
                        ok2Var.f();
                    }
                    break;
                }
                break;
        }
    }
}
