package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cd0 {
    public static final int[] a = {-1, -2039584, -5194043, -6381922, -2659, -5317, -16121, -30107, -5908825, -9834322, -8331542, -16718337, -7288071, -5005861, -749647, -44462};
    public static final List b = jc0.v(new qw2(-1, Integer.valueOf(R.string.subtitle_color_white)), new qw2(-3132, Integer.valueOf(R.string.subtitle_color_cream)), new qw2(-4342339, Integer.valueOf(R.string.subtitle_color_silver)), new qw2(-5317, Integer.valueOf(R.string.subtitle_color_yellow)), new qw2(-19712, Integer.valueOf(R.string.subtitle_color_gold)), new qw2(-34304, Integer.valueOf(R.string.subtitle_color_orange)), new qw2(-46261, Integer.valueOf(R.string.color_red)), new qw2(-41042, Integer.valueOf(R.string.subtitle_color_pink)), new qw2(-5011201, Integer.valueOf(R.string.subtitle_color_purple)), new qw2(-11694593, Integer.valueOf(R.string.color_blue)), new qw2(-16718337, Integer.valueOf(R.string.subtitle_color_cyan)), new qw2(-12723126, Integer.valueOf(R.string.subtitle_color_green)));

    public static String a(Context context, int i) {
        Object next;
        String string;
        Iterator it = b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Number) ((qw2) next).R).intValue() != i);
        qw2 qw2Var = (qw2) next;
        if (qw2Var != null && (string = context.getString(((Number) qw2Var.S).intValue())) != null) {
            return string;
        }
        if (i == -9834322) {
            return context.getString(R.string.subtitle_color_green);
        }
        return null;
    }

    public static void b(Context context, int i, final df1 df1Var) {
        int[] iArrV0;
        int i2;
        boolean z;
        float f = context.getResources().getDisplayMetrics().density;
        if (c96.c(context)) {
            List list = b;
            ArrayList arrayList = new ArrayList(kc0.B(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Number) ((qw2) it.next()).R).intValue()));
            }
            iArrV0 = ic0.v0(arrayList);
        } else {
            iArrV0 = a;
        }
        int[] iArr = iArrV0;
        wh3 wh3Var = new wh3();
        wh3Var.R = i;
        TextView textView = new TextView(context);
        textView.setText(context.getString(R.string.subtitle_preview_sample));
        textView.setTextSize(17.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(wh3Var.R);
        textView.setShadowLayer(4.0f * f, 0.0f, 0.0f, -16777216);
        int i3 = (int) (16 * f);
        int i4 = (int) (20 * f);
        textView.setPadding(i3, i4, i3, i4);
        int i5 = 17;
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        boolean z2 = false;
        gradientDrawable.setShape(0);
        float f2 = 14 * f;
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setColor(-16777216);
        boolean z3 = true;
        gradientDrawable.setStroke((int) (1 * f), Color.parseColor("#22FFFFFF"));
        textView.setBackground(gradientDrawable);
        ArrayList arrayList2 = new ArrayList(iArr.length);
        GridLayout gridLayout = new GridLayout(context);
        gridLayout.setColumnCount(4);
        int i6 = (int) f2;
        gridLayout.setPadding(0, i6, 0, (int) (4 * f));
        int length = iArr.length;
        int i7 = 0;
        ViewGroup viewGroup = gridLayout;
        while (i7 < length) {
            int i8 = i6;
            final int i9 = iArr[i7];
            TextView textView2 = new TextView(context);
            textView2.setGravity(i5);
            textView2.setTextSize(16.0f);
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            textView2.setClickable(z3);
            textView2.setFocusable(z3);
            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
            int i10 = (int) (48 * f);
            layoutParams.width = i10;
            layoutParams.height = i10;
            int i11 = (int) (6 * f);
            layoutParams.setMargins(i11, i11, i11, i11);
            final wh3 wh3Var2 = wh3Var;
            layoutParams.columnSpec = GridLayout.spec(Integer.MIN_VALUE, GridLayout.CENTER, 1.0f);
            textView2.setLayoutParams(layoutParams);
            String strA = a(context, i9);
            if (strA == null) {
                z = true;
                strA = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & i9)}, 1));
            } else {
                z = true;
            }
            textView2.setContentDescription(strA);
            ViewGroup viewGroup2 = viewGroup;
            final float f3 = f;
            int i12 = i7;
            final int[] iArr2 = iArr;
            final ArrayList arrayList3 = arrayList2;
            final TextView textView3 = textView;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: uc0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wh3 wh3Var3 = wh3Var2;
                    xv1.f(wh3Var3, "$current");
                    TextView textView4 = textView3;
                    xv1.f(textView4, "$preview");
                    ArrayList arrayList4 = arrayList3;
                    xv1.f(arrayList4, "$cells");
                    int[] iArr3 = iArr2;
                    xv1.f(iArr3, "$palette");
                    cd0.c(f3, i9, wh3Var3, textView4, arrayList4, iArr3);
                }
            };
            arrayList2 = arrayList3;
            iArr = iArr2;
            textView2.setOnClickListener(onClickListener);
            xn4.b(textView2, 24.0f, z, 8);
            arrayList2.add(textView2);
            viewGroup2.addView(textView2);
            i7 = i12 + 1;
            f = f3;
            z2 = false;
            i5 = 17;
            viewGroup = viewGroup2;
            wh3Var = wh3Var2;
            i6 = i8;
            textView = textView3;
            length = length;
            z3 = true;
        }
        TextView textView4 = textView;
        boolean z4 = z2;
        int i13 = i6;
        final wh3 wh3Var3 = wh3Var;
        View view = viewGroup;
        float f4 = f;
        c(f4, wh3Var3.R, wh3Var3, textView4, arrayList2, iArr);
        TextView textView5 = new TextView(context);
        textView5.setText(R.string.color_custom);
        textView5.setTextSize(15.0f);
        textView5.setTextColor(-1);
        textView5.setGravity(16);
        int i14 = (int) (12 * f4);
        textView5.setPadding(i14, i13, i14, i13);
        final int i15 = 1;
        textView5.setClickable(true);
        textView5.setFocusable(true);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        textView5.setBackgroundResource(typedValue.resourceId);
        ArrayList arrayList4 = arrayList2;
        textView5.setOnClickListener(new vc0(context, wh3Var3, textView4, arrayList4, iArr, f4));
        xn4.b(textView5, 10.0f, z4, 8);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        int i16 = (int) (8 * f4);
        linearLayout.setPadding(i4, i16, i4, i16);
        linearLayout.addView(textView4);
        linearLayout.addView(view);
        if (!c96.c(context)) {
            linearLayout.addView(textView5);
        }
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        scrollView.setFillViewport(true);
        int i17 = gv0.a;
        gv0.a(scrollView);
        if (c96.c(context)) {
            j9 j9Var = new j9(context);
            j9Var.l(R.string.settings_subtitle_color);
            j9 view2 = j9Var.setView(scrollView);
            final int i18 = z4 ? 1 : 0;
            j9 positiveButton = view2.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener(df1Var, wh3Var3, i18) { // from class: wc0
                public final /* synthetic */ int R;
                public final /* synthetic */ u02 S;
                public final /* synthetic */ wh3 T;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.R = i18;
                    this.S = (u02) df1Var;
                    this.T = wh3Var3;
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [df1, u02] */
                /* JADX WARN: Type inference failed for: r2v2, types: [df1, u02] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i19) {
                    switch (this.R) {
                        case 0:
                            this.S.invoke(Integer.valueOf(this.T.R));
                            break;
                        default:
                            this.S.invoke(Integer.valueOf(this.T.R));
                            break;
                    }
                }
            });
            final int i19 = z4 ? 1 : 0;
            gv0.g(positiveButton.g(R.string.reset_default, new DialogInterface.OnClickListener(i19, df1Var) { // from class: xc0
                public final /* synthetic */ int R;
                public final /* synthetic */ u02 S;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.S = (u02) df1Var;
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [df1, u02] */
                /* JADX WARN: Type inference failed for: r2v2, types: [df1, u02] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i20) {
                    switch (this.R) {
                        case 0:
                            this.S.invoke(-1);
                            break;
                        default:
                            this.S.invoke(-1);
                            break;
                    }
                }
            }).setNegativeButton(android.R.string.cancel, null).m());
        } else {
            j9 j9Var2 = new j9(context);
            j9Var2.l(R.string.settings_subtitle_color);
            gv0.g(j9Var2.setView(scrollView).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener(df1Var, wh3Var3, i15) { // from class: wc0
                public final /* synthetic */ int R;
                public final /* synthetic */ u02 S;
                public final /* synthetic */ wh3 T;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.R = i15;
                    this.S = (u02) df1Var;
                    this.T = wh3Var3;
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [df1, u02] */
                /* JADX WARN: Type inference failed for: r2v2, types: [df1, u02] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i110) {
                    switch (this.R) {
                        case 0:
                            this.S.invoke(Integer.valueOf(this.T.R));
                            break;
                        default:
                            this.S.invoke(Integer.valueOf(this.T.R));
                            break;
                    }
                }
            }).g(R.string.reset_default, new DialogInterface.OnClickListener(i15, df1Var) { // from class: xc0
                public final /* synthetic */ int R;
                public final /* synthetic */ u02 S;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.S = (u02) df1Var;
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [df1, u02] */
                /* JADX WARN: Type inference failed for: r2v2, types: [df1, u02] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i20) {
                    switch (this.R) {
                        case 0:
                            this.S.invoke(-1);
                            break;
                        default:
                            this.S.invoke(-1);
                            break;
                    }
                }
            }).setNegativeButton(android.R.string.cancel, null).m());
        }
        if (c96.c(context)) {
            int length2 = iArr.length;
            int i20 = z4 ? 1 : 0;
            while (true) {
                if (i20 >= length2) {
                    i2 = -1;
                    break;
                } else {
                    if (iArr[i20] == wh3Var3.R) {
                        i2 = i20;
                        break;
                    }
                    i20++;
                }
            }
            Integer numValueOf = i2 >= 0 ? Integer.valueOf(i2) : null;
            TextView textView6 = (TextView) ic0.W(numValueOf != null ? numValueOf.intValue() : z4 ? 1 : 0, arrayList4);
            if (textView6 != null) {
                textView6.post(new yc0(textView6, z4 ? 1 : 0));
            }
        }
    }

    public static final void c(float f, int i, wh3 wh3Var, TextView textView, ArrayList arrayList, int[] iArr) {
        wh3Var.R = i;
        textView.setTextColor(i);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                jc0.A();
                throw null;
            }
            TextView textView2 = (TextView) obj;
            int i5 = iArr[i2];
            boolean z = i5 == i;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(i5);
            gradientDrawable.setStroke((int) (1 * f), Color.parseColor("#33000000"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(0);
            int i6 = -1;
            gradientDrawable2.setStroke((int) (2 * f), z ? -1 : 0);
            LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable2, gradientDrawable});
            int i7 = (int) (5 * f);
            layerDrawable.setLayerInset(1, i7, i7, i7, i7);
            textView2.setBackground(layerDrawable);
            textView2.setText(z ? "✓" : "");
            int i8 = iArr[i2];
            if ((((double) Color.blue(i8)) * 0.114d) + (((double) Color.green(i8)) * 0.587d) + (((double) Color.red(i8)) * 0.299d) > 150.0d) {
                i6 = -16777216;
            }
            textView2.setTextColor(i6);
            i2 = i4;
        }
    }

    public static GradientDrawable d(Context context, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        gradientDrawable.setStroke((int) (2 * context.getResources().getDisplayMetrics().density), Color.parseColor("#66FFFFFF"));
        int i2 = (int) (22 * context.getResources().getDisplayMetrics().density);
        gradientDrawable.setSize(i2, i2);
        return gradientDrawable;
    }
}
