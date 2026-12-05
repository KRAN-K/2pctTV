package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.RegisterActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x2 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ AccountActivity S;

    public /* synthetic */ x2(AccountActivity accountActivity, int i) {
        this.R = i;
        this.S = accountActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object objA;
        int i = this.R;
        int i2 = 1;
        AccountActivity accountActivity = this.S;
        switch (i) {
            case 0:
                int i3 = AccountActivity.x0;
                try {
                    accountActivity.u0.a(x16.a());
                    objA = pu4.a;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (em3.a(objA) != null) {
                    df6.o(accountActivity, R.string.tv_account_avatar_phone_only, true);
                    return;
                }
                return;
            case 1:
                int i4 = AccountActivity.x0;
                AccountActivity accountActivity2 = this.S;
                String string = accountActivity2.getString(R.string.avatar_remove_title);
                xv1.e(string, "getString(...)");
                String string2 = accountActivity2.getString(R.string.avatar_remove_confirm);
                String string3 = accountActivity2.getString(R.string.action_remove);
                xv1.e(string3, "getString(...)");
                AccountActivity.H(accountActivity2, string, string2, null, string3, new i3(accountActivity2, 2), accountActivity2.getString(android.R.string.cancel), null, null, 932).show();
                return;
            case 2:
                int i5 = AccountActivity.x0;
                pa.d(accountActivity);
                return;
            case 3:
                int i6 = AccountActivity.x0;
                accountActivity.z(null);
                return;
            case 4:
                int i7 = AccountActivity.x0;
                f74 f74Var = pa.a;
                pa.f(accountActivity, new Intent(accountActivity, (Class<?>) RegisterActivity.class));
                return;
            case 5:
                int i8 = AccountActivity.x0;
                x64 x64Var = x64.a;
                x64.z(accountActivity, new g3(accountActivity, 1));
                accountActivity.I();
                return;
            case 6:
                int i9 = AccountActivity.x0;
                Dialog dialog = new Dialog(accountActivity);
                final qi4 qi4VarE = qi4.e(accountActivity.getLayoutInflater());
                EditText editText = (EditText) qi4VarE.V;
                dialog.setContentView((LinearLayout) qi4VarE.R);
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                }
                Window window2 = dialog.getWindow();
                if (window2 != null) {
                    window2.setLayout((int) (((double) accountActivity.getResources().getDisplayMetrics().widthPixels) * 0.9d), -2);
                }
                String strF = j93.a.f(accountActivity);
                editText.setText(strF != null ? strF : "");
                editText.selectAll();
                final int i10 = 0;
                ((LinearLayout) qi4VarE.S).setOnClickListener(new z2(dialog, i10));
                ((LinearLayout) qi4VarE.W).setOnClickListener(new a3(qi4VarE, accountActivity, dialog));
                editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: b3
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                        int i12 = i10;
                        qi4 qi4Var = qi4VarE;
                        switch (i12) {
                            case 0:
                                int i13 = AccountActivity.x0;
                                xv1.f(qi4Var, "$db");
                                if (i11 != 6) {
                                    return false;
                                }
                                ((LinearLayout) qi4Var.W).performClick();
                                return true;
                            default:
                                int i14 = AccountActivity.x0;
                                xv1.f(qi4Var, "$db");
                                if (i11 != 6) {
                                    return false;
                                }
                                ((LinearLayout) qi4Var.W).performClick();
                                return true;
                        }
                    }
                });
                dialog.show();
                return;
            case 7:
                int i11 = AccountActivity.x0;
                Dialog dialog2 = new Dialog(accountActivity);
                final qi4 qi4VarE2 = qi4.e(accountActivity.getLayoutInflater());
                LinearLayout linearLayout = (LinearLayout) qi4VarE2.S;
                EditText editText2 = (EditText) qi4VarE2.V;
                dialog2.setContentView((LinearLayout) qi4VarE2.R);
                Window window3 = dialog2.getWindow();
                if (window3 != null) {
                    window3.setBackgroundDrawable(new ColorDrawable(0));
                }
                Window window4 = dialog2.getWindow();
                if (window4 != null) {
                    window4.setLayout((int) (((double) accountActivity.getResources().getDisplayMetrics().widthPixels) * 0.9d), -2);
                }
                ((TextView) qi4VarE2.U).setText(R.string.account_display_name);
                editText2.setHint(accountActivity.getString(R.string.account_display_name_hint));
                editText2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(32)});
                editText2.setInputType(8193);
                editText2.setText(j93.a.b(accountActivity));
                editText2.selectAll();
                ((TextView) qi4VarE2.X).setText(R.string.action_save);
                mv1 mv1VarH = q46.h(0, linearLayout.getChildCount());
                ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                Iterator it = mv1VarH.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it;
                    if (!lv1Var.T) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i12 = 0;
                        while (i12 < size) {
                            Object obj = arrayList.get(i12);
                            i12++;
                            if (obj instanceof TextView) {
                                arrayList2.add(obj);
                            }
                        }
                        TextView textView = (TextView) ic0.V(arrayList2);
                        if (textView != null) {
                            textView.setText(android.R.string.cancel);
                        }
                        linearLayout.setOnClickListener(new z2(dialog2, 3));
                        ((LinearLayout) qi4VarE2.W).setOnClickListener(new a3(accountActivity, qi4VarE2, dialog2));
                        final int i13 = 1;
                        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: b3
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i14, KeyEvent keyEvent) {
                                int i15 = i13;
                                qi4 qi4Var = qi4VarE2;
                                switch (i15) {
                                    case 0:
                                        int i16 = AccountActivity.x0;
                                        xv1.f(qi4Var, "$db");
                                        if (i14 != 6) {
                                            return false;
                                        }
                                        ((LinearLayout) qi4Var.W).performClick();
                                        return true;
                                    default:
                                        int i17 = AccountActivity.x0;
                                        xv1.f(qi4Var, "$db");
                                        if (i14 != 6) {
                                            return false;
                                        }
                                        ((LinearLayout) qi4Var.W).performClick();
                                        return true;
                                }
                            }
                        });
                        dialog2.show();
                        return;
                    }
                    arrayList.add(linearLayout.getChildAt(lv1Var.nextInt()));
                }
                break;
            case 8:
                int i14 = AccountActivity.x0;
                List list = tb3.a;
                accountActivity.startActivity(tb3.i(accountActivity, false, false));
                return;
            case 9:
                int i15 = AccountActivity.x0;
                v01.E(accountActivity, null, ic4.Y);
                return;
            case 10:
                int i16 = AccountActivity.x0;
                Dialog dialog3 = new Dialog(accountActivity);
                View viewInflate = accountActivity.getLayoutInflater().inflate(R.layout.dialog_change_password, (ViewGroup) null, false);
                int i17 = R.id.cancelButton;
                LinearLayout linearLayout2 = (LinearLayout) bc6.a(R.id.cancelButton, viewInflate);
                if (linearLayout2 != null) {
                    i17 = R.id.confirmPasswordInput;
                    EditText editText3 = (EditText) bc6.a(R.id.confirmPasswordInput, viewInflate);
                    if (editText3 != null) {
                        i17 = R.id.currentPasswordInput;
                        EditText editText4 = (EditText) bc6.a(R.id.currentPasswordInput, viewInflate);
                        if (editText4 != null) {
                            i17 = R.id.dialogError;
                            TextView textView2 = (TextView) bc6.a(R.id.dialogError, viewInflate);
                            if (textView2 != null) {
                                i17 = R.id.newPasswordInput;
                                EditText editText5 = (EditText) bc6.a(R.id.newPasswordInput, viewInflate);
                                if (editText5 != null) {
                                    i17 = R.id.saveButton;
                                    LinearLayout linearLayout3 = (LinearLayout) bc6.a(R.id.saveButton, viewInflate);
                                    if (linearLayout3 != null) {
                                        i17 = R.id.saveLabel;
                                        TextView textView3 = (TextView) bc6.a(R.id.saveLabel, viewInflate);
                                        if (textView3 != null) {
                                            ImageView imageView = (ImageView) bc6.a(R.id.toggleConfirm, viewInflate);
                                            if (imageView != null) {
                                                ImageView imageView2 = (ImageView) bc6.a(R.id.toggleCurrent, viewInflate);
                                                if (imageView2 != null) {
                                                    ImageView imageView3 = (ImageView) bc6.a(R.id.toggleNew, viewInflate);
                                                    if (imageView3 != null) {
                                                        jl2 jl2Var = new jl2();
                                                        jl2Var.a = editText3;
                                                        jl2Var.b = editText4;
                                                        jl2Var.c = textView2;
                                                        jl2Var.d = editText5;
                                                        jl2Var.e = linearLayout3;
                                                        jl2Var.f = textView3;
                                                        dialog3.setContentView((LinearLayout) viewInflate);
                                                        Window window5 = dialog3.getWindow();
                                                        if (window5 != null) {
                                                            window5.setBackgroundDrawable(new ColorDrawable(0));
                                                        }
                                                        Window window6 = dialog3.getWindow();
                                                        if (window6 != null) {
                                                            window6.setLayout((int) (((double) accountActivity.getResources().getDisplayMetrics().widthPixels) * 0.9d), -2);
                                                        }
                                                        final int i18 = 0;
                                                        final m3 m3Var = new m3(new th3(), editText4, imageView2, i18);
                                                        final m3 m3Var2 = new m3(new th3(), editText5, imageView3, i18);
                                                        final m3 m3Var3 = new m3(new th3(), editText3, imageView, i18);
                                                        imageView2.setOnClickListener(new View.OnClickListener() { // from class: e3
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view2) {
                                                                int i19 = i18;
                                                                m3 m3Var4 = m3Var;
                                                                switch (i19) {
                                                                    case 0:
                                                                        int i20 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                    case 1:
                                                                        int i21 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                    default:
                                                                        int i22 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        final int i19 = 1;
                                                        imageView3.setOnClickListener(new View.OnClickListener() { // from class: e3
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view2) {
                                                                int i110 = i19;
                                                                m3 m3Var4 = m3Var2;
                                                                switch (i110) {
                                                                    case 0:
                                                                        int i20 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                    case 1:
                                                                        int i21 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                    default:
                                                                        int i22 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        final int i20 = 2;
                                                        imageView.setOnClickListener(new View.OnClickListener() { // from class: e3
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view2) {
                                                                int i110 = i20;
                                                                m3 m3Var4 = m3Var3;
                                                                switch (i110) {
                                                                    case 0:
                                                                        int i21 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                    case 1:
                                                                        int i22 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                    default:
                                                                        int i23 = AccountActivity.x0;
                                                                        m3Var4.invoke();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        linearLayout2.setOnClickListener(new z2(dialog3, 4));
                                                        linearLayout3.setOnClickListener(new f3(jl2Var, accountActivity, dialog3, 0));
                                                        editText3.setOnEditorActionListener(new y2(jl2Var, 1));
                                                        dialog3.show();
                                                        return;
                                                    }
                                                    i17 = R.id.toggleNew;
                                                } else {
                                                    i17 = R.id.toggleCurrent;
                                                }
                                            } else {
                                                i17 = R.id.toggleConfirm;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
            case 11:
                int i21 = AccountActivity.x0;
                j93 j93Var = j93.a;
                AccountActivity accountActivity3 = this.S;
                String strD = j93Var.d(accountActivity3);
                if (strD == null) {
                    return;
                }
                float f = accountActivity3.getResources().getDisplayMetrics().density;
                EditText editText6 = new EditText(accountActivity3);
                editText6.setHint(accountActivity3.getString(R.string.account_current_password_hint));
                editText6.setSingleLine();
                editText6.setInputType(129);
                editText6.setBackgroundResource(R.drawable.search_box_bg);
                editText6.setTextColor(editText6.getResources().getColor(R.color.text_primary, accountActivity3.getTheme()));
                editText6.setHintTextColor(editText6.getResources().getColor(R.color.text_tertiary, accountActivity3.getTheme()));
                int i22 = (int) (14 * f);
                int i23 = (int) (12 * f);
                editText6.setPadding(i22, i23, i22, i23);
                yh3 yh3Var = new yh3();
                String string4 = accountActivity3.getString(R.string.account_recovery_code);
                String string5 = accountActivity3.getString(R.string.recovery_regenerate_confirm);
                String string6 = accountActivity3.getString(R.string.action_generate);
                String string7 = accountActivity3.getString(android.R.string.cancel);
                xv1.c(string4);
                xv1.c(string6);
                Dialog dialogH = AccountActivity.H(accountActivity3, string4, string5, editText6, string6, new t3(editText6, accountActivity3, strD, yh3Var, 0), string7, null, null, 896);
                yh3Var.R = dialogH;
                dialogH.show();
                return;
            case 12:
                int i24 = AccountActivity.x0;
                AccountActivity accountActivity4 = this.S;
                float f2 = accountActivity4.getResources().getDisplayMetrics().density;
                LinearLayout linearLayout4 = new LinearLayout(accountActivity4);
                linearLayout4.setOrientation(1);
                String string8 = accountActivity4.getString(R.string.account_username_hint);
                xv1.e(string8, "getString(...)");
                EditText editTextG = AccountActivity.G(accountActivity4, f2, string8, false);
                String string9 = accountActivity4.getString(R.string.recovery_code_hint);
                xv1.e(string9, "getString(...)");
                EditText editTextG2 = AccountActivity.G(accountActivity4, f2, string9, false);
                String string10 = accountActivity4.getString(R.string.account_new_password_hint);
                xv1.e(string10, "getString(...)");
                EditText editTextG3 = AccountActivity.G(accountActivity4, f2, string10, true);
                linearLayout4.addView(editTextG);
                linearLayout4.addView(editTextG2);
                linearLayout4.addView(editTextG3);
                yh3 yh3Var2 = new yh3();
                String string11 = accountActivity4.getString(R.string.account_forgot_password);
                String string12 = accountActivity4.getString(R.string.recovery_forgot_info);
                String string13 = accountActivity4.getString(R.string.recovery_reset_btn);
                String string14 = accountActivity4.getString(android.R.string.cancel);
                xv1.c(string11);
                xv1.c(string13);
                Dialog dialogH2 = AccountActivity.H(accountActivity4, string11, string12, linearLayout4, string13, new s3(editTextG, editTextG2, editTextG3, accountActivity4, yh3Var2, 0), string14, null, null, 896);
                yh3Var2.R = dialogH2;
                dialogH2.show();
                return;
            case 13:
                int i25 = AccountActivity.x0;
                AccountActivity accountActivity5 = this.S;
                float f3 = accountActivity5.getResources().getDisplayMetrics().density;
                EditText editText7 = new EditText(accountActivity5);
                editText7.setHint(accountActivity5.getString(R.string.account_password_hint));
                editText7.setSingleLine();
                editText7.setInputType(129);
                editText7.setBackgroundResource(R.drawable.search_box_bg);
                editText7.setTextColor(editText7.getResources().getColor(R.color.text_primary, accountActivity5.getTheme()));
                editText7.setHintTextColor(editText7.getResources().getColor(R.color.text_tertiary, accountActivity5.getTheme()));
                int i26 = (int) (14 * f3);
                int i27 = (int) (12 * f3);
                editText7.setPadding(i26, i27, i26, i27);
                yh3 yh3Var3 = new yh3();
                String string15 = accountActivity5.getString(R.string.account_delete_account);
                String string16 = accountActivity5.getString(R.string.account_delete_confirm);
                String string17 = accountActivity5.getString(R.string.delete);
                String string18 = accountActivity5.getString(android.R.string.cancel);
                xv1.c(string15);
                xv1.c(string17);
                Dialog dialogH3 = AccountActivity.H(accountActivity5, string15, string16, editText7, string17, new m3(editText7, (zc) accountActivity5, yh3Var3, i2), string18, null, null, 896);
                yh3Var3.R = dialogH3;
                dialogH3.show();
                return;
            case 14:
                int i28 = AccountActivity.x0;
                List list2 = tb3.a;
                accountActivity.startActivity(tb3.i(accountActivity, false, false));
                return;
            case 15:
                int i29 = AccountActivity.x0;
                f74 f74Var2 = pa.a;
                pa.f(accountActivity, new Intent(accountActivity, (Class<?>) DevicesActivity.class));
                return;
            case 16:
                int i30 = AccountActivity.x0;
                f74 f74Var3 = pa.a;
                pa.f(accountActivity, new Intent(accountActivity, (Class<?>) PremiumActivity.class));
                return;
            case 17:
                int i31 = AccountActivity.x0;
                xv1.f(accountActivity, "this$0");
                accountActivity.s0 = !accountActivity.s0;
                v4 v4Var = accountActivity.q0;
                if (v4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                EditText editText8 = v4Var.s;
                xv1.e(editText8, "passwordInput");
                int selectionEnd = editText8.getSelectionEnd();
                if (accountActivity.s0) {
                    editText8.setInputType(145);
                    v4 v4Var2 = accountActivity.q0;
                    if (v4Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    v4Var2.t.setImageResource(R.drawable.ic_visibility);
                    v4 v4Var3 = accountActivity.q0;
                    if (v4Var3 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    v4Var3.t.setAlpha(0.9f);
                } else {
                    editText8.setInputType(129);
                    v4 v4Var4 = accountActivity.q0;
                    if (v4Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    v4Var4.t.setImageResource(R.drawable.ic_visibility_off);
                    v4 v4Var5 = accountActivity.q0;
                    if (v4Var5 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    v4Var5.t.setAlpha(0.5f);
                }
                int length = editText8.getText().length();
                if (selectionEnd > length) {
                    selectionEnd = length;
                }
                editText8.setSelection(selectionEnd);
                return;
            case 18:
                int i32 = AccountActivity.x0;
                Bitmap bitmap = accountActivity.t0;
                if (bitmap == null) {
                    return;
                }
                final float f4 = accountActivity.getResources().getDisplayMetrics().density;
                Dialog dialog4 = new Dialog(accountActivity, android.R.style.Theme.Black.NoTitleBar.Fullscreen);
                FrameLayout frameLayout = new FrameLayout(accountActivity);
                frameLayout.setBackgroundColor(-16777216);
                frameLayout.setClickable(true);
                frameLayout.setFitsSystemWindows(true);
                final x75 x75Var = new x75(accountActivity);
                x75Var.setImageBitmap(bitmap);
                x75Var.setOnSingleTap(l3.S);
                frameLayout.addView(x75Var, new FrameLayout.LayoutParams(-1, -1));
                LinearLayout linearLayout5 = new LinearLayout(accountActivity);
                linearLayout5.setOrientation(0);
                linearLayout5.setGravity(16);
                linearLayout5.setBackgroundColor(Color.parseColor("#66000000"));
                int i33 = (int) (4 * f4);
                linearLayout5.setPadding(i33, i33, (int) (16 * f4), i33);
                ImageView imageView4 = new ImageView(accountActivity);
                imageView4.setImageResource(R.drawable.ic_arrow_back);
                imageView4.setColorFilter(-1);
                int i34 = (int) (12 * f4);
                imageView4.setPadding(i34, i34, i34, i34);
                imageView4.setBackgroundResource(R.drawable.ripple_circle);
                imageView4.setClickable(true);
                imageView4.setOnClickListener(new z2(dialog4, i2));
                int i35 = (int) (48 * f4);
                linearLayout5.addView(imageView4, new LinearLayout.LayoutParams(i35, i35));
                TextView textView4 = new TextView(accountActivity);
                String strF2 = j93.a.f(accountActivity);
                textView4.setText(strF2 != null ? strF2 : "");
                textView4.setTextColor(-1);
                textView4.setTextSize(18.0f);
                textView4.setPadding((int) (8 * f4), 0, 0, 0);
                linearLayout5.addView(textView4);
                frameLayout.addView(linearLayout5, new FrameLayout.LayoutParams(-1, -2));
                frameLayout.setOnClickListener(new z2(dialog4, 2));
                dialog4.setContentView(frameLayout);
                if (c96.c(accountActivity)) {
                    dialog4.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: c3
                        @Override // android.content.DialogInterface.OnKeyListener
                        public final boolean onKey(DialogInterface dialogInterface, int i36, KeyEvent keyEvent) {
                            int i37 = AccountActivity.x0;
                            if (keyEvent.getAction() != 0) {
                                return false;
                            }
                            float f5 = (int) (80 * f4);
                            x75 x75Var2 = x75Var;
                            switch (i36) {
                                case Base64.Encoder.LINE_GROUPS /* 19 */:
                                    x75Var2.f(x75Var2.b0 * 1.25f, x75Var2.getWidth() / 2.0f, x75Var2.getHeight() / 2.0f);
                                    return true;
                                case 20:
                                    x75Var2.f(x75Var2.b0 * 0.8f, x75Var2.getWidth() / 2.0f, x75Var2.getHeight() / 2.0f);
                                    return true;
                                case 21:
                                    x75Var2.e(f5);
                                    return true;
                                case 22:
                                    x75Var2.e(-f5);
                                    return true;
                                default:
                                    return false;
                            }
                        }
                    });
                }
                frameLayout.setAlpha(0.0f);
                frameLayout.animate().alpha(1.0f).setDuration(180L).start();
                dialog4.show();
                return;
            default:
                f74 f74Var4 = pa.a;
                pa.f(accountActivity, new Intent(accountActivity, (Class<?>) DevicesActivity.class));
                return;
        }
    }
}
