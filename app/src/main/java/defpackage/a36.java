package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class a36 {
    public static void a(ViewGroup viewGroup, String str, float f) {
        View viewFindViewWithTag = viewGroup.findViewWithTag("clipbox-avatar-badge");
        if (viewFindViewWithTag != null) {
            viewGroup.removeView(viewFindViewWithTag);
        }
        if (str.equals("vip") || str.equals("founders")) {
            Context context = viewGroup.getContext();
            int i = (int) (f * 0.78f * context.getResources().getDisplayMetrics().density);
            ImageView imageView = new ImageView(context);
            imageView.setTag("clipbox-avatar-badge");
            imageView.setImageResource(c(str));
            imageView.setContentDescription(d(context, str));
            viewGroup.setClipChildren(false);
            ViewParent parent = viewGroup.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.setClipChildren(false);
            }
            viewGroup.addView(imageView, new FrameLayout.LayoutParams(i, i, 8388661));
        }
    }

    public static final int b(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static int c(String str) {
        return str.equals("founders") ? R.drawable.ic_badge_founders : R.drawable.ic_crown;
    }

    public static String d(Context context, String str) {
        if (str.equals("founders")) {
            String string = context.getString(R.string.account_founder_member);
            xv1.e(string, "getString(...)");
            return string;
        }
        if (str.equals("vip")) {
            String string2 = context.getString(R.string.account_vip_member);
            xv1.e(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(R.string.account_member);
        xv1.e(string3, "getString(...)");
        return string3;
    }

    public static LinearLayout e(zc zcVar, String str, float f) {
        if (!str.equals("vip") && !str.equals("founders")) {
            return null;
        }
        float f2 = zcVar.getResources().getDisplayMetrics().density * f;
        boolean zEquals = str.equals("founders");
        LinearLayout linearLayout = new LinearLayout(zcVar);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundResource(zEquals ? R.drawable.badge_founders_pill : R.drawable.badge_vip_pill);
        int i = (int) (5.0f * f2);
        linearLayout.setPadding((int) (11.0f * f2), i, (int) (14.0f * f2), i);
        linearLayout.setElevation((int) (2.0f * f2));
        ImageView imageView = new ImageView(zcVar);
        imageView.setImageResource(c(str));
        if (!zEquals) {
            imageView.setColorFilter(-12966912);
        }
        int i2 = (int) (16.0f * f2);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(i2, i2));
        TextView textView = new TextView(zcVar);
        textView.setText(zcVar.getString(zEquals ? R.string.badge_founder : R.string.badge_vip));
        textView.setTextSize(f * 12.5f);
        textView.setLetterSpacing(0.08f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setTextColor(zEquals ? -11930 : -12966912);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart((int) (6.0f * f2));
        linearLayout.addView(textView, layoutParams);
        return linearLayout;
    }

    public static String f(zc zcVar) {
        j93 j93Var = j93.a;
        String strC = j93Var.c(zcVar);
        if (c24.J(strC)) {
            return j93Var.A(zcVar) ? "vip" : "";
        }
        return strC;
    }
}
