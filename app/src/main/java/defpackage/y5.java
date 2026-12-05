package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.transition.TransitionManager;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.SpotlightView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y5 implements View.OnClickListener {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ KeyEvent.Callback S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ KeyEvent.Callback V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y5(bf1 bf1Var, th3 th3Var, Activity activity, View view, SpotlightView spotlightView, ViewGroup viewGroup) {
        this.T = (u02) bf1Var;
        this.U = th3Var;
        this.V = activity;
        this.S = view;
        this.W = spotlightView;
        this.X = viewGroup;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [bf1, u02] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                View view2 = (View) this.S;
                TextView textView = (TextView) this.T;
                zc zcVar = (zc) this.V;
                NestedScrollView nestedScrollView = (NestedScrollView) this.W;
                TextView textView2 = (TextView) this.U;
                ImageView imageView = (ImageView) this.X;
                TransitionManager.beginDelayedTransition((ViewGroup) view2);
                textView.setMaxLines(Integer.MAX_VALUE);
                textView.setEllipsize(null);
                int i = (int) (((double) zcVar.getResources().getDisplayMetrics().heightPixels) * 0.35d);
                int width = (nestedScrollView.getWidth() - textView.getPaddingStart()) - textView.getPaddingEnd();
                if (width < 1) {
                    width = 1;
                }
                textView.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                boolean z = textView.getMeasuredHeight() > i;
                ViewGroup.LayoutParams layoutParams = nestedScrollView.getLayoutParams();
                if (!z) {
                    i = -2;
                }
                layoutParams.height = i;
                nestedScrollView.setLayoutParams(layoutParams);
                nestedScrollView.requestLayout();
                textView2.setVisibility(8);
                nestedScrollView.setVerticalScrollBarEnabled(z);
                if (z) {
                    nestedScrollView.setScrollBarStyle(0);
                    nestedScrollView.setScrollbarFadingEnabled(false);
                }
                if (z && c96.c(zcVar)) {
                    nestedScrollView.setFocusable(true);
                    nestedScrollView.setFocusableInTouchMode(false);
                    if (imageView != null) {
                        imageView.setNextFocusDownId(R.id.actorBioScroll);
                    }
                    nestedScrollView.setNextFocusDownId(R.id.actorMovies);
                    View viewFindViewById = view2.findViewById(R.id.actorBioContainer);
                    if (!wa6.b(zcVar)) {
                        if (viewFindViewById != null) {
                            boolean z2 = xn4.a;
                            Context context = nestedScrollView.getContext();
                            xv1.e(context, "getContext(...)");
                            if (!xn4.m(context)) {
                                xn4.r(nestedScrollView);
                                if (viewFindViewById.getTag(R.id.tv_focus_applied) == null) {
                                    viewFindViewById.setTag(R.id.tv_focus_applied, Boolean.TRUE);
                                    Context context2 = viewFindViewById.getContext();
                                    xv1.e(context2, "getContext(...)");
                                    Drawable drawableQ = xn4.q(context2, 8.0f, xn4.b);
                                    nestedScrollView.setOnFocusChangeListener(new vn4(viewFindViewById, drawableQ, nestedScrollView.getOnFocusChangeListener()));
                                    if (nestedScrollView.isFocused()) {
                                        viewFindViewById.setForeground(drawableQ);
                                    }
                                }
                            }
                        } else {
                            boolean z3 = xn4.a;
                            xn4.e(nestedScrollView, 8.0f);
                        }
                    }
                    nestedScrollView.requestFocus();
                    break;
                }
                break;
            case 1:
                ?? r5 = (u02) this.T;
                th3 th3Var = (th3) this.U;
                Activity activity = (Activity) this.V;
                View view3 = (View) this.S;
                SpotlightView spotlightView = (SpotlightView) this.W;
                ViewGroup viewGroup = (ViewGroup) this.X;
                xv1.f(view3, "$targetView");
                bd6.b(th3Var, activity, view3, spotlightView, viewGroup, r5, true);
                break;
            default:
                PremiumActivity premiumActivity = (PremiumActivity) this.S;
                no noVar = (no) this.T;
                LinearLayout linearLayout = (LinearLayout) this.U;
                LinearLayout linearLayout2 = (LinearLayout) this.V;
                List list = (List) this.W;
                List list2 = (List) this.X;
                int i2 = PremiumActivity.G0;
                String str = premiumActivity.z0;
                String str2 = noVar.a;
                if (!xv1.a(str, str2)) {
                    if (!premiumActivity.K()) {
                        premiumActivity.z0 = str2;
                        q93 q93Var = premiumActivity.B0;
                        premiumActivity.A0 = q93Var != null ? (String) q93Var.invoke(str2) : null;
                        premiumActivity.Z(linearLayout);
                        while (linearLayout2.getChildCount() > 3) {
                            linearLayout2.removeViewAt(3);
                        }
                        premiumActivity.E(list, list2);
                        premiumActivity.Q();
                    } else {
                        premiumActivity.z0 = str2;
                        premiumActivity.A0 = null;
                        premiumActivity.Q();
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y5(View view, TextView textView, zc zcVar, NestedScrollView nestedScrollView, TextView textView2, ImageView imageView) {
        this.S = view;
        this.T = textView;
        this.V = zcVar;
        this.W = nestedScrollView;
        this.U = textView2;
        this.X = imageView;
    }

    public /* synthetic */ y5(PremiumActivity premiumActivity, no noVar, LinearLayout linearLayout, LinearLayout linearLayout2, List list, List list2) {
        this.S = premiumActivity;
        this.T = noVar;
        this.U = linearLayout;
        this.V = linearLayout2;
        this.W = list;
        this.X = list2;
    }
}
