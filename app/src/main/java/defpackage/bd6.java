package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.clipbox.player.ui.SpotlightView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bd6 {
    public static void a(final Activity activity, final View view, final bf1 bf1Var, final bf1 bf1Var2) {
        Activity activity2;
        bf1 bf1Var3;
        final View view2;
        bf1 bf1Var4;
        th3 th3Var;
        final ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        if (viewGroup.findViewWithTag("hint_overlay") != null) {
            return;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(org.clipbox.player.R.layout.view_hint_overlay, viewGroup, false);
        xv1.d(viewInflate, "null cannot be cast to non-null type org.clipbox.player.ui.SpotlightView");
        final SpotlightView spotlightView = (SpotlightView) viewInflate;
        spotlightView.setTag("hint_overlay");
        final th3 th3Var2 = new th3();
        if (c96.c(activity)) {
            spotlightView.setFocusable(true);
            spotlightView.setFocusableInTouchMode(true);
            spotlightView.requestFocus();
            TextView textView = (TextView) spotlightView.findViewById(org.clipbox.player.R.id.hintText);
            if (textView != null) {
                textView.setText(org.clipbox.player.R.string.long_press_hint_tv);
            }
            TextView textView2 = (TextView) spotlightView.findViewById(org.clipbox.player.R.id.hintDismiss);
            if (textView2 != null) {
                textView2.setText(org.clipbox.player.R.string.hint_dismiss_tv);
            }
            final th3 th3Var3 = new th3();
            View.OnKeyListener onKeyListener = new View.OnKeyListener(bf1Var2, bf1Var, th3Var2, activity, view, spotlightView, viewGroup) { // from class: al1
                public final /* synthetic */ u02 S;
                public final /* synthetic */ u02 T;
                public final /* synthetic */ th3 U;
                public final /* synthetic */ Activity V;
                public final /* synthetic */ View W;
                public final /* synthetic */ SpotlightView X;
                public final /* synthetic */ ViewGroup Y;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.S = (u02) bf1Var2;
                    this.T = (u02) bf1Var;
                    this.U = th3Var2;
                    this.V = activity;
                    this.W = view;
                    this.X = spotlightView;
                    this.Y = viewGroup;
                }

                /* JADX WARN: Type inference failed for: r5v3, types: [bf1, u02] */
                /* JADX WARN: Type inference failed for: r5v4, types: [bf1, u02] */
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                    View view4 = this.W;
                    xv1.f(view4, "$targetView");
                    boolean z = i == 23 || i == 66;
                    th3 th3Var4 = this.R;
                    th3 th3Var5 = this.U;
                    Activity activity3 = this.V;
                    SpotlightView spotlightView2 = this.X;
                    ViewGroup viewGroup2 = this.Y;
                    if (z && keyEvent.getAction() == 0 && keyEvent.isLongPress()) {
                        th3Var4.R = true;
                        bd6.b(th3Var5, activity3, view4, spotlightView2, viewGroup2, this.S, true);
                        return true;
                    }
                    if (z && keyEvent.getAction() == 0) {
                        return true;
                    }
                    if (z && keyEvent.getAction() == 1) {
                        if (th3Var4.R) {
                            th3Var4.R = false;
                            return true;
                        }
                        bd6.b(th3Var5, activity3, view4, spotlightView2, viewGroup2, this.T, true);
                        return true;
                    }
                    if (i == 4 && keyEvent.getAction() == 0) {
                        bd6.b(th3Var5, activity3, view4, spotlightView2, viewGroup2, l3.X, true);
                        return true;
                    }
                    if ((i == 21 || i == 22 || i == 19 || i == 20) && keyEvent.getAction() == 0) {
                        bd6.b(th3Var5, activity3, view4, spotlightView2, viewGroup2, l3.Y, false);
                    }
                    return false;
                }
            };
            bf1Var4 = bf1Var2;
            bf1Var3 = bf1Var;
            view2 = view;
            viewGroup = viewGroup;
            spotlightView.setOnKeyListener(onKeyListener);
            ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: bl1
                @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
                public final void onGlobalFocusChanged(View view3, View view4) {
                    th3 th3Var4 = th3Var2;
                    SpotlightView spotlightView2 = spotlightView;
                    Activity activity3 = activity;
                    View view5 = view2;
                    ViewGroup viewGroup2 = viewGroup;
                    xv1.f(view5, "$targetView");
                    if (th3Var4.R || view4 == null || view4 == spotlightView2) {
                        return;
                    }
                    boolean z = xn4.a;
                    if (xn4.o(view4, spotlightView2)) {
                        return;
                    }
                    bd6.b(th3Var4, activity3, view5, spotlightView2, viewGroup2, l3.Z, false);
                }
            };
            th3Var = th3Var2;
            activity2 = activity;
            spotlightView = spotlightView;
            spotlightView.getViewTreeObserver().addOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
            spotlightView.addOnAttachStateChangeListener(new i6(onGlobalFocusChangeListener, 6));
        } else {
            activity2 = activity;
            bf1Var3 = bf1Var;
            view2 = view;
            bf1Var4 = bf1Var2;
            th3Var = th3Var2;
        }
        spotlightView.setAlpha(0.0f);
        viewGroup.addView(spotlightView);
        final LinearLayout linearLayout = (LinearLayout) spotlightView.findViewById(org.clipbox.player.R.id.hintContainer);
        final float f = activity2.getResources().getDisplayMetrics().density;
        final yh3 yh3Var = new yh3();
        yh3Var.R = new RectF();
        c(viewGroup, view2, yh3Var, spotlightView, f);
        final ViewGroup viewGroup2 = viewGroup;
        final View view3 = view2;
        spotlightView.post(new Runnable() { // from class: cl1
            @Override // java.lang.Runnable
            public final void run() {
                int i;
                View view4 = view3;
                xv1.f(view4, "$targetView");
                ViewGroup viewGroup3 = viewGroup2;
                yh3 yh3Var2 = yh3Var;
                SpotlightView spotlightView2 = spotlightView;
                float f2 = f;
                yh3Var2.R = bd6.c(viewGroup3, view4, yh3Var2, spotlightView2, f2);
                int height = viewGroup3.getHeight();
                LinearLayout linearLayout2 = linearLayout;
                int height2 = linearLayout2.getHeight();
                ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
                xv1.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = 49;
                RectF rectF = (RectF) yh3Var2.R;
                float f3 = rectF.bottom;
                float f4 = height2;
                float f5 = 24 * f2;
                if (f3 + f4 + f5 < height) {
                    i = (int) (f3 + f5);
                } else {
                    i = (int) ((rectF.top - f4) - f5);
                    if (i < 0) {
                        i = 0;
                    }
                }
                layoutParams2.topMargin = i;
                linearLayout2.setLayoutParams(layoutParams2);
                spotlightView2.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAlpha = spotlightView2.animate().alpha(1.0f);
                xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
                e26.a(viewPropertyAnimatorAlpha, 260L).start();
            }
        });
        spotlightView.setOnTouchListener(new hz0(view3, 1));
        final Activity activity3 = activity2;
        final th3 th3Var4 = th3Var;
        spotlightView.setOnClickListener(new y5(bf1Var3, th3Var4, activity3, view3, spotlightView, viewGroup2));
        final bf1 bf1Var5 = bf1Var4;
        spotlightView.setOnLongClickListener(new View.OnLongClickListener(bf1Var5, th3Var4, activity3, view3, spotlightView, viewGroup2) { // from class: dl1
            public final /* synthetic */ u02 R;
            public final /* synthetic */ th3 S;
            public final /* synthetic */ Activity T;
            public final /* synthetic */ View U;
            public final /* synthetic */ SpotlightView V;
            public final /* synthetic */ ViewGroup W;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.R = (u02) bf1Var5;
                this.S = th3Var4;
                this.T = activity3;
                this.U = view3;
                this.V = spotlightView;
                this.W = viewGroup2;
            }

            /* JADX WARN: Type inference failed for: r5v0, types: [bf1, u02] */
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view4) {
                View view5 = this.U;
                xv1.f(view5, "$targetView");
                bd6.b(this.S, this.T, view5, this.V, this.W, this.R, true);
                return true;
            }
        });
    }

    public static final void b(th3 th3Var, Activity activity, View view, SpotlightView spotlightView, ViewGroup viewGroup, bf1 bf1Var, boolean z) {
        if (th3Var.R) {
            return;
        }
        th3Var.R = true;
        j93 j93Var = j93.a;
        j93.E(activity);
        ViewPropertyAnimator viewPropertyAnimatorScaleY = view.animate().scaleX(1.0f).scaleY(1.0f);
        xv1.e(viewPropertyAnimatorScaleY, "scaleY(...)");
        e26.a(viewPropertyAnimatorScaleY, 120L).start();
        ViewPropertyAnimator viewPropertyAnimatorAlpha = spotlightView.animate().alpha(0.0f);
        xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
        e26.a(viewPropertyAnimatorAlpha, 200L).withEndAction(new el1(viewGroup, spotlightView, z, activity, view, bf1Var)).start();
    }

    public static final RectF c(ViewGroup viewGroup, View view, yh3 yh3Var, SpotlightView spotlightView, float f) {
        int[] iArr = new int[2];
        viewGroup.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        float f2 = iArr2[0] - iArr[0];
        float f3 = iArr2[1] - iArr[1];
        RectF rectF = new RectF(f2, f3, view.getWidth() + f2, view.getHeight() + f3);
        yh3Var.R = rectF;
        spotlightView.R = rectF;
        spotlightView.S = f * 10.0f;
        ValueAnimator valueAnimator = spotlightView.c0;
        if (!valueAnimator.isStarted()) {
            valueAnimator.start();
        }
        spotlightView.invalidate();
        return (RectF) yh3Var.R;
    }

    public static boolean d(String str) {
        pc pcVar = r35.a;
        Set<eg0> setUnmodifiableSet = Collections.unmodifiableSet(qc.c);
        HashSet hashSet = new HashSet();
        for (eg0 eg0Var : setUnmodifiableSet) {
            if (((qc) eg0Var).a.equals(str)) {
                hashSet.add(eg0Var);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            qc qcVar = (qc) ((eg0) it.next());
            if (qcVar.a() || qcVar.b()) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(Activity activity, View view, bf1 bf1Var, bf1 bf1Var2) {
        xv1.f(view, "targetView");
        if (((ViewGroup) activity.findViewById(R.id.content)).findViewWithTag("hint_overlay") != null) {
            return false;
        }
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect) && rect.height() >= view.getHeight() && rect.width() >= view.getWidth()) {
            a(activity, view, bf1Var, bf1Var2);
            return true;
        }
        int height = view.getHeight() / 2;
        view.requestRectangleOnScreen(new Rect(0, -height, view.getWidth(), view.getHeight() + height), true);
        view.postDelayed(new p7(activity, view, bf1Var, bf1Var2), 260L);
        return true;
    }
}
