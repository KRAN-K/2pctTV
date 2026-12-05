package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import defpackage.bc6;
import defpackage.c24;
import defpackage.ec1;
import defpackage.f3;
import defpackage.g62;
import defpackage.l46;
import defpackage.l65;
import defpackage.mj3;
import defpackage.mz0;
import defpackage.n;
import defpackage.nj3;
import defpackage.pi5;
import defpackage.qj0;
import defpackage.xv1;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ForceUpdateActivity extends zc {
    public static final /* synthetic */ int q0 = 0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, ForceUpdateActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 8));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qj0 qj0Var = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_force_update, (ViewGroup) null, false);
        int i = R.id.downloadButton;
        MaterialButton materialButton = (MaterialButton) bc6.a(R.id.downloadButton, viewInflate);
        if (materialButton != null) {
            i = R.id.forceUpdateMessage;
            TextView textView = (TextView) bc6.a(R.id.forceUpdateMessage, viewInflate);
            if (textView != null) {
                LinearLayout linearLayout = (LinearLayout) viewInflate;
                l65 l65Var = new l65(linearLayout, materialButton, textView, 2);
                setContentView(linearLayout);
                linearLayout.post(new mz0(l65Var, this, 3));
                nj3 nj3VarD = mj3.d(this);
                String string = nj3VarD.e;
                if (c24.J(string)) {
                    string = getString(R.string.force_update_fallback_msg);
                    xv1.e(string, "getString(...)");
                }
                String str = string;
                textView.setText(str);
                l46.c(pi5.a(this), null, new ec1(this, str, l65Var, qj0Var, 0), 3);
                materialButton.setOnClickListener(new f3(this, nj3VarD, l65Var, 4));
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.ye0, android.app.Activity
    public final void onBackPressed() {
    }
}
