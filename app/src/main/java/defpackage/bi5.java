package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.util.TypedValue;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Locale;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bi5 {
    public static final z01 a = new z01(6);

    public static void a(Context context, int i, ArrayList arrayList, String str, df1 df1Var) {
        xv1.f(context, "ctx");
        float f = context.getResources().getDisplayMetrics().density;
        EditText editText = new EditText(context);
        editText.setHint(context.getString(R.string.search_language_hint));
        editText.setTextColor(-1);
        editText.setHintTextColor(-7829368);
        editText.setSingleLine(true);
        int i2 = (int) (16 * f);
        int i3 = (int) (14 * f);
        editText.setPaddingRelative(i2, i3, i2, i3);
        editText.setBackground(null);
        editText.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_search, 0, 0, 0);
        int i4 = (int) (8 * f);
        editText.setCompoundDrawablePadding(i4);
        RadioGroup radioGroup = new RadioGroup(context);
        radioGroup.setOrientation(1);
        radioGroup.setPaddingRelative(i2, 0, i2, 0);
        yh3 yh3Var = new yh3();
        ArrayList arrayList2 = new ArrayList();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        int i5 = typedValue.resourceId;
        int size = arrayList.size();
        int i6 = 0;
        RadioButton radioButton = null;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            int i7 = i6 + 1;
            r12 r12Var = (r12) obj;
            RadioButton radioButton2 = new RadioButton(context);
            String str2 = r12Var.b;
            int i8 = size;
            String str3 = r12Var.a;
            radioButton2.setText(str2);
            radioButton2.setTextAlignment(5);
            radioButton2.setTextDirection(5);
            radioButton2.setTextSize(16.0f);
            radioButton2.setTextColor(-1);
            radioButton2.setChecked(xv1.a(str3, str));
            radioButton2.setPaddingRelative(0, i3, 0, i3);
            radioButton2.setCompoundDrawablePadding(i2);
            radioButton2.setBackgroundResource(i5);
            int i9 = i2;
            int i10 = i3;
            radioButton2.setLayoutParams(new RadioGroup.LayoutParams(-1, -2));
            radioButton2.setOnClickListener(new f3(df1Var, r12Var, yh3Var));
            if (xv1.a(str3, str)) {
                radioButton = radioButton2;
            }
            radioGroup.addView(radioButton2);
            String lowerCase = r12Var.b.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            arrayList2.add(new qw2(lowerCase, radioButton2));
            i6 = i7;
            size = i8;
            i2 = i9;
            i3 = i10;
        }
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(radioGroup);
        int i11 = gv0.a;
        gv0.a(scrollView);
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, i4, 0, 0);
        linearLayout.addView(editText);
        linearLayout.addView(scrollView);
        editText.addTextChangedListener(new s12(0, arrayList2));
        j9 j9Var = new j9(context);
        j9Var.l(i);
        k9 k9VarM = j9Var.setView(linearLayout).m();
        yh3Var.R = k9VarM;
        Window window = k9VarM.getWindow();
        if (window != null) {
            window.setSoftInputMode(2);
        }
        if (c96.c(context)) {
            gv0.n((Dialog) yh3Var.R, linearLayout, false, 12);
            boolean z = xn4.a;
            xn4.f(editText, 10.0f);
        }
        if (radioButton != null) {
            scrollView.post(new ev0(scrollView, radioButton, f, 1));
        }
    }

    public static int b(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}
