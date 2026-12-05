package defpackage;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.TextView;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eq4 {
    public static final HashMap a = new HashMap();

    public static void a(ye0 ye0Var, String str, String str2, bf1 bf1Var, df1 df1Var) {
        xv1.f(ye0Var, "activity");
        ViewGroup viewGroup = (ViewGroup) ye0Var.findViewById(R.id.content);
        if (viewGroup == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(ye0Var).inflate(org.clipbox.player.R.layout.tv_pinpad, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvPinDots);
        GridLayout gridLayout = (GridLayout) viewInflate.findViewById(org.clipbox.player.R.id.tvPinGrid);
        ((TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvPinTitle)).setText(str);
        if (str2 != null && !c24.J(str2)) {
            TextView textView2 = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvPinMessage);
            textView2.setText(str2);
            textView2.setVisibility(0);
        }
        StringBuilder sb = new StringBuilder();
        b(textView, sb);
        View currentFocus = ye0Var.getCurrentFocus();
        dq4 dq4Var = new dq4(ye0Var, viewGroup, viewInflate, currentFocus, bf1Var);
        ye0Var.i().a(ye0Var, dq4Var);
        for (String str3 : jc0.v("1", "2", "3", "4", "5", "6", "7", "8", "9", "clear", "0", "del")) {
            ViewGroup viewGroup2 = viewGroup;
            StringBuilder sb2 = sb;
            dq4 dq4Var2 = dq4Var;
            TextView textView3 = textView;
            View view = viewInflate;
            View view2 = currentFocus;
            cq4 cq4Var = new cq4(str3, sb2, textView3, ye0Var, viewGroup2, view, dq4Var2, view2, df1Var);
            viewInflate = view;
            viewGroup = viewGroup2;
            float f = ye0Var.getResources().getDisplayMetrics().density;
            TextView textView4 = new TextView(ye0Var);
            textView4.setText(xv1.a(str3, "clear") ? ye0Var.getString(org.clipbox.player.R.string.tv_pin_clear) : xv1.a(str3, "del") ? "⌫" : str3);
            textView4.setGravity(17);
            textView4.setTextSize(str3.length() > 1 ? 15.0f : 23.0f);
            textView4.setTextColor(hj0.a(ye0Var, org.clipbox.player.R.color.tv_text_primary));
            textView4.setBackgroundResource(org.clipbox.player.R.drawable.tv_chip_idle);
            textView4.setFocusable(true);
            textView4.setClickable(true);
            textView4.setOnClickListener(new i(cq4Var, 21));
            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams(GridLayout.spec(Integer.MIN_VALUE, GridLayout.CENTER), GridLayout.spec(Integer.MIN_VALUE));
            layoutParams.width = (int) (88 * f);
            layoutParams.height = (int) (56 * f);
            int i = (int) (5 * f);
            layoutParams.setMargins(i, i, i, i);
            textView4.setLayoutParams(layoutParams);
            xn4.b(textView4, 14.0f, false, 8);
            gridLayout.addView(textView4);
            textView = textView3;
            dq4Var = dq4Var2;
            currentFocus = view2;
            sb = sb2;
        }
        viewGroup.addView(viewInflate);
        a.put(viewInflate, ha6.i(viewGroup, viewInflate));
        viewInflate.post(new qy2(gridLayout, 1));
    }

    public static final void b(TextView textView, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        int i = 0;
        while (i < 4) {
            sb2.append(i < sb.length() ? (char) 9679 : (char) 9675);
            i++;
        }
        String string = sb2.toString();
        xv1.e(string, "toString(...)");
        textView.setText(string);
    }
}
