package androidx.mediarouter.app;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import defpackage.cw2;
import defpackage.tf2;
import defpackage.v06;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ Map R;
    public final /* synthetic */ Map S;
    public final /* synthetic */ d T;

    public a(d dVar, HashMap map, HashMap map2) {
        this.T = dVar;
        this.R = map;
        this.S = map2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Map map;
        Map map2;
        cw2 cw2Var;
        d dVar = this.T;
        dVar.v0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = dVar.y0;
        if (hashSet == null || dVar.z0 == null) {
            return;
        }
        int size = hashSet.size() - dVar.z0.size();
        b bVar = new b(dVar);
        int firstVisiblePosition = dVar.v0.getFirstVisiblePosition();
        int i = 0;
        boolean z = false;
        while (true) {
            int childCount = dVar.v0.getChildCount();
            map = this.R;
            map2 = this.S;
            if (i >= childCount) {
                break;
            }
            View childAt = dVar.v0.getChildAt(i);
            tf2 tf2Var = (tf2) dVar.w0.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) map.get(tf2Var);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (dVar.F0 * size) + top;
            AnimationSet animationSet = new AnimationSet(true);
            HashSet hashSet2 = dVar.y0;
            if (hashSet2 != null && hashSet2.contains(tf2Var)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(dVar.Z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(dVar.Y0);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(dVar.b1);
            if (!z) {
                animationSet.setAnimationListener(bVar);
                z = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            map.remove(tf2Var);
            map2.remove(tf2Var);
            i++;
        }
        for (Map.Entry entry : map2.entrySet()) {
            tf2 tf2Var2 = (tf2) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) map.get(tf2Var2);
            if (dVar.z0.contains(tf2Var2)) {
                cw2Var = new cw2(bitmapDrawable, rect2);
                cw2Var.h = 0.0f;
                cw2Var.e = dVar.a1;
                cw2Var.d = dVar.b1;
            } else {
                int i3 = dVar.F0 * size;
                cw2 cw2Var2 = new cw2(bitmapDrawable, rect2);
                cw2Var2.g = i3;
                cw2Var2.e = dVar.Y0;
                cw2Var2.d = dVar.b1;
                cw2Var2.l = new v06(dVar, tf2Var2, 10);
                dVar.A0.add(tf2Var2);
                cw2Var = cw2Var2;
            }
            dVar.v0.R.add(cw2Var);
        }
    }
}
