package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.l65;
import defpackage.nv4;
import defpackage.qh2;
import defpackage.qk4;
import defpackage.ua3;
import defpackage.wm;
import defpackage.z8;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        qk4.b(context);
        l65 l65VarA = wm.a();
        l65VarA.H(queryParameter);
        l65VarA.U = ua3.b(iIntValue);
        if (queryParameter2 != null) {
            l65VarA.T = Base64.decode(queryParameter2, 0);
        }
        nv4 nv4Var = qk4.a().d;
        nv4Var.e.execute(new qh2(nv4Var, l65VarA.d(), i, new z8(0), 4));
    }
}
