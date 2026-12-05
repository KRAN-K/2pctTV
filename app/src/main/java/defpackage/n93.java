package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n93 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ PremiumActivity S;

    public /* synthetic */ n93(PremiumActivity premiumActivity, int i) {
        this.R = i;
        this.S = premiumActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object objA;
        int i = this.R;
        PremiumActivity premiumActivity = this.S;
        switch (i) {
            case 0:
                int i2 = PremiumActivity.G0;
                pa.d(premiumActivity);
                break;
            case 1:
                int i3 = PremiumActivity.G0;
                float f = premiumActivity.getResources().getDisplayMetrics().density;
                TextView textView = new TextView(premiumActivity);
                textView.setText(R.string.terms_full);
                textView.setTextSize(13.0f);
                textView.setTextColor(premiumActivity.getColor(R.color.text_secondary));
                textView.setLineSpacing(0.0f, 1.3f);
                int i4 = (int) (24 * f);
                int i5 = (int) (8 * f);
                textView.setPadding(i4, i5, i4, i5);
                textView.setTextIsSelectable(true);
                ScrollView scrollView = new ScrollView(premiumActivity);
                scrollView.addView(textView);
                int i6 = gv0.a;
                gv0.a(scrollView);
                j9 j9Var = new j9(premiumActivity);
                j9Var.l(R.string.about_terms_title);
                gv0.g(j9Var.setView(scrollView).setPositiveButton(android.R.string.ok, null).m());
                break;
            default:
                int i7 = PremiumActivity.G0;
                mi3 mi3Var = xx2.a;
                try {
                    objA = Locale.getDefault().getISO3Country();
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                String str = (String) (objA instanceof dm3 ? null : objA);
                if (str == null) {
                    str = "";
                }
                String strConcat = str.length() == 3 ? "https://azte.co/buy/online-stores?country=".concat(str) : "https://azte.co/buy/online-stores";
                PremiumActivity premiumActivity2 = this.S;
                s93 s93Var = new s93(premiumActivity2, strConcat, 0);
                if (!PremiumActivity.I(premiumActivity2)) {
                    s93Var.invoke();
                } else {
                    float f2 = premiumActivity2.getResources().getDisplayMetrics().density;
                    TextView textView2 = new TextView(premiumActivity2);
                    textView2.setText(on1.a(premiumActivity2.getString(R.string.voucher_confirm_body), 0));
                    textView2.setTextColor(premiumActivity2.getColor(R.color.text_primary));
                    textView2.setTextSize(16.0f);
                    textView2.setLineSpacing(0.0f, 1.3f);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(12.0f * f2);
                    gradientDrawable.setColor(536858982);
                    gradientDrawable.setStroke((int) (1.5f * f2), -1711287962);
                    textView2.setBackground(gradientDrawable);
                    int i8 = (int) (14 * f2);
                    textView2.setPadding(i8, i8, i8, i8);
                    String string = premiumActivity2.getString(R.string.voucher_confirm_title);
                    xv1.e(string, "getString(...)");
                    String string2 = premiumActivity2.getString(R.string.voucher_confirm_ok);
                    xv1.e(string2, "getString(...)");
                    df6.u(premiumActivity2, string, null, textView2, string2, s93Var, false, premiumActivity2.getString(android.R.string.cancel), null, null, null, false, 3908).show();
                }
                break;
        }
    }
}
