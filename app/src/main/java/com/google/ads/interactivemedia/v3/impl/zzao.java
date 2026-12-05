package com.google.ads.interactivemedia.v3.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.internal.zzeo;
import com.google.ads.interactivemedia.v3.internal.zzfl;
import com.google.ads.interactivemedia.v3.internal.zzpg;
import com.google.ads.interactivemedia.v3.internal.zzqs;
import defpackage.g94;
import defpackage.mu2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class zzao extends ImageView implements View.OnClickListener {
    private final com.google.ads.interactivemedia.v3.impl.data.zzbk zza;
    private final zzav zzb;
    private final String zzc;
    private final List zzd;
    private final zzfl zze;

    private zzao(Context context, zzav zzavVar, com.google.ads.interactivemedia.v3.impl.data.zzbk zzbkVar, String str, List list, zzfl zzflVar) {
        super(context);
        this.zzb = zzavVar;
        this.zza = zzbkVar;
        this.zzc = str;
        this.zzd = list;
        this.zze = zzflVar;
    }

    public static zzao zza(Context context, zzav zzavVar, com.google.ads.interactivemedia.v3.impl.data.zzbk zzbkVar, g94 g94Var, String str, List list, zzfl zzflVar) {
        final zzao zzaoVar = new zzao(context, zzavVar, zzbkVar, str, list, zzflVar);
        zzaoVar.setOnClickListener(zzaoVar);
        g94Var.b(new mu2() { // from class: com.google.ads.interactivemedia.v3.impl.zzan
            @Override // defpackage.mu2
            public final void onComplete(g94 g94Var2) {
                if (g94Var2.l()) {
                    this.zza.setImageBitmap((Bitmap) g94Var2.j());
                } else {
                    zzeo.zzb("Image companion error", g94Var2.i());
                }
            }
        });
        return zzaoVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (!this.zze.zzb(this.zza.clickThroughUrl())) {
            zzeo.zza("The click was ignored because no browser was available.");
            return;
        }
        Iterator it = this.zzd.iterator();
        while (it.hasNext()) {
            ((CompanionAdSlot.ClickListener) it.next()).onCompanionAdClick();
        }
    }

    @Override // android.widget.ImageView
    public final void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        String strCompanionId = this.zza.companionId();
        if (zzpg.zzc(strCompanionId)) {
            return;
        }
        String str = this.zzc;
        if (zzpg.zzc(str)) {
            return;
        }
        zzav zzavVar = this.zzb;
        HashMap mapZzb = zzqs.zzb(1);
        mapZzb.put("companionId", strCompanionId);
        zzavVar.zzp(new JavaScriptMessage(JavaScriptMessage.MsgChannel.displayContainer, JavaScriptMessage.MsgType.companionView, str, mapZzb));
    }
}
