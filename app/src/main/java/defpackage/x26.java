package defpackage;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class x26 {
    public static volatile boolean a;

    public static LinearLayout a(Activity activity, int i, String str, bf1 bf1Var) {
        LinearLayout linearLayout = new LinearLayout(activity);
        float f = activity.getResources().getDisplayMetrics().density;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setForeground(activity.getDrawable(R.drawable.ripple_rounded_8));
        int i2 = (int) (13 * f);
        linearLayout.setPadding(0, i2, 0, i2);
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(i);
        imageView.setImageTintList(ColorStateList.valueOf(activity.getColor(R.color.text_secondary)));
        int i3 = (int) (24 * f);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(i3, i3));
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(16.0f);
        textView.setTextColor(activity.getColor(R.color.text_primary));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart((int) (18 * f));
        linearLayout.addView(textView, layoutParams);
        linearLayout.setOnClickListener(new yv(bf1Var, 8));
        return linearLayout;
    }

    public static ImageView b(Activity activity, xb3 xb3Var, int i) {
        ImageView imageView = new ImageView(activity);
        List list = tb3.a;
        imageView.setImageDrawable(tb3.b(activity, xb3Var));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new pb3(i));
        return imageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(ArrayList arrayList, qj0 qj0Var) {
        if (arrayList.isEmpty()) {
            return j21.R;
        }
        at0[] at0VarArr = (at0[]) arrayList.toArray(new at0[0]);
        jn jnVar = new jn(at0VarArr);
        f40 f40Var = new f40(1, bv2.d(qj0Var));
        f40Var.u();
        int length = at0VarArr.length;
        hn[] hnVarArr = new hn[length];
        for (int i = 0; i < length; i++) {
            l44 l44Var = at0VarArr[i];
            l44Var.start();
            hn hnVar = new hn(jnVar, f40Var);
            hnVar.W = qw4.d(l44Var, hnVar, 3);
            hnVarArr[i] = hnVar;
        }
        in inVar = new in(hnVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            hn hnVar2 = hnVarArr[i2];
            hnVar2.getClass();
            hn.Y.set(hnVar2, inVar);
        }
        if (f40Var.i()) {
            inVar.a();
        } else {
            f40Var.x(inVar);
        }
        Object objT = f40Var.t();
        tk0 tk0Var = tk0.R;
        return objT;
    }
}
