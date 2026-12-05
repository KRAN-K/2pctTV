package org.clipbox.player.tv;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import defpackage.a36;
import defpackage.aa6;
import defpackage.ao4;
import defpackage.bf1;
import defpackage.c24;
import defpackage.cm4;
import defpackage.df1;
import defpackage.df6;
import defpackage.g62;
import defpackage.h3;
import defpackage.hj0;
import defpackage.ic0;
import defpackage.ic3;
import defpackage.ic4;
import defpackage.ix2;
import defpackage.j5;
import defpackage.j93;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.l46;
import defpackage.li2;
import defpackage.m3;
import defpackage.mj3;
import defpackage.n;
import defpackage.nj3;
import defpackage.o41;
import defpackage.oi1;
import defpackage.os3;
import defpackage.p;
import defpackage.pi5;
import defpackage.pl4;
import defpackage.q3;
import defpackage.q5;
import defpackage.qj0;
import defpackage.s;
import defpackage.s26;
import defpackage.sl4;
import defpackage.t46;
import defpackage.tb3;
import defpackage.tl4;
import defpackage.ul4;
import defpackage.v5;
import defpackage.v66;
import defpackage.w5;
import defpackage.xb3;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.zc;
import defpackage.zl4;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvDevicesActivity;
import org.clipbox.player.tv.TvPremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvAccountActivity extends zc {
    public static final /* synthetic */ int T0 = 0;
    public EditText A0;
    public EditText B0;
    public View C0;
    public TextView D0;
    public TextView E0;
    public TextView F0;
    public TextView G0;
    public TextView H0;
    public TextView I0;
    public ImageView J0;
    public TextView K0;
    public TextView L0;
    public TextView M0;
    public boolean N0;
    public pl4 P0;
    public boolean Q0;
    public boolean R0;
    public View q0;
    public View r0;
    public TextView s0;
    public TextView t0;
    public TextView u0;
    public EditText v0;
    public EditText w0;
    public TextView x0;
    public TextView y0;
    public TextView z0;
    public tl4 O0 = tl4.R;
    public final q5 S0 = k(new li2(this, 19), new j5(4));

    public static final void w(TvAccountActivity tvAccountActivity, String str, int i, String str2, boolean z) {
        j93.a.O(tvAccountActivity, str, str2, i);
        cm4.c(tvAccountActivity);
        l46.c(pi5.a(tvAccountActivity), null, new o41(str, tvAccountActivity, i, z, (qj0) null), 3);
    }

    public static final String x(TvAccountActivity tvAccountActivity, String str, int i) {
        String strA = os3.a(tvAccountActivity, str);
        if (strA != null) {
            return strA;
        }
        if (str != null) {
            return str;
        }
        String string = tvAccountActivity.getString(i);
        xv1.e(string, "getString(...)");
        return string;
    }

    public static final void y(TvAccountActivity tvAccountActivity, String str, bf1 bf1Var) {
        float f = tvAccountActivity.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(tvAccountActivity);
        textView.setText(str);
        textView.setTextSize(30.0f);
        textView.setTextColor(hj0.a(tvAccountActivity, R.color.tv_text_primary));
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setGravity(17);
        textView.setLetterSpacing(0.15f);
        int i = (int) (8 * f);
        textView.setPadding(0, i, 0, i);
        String string = tvAccountActivity.getString(R.string.account_recovery_code);
        xv1.e(string, "getString(...)");
        String string2 = tvAccountActivity.getString(R.string.recovery_save_info);
        String string3 = tvAccountActivity.getString(R.string.recovery_saved_btn);
        xv1.e(string3, "getString(...)");
        df6.r(tvAccountActivity, string, string2, textView, string3, bf1Var, null, null, tvAccountActivity.getString(R.string.action_copy), new s(tvAccountActivity, str, 28), null, 2240);
    }

    public static final void z(TvAccountActivity tvAccountActivity, int i) {
        tvAccountActivity.getClass();
        df6.m(tvAccountActivity, i, false);
    }

    public final void A(Integer num) {
        if (this.N0) {
            return;
        }
        EditText editText = this.v0;
        if (editText == null) {
            xv1.q("userField");
            throw null;
        }
        String string = c24.p0(editText.getText().toString()).toString();
        EditText editText2 = this.w0;
        if (editText2 == null) {
            xv1.q("passField");
            throw null;
        }
        String string2 = editText2.getText().toString();
        if (c24.J(string) || c24.J(string2)) {
            String string3 = getString(R.string.msg_username_password_required);
            xv1.e(string3, "getString(...)");
            H(string3);
            return;
        }
        int iA = t46.a(this, "login_attempts");
        if (iA > 0) {
            String string4 = getString(R.string.msg_too_many_attempts_fmt, Integer.valueOf(iA));
            xv1.e(string4, "getString(...)");
            H(string4);
            return;
        }
        this.N0 = true;
        cm4.c(this);
        TextView textView = this.u0;
        if (textView == null) {
            xv1.q("errorView");
            throw null;
        }
        textView.setVisibility(8);
        l46.c(pi5.a(this), null, new q3((KeyEvent.Callback) this, string, (Object) string2, (Object) num, (qj0) null, 22), 3);
    }

    public final boolean B(View view) {
        View currentFocus = getCurrentFocus();
        if (currentFocus == null) {
            return false;
        }
        while (currentFocus != null) {
            if (currentFocus == view) {
                return currentFocus.getVisibility() == 0;
            }
            Object parent = currentFocus.getParent();
            currentFocus = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    public final void C() {
        if (this.R0) {
            return;
        }
        ic3 ic3Var = ic3.a;
        if (ic3.b(this) < 0 || SystemClock.elapsedRealtime() < s26.a) {
            this.Q0 = ic3.b(this) >= 0;
            return;
        }
        this.Q0 = false;
        this.R0 = true;
        oi1.p(this, new zl4(this, 3), new zl4(this, 4), 4);
    }

    public final void D() {
        EditText editText = this.w0;
        if (editText == null) {
            xv1.q("passField");
            throw null;
        }
        Object systemService = editText.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
        int iOrdinal = this.O0.ordinal();
        if (iOrdinal == 0) {
            A(null);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2 && !this.N0) {
                EditText editText2 = this.v0;
                if (editText2 == null) {
                    xv1.q("userField");
                    throw null;
                }
                String string = c24.p0(editText2.getText().toString()).toString();
                EditText editText3 = this.A0;
                if (editText3 == null) {
                    xv1.q("codeField");
                    throw null;
                }
                String string2 = c24.p0(editText3.getText().toString()).toString();
                EditText editText4 = this.w0;
                if (editText4 == null) {
                    xv1.q("passField");
                    throw null;
                }
                String string3 = editText4.getText().toString();
                if (c24.J(string) || c24.J(string2) || c24.J(string3)) {
                    String string4 = getString(R.string.msg_username_password_required);
                    xv1.e(string4, "getString(...)");
                    H(string4);
                    return;
                }
                int iA = t46.a(this, "login_attempts");
                if (iA > 0) {
                    String string5 = getString(R.string.msg_too_many_attempts_fmt, Integer.valueOf(iA));
                    xv1.e(string5, "getString(...)");
                    H(string5);
                    return;
                }
                this.N0 = true;
                cm4.c(this);
                TextView textView = this.u0;
                if (textView == null) {
                    xv1.q("errorView");
                    throw null;
                }
                textView.setVisibility(8);
                l46.c(pi5.a(this), null, new h3(string, string2, string3, this, (qj0) null), 3);
                return;
            }
            return;
        }
        if (this.N0) {
            return;
        }
        EditText editText5 = this.v0;
        if (editText5 == null) {
            xv1.q("userField");
            throw null;
        }
        String string6 = c24.p0(editText5.getText().toString()).toString();
        EditText editText6 = this.w0;
        if (editText6 == null) {
            xv1.q("passField");
            throw null;
        }
        String string7 = editText6.getText().toString();
        if (c24.J(string6) || c24.J(string7)) {
            String string8 = getString(R.string.msg_username_password_required);
            xv1.e(string8, "getString(...)");
            H(string8);
            return;
        }
        if (c24.J(string6) || c24.J(string7)) {
            String string9 = getString(R.string.msg_all_fields_required);
            xv1.e(string9, "getString(...)");
            H(string9);
            return;
        }
        Pattern patternCompile = Pattern.compile("[a-zA-Z0-9_]{3,30}");
        xv1.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(string6).matches()) {
            String string10 = getString(R.string.msg_username_rules);
            xv1.e(string10, "getString(...)");
            H(string10);
            return;
        }
        if (string7.length() < 8) {
            String string11 = getString(R.string.msg_password_min);
            xv1.e(string11, "getString(...)");
            H(string11);
            return;
        }
        EditText editText7 = this.B0;
        if (editText7 == null) {
            xv1.q("confirmField");
            throw null;
        }
        if (!string7.equals(editText7.getText().toString())) {
            String string12 = getString(R.string.msg_passwords_no_match);
            xv1.e(string12, "getString(...)");
            H(string12);
            return;
        }
        String string13 = getString(R.string.about_terms_title);
        String string14 = getString(R.string.terms_full);
        String string15 = getString(R.string.account_register);
        String string16 = getString(android.R.string.cancel);
        xv1.c(string13);
        xv1.c(string15);
        df6.r(this, string13, string14, null, string15, new m3(this, string6, string7, 18), string16, new zl4(this, 2), null, null, null, 3848);
    }

    public final void E() {
        int i;
        View view;
        View view2;
        int i2 = 0;
        boolean z = this.O0 == tl4.T;
        EditText editText = this.A0;
        if (editText == null) {
            xv1.q("codeField");
            throw null;
        }
        editText.setVisibility(z ? 0 : 8);
        View view3 = this.C0;
        if (view3 == null) {
            xv1.q("confirmRow");
            throw null;
        }
        tl4 tl4Var = this.O0;
        tl4 tl4Var2 = tl4.S;
        view3.setVisibility(tl4Var == tl4Var2 ? 0 : 8);
        findViewById(R.id.tvAccountPairBtn).setVisibility(this.O0 == tl4.R ? 0 : 8);
        EditText editText2 = this.w0;
        if (editText2 == null) {
            xv1.q("passField");
            throw null;
        }
        editText2.setHint(z ? R.string.tv_account_new_password_hint : R.string.account_password_hint);
        TextView textView = this.x0;
        if (textView == null) {
            xv1.q("submit");
            throw null;
        }
        int iOrdinal = this.O0.ordinal();
        int i3 = R.string.account_sign_in;
        if (iOrdinal == 0) {
            i = R.string.account_sign_in;
        } else if (iOrdinal == 1) {
            i = R.string.account_register;
        } else {
            if (iOrdinal != 2) {
                throw new ke0();
            }
            i = R.string.tv_account_recover_action;
        }
        textView.setText(i);
        TextView textView2 = this.z0;
        if (textView2 == null) {
            xv1.q("switchMode");
            throw null;
        }
        textView2.setText(this.O0 == tl4Var2 ? R.string.account_sign_in : R.string.account_go_register);
        TextView textView3 = this.z0;
        if (textView3 == null) {
            xv1.q("switchMode");
            throw null;
        }
        textView3.setVisibility(z ? 8 : 0);
        TextView textView4 = this.D0;
        if (textView4 == null) {
            xv1.q("forgot");
            throw null;
        }
        if (!z) {
            i3 = R.string.account_forgot_password;
        }
        textView4.setText(i3);
        boolean z2 = getResources().getConfiguration().getLayoutDirection() == 1;
        EditText editText3 = this.v0;
        if (editText3 == null) {
            xv1.q("userField");
            throw null;
        }
        List listP = v66.p(editText3);
        EditText editText4 = this.A0;
        if (editText4 == null) {
            xv1.q("codeField");
            throw null;
        }
        List listP2 = v66.p(editText4);
        EditText editText5 = this.w0;
        if (editText5 == null) {
            xv1.q("passField");
            throw null;
        }
        List listV = jc0.v(editText5, findViewById(R.id.tvAccountPassToggle));
        EditText editText6 = this.B0;
        if (editText6 == null) {
            xv1.q("confirmField");
            throw null;
        }
        List listV2 = jc0.v(editText6, findViewById(R.id.tvAccountConfirmToggle));
        TextView textView5 = this.x0;
        if (textView5 == null) {
            xv1.q("submit");
            throw null;
        }
        List listV3 = jc0.v(textView5, findViewById(R.id.tvAccountPairBtn));
        TextView textView6 = this.z0;
        if (textView6 == null) {
            xv1.q("switchMode");
            throw null;
        }
        List listP3 = v66.p(textView6);
        TextView textView7 = this.D0;
        if (textView7 == null) {
            xv1.q("forgot");
            throw null;
        }
        List<List> listV4 = jc0.v(listP, listP2, listV, listV2, listV3, listP3, v66.p(textView7));
        ArrayList arrayList = new ArrayList(kc0.B(listV4, 10));
        for (List list : listV4) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                View view4 = (View) obj;
                if (view4.getVisibility() == 0) {
                    Object parent = view4.getParent();
                    View view5 = parent instanceof View ? (View) parent : null;
                    if (view5 != null) {
                        View view6 = this.r0;
                        if (view6 == null) {
                            xv1.q("signedOut");
                            throw null;
                        }
                        if (view5 == view6 || view5.getVisibility() == 0) {
                        }
                    }
                    arrayList2.add(obj);
                }
            }
            arrayList.add(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            if (!((List) obj2).isEmpty()) {
                arrayList3.add(obj2);
            }
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        int i6 = 0;
        while (i6 < size2) {
            Object obj3 = arrayList3.get(i6);
            i6++;
            int i7 = i5 + 1;
            if (i5 < 0) {
                jc0.A();
                throw null;
            }
            List list2 = (List) obj3;
            List list3 = (List) ic0.W(i5 - 1, arrayList3);
            int id = (list3 == null || (view2 = (View) ic0.U(list3)) == null) ? -1 : view2.getId();
            List list4 = (List) ic0.W(i7, arrayList3);
            int id2 = (list4 == null || (view = (View) ic0.U(list4)) == null) ? -1 : view.getId();
            int i8 = i2;
            for (Object obj4 : list2) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    jc0.A();
                    throw null;
                }
                View view7 = (View) obj4;
                view7.setNextFocusUpId(id);
                view7.setNextFocusDownId(id2);
                View view8 = (View) ic0.W(i9, list2);
                int id3 = view8 != null ? view8.getId() : view7 instanceof EditText ? -1 : view7.getId();
                View view9 = (View) ic0.W(i8 - 1, list2);
                int id4 = view9 != null ? view9.getId() : -1;
                if (z2) {
                    view7.setNextFocusLeftId(id3);
                    view7.setNextFocusRightId(id4);
                } else {
                    view7.setNextFocusRightId(id3);
                    view7.setNextFocusLeftId(id4);
                }
                i8 = i9;
                i2 = 0;
            }
            i5 = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b  */
    public final void F() {
        String strC;
        String string;
        long j;
        String strConcat;
        Drawable drawable;
        TextView textView = (TextView) findViewById(R.id.tvAccountProfilesBtn);
        int i = 0;
        if (textView != null) {
            ic3 ic3Var = ic3.a;
            xb3 xb3VarA = ic3.a(this);
            float f = getResources().getDisplayMetrics().density;
            if (xb3VarA != null) {
                List list = tb3.a;
                drawable = tb3.b(this, xb3VarA);
            } else {
                List list2 = tb3.a;
                drawable = getDrawable(tb3.c(0, ""));
            }
            if (drawable != null) {
                int i2 = (int) (22 * f);
                drawable.setBounds(0, 0, i2, i2);
            }
            textView.setCompoundDrawablesRelative(drawable, null, null, null);
        }
        j93 j93Var = j93.a;
        String strD = j93Var.d(this);
        String strF = j93Var.f(this);
        if (strD == null || c24.J(strD) || strF == null || c24.J(strF)) {
            View view = this.q0;
            if (view == null) {
                xv1.q("signedIn");
                throw null;
            }
            view.setVisibility(8);
            View view2 = this.r0;
            if (view2 == null) {
                xv1.q("signedOut");
                throw null;
            }
            view2.setVisibility(0);
            View view3 = this.r0;
            if (view3 == null) {
                xv1.q("signedOut");
                throw null;
            }
            if (B(view3)) {
                return;
            }
            EditText editText = this.v0;
            if (editText != null) {
                editText.post(new sl4(this, i));
                return;
            } else {
                xv1.q("userField");
                throw null;
            }
        }
        View view4 = this.r0;
        if (view4 == null) {
            xv1.q("signedOut");
            throw null;
        }
        view4.setVisibility(8);
        View view5 = this.q0;
        if (view5 == null) {
            xv1.q("signedIn");
            throw null;
        }
        view5.setVisibility(0);
        String strB = j93Var.b(this);
        TextView textView2 = this.s0;
        if (textView2 == null) {
            xv1.q("nameView");
            throw null;
        }
        textView2.setText(c24.J(strB) ? strF : strB);
        List list3 = tb3.a;
        xb3 xb3VarL = tb3.l(this);
        ((TextView) findViewById(R.id.tvAccountWatching)).setVisibility(xb3VarL != null ? 0 : 8);
        TextView textView3 = (TextView) findViewById(R.id.tvAccountOf);
        String str = c24.J(strB) ? strF : strB;
        if (xb3VarL != null) {
            String str2 = xb3VarL.b;
            if (!str2.equals(str) || xb3VarL.a()) {
                TextView textView4 = this.s0;
                if (textView4 == null) {
                    xv1.q("nameView");
                    throw null;
                }
                textView4.setText(str2);
                if (!c24.J(strB)) {
                    strF = strB;
                }
                String string2 = getString(R.string.profile_account_fmt, strF);
                if (xb3VarL.a()) {
                    List list4 = ix2.a;
                    strConcat = "  ·  ".concat(ix2.i(this, xb3VarL.d));
                } else {
                    strConcat = "";
                }
                textView3.setText(string2 + strConcat);
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
        } else {
            textView3.setVisibility(8);
        }
        nj3 nj3VarD = mj3.d(this);
        boolean zA = j93Var.A(this);
        if (zA) {
            strC = j93Var.c(this);
            if (c24.J(strC)) {
                if (j93Var.A(this)) {
                    strC = "vip";
                } else {
                    strC = "";
                }
            }
        } else {
            strC = "";
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.tvAccountBadge);
        frameLayout.removeAllViews();
        LinearLayout linearLayoutE = a36.e(this, strC, 1.15f);
        if (linearLayoutE != null) {
            frameLayout.addView(linearLayoutE);
        }
        frameLayout.setVisibility(frameLayout.getChildCount() > 0 ? 0 : 8);
        View viewFindViewById = findViewById(R.id.tvAccountAvatarFrame);
        xv1.e(viewFindViewById, "findViewById(...)");
        a36.a((ViewGroup) viewFindViewById, strC, 30.0f);
        ((TextView) findViewById(R.id.tvAccountDisplayNameBtn)).setText(getString(R.string.account_display_name) + (c24.J(strB) ? "" : "  ·  ".concat(strB)));
        TextView textView5 = this.L0;
        if (textView5 == null) {
            xv1.q("vipBtn");
            throw null;
        }
        textView5.setCompoundDrawablesRelativeWithIntrinsicBounds(a36.c(strC), 0, 0, 0);
        TextView textView6 = this.L0;
        if (textView6 == null) {
            xv1.q("vipBtn");
            throw null;
        }
        textView6.setVisibility((zA || nj3VarD.W) ? 0 : 8);
        TextView textView7 = this.L0;
        if (textView7 == null) {
            xv1.q("vipBtn");
            throw null;
        }
        if (zA) {
            nj3 nj3VarD2 = mj3.d(this);
            if (nj3VarD2.W && nj3VarD2.Y && j93Var.z(this) && j93Var.A(this) && !j93Var.c(this).equals("founders")) {
                string = getString(R.string.premium_upgrade_title);
            } else if (zA) {
                string = getString(R.string.premium_title);
            } else {
                string = getString(R.string.premium_get_vip);
            }
        } else if (zA) {
            string = getString(R.string.premium_title);
        } else {
            string = getString(R.string.premium_get_vip);
        }
        textView7.setText(string);
        int i3 = (int) (getResources().getDisplayMetrics().density * 88);
        ImageView imageView = this.J0;
        if (imageView == null) {
            xv1.q("avatarView");
            throw null;
        }
        imageView.setImageDrawable(aa6.a(this, i3));
        try {
            j = j93Var.x(this).getLong("auth_created_at", 0L);
        } catch (Exception e) {
            e.getMessage();
            j = 0;
        }
        if (j > 0) {
            TextView textView8 = this.t0;
            if (textView8 == null) {
                xv1.q("sinceView");
                throw null;
            }
            textView8.setVisibility(0);
            TextView textView9 = this.t0;
            if (textView9 == null) {
                xv1.q("sinceView");
                throw null;
            }
            textView9.setText(getString(R.string.account_member_since_fmt, DateFormat.getDateInstance(2).format(new Date(j * ((long) 1000)))));
        } else {
            TextView textView10 = this.t0;
            if (textView10 == null) {
                xv1.q("sinceView");
                throw null;
            }
            textView10.setVisibility(8);
        }
        View view6 = this.q0;
        if (view6 == null) {
            xv1.q("signedIn");
            throw null;
        }
        if (B(view6)) {
            return;
        }
        View viewFindViewById2 = findViewById(R.id.tvAccountDisplayNameBtn);
        viewFindViewById2.post(new w5(12, viewFindViewById2));
    }

    public final void G(tl4 tl4Var) {
        this.O0 = tl4Var;
        TextView textView = this.u0;
        if (textView == null) {
            xv1.q("errorView");
            throw null;
        }
        textView.setVisibility(8);
        TextView textView2 = this.E0;
        if (textView2 == null) {
            xv1.q("recovery");
            throw null;
        }
        textView2.setVisibility(8);
        E();
        EditText editText = this.v0;
        if (editText != null) {
            editText.post(new sl4(this, 1));
        } else {
            xv1.q("userField");
            throw null;
        }
    }

    public final void H(String str) {
        TextView textView = this.u0;
        if (textView == null) {
            xv1.q("errorView");
            throw null;
        }
        textView.setText(str);
        TextView textView2 = this.u0;
        if (textView2 != null) {
            textView2.setVisibility(0);
        } else {
            xv1.q("errorView");
            throw null;
        }
    }

    public final void I(df1 df1Var) {
        if (this.N0) {
            return;
        }
        this.N0 = true;
        cm4.c(this);
        l46.c(pi5.a(this), null, new ul4(df1Var, this, null), 3);
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, TvAccountActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 27));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i = 1;
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else {
            getWindow().setFlags(512, 512);
        }
        setContentView(R.layout.tv_activity_account);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        ImageView imageView = (ImageView) findViewById(R.id.tvBackdrop);
        ao4 ao4Var = ao4.a;
        Bitmap bitmapE = ao4.e();
        if (bitmapE != null) {
            imageView.setImageBitmap(bitmapE);
        }
        pl4 pl4Var = new pl4(imageView, i);
        ao4.a(pl4Var);
        this.P0 = pl4Var;
        View viewFindViewById = findViewById(R.id.tvAccountSignedIn);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvAccountSignedOut);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.r0 = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tvAccountName);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.s0 = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tvAccountSince);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.t0 = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tvAccountError);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.u0 = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tvAccountUser);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.v0 = (EditText) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tvAccountPass);
        xv1.e(viewFindViewById7, "findViewById(...)");
        this.w0 = (EditText) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tvAccountSubmit);
        xv1.e(viewFindViewById8, "findViewById(...)");
        this.x0 = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.tvAccountSignOut);
        xv1.e(viewFindViewById9, "findViewById(...)");
        this.y0 = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.tvAccountSwitchMode);
        xv1.e(viewFindViewById10, "findViewById(...)");
        this.z0 = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.tvAccountCode);
        xv1.e(viewFindViewById11, "findViewById(...)");
        this.A0 = (EditText) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.tvAccountConfirm);
        xv1.e(viewFindViewById12, "findViewById(...)");
        this.B0 = (EditText) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.tvAccountConfirmRow);
        xv1.e(viewFindViewById13, "findViewById(...)");
        this.C0 = viewFindViewById13;
        EditText editText = this.w0;
        if (editText == null) {
            xv1.q("passField");
            throw null;
        }
        View viewFindViewById14 = findViewById(R.id.tvAccountPassToggle);
        xv1.e(viewFindViewById14, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById14;
        final int i2 = 0;
        final int i3 = 8;
        xn4.b(imageView2, -1.0f, false, 8);
        int i4 = 22;
        imageView2.setOnClickListener(new v5(editText, imageView2, i4));
        EditText editText2 = this.B0;
        if (editText2 == null) {
            xv1.q("confirmField");
            throw null;
        }
        View viewFindViewById15 = findViewById(R.id.tvAccountConfirmToggle);
        xv1.e(viewFindViewById15, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById15;
        xn4.b(imageView3, -1.0f, false, 8);
        imageView3.setOnClickListener(new v5(editText2, imageView3, i4));
        View viewFindViewById16 = findViewById(R.id.tvAccountForgot);
        xv1.e(viewFindViewById16, "findViewById(...)");
        this.D0 = (TextView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.tvAccountRecovery);
        xv1.e(viewFindViewById17, "findViewById(...)");
        this.E0 = (TextView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.tvAccountUsernameBtn);
        xv1.e(viewFindViewById18, "findViewById(...)");
        this.F0 = (TextView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.tvAccountPasswordBtn);
        xv1.e(viewFindViewById19, "findViewById(...)");
        this.G0 = (TextView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.tvAccountRecoveryBtn);
        xv1.e(viewFindViewById20, "findViewById(...)");
        this.H0 = (TextView) viewFindViewById20;
        View viewFindViewById21 = findViewById(R.id.tvAccountAvatarBtn);
        xv1.e(viewFindViewById21, "findViewById(...)");
        this.I0 = (TextView) viewFindViewById21;
        View viewFindViewById22 = findViewById(R.id.tvAccountAvatar);
        xv1.e(viewFindViewById22, "findViewById(...)");
        this.J0 = (ImageView) viewFindViewById22;
        View viewFindViewById23 = findViewById(R.id.tvAccountDeleteBtn);
        xv1.e(viewFindViewById23, "findViewById(...)");
        this.K0 = (TextView) viewFindViewById23;
        View viewFindViewById24 = findViewById(R.id.tvAccountVipBtn);
        xv1.e(viewFindViewById24, "findViewById(...)");
        this.L0 = (TextView) viewFindViewById24;
        View viewFindViewById25 = findViewById(R.id.tvAccountDevicesBtn);
        xv1.e(viewFindViewById25, "findViewById(...)");
        this.M0 = (TextView) viewFindViewById25;
        boolean z = xn4.a;
        TextView textView = this.L0;
        if (textView == null) {
            xv1.q("vipBtn");
            throw null;
        }
        xn4.b(textView, 20.0f, false, 8);
        TextView textView2 = this.M0;
        if (textView2 == null) {
            xv1.q("devicesBtn");
            throw null;
        }
        xn4.b(textView2, 12.0f, false, 8);
        TextView textView3 = this.L0;
        if (textView3 == null) {
            xv1.q("vipBtn");
            throw null;
        }
        final int i5 = 9;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2;
                int i7 = 1;
                int i8 = 4;
                int i9 = 0;
                switch (i5) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i10 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i9), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i11 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final TvAccountActivity tvAccountActivity3 = this.S;
                        int i12 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView4 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView5 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView6 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView7 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z2 = xn4.a;
                            xv1.c(textView7);
                            xn4.b(textView7, 22.0f, false, 8);
                            final int i13 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView7.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView4, textView5, progressBar2, textView6, i13, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView7.requestFocus();
                            oa6.c(viewInflate, new yp4(textView7, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView4, textView5, progressBar2, textView6, i13, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i14 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i7), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i15 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i6), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i16 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i7), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i17 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i8), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i18 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z3 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i7 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i7 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z3) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i19 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView4 = this.M0;
        if (textView4 == null) {
            xv1.q("devicesBtn");
            throw null;
        }
        final int i6 = 10;
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2;
                int i8 = 1;
                int i9 = 4;
                int i10 = 0;
                switch (i6) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i11 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i10), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i12 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i13 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView5 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView6 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView7 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView8 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z2 = xn4.a;
                            xv1.c(textView8);
                            xn4.b(textView8, 22.0f, false, 8);
                            final int i14 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView8.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView5, textView6, progressBar2, textView7, i14, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView8.requestFocus();
                            oa6.c(viewInflate, new yp4(textView8, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView5, textView6, progressBar2, textView7, i14, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i15 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i8), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i16 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i7), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i17 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i8), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i18 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i9), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i19 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z3 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i8 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i8 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z3) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i110 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView5 = (TextView) findViewById(R.id.tvAccountProfilesBtn);
        xv1.c(textView5);
        xn4.b(textView5, 12.0f, false, 8);
        final int i7 = 11;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2;
                int i9 = 1;
                int i10 = 4;
                int i11 = 0;
                switch (i7) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i12 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i11), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i13 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i14 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView6 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView7 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView8 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView9 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z2 = xn4.a;
                            xv1.c(textView9);
                            xn4.b(textView9, 22.0f, false, 8);
                            final int i15 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView9.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView6, textView7, progressBar2, textView8, i15, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView9.requestFocus();
                            oa6.c(viewInflate, new yp4(textView9, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView6, textView7, progressBar2, textView8, i15, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i16 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i9), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i17 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i8), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i18 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i9), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i19 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i10), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i110 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z3 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i9 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i9 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z3) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i111 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        EditText editText3 = this.v0;
        if (editText3 == null) {
            xv1.q("userField");
            throw null;
        }
        xn4.f(editText3, 12.0f);
        EditText editText4 = this.w0;
        if (editText4 == null) {
            xv1.q("passField");
            throw null;
        }
        xn4.f(editText4, 12.0f);
        TextView textView6 = this.x0;
        if (textView6 == null) {
            xv1.q("submit");
            throw null;
        }
        xn4.b(textView6, 28.0f, false, 8);
        TextView textView7 = this.y0;
        if (textView7 == null) {
            xv1.q("signOut");
            throw null;
        }
        xn4.b(textView7, 28.0f, false, 8);
        TextView textView8 = this.z0;
        if (textView8 == null) {
            xv1.q("switchMode");
            throw null;
        }
        xn4.b(textView8, 24.0f, false, 8);
        EditText editText5 = this.A0;
        if (editText5 == null) {
            xv1.q("codeField");
            throw null;
        }
        xn4.f(editText5, 12.0f);
        EditText editText6 = this.B0;
        if (editText6 == null) {
            xv1.q("confirmField");
            throw null;
        }
        xn4.f(editText6, 12.0f);
        TextView textView9 = this.D0;
        if (textView9 == null) {
            xv1.q("forgot");
            throw null;
        }
        xn4.b(textView9, 22.0f, false, 8);
        View viewFindViewById26 = findViewById(R.id.tvAccountDisplayNameBtn);
        TextView textView10 = this.F0;
        if (textView10 == null) {
            xv1.q("usernameBtn");
            throw null;
        }
        TextView textView11 = this.G0;
        if (textView11 == null) {
            xv1.q("passwordBtn");
            throw null;
        }
        TextView textView12 = this.H0;
        if (textView12 == null) {
            xv1.q("recoveryBtn");
            throw null;
        }
        TextView textView13 = this.I0;
        if (textView13 == null) {
            xv1.q("avatarBtn");
            throw null;
        }
        final int i8 = 2;
        final int i9 = 3;
        final int i10 = 4;
        for (View view : jc0.v(viewFindViewById26, textView10, textView11, textView12, textView13)) {
            boolean z2 = xn4.a;
            xv1.c(view);
            xn4.b(view, 12.0f, false, 8);
        }
        boolean z3 = xn4.a;
        TextView textView14 = this.K0;
        if (textView14 == null) {
            xv1.q("deleteBtn");
            throw null;
        }
        xn4.b(textView14, 22.0f, false, 8);
        TextView textView15 = this.z0;
        if (textView15 == null) {
            xv1.q("switchMode");
            throw null;
        }
        final int i11 = 12;
        textView15.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i12 = 2;
                int i13 = 1;
                int i14 = 4;
                int i15 = 0;
                switch (i11) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i16 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i15), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i17 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i18 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView16 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView17 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView18 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView19 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView19);
                            xn4.b(textView19, 22.0f, false, 8);
                            final int i19 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView19.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView16, textView17, progressBar2, textView18, i19, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView19.requestFocus();
                            oa6.c(viewInflate, new yp4(textView19, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView16, textView17, progressBar2, textView18, i19, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i110 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i13), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i111 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i12), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i112 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i13), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i113 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i14), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i114 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i13 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i13 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i115 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView16 = this.D0;
        if (textView16 == null) {
            xv1.q("forgot");
            throw null;
        }
        final int i12 = 13;
        textView16.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i13 = 2;
                int i14 = 1;
                int i15 = 4;
                int i16 = 0;
                switch (i12) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i17 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i16), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i18 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i19 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView17 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView18 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView19 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView110);
                            xn4.b(textView110, 22.0f, false, 8);
                            final int i110 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView110.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView17, textView18, progressBar2, textView19, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView110.requestFocus();
                            oa6.c(viewInflate, new yp4(textView110, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView17, textView18, progressBar2, textView19, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i111 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i14), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i112 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i13), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i113 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i14), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i15), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i115 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i14 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i14 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        i().a(this, new p(this, 18));
        TextView textView17 = this.x0;
        if (textView17 == null) {
            xv1.q("submit");
            throw null;
        }
        textView17.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i13 = 2;
                int i14 = 1;
                int i15 = 4;
                int i16 = 0;
                switch (i) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i17 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i16), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i18 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i19 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView18 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView19 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView111);
                            xn4.b(textView111, 22.0f, false, 8);
                            final int i110 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView111.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView18, textView19, progressBar2, textView110, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView111.requestFocus();
                            oa6.c(viewInflate, new yp4(textView111, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView18, textView19, progressBar2, textView110, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i111 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i14), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i112 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i13), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i113 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i14), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i15), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i115 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i14 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i14 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        View viewFindViewById27 = findViewById(R.id.tvAccountPairBtn);
        xv1.c(viewFindViewById27);
        xn4.b(viewFindViewById27, 28.0f, false, 8);
        viewFindViewById27.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i13 = 2;
                int i14 = 1;
                int i15 = 4;
                int i16 = 0;
                switch (i8) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i17 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i16), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i18 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i19 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView18 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView19 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView111);
                            xn4.b(textView111, 22.0f, false, 8);
                            final int i110 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView111.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView18, textView19, progressBar2, textView110, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView111.requestFocus();
                            oa6.c(viewInflate, new yp4(textView111, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView18, textView19, progressBar2, textView110, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i111 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i14), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i112 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i13), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i113 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i14), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i15), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i115 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i14 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i14 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView18 = this.y0;
        if (textView18 == null) {
            xv1.q("signOut");
            throw null;
        }
        textView18.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i13 = 2;
                int i14 = 1;
                int i15 = 4;
                int i16 = 0;
                switch (i9) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i17 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i16), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i18 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i19 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView19 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView112 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView112);
                            xn4.b(textView112, 22.0f, false, 8);
                            final int i110 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView112.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView19, textView110, progressBar2, textView111, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView112.requestFocus();
                            oa6.c(viewInflate, new yp4(textView112, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView19, textView110, progressBar2, textView111, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i111 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i14), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i112 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i13), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i113 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i14), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i15), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i115 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i14 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i14 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView19 = this.F0;
        if (textView19 == null) {
            xv1.q("usernameBtn");
            throw null;
        }
        textView19.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i13 = 2;
                int i14 = 1;
                int i15 = 4;
                int i16 = 0;
                switch (i10) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i17 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i16), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i18 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i19 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView112 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView113 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView113);
                            xn4.b(textView113, 22.0f, false, 8);
                            final int i110 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView113.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView113.requestFocus();
                            oa6.c(viewInflate, new yp4(textView113, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i111 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i14), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i112 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i13), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i113 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i14), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i15), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i115 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i14 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i14 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        findViewById(R.id.tvAccountDisplayNameBtn).setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i13 = 2;
                int i14 = 1;
                int i15 = 4;
                int i16 = 0;
                switch (i2) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i17 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i16), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i18 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i19 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView112 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView113 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView113);
                            xn4.b(textView113, 22.0f, false, 8);
                            final int i110 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView113.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView113.requestFocus();
                            oa6.c(viewInflate, new yp4(textView113, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i110, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i111 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i14), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i112 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i13), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i113 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i14), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i15), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i115 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i14 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i14 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView20 = this.G0;
        if (textView20 == null) {
            xv1.q("passwordBtn");
            throw null;
        }
        final int i13 = 5;
        textView20.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i14 = 2;
                int i15 = 1;
                int i16 = 4;
                int i17 = 0;
                switch (i13) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i18 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i17), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i19 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i110 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView112 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView113 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView113);
                            xn4.b(textView113, 22.0f, false, 8);
                            final int i111 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView113.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i111, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView113.requestFocus();
                            oa6.c(viewInflate, new yp4(textView113, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i111, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i112 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i15), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i113 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i14), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i15), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i115 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i16), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i116 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i15 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i15 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i117 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView21 = this.H0;
        if (textView21 == null) {
            xv1.q("recoveryBtn");
            throw null;
        }
        final int i14 = 6;
        textView21.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i15 = 2;
                int i16 = 1;
                int i17 = 4;
                int i18 = 0;
                switch (i14) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i19 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i18), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i110 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i111 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView112 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView113 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView113);
                            xn4.b(textView113, 22.0f, false, 8);
                            final int i112 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView113.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i112, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView113.requestFocus();
                            oa6.c(viewInflate, new yp4(textView113, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i112, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i113 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i16), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i114 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i15), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i115 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i16), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i17), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i117 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i16 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i16 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i118 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView22 = this.I0;
        if (textView22 == null) {
            xv1.q("avatarBtn");
            throw null;
        }
        final int i15 = 7;
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = 2;
                int i17 = 1;
                int i18 = 4;
                int i19 = 0;
                switch (i15) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i110 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i19), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i111 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i112 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView112 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView113 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView113);
                            xn4.b(textView113, 22.0f, false, 8);
                            final int i113 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView113.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i113, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView113.requestFocus();
                            oa6.c(viewInflate, new yp4(textView113, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i113, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i17), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i115 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i16), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i17), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i117 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i18), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i118 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i17 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i17 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i119 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        TextView textView23 = this.K0;
        if (textView23 == null) {
            xv1.q("deleteBtn");
            throw null;
        }
        textView23.setOnClickListener(new View.OnClickListener(this) { // from class: rl4
            public final /* synthetic */ TvAccountActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = 2;
                int i17 = 1;
                int i18 = 4;
                int i19 = 0;
                switch (i3) {
                    case 0:
                        TvAccountActivity tvAccountActivity = this.S;
                        int i110 = TvAccountActivity.T0;
                        j93 j93Var = j93.a;
                        String strD = j93Var.d(tvAccountActivity);
                        if (strD == null) {
                            return;
                        }
                        String string = tvAccountActivity.getString(R.string.account_display_name);
                        xv1.e(string, "getString(...)");
                        String string2 = tvAccountActivity.getString(R.string.account_display_name_hint);
                        xv1.e(string2, "getString(...)");
                        List listP = v66.p(new yn4(string2, j93Var.b(tvAccountActivity), 2));
                        String string3 = tvAccountActivity.getString(R.string.action_save);
                        xv1.e(string3, "getString(...)");
                        oi1.x(tvAccountActivity, string, null, listP, string3, new xl4(tvAccountActivity, strD, i19), 36);
                        return;
                    case 1:
                        TvAccountActivity tvAccountActivity2 = this.S;
                        int i111 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity2, "this$0");
                        tvAccountActivity2.D();
                        return;
                    case 2:
                        final ye0 tvAccountActivity3 = this.S;
                        int i112 = TvAccountActivity.T0;
                        final am4 am4Var = new am4(tvAccountActivity3);
                        final ViewGroup viewGroup = (ViewGroup) tvAccountActivity3.findViewById(android.R.id.content);
                        if (viewGroup != null && viewGroup.findViewById(R.id.tvPairRoot) == null) {
                            final View viewInflate = LayoutInflater.from(tvAccountActivity3).inflate(R.layout.tv_pair_panel, viewGroup, false);
                            final ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.tvPairQr);
                            final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.tvPairQrLoading);
                            final TextView textView110 = (TextView) viewInflate.findViewById(R.id.tvPairCode);
                            final TextView textView111 = (TextView) viewInflate.findViewById(R.id.tvPairStatus);
                            final ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.tvPairSpinner);
                            final TextView textView112 = (TextView) viewInflate.findViewById(R.id.tvPairExpires);
                            TextView textView113 = (TextView) viewInflate.findViewById(R.id.tvPairNewCode);
                            boolean z4 = xn4.a;
                            xv1.c(textView113);
                            xn4.b(textView113, 22.0f, false, 8);
                            final int i113 = (int) (212 * tvAccountActivity3.getResources().getDisplayMetrics().density);
                            final View currentFocus = tvAccountActivity3.getCurrentFocus();
                            final yh3 yh3Var = new yh3();
                            final th3 th3Var = new th3();
                            final yh3 yh3Var2 = new yh3();
                            yh3Var2.R = new xp4(th3Var, yh3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            hu2 hu2VarI = tvAccountActivity3.i();
                            Object obj = yh3Var2.R;
                            if (obj == null) {
                                xv1.q("back");
                                throw null;
                            }
                            hu2VarI.a(tvAccountActivity3, (yt2) obj);
                            textView113.setOnClickListener(new View.OnClickListener() { // from class: wp4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i113, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                                }
                            });
                            viewGroup.addView(viewInflate);
                            ha6.i(viewGroup, viewInflate);
                            textView113.requestFocus();
                            oa6.c(viewInflate, new yp4(textView113, 0));
                            ja6.f(yh3Var, tvAccountActivity3, imageView4, progressBar, textView110, textView111, progressBar2, textView112, i113, am4Var, th3Var, yh3Var2, viewInflate, currentFocus, viewGroup);
                            return;
                        }
                        return;
                    case 3:
                        TvAccountActivity tvAccountActivity4 = this.S;
                        int i114 = TvAccountActivity.T0;
                        String string4 = tvAccountActivity4.getString(R.string.account_sign_out);
                        xv1.e(string4, "getString(...)");
                        v01.A(tvAccountActivity4, string4, jc0.v(tvAccountActivity4.getString(android.R.string.cancel), tvAccountActivity4.getString(R.string.account_sign_out)), -1, null, null, null, new yl4(tvAccountActivity4, i17), 240);
                        return;
                    case 4:
                        TvAccountActivity tvAccountActivity5 = this.S;
                        int i115 = TvAccountActivity.T0;
                        j93 j93Var2 = j93.a;
                        String strD2 = j93Var2.d(tvAccountActivity5);
                        if (strD2 == null) {
                            return;
                        }
                        String string5 = tvAccountActivity5.getString(R.string.account_change_username);
                        xv1.e(string5, "getString(...)");
                        String string6 = tvAccountActivity5.getString(R.string.account_username_hint);
                        xv1.e(string6, "getString(...)");
                        String strF = j93Var2.f(tvAccountActivity5);
                        if (strF == null) {
                            strF = "";
                        }
                        List listP2 = v66.p(new yn4(string6, strF, 2));
                        String string7 = tvAccountActivity5.getString(R.string.action_save);
                        xv1.e(string7, "getString(...)");
                        oi1.x(tvAccountActivity5, string5, null, listP2, string7, new xl4(tvAccountActivity5, strD2, i16), 36);
                        return;
                    case 5:
                        TvAccountActivity tvAccountActivity6 = this.S;
                        int i116 = TvAccountActivity.T0;
                        String strD3 = j93.a.d(tvAccountActivity6);
                        if (strD3 == null) {
                            return;
                        }
                        String string8 = tvAccountActivity6.getString(R.string.account_change_password);
                        xv1.e(string8, "getString(...)");
                        String string9 = tvAccountActivity6.getString(R.string.account_current_password_hint);
                        xv1.e(string9, "getString(...)");
                        yn4 yn4Var = new yn4(string9, null, 4);
                        String string10 = tvAccountActivity6.getString(R.string.account_new_password_hint);
                        xv1.e(string10, "getString(...)");
                        yn4 yn4Var2 = new yn4(string10, null, 4);
                        String string11 = tvAccountActivity6.getString(R.string.account_confirm_password_hint);
                        xv1.e(string11, "getString(...)");
                        List listV = jc0.v(yn4Var, yn4Var2, new yn4(string11, null, 4));
                        String string12 = tvAccountActivity6.getString(R.string.action_save);
                        xv1.e(string12, "getString(...)");
                        oi1.x(tvAccountActivity6, string8, null, listV, string12, new xl4(tvAccountActivity6, strD3, i17), 36);
                        return;
                    case 6:
                        TvAccountActivity tvAccountActivity7 = this.S;
                        int i117 = TvAccountActivity.T0;
                        String strD4 = j93.a.d(tvAccountActivity7);
                        if (strD4 == null) {
                            return;
                        }
                        String string13 = tvAccountActivity7.getString(R.string.account_recovery_code);
                        xv1.e(string13, "getString(...)");
                        String string14 = tvAccountActivity7.getString(R.string.recovery_regenerate_confirm);
                        String string15 = tvAccountActivity7.getString(R.string.account_current_password_hint);
                        xv1.e(string15, "getString(...)");
                        List listP3 = v66.p(new yn4(string15, null, 4));
                        String string16 = tvAccountActivity7.getString(R.string.action_generate);
                        xv1.e(string16, "getString(...)");
                        oi1.x(tvAccountActivity7, string13, string14, listP3, string16, new xl4(tvAccountActivity7, strD4, i18), 32);
                        return;
                    case 7:
                        TvAccountActivity tvAccountActivity8 = this.S;
                        int i118 = TvAccountActivity.T0;
                        j93 j93Var3 = j93.a;
                        String strD5 = j93Var3.d(tvAccountActivity8);
                        if (strD5 == null) {
                            return;
                        }
                        String strA = j93Var3.a(tvAccountActivity8);
                        boolean z5 = strA == null || c24.J(strA);
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.setType("image/*");
                        intent.addCategory("android.intent.category.OPENABLE");
                        i17 = intent.resolveActivity(tvAccountActivity8.getPackageManager()) == null ? 0 : 1;
                        a42 a42VarD = v66.d();
                        if (i17 != 0) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.tv_account_choose_image));
                        }
                        if (!z5) {
                            a42VarD.add(tvAccountActivity8.getString(R.string.avatar_remove_title));
                        }
                        a42 a42VarA = v66.a(a42VarD);
                        if (a42VarA.isEmpty()) {
                            String string17 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string17, "getString(...)");
                            df6.r(tvAccountActivity8, string17, tvAccountActivity8.getString(R.string.tv_account_avatar_phone_only), null, null, null, null, null, null, null, null, 4088);
                            return;
                        } else {
                            String string18 = tvAccountActivity8.getString(R.string.tv_account_avatar);
                            xv1.e(string18, "getString(...)");
                            v01.A(tvAccountActivity8, string18, a42VarA, -1, null, null, null, new tp(a42VarA, tvAccountActivity8, intent, strD5), 240);
                            return;
                        }
                    case 8:
                        TvAccountActivity tvAccountActivity9 = this.S;
                        int i119 = TvAccountActivity.T0;
                        String strD6 = j93.a.d(tvAccountActivity9);
                        if (strD6 == null) {
                            return;
                        }
                        String string19 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string19, "getString(...)");
                        String string20 = tvAccountActivity9.getString(R.string.account_delete_confirm);
                        String string21 = tvAccountActivity9.getString(R.string.account_password_hint);
                        xv1.e(string21, "getString(...)");
                        List listP4 = v66.p(new yn4(string21, null, 4));
                        String string22 = tvAccountActivity9.getString(R.string.account_delete_account);
                        xv1.e(string22, "getString(...)");
                        oi1.v(tvAccountActivity9, string19, string20, listP4, string22, false, new xl4(tvAccountActivity9, strD6, 3));
                        return;
                    case 9:
                        TvAccountActivity tvAccountActivity10 = this.S;
                        int i20 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity10, "this$0");
                        tvAccountActivity10.startActivity(new Intent(tvAccountActivity10, (Class<?>) TvPremiumActivity.class));
                        return;
                    case 10:
                        TvAccountActivity tvAccountActivity11 = this.S;
                        int i21 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity11, "this$0");
                        tvAccountActivity11.startActivity(new Intent(tvAccountActivity11, (Class<?>) TvDevicesActivity.class));
                        return;
                    case 11:
                        TvAccountActivity tvAccountActivity12 = this.S;
                        int i22 = TvAccountActivity.T0;
                        List list = tb3.a;
                        tvAccountActivity12.startActivity(tb3.i(tvAccountActivity12, false, false));
                        return;
                    case 12:
                        TvAccountActivity tvAccountActivity13 = this.S;
                        int i23 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity13, "this$0");
                        tl4 tl4Var = tvAccountActivity13.O0;
                        tl4 tl4Var2 = tl4.S;
                        if (tl4Var == tl4Var2) {
                            tl4Var2 = tl4.R;
                        }
                        tvAccountActivity13.G(tl4Var2);
                        return;
                    default:
                        TvAccountActivity tvAccountActivity14 = this.S;
                        int i24 = TvAccountActivity.T0;
                        xv1.f(tvAccountActivity14, "this$0");
                        tl4 tl4Var3 = tvAccountActivity14.O0;
                        tl4 tl4Var4 = tl4.T;
                        if (tl4Var3 == tl4Var4) {
                            tl4Var4 = tl4.R;
                        }
                        tvAccountActivity14.G(tl4Var4);
                        return;
                }
            }
        });
        EditText editText7 = this.v0;
        if (editText7 == null) {
            xv1.q("userField");
            throw null;
        }
        df6.x(editText7, new zl4(this, 5), new zl4(this, i14));
        EditText editText8 = this.A0;
        if (editText8 == null) {
            xv1.q("codeField");
            throw null;
        }
        df6.x(editText8, new zl4(this, i15), new zl4(this, i3));
        EditText editText9 = this.w0;
        if (editText9 == null) {
            xv1.q("passField");
            throw null;
        }
        df6.x(editText9, new zl4(this, 9), new zl4(this, 10));
        EditText editText10 = this.B0;
        if (editText10 == null) {
            xv1.q("confirmField");
            throw null;
        }
        df6.x(editText10, ic4.X, new zl4(this, 11));
        E();
        F();
        C();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        pl4 pl4Var = this.P0;
        if (pl4Var != null) {
            ao4 ao4Var = ao4.a;
            ao4.i(pl4Var);
        }
        this.P0 = null;
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.Q0) {
            ic3 ic3Var = ic3.a;
            if (ic3.b(this) >= 0) {
                s26.a = SystemClock.elapsedRealtime() + 60000;
            }
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        C();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.N0) {
            return;
        }
        F();
    }
}
