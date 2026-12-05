package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pr4 {
    public static qw2 a;
    public static final List b;
    public static final List c;
    public static final List d;

    static {
        qw2 qw2Var = new qw2(Float.valueOf(0.78f), Integer.valueOf(R.string.tv_ui_scale_tiny));
        Float fValueOf = Float.valueOf(0.85f);
        qw2 qw2Var2 = new qw2(fValueOf, Integer.valueOf(R.string.tv_ui_scale_smaller));
        qw2 qw2Var3 = new qw2(Float.valueOf(0.92f), Integer.valueOf(R.string.tv_ui_scale_small));
        Float fValueOf2 = Float.valueOf(1.0f);
        qw2 qw2Var4 = new qw2(fValueOf2, Integer.valueOf(R.string.tv_ui_scale_normal));
        qw2 qw2Var5 = new qw2(Float.valueOf(1.1f), Integer.valueOf(R.string.tv_ui_scale_large));
        Float fValueOf3 = Float.valueOf(1.2f);
        b = jc0.v(qw2Var, qw2Var2, qw2Var3, qw2Var4, qw2Var5, new qw2(fValueOf3, Integer.valueOf(R.string.tv_ui_scale_larger)));
        c = jc0.v(new qw2(fValueOf, Integer.valueOf(R.string.tv_poster_small)), new qw2(fValueOf2, Integer.valueOf(R.string.tv_poster_medium)), new qw2(fValueOf3, Integer.valueOf(R.string.tv_poster_large)), new qw2(Float.valueOf(1.4f), Integer.valueOf(R.string.tv_poster_xlarge)));
        d = jc0.v(new qw2(Float.valueOf(0.0f), Integer.valueOf(R.string.tv_nav_position_top)), new qw2(fValueOf2, Integer.valueOf(R.string.tv_nav_position_side)));
    }

    public static ArrayList a(ye0 ye0Var, LinearLayout linearLayout, List list, float f, final rf1 rf1Var) {
        float f2 = ye0Var.getResources().getDisplayMetrics().density;
        linearLayout.removeAllViews();
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        final int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            qw2 qw2Var = (qw2) obj;
            final float fFloatValue = ((Number) qw2Var.R).floatValue();
            int iIntValue = ((Number) qw2Var.S).intValue();
            boolean z = Math.abs(fFloatValue - f) < 0.01f;
            TextView textView = new TextView(ye0Var);
            textView.setText(ye0Var.getString(iIntValue));
            textView.setTextSize(15.0f);
            textView.setGravity(17);
            textView.setMinWidth((int) (96 * f2));
            int i3 = (int) (18 * f2);
            textView.setPadding(i3, 0, i3, 0);
            textView.setBackgroundResource(z ? R.drawable.tv_chip_selected : R.drawable.tv_chip_idle);
            textView.setTextColor(hj0.a(ye0Var, z ? R.color.tv_text_on_light : R.color.tv_text_secondary));
            textView.setClickable(true);
            textView.setFocusable(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, (int) (40 * f2));
            layoutParams.setMarginEnd((int) (10 * f2));
            textView.setLayoutParams(layoutParams);
            xn4.b(textView, 20.0f, false, 8);
            textView.setOnClickListener(new View.OnClickListener(rf1Var, i, fFloatValue) { // from class: nr4
                public final /* synthetic */ u02 R;
                public final /* synthetic */ int S;
                public final /* synthetic */ float T;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.R = (u02) rf1Var;
                    this.S = i;
                    this.T = fFloatValue;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [rf1, u02] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.R.invoke(Integer.valueOf(this.S), Float.valueOf(this.T));
                }
            });
            linearLayout.addView(textView);
            arrayList.add(textView);
            i = i2;
        }
        return arrayList;
    }

    public static void b(ye0 ye0Var, ViewGroup viewGroup, View view, yt2 yt2Var, View view2) {
        j93 j93Var = j93.a;
        j93.v(ye0Var).edit().putBoolean("tv_scale_setup_due", false).apply();
        yt2Var.c(false);
        yt2Var.b();
        ha6.e(view);
        oa6.a(view, new qp4(viewGroup, view, view2));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0114  */
    /* JADX WARN: Code duplicated, block: B:36:0x011f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0140 A[LOOP:0: B:34:0x0119->B:39:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0147  */
    /* JADX WARN: Code duplicated, block: B:50:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0144 A[EDGE_INSN: B:51:0x0144->B:41:0x0144 BREAK  A[LOOP:0: B:34:0x0119->B:39:0x0140], SYNTHETIC] */
    public static void c(final ye0 ye0Var) {
        final ViewGroup viewGroup;
        Iterator it;
        int i;
        TextView textView;
        float fFloatValue;
        if (wa6.b(ye0Var)) {
            j93 j93Var = j93.a;
            if (j93.v(ye0Var).getBoolean("tv_scale_setup_due", false) && (viewGroup = (ViewGroup) ye0Var.findViewById(android.R.id.content)) != null && viewGroup.findViewById(R.id.tvScaleSetupRoot) == null) {
                final View viewInflate = LayoutInflater.from(ye0Var).inflate(R.layout.tv_scale_setup, viewGroup, false);
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.tvScaleUiRow);
                LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.tvScaleCardRow);
                LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.tvScaleNavRow);
                View viewFindViewById = viewInflate.findViewById(R.id.tvScaleSetupPanel);
                if (viewFindViewById != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        int marginStart = marginLayoutParams.getMarginStart();
                        int i2 = TvNavBar.C0;
                        marginLayoutParams.setMarginStart(ga6.c(ye0Var) + marginStart);
                        viewFindViewById.setLayoutParams(marginLayoutParams);
                    }
                }
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.tvScaleDone);
                boolean z = xn4.a;
                xv1.c(textView2);
                xn4.b(textView2, 28.0f, false, 8);
                final View currentFocus = ye0Var.getCurrentFocus();
                final dq4 dq4Var = new dq4(ye0Var, viewGroup, viewInflate, currentFocus);
                ye0Var.i().a(ye0Var, dq4Var);
                textView2.setOnClickListener(new View.OnClickListener() { // from class: mr4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        pr4.b(ye0Var, viewGroup, viewInflate, dq4Var, currentFocus);
                    }
                });
                xv1.c(linearLayout);
                List list = b;
                ArrayList arrayListA = a(ye0Var, linearLayout, list, j93.s0(ye0Var), new or4(ye0Var, 2));
                xv1.c(linearLayout2);
                ArrayList arrayListA2 = a(ye0Var, linearLayout2, c, j93.r0(ye0Var), new or4(ye0Var, 0));
                xv1.c(linearLayout3);
                ArrayList arrayListA3 = a(ye0Var, linearLayout3, d, j93.q0(ye0Var) ? 1.0f : 0.0f, new or4(ye0Var, 1));
                viewGroup.addView(viewInflate);
                ha6.i(viewGroup, viewInflate);
                qw2 qw2Var = a;
                if (qw2Var != null) {
                    int iIntValue = ((Number) qw2Var.R).intValue();
                    int iIntValue2 = ((Number) qw2Var.S).intValue();
                    if (iIntValue == 0) {
                        arrayListA2 = arrayListA;
                    } else if (iIntValue != 1) {
                        arrayListA2 = arrayListA3;
                    }
                    textView = (TextView) ic0.W(iIntValue2, arrayListA2);
                    if (textView == null) {
                        it = list.iterator();
                        i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i = -1;
                                break;
                            }
                            fFloatValue = ((Number) ((qw2) it.next()).R).floatValue();
                            j93 j93Var2 = j93.a;
                            if (Math.abs(fFloatValue - j93.s0(ye0Var)) < 0.01f) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        textView = (TextView) ic0.W(i >= 0 ? i : 0, arrayListA);
                    }
                } else {
                    it = list.iterator();
                    i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i = -1;
                            break;
                        }
                        fFloatValue = ((Number) ((qw2) it.next()).R).floatValue();
                        j93 j93Var3 = j93.a;
                        if (Math.abs(fFloatValue - j93.s0(ye0Var)) < 0.01f) {
                            break;
                            break;
                        }
                        i++;
                    }
                    textView = (TextView) ic0.W(i >= 0 ? i : 0, arrayListA);
                }
                a = null;
                if (textView != null) {
                    textView.requestFocus();
                }
                oa6.c(viewInflate, new yp4(textView, 1));
            }
        }
    }
}
