package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.slider.Slider;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vc0 implements View.OnClickListener {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ float S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ View V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ vc0(th3 th3Var, df1 df1Var, ProgressBar progressBar, float f, MaterialButton materialButton, Activity activity) {
        this.T = th3Var;
        this.U = df1Var;
        this.V = progressBar;
        this.S = f;
        this.W = materialButton;
        this.X = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Button buttonG;
        int i = this.R;
        Object obj = this.X;
        Object obj2 = this.W;
        View view2 = this.V;
        Object obj3 = this.U;
        Object obj4 = this.T;
        int i2 = 1;
        switch (i) {
            case 0:
                Context context = (Context) obj4;
                wh3 wh3Var = (wh3) obj3;
                int i3 = wh3Var.R;
                bd0 bd0Var = new bd0(wh3Var, (TextView) view2, (ArrayList) obj2, (int[]) obj, this.S);
                float f = context.getResources().getDisplayMetrics().density;
                wh3 wh3Var2 = new wh3();
                wh3Var2.R = i3;
                TextView textView = new TextView(context);
                textView.setText(context.getString(R.string.subtitle_preview_sample));
                textView.setTextSize(17.0f);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setTextColor(wh3Var2.R);
                textView.setShadowLayer(4.0f * f, 0.0f, 0.0f, -16777216);
                int i4 = (int) (16 * f);
                int i5 = (int) (18 * f);
                textView.setPadding(i4, i5, i4, i5);
                textView.setGravity(17);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                float f2 = 14 * f;
                gradientDrawable.setCornerRadius(f2);
                gradientDrawable.setColor(-16777216);
                gradientDrawable.setStroke((int) (1 * f), Color.parseColor("#22FFFFFF"));
                textView.setBackground(gradientDrawable);
                fd0 fd0Var = new fd0(context);
                fd0Var.setColorSilently(i3);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (180 * f));
                layoutParams.topMargin = (int) f2;
                fd0Var.setLayoutParams(layoutParams);
                Slider slider = new Slider(context, null);
                slider.setValueFrom(0.0f);
                slider.setValueTo(1.0f);
                float[] fArr = new float[3];
                Color.colorToHSV(i3, fArr);
                slider.setValue(fArr[2]);
                int i6 = gv0.a;
                gv0.h(slider);
                fd0Var.setOnColorChanged(new z5(wh3Var2, textView, 4));
                slider.g0.add(new zc0(fd0Var, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                int i7 = (int) (20 * f);
                linearLayout.setPadding(i7, (int) (8 * f), i7, i4);
                linearLayout.addView(textView);
                linearLayout.addView(fd0Var);
                TextView textView2 = new TextView(context);
                textView2.setText(R.string.color_brightness);
                textView2.setTextSize(12.0f);
                textView2.setTextColor(Color.parseColor("#9E9E9E"));
                textView2.setPadding(0, (int) (10 * f), 0, 0);
                linearLayout.addView(textView2);
                linearLayout.addView(slider);
                ScrollView scrollView = new ScrollView(context);
                scrollView.addView(linearLayout);
                scrollView.setFillViewport(true);
                gv0.a(scrollView);
                j9 j9Var = new j9(context);
                j9Var.l(R.string.color_custom);
                k9 k9VarM = j9Var.setView(scrollView).setPositiveButton(android.R.string.ok, new j60(bd0Var, wh3Var2, i2)).setNegativeButton(android.R.string.cancel, null).m();
                gv0.g(k9VarM);
                if (c96.c(context) && (buttonG = k9VarM.g(-2)) != null) {
                    buttonG.setFocusable(true);
                    buttonG.setFocusableInTouchMode(true);
                    buttonG.post(new ad0(buttonG, 0));
                    break;
                }
                break;
            default:
                th3 th3Var = (th3) obj4;
                Activity activity = (Activity) obj;
                xv1.f(th3Var, "$isWatched");
                xv1.f(activity, "$activity");
                boolean z = !th3Var.R;
                th3Var.R = z;
                ((df1) obj3).invoke(Boolean.valueOf(z));
                v01.C((ProgressBar) view2, th3Var, this.S, (MaterialButton) obj2, activity);
                break;
        }
    }

    public /* synthetic */ vc0(Context context, wh3 wh3Var, TextView textView, ArrayList arrayList, int[] iArr, float f) {
        this.T = context;
        this.U = wh3Var;
        this.V = textView;
        this.W = arrayList;
        this.X = iArr;
        this.S = f;
    }
}
