package defpackage;

import android.os.Bundle;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.math.BigInteger;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i26 {
    public static final a72 d = new a72("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public i26(String str, Bundle bundle) {
        this.a = str;
        this.b = mh5.d("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = mh5.d("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    public final p46 a(w06 w06Var, int i) {
        int iIntValue;
        int iIntValue2;
        n46 n46VarB = b(w06Var);
        z36 z36VarM = b46.m(n46VarB.e());
        Map map = this.c;
        if (map != null) {
            Integer numValueOf = Integer.valueOf(i);
            if (map.containsKey(numValueOf)) {
                Integer num = (Integer) map.get(numValueOf);
                k26.h(num);
                iIntValue = num.intValue();
            } else {
                iIntValue = i + ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
            }
        } else {
            iIntValue = i + ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
        }
        z36VarM.c();
        b46.r((b46) z36VarM.S, iIntValue);
        Map map2 = this.b;
        if (map2 != null) {
            Integer numValueOf2 = Integer.valueOf(i);
            if (map2.containsKey(numValueOf2)) {
                Integer num2 = (Integer) map2.get(numValueOf2);
                k26.h(num2);
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = i + ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
            }
        } else {
            iIntValue2 = i + ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
        }
        z36VarM.c();
        b46.s((b46) z36VarM.S, iIntValue2);
        n46VarB.g((b46) z36VarM.a());
        return (p46) n46VarB.a();
    }

    public final n46 b(w06 w06Var) {
        long jLongValue;
        n46 n46VarM = p46.m();
        long j = w06Var.d;
        n46VarM.c();
        p46.t((p46) n46VarM.S, j);
        int i = w06Var.e;
        w06Var.e = i + 1;
        n46VarM.c();
        p46.o((p46) n46VarM.S, i);
        String str = w06Var.c;
        if (str != null) {
            n46VarM.c();
            p46.y((p46) n46VarM.S, str);
        }
        String str2 = w06Var.h;
        if (str2 != null) {
            n46VarM.c();
            p46.u((p46) n46VarM.S, str2);
        }
        u36 u36VarL = w36.l();
        u36VarL.c();
        w36.n((w36) u36VarL.S, e);
        u36VarL.c();
        w36.m((w36) u36VarL.S, this.a);
        w36 w36Var = (w36) u36VarL.a();
        n46VarM.c();
        p46.r((p46) n46VarM.S, w36Var);
        z36 z36VarL = b46.l();
        if (w06Var.b != null) {
            m66 m66VarL = o66.l();
            String str3 = w06Var.b;
            m66VarL.c();
            o66.m((o66) m66VarL.S, str3);
            o66 o66Var = (o66) m66VarL.a();
            z36VarL.c();
            b46.o((b46) z36VarL.S, o66Var);
        }
        z36VarL.c();
        b46.p((b46) z36VarL.S, false);
        String str4 = w06Var.f;
        if (str4 != null) {
            try {
                String strReplace = str4.replace("-", "");
                jLongValue = new BigInteger(strReplace.substring(0, Math.min(16, strReplace.length())), 16).longValue();
            } catch (NumberFormatException unused) {
                d.d("receiverSessionId %s is not valid for hash", str4);
                jLongValue = 0;
            }
            z36VarL.c();
            b46.q((b46) z36VarL.S, jLongValue);
        }
        int i2 = w06Var.g;
        z36VarL.c();
        b46.t((b46) z36VarL.S, i2);
        boolean z = w06Var.a.h == 2;
        z36VarL.c();
        b46.u((b46) z36VarL.S, z);
        boolean z2 = w06Var.i;
        z36VarL.c();
        b46.x((b46) z36VarL.S, z2);
        n46VarM.c();
        p46.p((p46) n46VarM.S, (b46) z36VarL.a());
        return n46VarM;
    }
}
