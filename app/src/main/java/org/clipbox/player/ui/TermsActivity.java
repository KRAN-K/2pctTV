package org.clipbox.player.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import defpackage.ah2;
import defpackage.bc6;
import defpackage.g62;
import defpackage.my3;
import defpackage.n;
import defpackage.p;
import defpackage.xv1;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.TermsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TermsActivity extends zc {
    public static final /* synthetic */ int q0 = 0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, TermsActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 25));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_terms, (ViewGroup) null, false);
        int i = R.id.acceptButton;
        MaterialButton materialButton = (MaterialButton) bc6.a(R.id.acceptButton, viewInflate);
        if (materialButton != null) {
            i = R.id.declineButton;
            MaterialButton materialButton2 = (MaterialButton) bc6.a(R.id.declineButton, viewInflate);
            if (materialButton2 != null) {
                i = R.id.termsScroll;
                ScrollView scrollView = (ScrollView) bc6.a(R.id.termsScroll, viewInflate);
                if (scrollView != null) {
                    i = R.id.termsText;
                    TextView textView = (TextView) bc6.a(R.id.termsText, viewInflate);
                    if (textView != null) {
                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                        ah2 ah2Var = new ah2();
                        ah2Var.R = linearLayout;
                        ah2Var.S = materialButton;
                        ah2Var.T = scrollView;
                        setContentView(linearLayout);
                        linearLayout.post(new my3(ah2Var, this, 3));
                        textView.setText(getString(R.string.terms_full));
                        final int i2 = 0;
                        materialButton.setOnClickListener(new View.OnClickListener(this) { // from class: s94
                            public final /* synthetic */ TermsActivity S;

                            {
                                this.S = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i3 = i2;
                                TermsActivity termsActivity = this.S;
                                switch (i3) {
                                    case 0:
                                        int i4 = TermsActivity.q0;
                                        j93 j93Var = j93.a;
                                        j93.v(termsActivity).edit().putBoolean("terms_accepted_local", true).apply();
                                        termsActivity.startActivity(new Intent(termsActivity, (Class<?>) wa6.c(termsActivity)));
                                        termsActivity.finish();
                                        break;
                                    default:
                                        int i5 = TermsActivity.q0;
                                        termsActivity.finishAffinity();
                                        break;
                                }
                            }
                        });
                        final int i3 = 1;
                        materialButton2.setOnClickListener(new View.OnClickListener(this) { // from class: s94
                            public final /* synthetic */ TermsActivity S;

                            {
                                this.S = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4 = i3;
                                TermsActivity termsActivity = this.S;
                                switch (i4) {
                                    case 0:
                                        int i5 = TermsActivity.q0;
                                        j93 j93Var = j93.a;
                                        j93.v(termsActivity).edit().putBoolean("terms_accepted_local", true).apply();
                                        termsActivity.startActivity(new Intent(termsActivity, (Class<?>) wa6.c(termsActivity)));
                                        termsActivity.finish();
                                        break;
                                    default:
                                        int i6 = TermsActivity.q0;
                                        termsActivity.finishAffinity();
                                        break;
                                }
                            }
                        });
                        i().a(this, new p(this, 17));
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
