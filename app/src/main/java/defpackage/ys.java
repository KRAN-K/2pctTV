package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ys implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ dt S;

    public /* synthetic */ ys(dt dtVar, int i) {
        this.R = i;
        this.S = dtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i = this.R;
        dt dtVar = this.S;
        switch (i) {
            case 0:
                if (dtVar.i != null && (context = dtVar.h) != null) {
                    int iHeight = kv.d(context).height();
                    int[] iArr = new int[2];
                    ct ctVar = dtVar.i;
                    ctVar.getLocationInWindow(iArr);
                    int height = (iHeight - (ctVar.getHeight() + iArr[1])) + ((int) dtVar.i.getTranslationY());
                    int i2 = dtVar.p;
                    if (height < i2) {
                        ViewGroup.LayoutParams layoutParams = dtVar.i.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            a91 a91Var = dt.u;
                        } else {
                            int i3 = dtVar.p;
                            dtVar.q = i3;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i3 - height) + marginLayoutParams.bottomMargin;
                            dtVar.i.requestLayout();
                        }
                    } else {
                        dtVar.q = i2;
                    }
                    break;
                }
                break;
            case 1:
                dtVar.b();
                break;
            default:
                ct ctVar2 = dtVar.i;
                if (ctVar2 != null) {
                    if (ctVar2.getParent() != null) {
                        ctVar2.setVisibility(0);
                    }
                    if (ctVar2.getAnimationMode() != 1) {
                        int height2 = ctVar2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = ctVar2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        ctVar2.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(dtVar.e);
                        valueAnimator.setDuration(dtVar.c);
                        valueAnimator.addListener(new vs(dtVar, 1));
                        valueAnimator.addUpdateListener(new ws(dtVar, height2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(dtVar.d);
                        valueAnimatorOfFloat.addUpdateListener(new ws(dtVar, 0, (byte) 0));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(dtVar.f);
                        valueAnimatorOfFloat2.addUpdateListener(new ws(dtVar, 1, (byte) 0));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(dtVar.a);
                        animatorSet.addListener(new vs(dtVar, 3));
                        animatorSet.start();
                    }
                    break;
                }
                break;
        }
    }
}
