package defpackage;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.SearchActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nv implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ BrowseActivity S;

    public /* synthetic */ nv(BrowseActivity browseActivity, int i) {
        this.R = i;
        this.S = browseActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        int i;
        int i2 = this.R;
        BrowseActivity browseActivity = this.S;
        switch (i2) {
            case 0:
                int i3 = BrowseActivity.p1;
                f74 f74Var = pa.a;
                pa.f(browseActivity, new Intent(browseActivity, (Class<?>) SearchActivity.class));
                return;
            case 1:
                int i4 = BrowseActivity.p1;
                if (!j93.a.z(browseActivity) || c96.c(browseActivity)) {
                    f74 f74Var2 = pa.a;
                    pa.f(browseActivity, new Intent(browseActivity, (Class<?>) AccountActivity.class));
                    return;
                }
                ic3 ic3Var = ic3.a;
                xb3 xb3VarA = ic3.a(browseActivity);
                if (xb3VarA == null) {
                    return;
                }
                List listE = ic3.e(browseActivity);
                float f2 = browseActivity.getResources().getDisplayMetrics().density;
                fv fvVar = new fv(browseActivity);
                LinearLayout linearLayout = new LinearLayout(browseActivity);
                linearLayout.setOrientation(1);
                int i5 = (int) (20 * f2);
                int i6 = (int) (22 * f2);
                linearLayout.setPadding(i5, i6, i5, i5);
                LinearLayout linearLayout2 = new LinearLayout(browseActivity);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                int i7 = (int) (64 * f2);
                linearLayout2.addView(x26.b(browseActivity, xb3VarA, i7), new LinearLayout.LayoutParams(i7, i7));
                LinearLayout linearLayout3 = new LinearLayout(browseActivity);
                linearLayout3.setOrientation(1);
                TextView textView = new TextView(browseActivity);
                textView.setText(browseActivity.getString(R.string.profile_watching_as));
                textView.setTextSize(13.0f);
                textView.setTextColor(browseActivity.getColor(R.color.text_secondary));
                linearLayout3.addView(textView);
                TextView textView2 = new TextView(browseActivity);
                textView2.setText(xb3VarA.b);
                textView2.setTextSize(22.0f);
                textView2.setTypeface(textView2.getTypeface(), 1);
                textView2.setTextColor(browseActivity.getColor(R.color.text_primary));
                textView2.setMaxLines(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout3.addView(textView2);
                if (xb3VarA.a()) {
                    TextView textView3 = new TextView(browseActivity);
                    List list = ix2.a;
                    textView3.setText(ix2.i(browseActivity, xb3VarA.d));
                    textView3.setTextSize(11.0f);
                    textView3.setTypeface(textView3.getTypeface(), 1);
                    textView3.setTextColor(-15000798);
                    textView3.setBackgroundResource(R.drawable.profile_kids_badge);
                    int i8 = (int) (9 * f2);
                    textView3.setPadding(i8, (int) (1 * f2), i8, (int) (2 * f2));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.topMargin = (int) (4 * f2);
                    linearLayout3.addView(textView3, layoutParams);
                }
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams2.setMarginStart((int) (16 * f2));
                linearLayout2.addView(linearLayout3, layoutParams2);
                linearLayout.addView(linearLayout2);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listE) {
                    if (((xb3) obj).a != xb3VarA.a) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    f = f2;
                    i = -1;
                } else {
                    TextView textView4 = new TextView(browseActivity);
                    textView4.setText(browseActivity.getString(R.string.profile_switch_to));
                    textView4.setTextSize(12.0f);
                    textView4.setAllCaps(true);
                    textView4.setLetterSpacing(0.1f);
                    textView4.setTypeface(textView4.getTypeface(), 1);
                    textView4.setTextColor(browseActivity.getColor(R.color.text_secondary));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams3.topMargin = (int) (24 * f2);
                    int i9 = (int) (10 * f2);
                    layoutParams3.bottomMargin = i9;
                    linearLayout.addView(textView4, layoutParams3);
                    LinearLayout linearLayout4 = new LinearLayout(browseActivity);
                    linearLayout4.setOrientation(0);
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        xb3 xb3Var = (xb3) obj2;
                        LinearLayout linearLayout5 = new LinearLayout(browseActivity);
                        linearLayout5.setOrientation(1);
                        linearLayout5.setGravity(1);
                        linearLayout5.setClickable(true);
                        linearLayout5.setFocusable(true);
                        linearLayout5.setForeground(browseActivity.getDrawable(R.drawable.ripple_rounded_8));
                        int i11 = (int) (4 * f2);
                        linearLayout5.setPadding(i11, i11, i11, i11);
                        linearLayout5.setContentDescription(xb3Var.b);
                        FrameLayout frameLayout = new FrameLayout(browseActivity);
                        int i12 = (int) (56 * f2);
                        float f3 = f2;
                        ArrayList arrayList2 = arrayList;
                        frameLayout.addView(x26.b(browseActivity, xb3Var, i12), new FrameLayout.LayoutParams(i12, i12));
                        ic3 ic3Var2 = ic3.a;
                        if (ic3.j(browseActivity, xb3Var)) {
                            ImageView imageView = new ImageView(browseActivity);
                            imageView.setImageResource(R.drawable.ic_lock);
                            imageView.setBackgroundResource(R.drawable.profile_lock_badge);
                            imageView.setPadding(i11, i11, i11, i11);
                            imageView.setImageTintList(ColorStateList.valueOf(-1));
                            frameLayout.addView(imageView, new FrameLayout.LayoutParams(i6, i6, 8388693));
                        }
                        linearLayout5.addView(frameLayout, new LinearLayout.LayoutParams(i12, i12));
                        TextView textView5 = new TextView(browseActivity);
                        textView5.setText(xb3Var.b);
                        textView5.setTextSize(13.0f);
                        textView5.setGravity(17);
                        textView5.setMaxLines(1);
                        textView5.setEllipsize(TextUtils.TruncateAt.END);
                        textView5.setTextColor(browseActivity.getColor(R.color.text_primary));
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) (72 * f3), -2);
                        layoutParams4.topMargin = (int) (6 * f3);
                        linearLayout5.addView(textView5, layoutParams4);
                        linearLayout5.setOnClickListener(new f3(browseActivity, xb3Var, fvVar, 14));
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams5.setMarginEnd(i9);
                        linearLayout4.addView(linearLayout5, layoutParams5);
                        f2 = f3;
                        arrayList = arrayList2;
                    }
                    f = f2;
                    i = -1;
                    HorizontalScrollView horizontalScrollView = new HorizontalScrollView(browseActivity);
                    horizontalScrollView.setHorizontalScrollBarEnabled(false);
                    horizontalScrollView.addView(linearLayout4);
                    linearLayout.addView(horizontalScrollView);
                }
                View view2 = new View(browseActivity);
                view2.setBackgroundColor(536870911);
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(i, (int) (1 * f));
                layoutParams6.topMargin = i5;
                layoutParams6.bottomMargin = (int) (6 * f);
                linearLayout.addView(view2, layoutParams6);
                String string = browseActivity.getString(R.string.profiles_manage);
                xv1.e(string, "getString(...)");
                linearLayout.addView(x26.a(browseActivity, R.drawable.ic_edit, string, new qb3(fvVar, browseActivity, 1)));
                String string2 = browseActivity.getString(R.string.settings_account);
                xv1.e(string2, "getString(...)");
                linearLayout.addView(x26.a(browseActivity, R.drawable.ic_account, string2, new qb3(fvVar, browseActivity, 0)));
                fvVar.setContentView(linearLayout);
                BottomSheetBehavior bottomSheetBehaviorH = fvVar.h();
                bottomSheetBehaviorH.H(true);
                bottomSheetBehaviorH.A0 = true;
                bottomSheetBehaviorH.K(3);
                fvVar.show();
                return;
            case 2:
                int i13 = BrowseActivity.p1;
                ArrayList arrayList3 = browseActivity.s0;
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                x4Var.j.setVisibility(8);
                x4 x4Var2 = browseActivity.q0;
                if (x4Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                x4Var2.s.setVisibility(0);
                x4 x4Var3 = browseActivity.q0;
                if (x4Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                x4Var3.l.setText("");
                Object systemService = browseActivity.getSystemService("input_method");
                xv1.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                x4 x4Var4 = browseActivity.q0;
                if (x4Var4 == null) {
                    xv1.q("binding");
                    throw null;
                }
                inputMethodManager.hideSoftInputFromWindow(x4Var4.l.getWindowToken(), 0);
                if (arrayList3.isEmpty() || ic0.V(arrayList3) != browseActivity.L0) {
                    return;
                }
                arrayList3.remove(0);
                rn3 rn3Var = browseActivity.r0;
                if (rn3Var != null) {
                    rn3Var.notifyItemRemoved(0);
                    return;
                } else {
                    xv1.q("rowAdapter");
                    throw null;
                }
            case 3:
                int i14 = BrowseActivity.p1;
                f74 f74Var3 = pa.a;
                pa.f(browseActivity, new Intent(browseActivity, (Class<?>) AccountActivity.class));
                return;
            case 4:
                int i15 = BrowseActivity.p1;
                f74 f74Var4 = pa.a;
                pa.f(browseActivity, new Intent(browseActivity, (Class<?>) PremiumActivity.class));
                return;
            case 5:
                int i16 = BrowseActivity.p1;
                xv1.f(browseActivity, "this$0");
                xv1.c(view);
                browseActivity.d0(view, "home");
                browseActivity.c0("home");
                browseActivity.Z("home");
                return;
            case 6:
                int i17 = BrowseActivity.p1;
                xv1.f(browseActivity, "this$0");
                xv1.c(view);
                browseActivity.d0(view, "movies");
                browseActivity.c0("movies");
                browseActivity.Z("movies");
                return;
            case 7:
                int i18 = BrowseActivity.p1;
                xv1.f(browseActivity, "this$0");
                xv1.c(view);
                browseActivity.d0(view, "tv");
                browseActivity.c0("tv");
                browseActivity.Z("tv");
                return;
            case 8:
                int i19 = BrowseActivity.p1;
                xv1.c(view);
                browseActivity.d0(view, null);
                f74 f74Var5 = pa.a;
                pa.f(browseActivity, new Intent(browseActivity, (Class<?>) MyListActivity.class));
                return;
            default:
                int i20 = BrowseActivity.p1;
                xv1.c(view);
                browseActivity.d0(view, null);
                f74 f74Var6 = pa.a;
                pa.f(browseActivity, new Intent(browseActivity, (Class<?>) SettingsActivity.class));
                return;
        }
    }
}
