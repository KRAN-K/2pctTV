package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import defpackage.d3;
import defpackage.g62;
import defpackage.i;
import defpackage.n;
import defpackage.xv1;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CaptureBlockedActivity extends zc {
    public static final /* synthetic */ int q0 = 0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, CaptureBlockedActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 4));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.ye0, android.app.Activity
    public final void onBackPressed() {
        finishAffinity();
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_capture_blocked);
        TextView textView = (TextView) findViewById(R.id.blockedApps);
        String stringExtra = getIntent().getStringExtra("names");
        if (stringExtra == null) {
            stringExtra = "";
        }
        textView.setText(stringExtra);
        findViewById(R.id.blockedExit).setOnClickListener(new i(this, 3));
        findViewById(R.id.blockedRoot).post(new d3(this, 15));
    }
}
