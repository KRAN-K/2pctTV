package com.google.android.tv.ads.controls;

import android.R;
import android.os.Bundle;
import defpackage.ed1;
import defpackage.h26;
import defpackage.ln;
import defpackage.n36;
import defpackage.od1;
import defpackage.op5;
import defpackage.sp5;
import defpackage.vd1;
import defpackage.vk5;
import defpackage.zc;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class FallbackImageActivity extends zc {
    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        Bundle bundle2 = new Bundle();
        if (extras != null) {
            bundle2.putBoolean("render_error_message", extras.getBoolean("render_error_message"));
            op5 op5Var = (op5) extras.getParcelable("icon_click_fallback_images");
            if (op5Var != null) {
                List list = op5Var.R;
                if (list.isEmpty() || ((vk5) list.get(0)).V == null) {
                    sp5 sp5VarQ = sp5.q(this);
                    h26 h26VarL = n36.l();
                    h26VarL.e();
                    h26VarL.h(2);
                    h26VarL.g(6);
                    sp5VarQ.r((n36) h26VarL.a());
                    bundle2.putBoolean("render_error_message", true);
                } else {
                    vk5 vk5Var = (vk5) list.get(0);
                    bundle2.putString("wta_uri", vk5Var.V);
                    bundle2.putString("wta_alt_text", vk5Var.T);
                }
            } else {
                sp5 sp5VarQ2 = sp5.q(this);
                h26 h26VarL2 = n36.l();
                h26VarL2.e();
                h26VarL2.h(2);
                h26VarL2.g(6);
                sp5VarQ2.r((n36) h26VarL2.a());
                bundle2.putBoolean("render_error_message", true);
            }
        } else {
            sp5 sp5VarQ3 = sp5.q(this);
            h26 h26VarL3 = n36.l();
            h26VarL3.e();
            h26VarL3.h(2);
            h26VarL3.g(5);
            sp5VarQ3.r((n36) h26VarL3.a());
            bundle2.putBoolean("render_error_message", true);
        }
        vd1 vd1VarN = n();
        vd1VarN.getClass();
        ln lnVar = new ln(vd1VarN);
        lnVar.q = true;
        od1 od1Var = lnVar.a;
        if (od1Var == null) {
            throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
        if (lnVar.b == null) {
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        ed1 ed1VarA = od1Var.a(SideDrawerFragment.class.getName());
        ed1VarA.I(bundle2);
        lnVar.e(R.id.content, ed1VarA, null, 2);
        lnVar.d(false);
    }
}
