package com.google.ads.interactivemedia.v3.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Base64;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.internal.zzfl;
import defpackage.cd2;
import fi.iki.elonen.NanoHTTPD;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class zzag extends WebView {
    private zzag(Context context) {
        super(context);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static zzag zza(Context context, zzav zzavVar, com.google.ads.interactivemedia.v3.impl.data.zzbk zzbkVar, List list, zzfl zzflVar) {
        zzag zzagVar = new zzag(context);
        zzagVar.getSettings().setJavaScriptEnabled(true);
        zzagVar.getSettings().setSupportMultipleWindows(true);
        zzagVar.setWebChromeClient(new zzaf(context, zzflVar, list));
        if (zzbkVar.type() == com.google.ads.interactivemedia.v3.impl.data.zzbj.Html) {
            zzagVar.loadData(Base64.encodeToString(zzbkVar.src().getBytes(), 1), NanoHTTPD.MIME_HTML, "base64");
            return zzagVar;
        }
        if (zzbkVar.type() != com.google.ads.interactivemedia.v3.impl.data.zzbj.IFrame) {
            throw new IllegalArgumentException(cd2.p("Companion type ", String.valueOf(zzbkVar.type()), " is not valid for a CompanionWebView"));
        }
        zzagVar.loadUrl(zzbkVar.src());
        return zzagVar;
    }
}
