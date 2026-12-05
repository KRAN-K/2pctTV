package com.tanasi.retrofit_jsoup.converter;

import defpackage.ah2;
import defpackage.bx0;
import defpackage.h75;
import defpackage.kn0;
import defpackage.mx2;
import defpackage.pn1;
import defpackage.tj2;
import defpackage.vj0;
import defpackage.wl3;
import defpackage.wv3;
import defpackage.xj0;
import defpackage.xv1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class JsoupConverter implements xj0 {
    private final String baseUri;

    public JsoupConverter(String str) {
        xv1.f(str, "baseUri");
        this.baseUri = str;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    @Override // defpackage.xj0
    public bx0 convert(wl3 wl3Var) throws IOException {
        Charset charsetForName;
        vj0 vj0Var;
        xv1.f(wl3Var, "value");
        tj2 tj2VarK = wl3Var.k();
        ah2 ah2VarA = null;
        if (tj2VarK != null) {
            Pattern pattern = tj2.d;
            charsetForName = tj2VarK.a(null);
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-8");
            }
        } else {
            charsetForName = Charset.forName("UTF-8");
        }
        String strValueOf = String.valueOf(wl3Var.k());
        mx2 mx2Var = strValueOf.equals("application/xml") ? true : strValueOf.equals("text/xml") ? new mx2(new h75()) : new mx2(new pn1());
        InputStream inputStreamA = wl3Var.a();
        String strName = charsetForName.name();
        String str = this.baseUri;
        Pattern pattern2 = kn0.a;
        if (inputStreamA instanceof vj0) {
            int i = vj0.Y;
            vj0Var = (vj0) inputStreamA;
        } else {
            vj0Var = new vj0(new wv3(inputStreamA));
        }
        try {
            ah2VarA = kn0.a(vj0Var, strName, str, mx2Var);
            bx0 bx0VarB = kn0.b(ah2VarA, str, mx2Var);
            ((vj0) ah2VarA.S).close();
            return bx0VarB;
        } catch (Throwable th) {
            if (ah2VarA != null) {
                ((vj0) ah2VarA.S).close();
            }
            throw th;
        }
    }
}
