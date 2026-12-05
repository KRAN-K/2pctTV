package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ix3 {
    public static final List a = jc0.v(new hx3(R.drawable.ic_signal, -12945680, "Signal", "https://signal.group/", "social_signal_url"), new hx3(R.drawable.ic_telegram, -14508327, "Telegram", "https://t.me/clipboxstream", "social_telegram_url"), new hx3(R.drawable.ic_website, -1767148, "Website", "https://clipbox.mov", null), new hx3(R.drawable.ic_github, -14407377, "GitHub", "https://github.com/clipboxstreaming/clipbox", null));

    public static void a(LinearLayout linearLayout) {
        Context context = linearLayout.getContext();
        float f = context.getResources().getDisplayMetrics().density;
        int i = (int) (46 * f);
        int i2 = (int) (11 * f);
        int i3 = (int) (16 * f);
        linearLayout.removeAllViews();
        int i4 = 0;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        nj3 nj3VarD = mj3.d(context);
        for (Object obj : a) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                jc0.A();
                throw null;
            }
            hx3 hx3Var = (hx3) obj;
            String str = hx3Var.e;
            String str2 = xv1.a(str, "social_signal_url") ? nj3VarD.I : xv1.a(str, "social_telegram_url") ? nj3VarD.J : hx3Var.d;
            ImageView imageView = new ImageView(context);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(hx3Var.c);
            imageView.setBackground(gradientDrawable);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(-1);
            float f2 = f;
            imageView.setForeground(new RippleDrawable(ColorStateList.valueOf(1090519039), null, gradientDrawable2));
            imageView.setImageResource(hx3Var.b);
            imageView.setColorFilter(-1);
            imageView.setPadding(i2, i2, i2, i2);
            imageView.setClickable(true);
            imageView.setFocusable(true);
            imageView.setContentDescription(hx3Var.a);
            imageView.setOnClickListener(new v5(context, str2, 21));
            xn4.b(imageView, (i / f2) / 2.0f, true, 8);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
            if (i4 > 0) {
                layoutParams.setMarginStart(i3);
            }
            linearLayout.addView(imageView, layoutParams);
            i4 = i5;
            f = f2;
        }
    }
}
