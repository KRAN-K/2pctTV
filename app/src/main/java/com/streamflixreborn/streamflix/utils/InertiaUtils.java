package com.streamflixreborn.streamflix.utils;

import android.util.Log;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.mx2;
import defpackage.tw1;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class InertiaUtils {
    public static final InertiaUtils INSTANCE = new InertiaUtils();
    private static final String TAG = "InertiaUtils";

    private InertiaUtils() {
    }

    public final String getVersion(bx0 bx0Var) {
        xv1.f(bx0Var, "doc");
        String strW = parseInertiaData(bx0Var).w("version", "");
        xv1.e(strW, "optString(...)");
        return strW;
    }

    public final tw1 parseInertiaData(bx0 bx0Var) {
        xv1.f(bx0Var, "doc");
        c11 c11VarB0 = bx0Var.b0("#app");
        String strH = c11VarB0 != null ? c11VarB0.h("data-page") : null;
        if (strH == null) {
            strH = "";
        }
        if (c24.J(strH)) {
            Log.e(TAG, "parseInertiaData: data-page attribute is empty!");
            return new tw1();
        }
        try {
            return new tw1(mx2.c(strH));
        } catch (Exception e) {
            Log.e(TAG, "Error parsing Inertia JSON", e);
            return new tw1();
        }
    }
}
