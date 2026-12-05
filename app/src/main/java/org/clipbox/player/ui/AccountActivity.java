package org.clipbox.player.ui;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.a36;
import defpackage.bc6;
import defpackage.bf1;
import defpackage.c24;
import defpackage.c96;
import defpackage.d3;
import defpackage.df6;
import defpackage.dq3;
import defpackage.eq3;
import defpackage.g62;
import defpackage.gv0;
import defpackage.h3;
import defpackage.i3;
import defpackage.ic3;
import defpackage.ix2;
import defpackage.j5;
import defpackage.j93;
import defpackage.jl2;
import defpackage.k3;
import defpackage.l46;
import defpackage.ln3;
import defpackage.mj3;
import defpackage.n;
import defpackage.nj3;
import defpackage.os3;
import defpackage.p;
import defpackage.p00;
import defpackage.pa;
import defpackage.pi5;
import defpackage.q5;
import defpackage.qj0;
import defpackage.s;
import defpackage.s26;
import defpackage.sc0;
import defpackage.t46;
import defpackage.tb3;
import defpackage.u3;
import defpackage.v01;
import defpackage.v4;
import defpackage.w2;
import defpackage.x2;
import defpackage.x64;
import defpackage.xb3;
import defpackage.xv1;
import defpackage.y2;
import defpackage.z16;
import defpackage.zc;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AccountActivity extends zc {
    public static final /* synthetic */ int x0 = 0;
    public v4 q0;
    public boolean r0;
    public boolean s0;
    public Bitmap t0;
    public final q5 u0 = k(new w2(this), new j5(1));
    public boolean v0;
    public boolean w0;

    public static final void E(jl2 jl2Var, String str) {
        TextView textView = (TextView) jl2Var.c;
        textView.setText(str);
        textView.setVisibility(0);
    }

    public static final EditText G(AccountActivity accountActivity, float f, String str, boolean z) {
        EditText editText = new EditText(accountActivity);
        editText.setHint(str);
        editText.setSingleLine();
        if (z) {
            editText.setInputType(129);
        }
        editText.setBackgroundResource(R.drawable.search_box_bg);
        editText.setTextColor(editText.getResources().getColor(R.color.text_primary, accountActivity.getTheme()));
        editText.setHintTextColor(editText.getResources().getColor(R.color.text_tertiary, accountActivity.getTheme()));
        int i = (int) (14 * f);
        int i2 = (int) (12 * f);
        editText.setPadding(i, i2, i, i2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = (int) (10 * f);
        editText.setLayoutParams(layoutParams);
        return editText;
    }

    public static Dialog H(AccountActivity accountActivity, String str, String str2, View view, String str3, bf1 bf1Var, String str4, String str5, s sVar, int i) {
        View view2 = (i & 4) != 0 ? null : view;
        bf1 bf1Var2 = (i & 16) != 0 ? null : bf1Var;
        boolean z = (i & 32) != 0;
        String str6 = (i & 64) != 0 ? null : str4;
        String str7 = (i & 128) != 0 ? null : str5;
        s sVar2 = (i & 256) != 0 ? null : sVar;
        boolean z2 = (i & 512) != 0;
        accountActivity.getClass();
        return df6.u(accountActivity, str, str2, view2, str3, bf1Var2, z, str6, null, str7, sVar2, z2, 256);
    }

    public static final String w(AccountActivity accountActivity, String str) {
        String strA = os3.a(accountActivity, str);
        if (strA != null) {
            return strA;
        }
        if (str != null) {
            return str;
        }
        String string = accountActivity.getString(R.string.msg_failed);
        xv1.e(string, "getString(...)");
        return string;
    }

    public static final void x(AccountActivity accountActivity, String str) {
        float f = accountActivity.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(accountActivity);
        textView.setText(str);
        textView.setTextSize(22.0f);
        textView.setTextColor(textView.getResources().getColor(R.color.text_primary, accountActivity.getTheme()));
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setGravity(17);
        textView.setLetterSpacing(0.1f);
        textView.setPadding(0, (int) (4 * f), 0, (int) (12 * f));
        String string = accountActivity.getString(R.string.account_recovery_code);
        xv1.e(string, "getString(...)");
        String string2 = accountActivity.getString(R.string.recovery_save_info);
        String string3 = accountActivity.getString(R.string.action_done);
        xv1.e(string3, "getString(...)");
        H(accountActivity, string, string2, textView, string3, null, null, accountActivity.getString(R.string.action_copy), new s(accountActivity, str, 1), 112).show();
    }

    public static final void y(AccountActivity accountActivity, String str) {
        accountActivity.getClass();
        String strA = os3.a(accountActivity, str);
        if (strA != null) {
            accountActivity.F(strA);
            return;
        }
        accountActivity.F(str);
        l46.c(pi5.a(accountActivity), null, new k3(accountActivity, str, null, 2), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A() {
        if (this.w0) {
            return;
        }
        ic3 ic3Var = ic3.a;
        Object[] objArr = 0;
        int i = 1;
        if (ic3.b(this) < 0 || SystemClock.elapsedRealtime() < s26.a) {
            this.v0 = ic3.b(this) >= 0;
            return;
        }
        this.v0 = false;
        this.w0 = true;
        v01.o(this, new i3(this, objArr == true ? 1 : 0), new i3(this, i), 4);
    }

    public final void B() {
        String strD = j93.a.d(this);
        if (strD == null) {
            return;
        }
        l46.c(pi5.a(this), null, new k3(strD, this, null), 3);
        x64 x64Var = x64.a;
        x64.o(this, strD, null);
    }

    public final void C() {
        long j;
        String string;
        String string2;
        j93 j93Var = j93.a;
        String strF = j93Var.f(this);
        if (strF == null) {
            return;
        }
        boolean zA = j93Var.A(this);
        String strB = j93Var.b(this);
        v4 v4Var = this.q0;
        if (v4Var == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var.v.setText(c24.J(strB) ? strF : strB);
        v4 v4Var2 = this.q0;
        if (v4Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var2.u.setText("@".concat(strF));
        v4 v4Var3 = this.q0;
        if (v4Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var3.u.setVisibility(!c24.J(strB) ? 0 : 8);
        v4 v4Var4 = this.q0;
        if (v4Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        TextView textView = v4Var4.k;
        if (c24.J(strB)) {
            strB = getString(R.string.account_display_name_unset);
            xv1.e(strB, "getString(...)");
        }
        textView.setText(strB);
        String strF2 = a36.f(this);
        v4 v4Var5 = this.q0;
        if (v4Var5 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var5.L.removeAllViews();
        v4 v4Var6 = this.q0;
        if (v4Var6 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var6.L.setBackground(null);
        v4 v4Var7 = this.q0;
        if (v4Var7 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var7.L.setPadding(0, 0, 0, 0);
        LinearLayout linearLayoutE = a36.e(this, strF2, 1.0f);
        if (linearLayoutE != null) {
            v4 v4Var8 = this.q0;
            if (v4Var8 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var8.L.addView(linearLayoutE);
        }
        v4 v4Var9 = this.q0;
        if (v4Var9 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var9.L.setVisibility(zA ? 0 : 8);
        v4 v4Var10 = this.q0;
        if (v4Var10 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var10.K.setVisibility(zA ? 0 : 8);
        v4 v4Var11 = this.q0;
        if (v4Var11 == null) {
            xv1.q("binding");
            throw null;
        }
        ViewParent parent = v4Var11.c.getParent();
        xv1.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        if (!zA) {
            strF2 = "";
        }
        a36.a(viewGroup, strF2, 34.0f);
        nj3 nj3VarD = mj3.d(this);
        v4 v4Var12 = this.q0;
        if (v4Var12 == null) {
            xv1.q("binding");
            throw null;
        }
        jl2 jl2Var = v4Var12.J;
        TextView textView2 = (TextView) jl2Var.e;
        TextView textView3 = (TextView) jl2Var.f;
        ImageView imageView = (ImageView) jl2Var.c;
        LinearLayout linearLayout = (LinearLayout) jl2Var.a;
        if (zA || nj3VarD.W) {
            linearLayout.setVisibility(0);
            imageView.setImageResource(R.drawable.ic_crown);
            imageView.setBackgroundResource(R.drawable.premium_check_bg);
            linearLayout.setBackgroundResource(R.drawable.premium_hero_bg);
            if (zA) {
                textView3.setText(R.string.premium_title);
                String strD = a36.d(this, a36.f(this));
                nj3 nj3VarD2 = mj3.d(this);
                if (nj3VarD2.W && nj3VarD2.Y && j93Var.z(this) && j93Var.A(this) && !j93Var.c(this).equals("founders")) {
                    strD = sc0.f(strD, "  ·  ", getString(R.string.premium_upgrade_title));
                }
                textView2.setText(strD);
                imageView.setImageResource(a36.c(a36.f(this)));
            } else {
                textView3.setText(R.string.premium_get_vip);
                String str = nj3VarD.X;
                if (c24.J(str)) {
                    str = "10";
                }
                textView2.setText(getString(R.string.premium_get_vip_from_fmt, str));
            }
        } else {
            linearLayout.setVisibility(8);
        }
        try {
            j = j93Var.x(this).getLong("auth_created_at", 0L);
        } catch (Exception e) {
            e.getMessage();
            j = 0;
        }
        if (j > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM d, yyyy", Locale.getDefault());
            v4 v4Var13 = this.q0;
            if (v4Var13 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var13.q.setText(getString(R.string.account_member_since_fmt, simpleDateFormat.format(new Date(j * 1000))));
            v4 v4Var14 = this.q0;
            if (v4Var14 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var14.q.setVisibility(0);
        } else {
            v4 v4Var15 = this.q0;
            if (v4Var15 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var15.q.setVisibility(8);
        }
        String strA = j93Var.a(this);
        String str2 = "?";
        if (strA == null || strA.length() == 0) {
            this.t0 = null;
            v4 v4Var16 = this.q0;
            if (v4Var16 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var16.d.setVisibility(8);
            v4 v4Var17 = this.q0;
            if (v4Var17 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var17.e.setVisibility(0);
            v4 v4Var18 = this.q0;
            if (v4Var18 == null) {
                xv1.q("binding");
                throw null;
            }
            TextView textView4 = v4Var18.e;
            String strI0 = j93Var.i0(this);
            if (strI0 != null) {
                strF = strI0;
            }
            Character chC = c24.C(strF);
            if (chC != null && (string = Character.valueOf(Character.toUpperCase(chC.charValue())).toString()) != null) {
                str2 = string;
            }
            textView4.setText(str2);
            v4 v4Var19 = this.q0;
            if (v4Var19 != null) {
                v4Var19.A.setVisibility(8);
                return;
            } else {
                xv1.q("binding");
                throw null;
            }
        }
        try {
            byte[] bArrDecode = Base64.decode(strA, 0);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            if (bitmapDecodeByteArray == null) {
                throw new Exception("Null bitmap");
            }
            this.t0 = bitmapDecodeByteArray;
            ln3 ln3Var = new ln3(getResources(), bitmapDecodeByteArray);
            ln3Var.b();
            v4 v4Var20 = this.q0;
            if (v4Var20 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var20.d.setImageDrawable(ln3Var);
            v4 v4Var21 = this.q0;
            if (v4Var21 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var21.d.setVisibility(0);
            v4 v4Var22 = this.q0;
            if (v4Var22 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var22.e.setVisibility(8);
            v4 v4Var23 = this.q0;
            if (v4Var23 != null) {
                v4Var23.A.setVisibility(0);
            } else {
                xv1.q("binding");
                throw null;
            }
        } catch (Exception unused) {
            this.t0 = null;
            v4 v4Var24 = this.q0;
            if (v4Var24 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var24.d.setVisibility(8);
            v4 v4Var25 = this.q0;
            if (v4Var25 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var25.e.setVisibility(0);
            v4 v4Var26 = this.q0;
            if (v4Var26 == null) {
                xv1.q("binding");
                throw null;
            }
            TextView textView5 = v4Var26.e;
            String strI1 = j93.a.i0(this);
            if (strI1 != null) {
                strF = strI1;
            }
            Character chC2 = c24.C(strF);
            if (chC2 != null && (string2 = Character.valueOf(Character.toUpperCase(chC2.charValue())).toString()) != null) {
                str2 = string2;
            }
            textView5.setText(str2);
            v4 v4Var27 = this.q0;
            if (v4Var27 != null) {
                v4Var27.A.setVisibility(8);
            } else {
                xv1.q("binding");
                throw null;
            }
        }
    }

    public final void D(boolean z) {
        this.r0 = z;
        v4 v4Var = this.q0;
        if (v4Var == null) {
            xv1.q("binding");
            throw null;
        }
        boolean z2 = !z;
        v4Var.C.setEnabled(z2);
        v4 v4Var2 = this.q0;
        if (v4Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var2.I.setEnabled(z2);
        v4 v4Var3 = this.q0;
        if (v4Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var3.s.setEnabled(z2);
        v4 v4Var4 = this.q0;
        if (v4Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var4.E.setVisibility(z ? 0 : 8);
        v4 v4Var5 = this.q0;
        if (v4Var5 != null) {
            v4Var5.D.setText(getString(z ? R.string.account_signing_in : R.string.account_sign_in));
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void F(String str) {
        v4 v4Var = this.q0;
        if (v4Var == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var.m.setText(str);
        v4 v4Var2 = this.q0;
        if (v4Var2 != null) {
            v4Var2.m.setVisibility(0);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void I() {
        List list = tb3.a;
        xb3 xb3VarL = tb3.l(this);
        v4 v4Var = this.q0;
        if (v4Var == null) {
            xv1.q("binding");
            throw null;
        }
        int i = 8;
        v4Var.M.setVisibility(xb3VarL != null ? 0 : 8);
        if (xb3VarL != null) {
            v4 v4Var2 = this.q0;
            if (v4Var2 == null) {
                xv1.q("binding");
                throw null;
            }
            tb3.j(v4Var2.N, xb3VarL);
            v4 v4Var3 = this.q0;
            if (v4Var3 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var3.N.setClipToOutline(true);
            v4 v4Var4 = this.q0;
            if (v4Var4 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var4.N.setOutlineProvider(new u3(0));
            v4 v4Var5 = this.q0;
            if (v4Var5 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var5.P.setText(xb3VarL.b);
            v4 v4Var6 = this.q0;
            if (v4Var6 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var6.O.setVisibility(xb3VarL.a() ? 0 : 8);
            if (xb3VarL.a()) {
                v4 v4Var7 = this.q0;
                if (v4Var7 == null) {
                    xv1.q("binding");
                    throw null;
                }
                TextView textView = v4Var7.O;
                List list2 = ix2.a;
                textView.setText(ix2.i(this, xb3VarL.d));
            }
            v4 v4Var8 = this.q0;
            if (v4Var8 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var8.M.setOnClickListener(new x2(this, i));
        }
        ic3 ic3Var = ic3.a;
        xb3 xb3VarA = ic3.a(this);
        if (xb3VarA != null) {
            v4 v4Var9 = this.q0;
            if (v4Var9 == null) {
                xv1.q("binding");
                throw null;
            }
            tb3.j(v4Var9.y, xb3VarA);
        } else {
            v4 v4Var10 = this.q0;
            if (v4Var10 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var10.y.setImageResource(tb3.c(0, ""));
        }
        boolean z = j93.a.z(this);
        v4 v4Var11 = this.q0;
        if (v4Var11 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var11.G.setEnabled(z);
        if (z) {
            v4 v4Var12 = this.q0;
            if (v4Var12 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var12.p.setVisibility(8);
            v4 v4Var13 = this.q0;
            if (v4Var13 == null) {
                xv1.q("binding");
                throw null;
            }
            v4Var13.w.setVisibility(0);
            C();
            B();
            return;
        }
        v4 v4Var14 = this.q0;
        if (v4Var14 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var14.p.setVisibility(0);
        v4 v4Var15 = this.q0;
        if (v4Var15 == null) {
            xv1.q("binding");
            throw null;
        }
        v4Var15.w.setVisibility(8);
        v4 v4Var16 = this.q0;
        if (v4Var16 != null) {
            v4Var16.m.setVisibility(8);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, AccountActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 1));
        super.attachBaseContext(g62.h(context));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
    
        if (r1.requestFocus() != false) goto L28;
     */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            java.lang.String r0 = "event"
            defpackage.xv1.f(r10, r0)
            int r0 = r10.getAction()
            if (r0 != 0) goto L83
            boolean r0 = defpackage.c96.c(r9)
            if (r0 == 0) goto L83
            v4 r0 = r9.q0
            r1 = 0
            if (r0 == 0) goto L7d
            com.google.android.material.appbar.MaterialToolbar r0 = r0.H
            int r2 = r10.getKeyCode()
            r3 = 19
            r4 = 1
            if (r2 != r3) goto L2a
            boolean r2 = defpackage.xn4.a
            boolean r2 = defpackage.xn4.z(r9, r0)
            if (r2 == 0) goto L2a
            goto L7c
        L2a:
            int r2 = r10.getKeyCode()
            r3 = 20
            if (r2 != r3) goto L83
            boolean r2 = defpackage.xn4.a
            android.view.View r2 = r9.getCurrentFocus()
            boolean r2 = defpackage.xn4.o(r2, r0)
            if (r2 == 0) goto L83
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.view.Window r3 = r9.getWindow()
            android.view.View r3 = r3.getDecorView()
            r5 = 130(0x82, float:1.82E-43)
            r6 = 0
            r3.addFocusables(r2, r5, r6)
            int r3 = r2.size()
        L55:
            if (r6 >= r3) goto L6f
            java.lang.Object r5 = r2.get(r6)
            int r6 = r6 + 1
            r7 = r5
            android.view.View r7 = (android.view.View) r7
            boolean r8 = r7.isShown()
            if (r8 == 0) goto L55
            boolean r8 = defpackage.xn4.a
            boolean r7 = defpackage.xn4.o(r7, r0)
            if (r7 != 0) goto L55
            r1 = r5
        L6f:
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L83
            r1.setFocusableInTouchMode(r4)
            boolean r0 = r1.requestFocus()
            if (r0 == 0) goto L83
        L7c:
            return r4
        L7d:
            java.lang.String r10 = "binding"
            defpackage.xv1.q(r10)
            throw r1
        L83:
            boolean r10 = super.dispatchKeyEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.AccountActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_account, (ViewGroup) null, false);
        int i = R.id.accountScroll;
        NestedScrollView nestedScrollView = (NestedScrollView) bc6.a(R.id.accountScroll, viewInflate);
        if (nestedScrollView != null) {
            i = R.id.avatarContainer;
            FrameLayout frameLayout = (FrameLayout) bc6.a(R.id.avatarContainer, viewInflate);
            if (frameLayout != null) {
                i = R.id.avatarImage;
                ImageView imageView = (ImageView) bc6.a(R.id.avatarImage, viewInflate);
                if (imageView != null) {
                    i = R.id.avatarInitial;
                    TextView textView = (TextView) bc6.a(R.id.avatarInitial, viewInflate);
                    if (textView != null) {
                        i = R.id.changePasswordButton;
                        LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.changePasswordButton, viewInflate);
                        if (linearLayout != null) {
                            i = R.id.changeUsernameButton;
                            LinearLayout linearLayout2 = (LinearLayout) bc6.a(R.id.changeUsernameButton, viewInflate);
                            if (linearLayout2 != null) {
                                i = R.id.deleteAccountButton;
                                LinearLayout linearLayout3 = (LinearLayout) bc6.a(R.id.deleteAccountButton, viewInflate);
                                if (linearLayout3 != null) {
                                    i = R.id.devicesButton;
                                    LinearLayout linearLayout4 = (LinearLayout) bc6.a(R.id.devicesButton, viewInflate);
                                    if (linearLayout4 != null) {
                                        i = R.id.devicesLabel;
                                        if (((TextView) bc6.a(R.id.devicesLabel, viewInflate)) != null) {
                                            i = R.id.displayNameButton;
                                            LinearLayout linearLayout5 = (LinearLayout) bc6.a(R.id.displayNameButton, viewInflate);
                                            if (linearLayout5 != null) {
                                                i = R.id.displayNameValue;
                                                TextView textView2 = (TextView) bc6.a(R.id.displayNameValue, viewInflate);
                                                if (textView2 != null) {
                                                    i = R.id.editAvatarButton;
                                                    ImageView imageView2 = (ImageView) bc6.a(R.id.editAvatarButton, viewInflate);
                                                    if (imageView2 != null) {
                                                        i = R.id.errorText;
                                                        TextView textView3 = (TextView) bc6.a(R.id.errorText, viewInflate);
                                                        if (textView3 != null) {
                                                            i = R.id.forgotPasswordLink;
                                                            TextView textView4 = (TextView) bc6.a(R.id.forgotPasswordLink, viewInflate);
                                                            if (textView4 != null) {
                                                                i = R.id.goRegisterLink;
                                                                TextView textView5 = (TextView) bc6.a(R.id.goRegisterLink, viewInflate);
                                                                if (textView5 != null) {
                                                                    i = R.id.guestView;
                                                                    LinearLayout linearLayout6 = (LinearLayout) bc6.a(R.id.guestView, viewInflate);
                                                                    if (linearLayout6 != null) {
                                                                        i = R.id.memberSince;
                                                                        TextView textView6 = (TextView) bc6.a(R.id.memberSince, viewInflate);
                                                                        if (textView6 != null) {
                                                                            i = R.id.pairTvButton;
                                                                            LinearLayout linearLayout7 = (LinearLayout) bc6.a(R.id.pairTvButton, viewInflate);
                                                                            if (linearLayout7 != null) {
                                                                                i = R.id.passwordInput;
                                                                                EditText editText = (EditText) bc6.a(R.id.passwordInput, viewInflate);
                                                                                if (editText != null) {
                                                                                    i = R.id.passwordToggle;
                                                                                    ImageView imageView3 = (ImageView) bc6.a(R.id.passwordToggle, viewInflate);
                                                                                    if (imageView3 != null) {
                                                                                        i = R.id.profileHandle;
                                                                                        TextView textView7 = (TextView) bc6.a(R.id.profileHandle, viewInflate);
                                                                                        if (textView7 != null) {
                                                                                            i = R.id.profileUsername;
                                                                                            TextView textView8 = (TextView) bc6.a(R.id.profileUsername, viewInflate);
                                                                                            if (textView8 != null) {
                                                                                                i = R.id.profileView;
                                                                                                LinearLayout linearLayout8 = (LinearLayout) bc6.a(R.id.profileView, viewInflate);
                                                                                                if (linearLayout8 != null) {
                                                                                                    i = R.id.profilesButton;
                                                                                                    LinearLayout linearLayout9 = (LinearLayout) bc6.a(R.id.profilesButton, viewInflate);
                                                                                                    if (linearLayout9 != null) {
                                                                                                        i = R.id.profilesIcon;
                                                                                                        ImageView imageView4 = (ImageView) bc6.a(R.id.profilesIcon, viewInflate);
                                                                                                        if (imageView4 != null) {
                                                                                                            i = R.id.recoveryCodeButton;
                                                                                                            LinearLayout linearLayout10 = (LinearLayout) bc6.a(R.id.recoveryCodeButton, viewInflate);
                                                                                                            if (linearLayout10 != null) {
                                                                                                                i = R.id.removeAvatarButton;
                                                                                                                ImageView imageView5 = (ImageView) bc6.a(R.id.removeAvatarButton, viewInflate);
                                                                                                                if (imageView5 != null) {
                                                                                                                    i = R.id.scrollIndicator;
                                                                                                                    ImageView imageView6 = (ImageView) bc6.a(R.id.scrollIndicator, viewInflate);
                                                                                                                    if (imageView6 != null) {
                                                                                                                        i = R.id.signInButton;
                                                                                                                        LinearLayout linearLayout11 = (LinearLayout) bc6.a(R.id.signInButton, viewInflate);
                                                                                                                        if (linearLayout11 != null) {
                                                                                                                            i = R.id.signInLabel;
                                                                                                                            TextView textView9 = (TextView) bc6.a(R.id.signInLabel, viewInflate);
                                                                                                                            if (textView9 != null) {
                                                                                                                                i = R.id.signInProgress;
                                                                                                                                ProgressBar progressBar = (ProgressBar) bc6.a(R.id.signInProgress, viewInflate);
                                                                                                                                if (progressBar != null) {
                                                                                                                                    i = R.id.signOutButton;
                                                                                                                                    LinearLayout linearLayout12 = (LinearLayout) bc6.a(R.id.signOutButton, viewInflate);
                                                                                                                                    if (linearLayout12 != null) {
                                                                                                                                        i = R.id.swipeRefresh;
                                                                                                                                        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) bc6.a(R.id.swipeRefresh, viewInflate);
                                                                                                                                        if (swipeRefreshLayout != null) {
                                                                                                                                            i = R.id.toolbar;
                                                                                                                                            MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.toolbar, viewInflate);
                                                                                                                                            if (materialToolbar != null) {
                                                                                                                                                i = R.id.usernameInput;
                                                                                                                                                EditText editText2 = (EditText) bc6.a(R.id.usernameInput, viewInflate);
                                                                                                                                                if (editText2 != null) {
                                                                                                                                                    i = R.id.vipAction;
                                                                                                                                                    View viewA = bc6.a(R.id.vipAction, viewInflate);
                                                                                                                                                    if (viewA != null) {
                                                                                                                                                        jl2 jl2VarD = jl2.d(viewA);
                                                                                                                                                        i = R.id.vipAdsNotice;
                                                                                                                                                        TextView textView10 = (TextView) bc6.a(R.id.vipAdsNotice, viewInflate);
                                                                                                                                                        if (textView10 != null) {
                                                                                                                                                            i = R.id.vipBadge;
                                                                                                                                                            LinearLayout linearLayout13 = (LinearLayout) bc6.a(R.id.vipBadge, viewInflate);
                                                                                                                                                            if (linearLayout13 != null) {
                                                                                                                                                                i = R.id.watchingAsCard;
                                                                                                                                                                LinearLayout linearLayout14 = (LinearLayout) bc6.a(R.id.watchingAsCard, viewInflate);
                                                                                                                                                                if (linearLayout14 != null) {
                                                                                                                                                                    i = R.id.watchingAsIcon;
                                                                                                                                                                    ImageView imageView7 = (ImageView) bc6.a(R.id.watchingAsIcon, viewInflate);
                                                                                                                                                                    if (imageView7 != null) {
                                                                                                                                                                        i = R.id.watchingAsLimit;
                                                                                                                                                                        TextView textView11 = (TextView) bc6.a(R.id.watchingAsLimit, viewInflate);
                                                                                                                                                                        if (textView11 != null) {
                                                                                                                                                                            i = R.id.watchingAsName;
                                                                                                                                                                            TextView textView12 = (TextView) bc6.a(R.id.watchingAsName, viewInflate);
                                                                                                                                                                            if (textView12 != null) {
                                                                                                                                                                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                                                                                                                                                                                this.q0 = new v4(coordinatorLayout, nestedScrollView, frameLayout, imageView, textView, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, textView2, imageView2, textView3, textView4, textView5, linearLayout6, textView6, linearLayout7, editText, imageView3, textView7, textView8, linearLayout8, linearLayout9, imageView4, linearLayout10, imageView5, imageView6, linearLayout11, textView9, progressBar, linearLayout12, swipeRefreshLayout, materialToolbar, editText2, jl2VarD, textView10, linearLayout13, linearLayout14, imageView7, textView11, textView12);
                                                                                                                                                                                setContentView(coordinatorLayout);
                                                                                                                                                                                if (!c96.c(this)) {
                                                                                                                                                                                    v4 v4Var = this.q0;
                                                                                                                                                                                    if (v4Var == null) {
                                                                                                                                                                                        xv1.q("binding");
                                                                                                                                                                                        throw null;
                                                                                                                                                                                    }
                                                                                                                                                                                    NestedScrollView nestedScrollView2 = v4Var.b;
                                                                                                                                                                                    if (v4Var == null) {
                                                                                                                                                                                        xv1.q("binding");
                                                                                                                                                                                        throw null;
                                                                                                                                                                                    }
                                                                                                                                                                                    ImageView imageView8 = v4Var.B;
                                                                                                                                                                                    imageView8.setOnClickListener(new dq3(nestedScrollView2, 0));
                                                                                                                                                                                    nestedScrollView2.setOnScrollChangeListener(new p00(nestedScrollView2, imageView8, 26));
                                                                                                                                                                                    nestedScrollView2.getViewTreeObserver().addOnGlobalLayoutListener(new eq3(imageView8, nestedScrollView2));
                                                                                                                                                                                }
                                                                                                                                                                                gv0.p(this);
                                                                                                                                                                                v4 v4Var2 = this.q0;
                                                                                                                                                                                if (v4Var2 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var2.a.post(new d3(this, 0));
                                                                                                                                                                                pa.a(this);
                                                                                                                                                                                v4 v4Var3 = this.q0;
                                                                                                                                                                                if (v4Var3 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v(v4Var3.H);
                                                                                                                                                                                z16 z16VarM = m();
                                                                                                                                                                                if (z16VarM != null) {
                                                                                                                                                                                    z16VarM.n(true);
                                                                                                                                                                                }
                                                                                                                                                                                v4 v4Var4 = this.q0;
                                                                                                                                                                                if (v4Var4 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var4.H.setNavigationOnClickListener(new x2(this, 2));
                                                                                                                                                                                i().a(this, new p(this, 1));
                                                                                                                                                                                v4 v4Var5 = this.q0;
                                                                                                                                                                                if (v4Var5 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var5.C.setOnClickListener(new x2(this, 3));
                                                                                                                                                                                v4 v4Var6 = this.q0;
                                                                                                                                                                                if (v4Var6 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var6.o.setOnClickListener(new x2(this, 4));
                                                                                                                                                                                v4 v4Var7 = this.q0;
                                                                                                                                                                                if (v4Var7 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                TextView textView13 = v4Var7.o;
                                                                                                                                                                                String string = getString(R.string.account_go_register_action);
                                                                                                                                                                                xv1.e(string, "getString(...)");
                                                                                                                                                                                String string2 = textView13.getText().toString();
                                                                                                                                                                                int iH = c24.H(string2, string, 0, false, 6);
                                                                                                                                                                                if (iH >= 0) {
                                                                                                                                                                                    SpannableString spannableString = new SpannableString(string2);
                                                                                                                                                                                    int length = string.length() + iH;
                                                                                                                                                                                    spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.clipbox_red, getTheme())), iH, length, 33);
                                                                                                                                                                                    spannableString.setSpan(new StyleSpan(1), iH, length, 33);
                                                                                                                                                                                    spannableString.setSpan(new UnderlineSpan(), iH, length, 33);
                                                                                                                                                                                    textView13.setText(spannableString);
                                                                                                                                                                                }
                                                                                                                                                                                v4 v4Var8 = this.q0;
                                                                                                                                                                                if (v4Var8 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var8.F.setOnClickListener(new x2(this, 5));
                                                                                                                                                                                v4 v4Var9 = this.q0;
                                                                                                                                                                                if (v4Var9 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var9.g.setOnClickListener(new x2(this, 6));
                                                                                                                                                                                v4 v4Var10 = this.q0;
                                                                                                                                                                                if (v4Var10 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var10.j.setOnClickListener(new x2(this, 7));
                                                                                                                                                                                v4 v4Var11 = this.q0;
                                                                                                                                                                                if (v4Var11 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var11.r.setOnClickListener(new x2(this, 9));
                                                                                                                                                                                v4 v4Var12 = this.q0;
                                                                                                                                                                                if (v4Var12 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var12.f.setOnClickListener(new x2(this, 10));
                                                                                                                                                                                v4 v4Var13 = this.q0;
                                                                                                                                                                                if (v4Var13 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var13.z.setOnClickListener(new x2(this, 11));
                                                                                                                                                                                v4 v4Var14 = this.q0;
                                                                                                                                                                                if (v4Var14 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var14.n.setOnClickListener(new x2(this, 12));
                                                                                                                                                                                v4 v4Var15 = this.q0;
                                                                                                                                                                                if (v4Var15 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var15.h.setOnClickListener(new x2(this, 13));
                                                                                                                                                                                v4 v4Var16 = this.q0;
                                                                                                                                                                                if (v4Var16 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var16.x.setOnClickListener(new x2(this, 14));
                                                                                                                                                                                v4 v4Var17 = this.q0;
                                                                                                                                                                                if (v4Var17 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var17.i.setOnClickListener(new x2(this, 15));
                                                                                                                                                                                v4 v4Var18 = this.q0;
                                                                                                                                                                                if (v4Var18 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                ((LinearLayout) v4Var18.J.a).setOnClickListener(new x2(this, 16));
                                                                                                                                                                                v4 v4Var19 = this.q0;
                                                                                                                                                                                if (v4Var19 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var19.t.setOnClickListener(new x2(this, 17));
                                                                                                                                                                                v4 v4Var20 = this.q0;
                                                                                                                                                                                if (v4Var20 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var20.d.setOnClickListener(new x2(this, 18));
                                                                                                                                                                                v4 v4Var21 = this.q0;
                                                                                                                                                                                if (v4Var21 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var21.l.setOnClickListener(new x2(this, 0));
                                                                                                                                                                                v4 v4Var22 = this.q0;
                                                                                                                                                                                if (v4Var22 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var22.A.setOnClickListener(new x2(this, 1));
                                                                                                                                                                                v4 v4Var23 = this.q0;
                                                                                                                                                                                if (v4Var23 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var23.G.setColorSchemeColors(getResources().getColor(R.color.clipbox_red, getTheme()));
                                                                                                                                                                                v4 v4Var24 = this.q0;
                                                                                                                                                                                if (v4Var24 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var24.G.setOnRefreshListener(new w2(this));
                                                                                                                                                                                v4 v4Var25 = this.q0;
                                                                                                                                                                                if (v4Var25 == null) {
                                                                                                                                                                                    xv1.q("binding");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                v4Var25.s.setOnEditorActionListener(new y2(this, 0));
                                                                                                                                                                                I();
                                                                                                                                                                                A();
                                                                                                                                                                                return;
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.v0) {
            ic3 ic3Var = ic3.a;
            if (ic3.b(this) >= 0) {
                s26.a = SystemClock.elapsedRealtime() + 60000;
            }
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        A();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        I();
    }

    public final void z(Integer num) {
        if (this.r0) {
            return;
        }
        v4 v4Var = this.q0;
        if (v4Var == null) {
            xv1.q("binding");
            throw null;
        }
        String string = c24.p0(v4Var.I.getText().toString()).toString();
        v4 v4Var2 = this.q0;
        if (v4Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        String string2 = v4Var2.s.getText().toString();
        if (c24.J(string) || c24.J(string2)) {
            String string3 = getString(R.string.msg_username_password_required);
            xv1.e(string3, "getString(...)");
            F(string3);
            return;
        }
        int iA = t46.a(this, "login_attempts");
        if (iA > 0) {
            String string4 = getString(R.string.msg_too_many_attempts_fmt, Integer.valueOf(iA));
            xv1.e(string4, "getString(...)");
            F(string4);
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(InputMethodManager.class);
        if (inputMethodManager != null) {
            v4 v4Var3 = this.q0;
            if (v4Var3 == null) {
                xv1.q("binding");
                throw null;
            }
            inputMethodManager.hideSoftInputFromWindow(v4Var3.a.getWindowToken(), 0);
        }
        D(true);
        l46.c(pi5.a(this), null, new h3(this, string, string2, num, (qj0) null), 3);
    }
}
