package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class sa6 {
    public static void a(String str, boolean z) throws nx2 {
        if (!z) {
            throw nx2.a(null, str);
        }
    }

    public static void b(Activity activity, LinearLayout linearLayout, int i) {
        xv1.f(linearLayout, "container");
        Context context = linearLayout.getContext();
        float f = context.getResources().getDisplayMetrics().density;
        float f2 = i;
        int i2 = (int) (f2 * f);
        int i3 = (int) ((i / 4) * f);
        int i4 = (int) ((i >= 64 ? 20 : 14) * f);
        linearLayout.removeAllViews();
        int i5 = 0;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        nj3 nj3VarD = mj3.d(context);
        for (Object obj : ix3.a) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                jc0.A();
                throw null;
            }
            hx3 hx3Var = (hx3) obj;
            String str = hx3Var.e;
            String str2 = hx3Var.d;
            String str3 = xv1.a(str, "social_signal_url") ? nj3VarD.I : xv1.a(str, "social_telegram_url") ? nj3VarD.J : str2;
            if (!c24.J(str3)) {
                str2 = str3;
            }
            ImageView imageView = new ImageView(context);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(hx3Var.c);
            imageView.setBackground(gradientDrawable);
            imageView.setImageResource(hx3Var.b);
            imageView.setColorFilter(-1);
            imageView.setPadding(i3, i3, i3, i3);
            imageView.setClickable(true);
            imageView.setFocusable(true);
            imageView.setContentDescription(hx3Var.a);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
            if (i5 > 0) {
                layoutParams.setMarginStart(i4);
            }
            imageView.setLayoutParams(layoutParams);
            imageView.setOnClickListener(new f3(activity, hx3Var, str2, 18));
            linearLayout.addView(imageView);
            xn4.b(imageView, f2 / 2.0f, true, 8);
            i5 = i6;
        }
        linearLayout.post(new du0(linearLayout, 1));
    }
}
