package com.google.android.tv.ads.controls;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.a;
import defpackage.b5;
import defpackage.e65;
import defpackage.ed1;
import defpackage.fi5;
import defpackage.fn5;
import defpackage.gl0;
import defpackage.j26;
import defpackage.jk3;
import defpackage.jw4;
import defpackage.jx0;
import defpackage.nk3;
import defpackage.ns;
import defpackage.p;
import defpackage.pg5;
import defpackage.pk3;
import defpackage.ra1;
import defpackage.ri5;
import defpackage.se5;
import defpackage.ti5;
import defpackage.ud1;
import defpackage.uu4;
import defpackage.w44;
import defpackage.x3;
import defpackage.ze1;
import java.util.Iterator;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class SideDrawerFragment extends ed1 {
    public ConstraintLayout L0;
    public ConstraintLayout M0;
    public ConstraintLayout N0;
    public ImageView O0;
    public Button P0;
    public ConstraintLayout Q0;
    public Button R0;

    public SideDrawerFragment() {
        this.H0 = R.layout.fragment_side_drawer;
    }

    @Keep
    public float getBackgroundAlpha() {
        return this.L0.getAlpha();
    }

    @Keep
    public float getDrawerTranslationX() {
        return this.M0.getTranslationX() / this.M0.getWidth();
    }

    @Keep
    public void setBackgroundAlpha(float f) {
        this.L0.setAlpha(f);
        this.L0.invalidate();
    }

    @Keep
    public void setDrawerTranslationX(float f) {
        ConstraintLayout constraintLayout = this.M0;
        constraintLayout.setTranslationX(constraintLayout.getWidth() * f);
        this.M0.invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x029d A[EDGE_INSN: B:112:0x029d->B:100:0x029d BREAK  A[LOOP:2: B:62:0x0219->B:78:0x023e], EDGE_INSN: B:119:0x029d->B:100:0x029d BREAK  A[LOOP:2: B:62:0x0219->B:78:0x023e], EDGE_INSN: B:100:0x029d->B:101:0x029f BREAK  A[LOOP:3: B:79:0x0241->B:83:0x024d]] */
    @Override // defpackage.ed1
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        nk3 nk3Var;
        View view;
        pg5 pg5Var;
        char cCharAt;
        int i;
        char cCharAt2;
        char cCharAt3;
        viewGroup.getClass();
        final int i2 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_side_drawer, viewGroup, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate.findViewById(R.id.side_drawer_base_layout);
        constraintLayout.getClass();
        this.L0 = constraintLayout;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) viewInflate.findViewById(R.id.side_drawer_frame_layout);
        constraintLayout2.getClass();
        this.M0 = constraintLayout2;
        ConstraintLayout constraintLayout3 = (ConstraintLayout) viewInflate.findViewById(R.id.why_this_ad_layout);
        constraintLayout3.getClass();
        this.N0 = constraintLayout3;
        ConstraintLayout constraintLayout4 = (ConstraintLayout) viewInflate.findViewById(R.id.error_message_layout);
        constraintLayout4.getClass();
        this.Q0 = constraintLayout4;
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.wta_image_view);
        imageView.getClass();
        this.O0 = imageView;
        Button button = (Button) viewInflate.findViewById(R.id.why_this_ad_back_button);
        button.getClass();
        this.P0 = button;
        Button button2 = (Button) viewInflate.findViewById(R.id.error_message_back_button);
        button2.getClass();
        this.R0 = button2;
        boolean z = E().getBoolean("render_error_message");
        String string = E().getString("wta_uri");
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(F(), R.animator.animator_drawer_in);
        animatorSet.setTarget(this);
        animatorSet.start();
        final AnimatorSet animatorSet2 = (AnimatorSet) AnimatorInflater.loadAnimator(F(), R.animator.animator_drawer_out);
        animatorSet2.setTarget(this);
        animatorSet2.addListener(new x3(this, 11));
        this.P0.setOnClickListener(new View.OnClickListener() { // from class: v95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i2) {
                    case 0:
                        animatorSet2.start();
                        break;
                    default:
                        animatorSet2.start();
                        break;
                }
            }
        });
        final int i3 = 1;
        this.R0.setOnClickListener(new View.OnClickListener() { // from class: v95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i3) {
                    case 0:
                        animatorSet2.start();
                        break;
                    default:
                        animatorSet2.start();
                        break;
                }
            }
        });
        D().i().a(this, new p(animatorSet2, 25));
        if (z || string == null) {
            this.N0.setVisibility(8);
            this.Q0.setVisibility(0);
            this.R0.requestFocus();
            return viewInflate;
        }
        this.N0.setVisibility(0);
        this.P0.requestFocus();
        String string2 = E().getString("wta_uri");
        int i4 = se5.a;
        if (string2 == null) {
            string2 = "";
        }
        String string3 = E().getString("wta_alt_text");
        if (!TextUtils.isEmpty(string3)) {
            this.O0.setContentDescription(string3);
        }
        Drawable drawable = F().getResources().getDrawable(R.drawable.placeholder_image, F().getTheme());
        Context contextH = h();
        j26.c(contextH, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        pk3 pk3Var = a.b(contextH).W;
        pk3Var.getClass();
        j26.c(h(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        char[] cArr = jw4.a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ud1 ud1VarG = g();
            Context contextH2 = h();
            w44 w44VarD = pk3Var.d(ud1VarG, this, (!m() || n() || (view = this.v0) == null || view.getWindowToken() == null || this.v0.getVisibility() != 0) ? false : true);
            nk3 nk3Var2 = w44VarD.P0;
            if (nk3Var2 == null) {
                a aVarB = a.b(contextH2);
                gl0 gl0Var = pk3Var.V;
                b5 b5Var = w44VarD.L0;
                ze1 ze1Var = w44VarD.M0;
                gl0Var.getClass();
                nk3Var = new nk3(aVarB, b5Var, ze1Var, contextH2);
                w44VarD.P0 = nk3Var;
            } else {
                nk3Var = nk3Var2;
            }
        } else {
            nk3Var = pk3Var.b(h().getApplicationContext());
        }
        fi5 fi5Var = ti5.c;
        String strD = e65.d(string2);
        uu4 uu4VarJ = ti5.a.j();
        while (uu4VarJ.hasNext()) {
            if (strD.startsWith(String.valueOf((String) uu4VarJ.next()).concat(":"))) {
                nk3Var.getClass();
                jk3 jk3Var = new jk3(nk3Var.R, nk3Var, Drawable.class, nk3Var.S);
                jk3Var.m0 = string2;
                jk3Var.n0 = true;
                jk3 jk3Var2 = (jk3) jk3Var.i(drawable);
                jk3Var2.getClass();
                jx0 jx0Var = jx0.b;
                ns nsVarP = jk3Var2.p(new ra1());
                nsVarP.f0 = true;
                ((jk3) nsVarP).u(new fn5(this, this.O0));
                return viewInflate;
            }
        }
        if (!strD.startsWith("data:")) {
            Iterator it = fi5Var.iterator();
            do {
                pg5Var = (pg5) it;
                if (!pg5Var.hasNext()) {
                    while (i2 < string2.length() && (cCharAt = string2.charAt(i2)) != '#' && cCharAt != '/') {
                        if (cCharAt == ':') {
                            string2 = "about:invalid#zTvAdsFrameworkz";
                        } else {
                            if (cCharAt == '?') {
                                break;
                            }
                            i2++;
                        }
                    }
                    break;
                }
            } while (!strD.startsWith(String.valueOf(e65.d(((ri5) pg5Var.next()).name()).replace('_', '-')).concat(":")));
        } else {
            String strD2 = e65.d(string2);
            if (strD2.startsWith("data:") && strD2.length() > 5) {
                int i5 = 5;
                while (i5 < strD2.length() && (cCharAt3 = strD2.charAt(i5)) != ';' && cCharAt3 != ',') {
                    i5++;
                }
                if (ti5.b.contains(strD2.substring(5, i5)) && strD2.startsWith(";base64,", i5) && (i = i5 + 8) < strD2.length()) {
                    while (true) {
                        if (i >= strD2.length() || (cCharAt2 = strD2.charAt(i)) == '=') {
                            while (i < strD2.length()) {
                                if (strD2.charAt(i) != '=') {
                                    break;
                                }
                                i++;
                            }
                        } else {
                            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '+' || cCharAt2 == '/')) {
                                break;
                            }
                            i++;
                        }
                    }
                    string2 = "about:invalid#zTvAdsFrameworkz";
                } else {
                    string2 = "about:invalid#zTvAdsFrameworkz";
                }
            } else {
                string2 = "about:invalid#zTvAdsFrameworkz";
            }
        }
        nk3Var.getClass();
        jk3 jk3Var3 = new jk3(nk3Var.R, nk3Var, Drawable.class, nk3Var.S);
        jk3Var3.m0 = string2;
        jk3Var3.n0 = true;
        jk3 jk3Var4 = (jk3) jk3Var3.i(drawable);
        jk3Var4.getClass();
        jx0 jx0Var2 = jx0.b;
        ns nsVarP2 = jk3Var4.p(new ra1());
        nsVarP2.f0 = true;
        ((jk3) nsVarP2).u(new fn5(this, this.O0));
        return viewInflate;
    }
}
