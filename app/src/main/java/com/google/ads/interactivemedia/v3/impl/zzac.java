package com.google.ads.interactivemedia.v3.impl;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.BaseManager;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.FriendlyObstruction;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.data.zzcp;
import com.google.ads.interactivemedia.v3.internal.zzdt;
import com.google.ads.interactivemedia.v3.internal.zzdu;
import com.google.ads.interactivemedia.v3.internal.zzdv;
import com.google.ads.interactivemedia.v3.internal.zzek;
import com.google.ads.interactivemedia.v3.internal.zzeo;
import com.google.ads.interactivemedia.v3.internal.zzfl;
import defpackage.n8;
import defpackage.op5;
import defpackage.vk5;
import defpackage.wg5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
abstract class zzac implements BaseManager, zzat, zzdu {
    private final zzav zza;
    private final String zzb;
    private final List zzc;
    private final zzak zzd;
    private final Context zze;
    private final zzb zzf;
    private final zzbm zzg;
    private final zzbv zzh;
    private com.google.ads.interactivemedia.v3.impl.data.zzc zzi;
    private com.google.ads.interactivemedia.v3.api.zza zzj;
    private AdProgressInfo zzk;
    private AdsRenderingSettings zzl;
    private boolean zzm;
    private final zzfl zzn;
    private zzdv zzo;

    public zzac(String str, zzav zzavVar, zzbv zzbvVar, BaseDisplayContainer baseDisplayContainer, zzb zzbVar, zzbm zzbmVar, zzak zzakVar, Context context, boolean z) {
        ArrayList arrayList = new ArrayList(1);
        this.zzc = arrayList;
        this.zzm = false;
        this.zzb = str;
        this.zza = zzavVar;
        this.zzh = zzbvVar;
        this.zze = context;
        this.zzd = zzakVar;
        this.zzl = new com.google.ads.interactivemedia.v3.impl.data.zzh();
        this.zzf = zzbVar;
        zzbVar.zzj(z);
        if (zzbmVar == null) {
            zzbmVar = null;
        } else {
            zzbmVar.zzg(str);
            zzbmVar.zzd(baseDisplayContainer.getAdContainer());
            arrayList.add(zzbmVar);
            zzakVar.zza(zzbmVar);
            zzab zzabVar = (zzab) baseDisplayContainer;
            Iterator it = zzabVar.zzb().iterator();
            while (it.hasNext()) {
                zzbmVar.zzc((FriendlyObstruction) it.next());
            }
            zzabVar.zzc(zzbmVar);
        }
        this.zzg = zzbmVar;
        this.zzn = new zzfl(context, this.zzl);
        zzavVar.zzg(this, str);
        zzavVar.zzi(this.zzh, str);
        zzbVar.zzf();
        Application applicationZza = zzdt.zza(context);
        if (applicationZza != null) {
            zzdv zzdvVar = new zzdv(applicationZza);
            this.zzo = zzdvVar;
            zzdvVar.zza(this);
        }
    }

    private final void zza(String str) {
        if (zzdt.zzc(this.zze, this.zza.zzb())) {
            this.zza.zza().requestFocus();
            this.zza.zzp(new JavaScriptMessage(JavaScriptMessage.MsgChannel.userInteraction, JavaScriptMessage.MsgType.focusUiElement, str, null));
        }
    }

    private final boolean zzr() {
        return this.zzl.getFocusSkipButtonWhenAvailable();
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.zzd.zza(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void addAdEventListener(AdEvent.AdEventListener adEventListener) {
        this.zzc.add(adEventListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void destroy() {
        this.zzm = true;
        this.zzg.zzi();
        this.zzf.zzg();
        this.zzf.zzk();
        zzdv zzdvVar = this.zzo;
        if (zzdvVar != null) {
            zzdvVar.zzb();
        }
        this.zzh.zzc();
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void focus() {
        zza(this.zzb);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public final VideoProgressUpdate getAdProgress() {
        return this.zzm ? VideoProgressUpdate.VIDEO_TIME_NOT_READY : this.zzh.getAdProgress();
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final AdProgressInfo getAdProgressInfo() {
        return this.zzk;
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final Ad getCurrentAd() {
        return this.zzi;
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void init() {
        this.zza.zzp(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.init, this.zzb, zzb(this.zzl)));
        this.zzh.zzd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.zzd.zzd(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void removeAdEventListener(AdEvent.AdEventListener adEventListener) {
        this.zzc.remove(adEventListener);
    }

    public Map zzb(AdsRenderingSettings adsRenderingSettings) {
        HashMap map = new HashMap();
        map.put("adsRenderingSettings", com.google.ads.interactivemedia.v3.impl.data.zzg.builder(adsRenderingSettings).build());
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x010f  */
    @Override // com.google.ads.interactivemedia.v3.impl.zzat
    public void zzc(zzas zzasVar) {
        com.google.ads.interactivemedia.v3.impl.data.zzbj zzbjVar = com.google.ads.interactivemedia.v3.impl.data.zzbj.Html;
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.ALL_ADS_COMPLETED;
        AdEvent.AdEventType adEventType2 = zzasVar.zza;
        int iOrdinal = adEventType2.ordinal();
        com.google.ads.interactivemedia.v3.impl.data.zzc zzcVar = zzasVar.zzb;
        if (iOrdinal == 3) {
            this.zzk = null;
        } else if (iOrdinal != 17) {
            if (iOrdinal == 24) {
                this.zzk = null;
            } else if (iOrdinal == 5) {
                this.zzf.zzi();
            } else if (iOrdinal == 6) {
                this.zzf.zzk();
            } else if (iOrdinal == 20) {
                zzq(zzcVar);
            } else if (iOrdinal != 21) {
                switch (iOrdinal) {
                    case 13:
                        if (zzr()) {
                            zza(this.zzb);
                        }
                        break;
                    case 14:
                        this.zzk = null;
                        break;
                    case 15:
                        if (zzcVar != null) {
                            zzq(zzcVar);
                        }
                        if (zzr()) {
                            zza(this.zzb);
                        }
                        break;
                }
            } else {
                this.zzk = zzasVar.zze;
            }
        } else if (zzasVar.zzf == null || !zzdt.zzb(this.zze, null)) {
            zzeo.zzd("Received ICON_TAPPED event without icon click fallback image list.");
        } else {
            List<com.google.ads.interactivemedia.v3.impl.data.zzbs> list = zzasVar.zzf;
            try {
                Context context = this.zze;
                n8 n8Var = new n8();
                context.getClass();
                n8Var.R = context;
                ArrayList arrayList = new ArrayList(1);
                for (com.google.ads.interactivemedia.v3.impl.data.zzbs zzbsVar : list) {
                    int iWidth = zzbsVar.width();
                    int iHeight = zzbsVar.height();
                    byte b = (byte) (((byte) (((byte) (((byte) 1) | 2)) | 1)) | 2);
                    String strAlternateText = zzbsVar.alternateText();
                    String strImageUrl = zzbsVar.imageUrl();
                    String strCreativeType = zzbsVar.creativeType();
                    if (b != 3) {
                        StringBuilder sb = new StringBuilder();
                        if ((b & 1) == 0) {
                            sb.append(" width");
                        }
                        if ((b & 2) == 0) {
                            sb.append(" height");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                    }
                    arrayList.add(new vk5(iWidth, iHeight, strAlternateText, strCreativeType, strImageUrl));
                }
                wg5 wg5Var = (wg5) op5.d(arrayList).S;
                if (wg5Var == null) {
                    throw new IllegalStateException("Missing required properties: iconClickFallbackImageList");
                }
                n8Var.b(new op5(wg5Var));
            } catch (RuntimeException e) {
                zzeo.zzb("Failed to handle icon fallback image click.", e);
            }
        }
        zze zzeVar = new zze(adEventType2, this.zzi, zzasVar.zzc);
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            ((AdEvent.AdEventListener) it.next()).onAdEvent(zzeVar);
        }
        if (adEventType2 == AdEvent.AdEventType.COMPLETED || adEventType2 == AdEvent.AdEventType.SKIPPED) {
            zzq(null);
        }
    }

    public final zzbv zzd() {
        return this.zzh;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzat
    public final void zze(AdError.AdErrorType adErrorType, int i, String str) {
        zzf(adErrorType, AdError.AdErrorCode.getErrorCodeByNumber(i), str);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzat
    public final void zzf(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str) {
        this.zzk = null;
        this.zzd.zzc(new zzd(new AdError(adErrorType, adErrorCode, str)));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzdu
    public final void zzg() {
        this.zza.zzp(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.appBackgrounding, this.zzb, null));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzdu
    public final void zzh() {
        this.zza.zzp(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.appForegrounding, this.zzb, null));
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzat
    public final void zzi(String str) {
        if (this.zzn.zzb(str)) {
            return;
        }
        zzp(JavaScriptMessage.MsgType.navigationRequestedFailed);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    @Override // com.google.ads.interactivemedia.v3.impl.zzat
    public final void zzj(ViewGroup viewGroup, com.google.ads.interactivemedia.v3.impl.data.zzbk zzbkVar, String str, CompanionAdSlot companionAdSlot, zzav zzavVar, zzek zzekVar) {
        String str2;
        View viewZza;
        viewGroup.removeAllViews();
        zzad zzadVar = (zzad) companionAdSlot;
        List listZza = zzadVar.zza();
        com.google.ads.interactivemedia.v3.impl.data.zzbj zzbjVar = com.google.ads.interactivemedia.v3.impl.data.zzbj.Html;
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.ALL_ADS_COMPLETED;
        int iOrdinal = zzbkVar.type().ordinal();
        if (iOrdinal != 0) {
            com.google.ads.interactivemedia.v3.impl.data.zzbw zzbwVar = null;
            viewZza = null;
            if (iOrdinal == 1) {
                Context context = viewGroup.getContext();
                String strSrc = zzbkVar.src();
                String size = zzbkVar.size();
                if (size != null) {
                    String[] strArrSplit = size.split("x", -1);
                    zzbwVar = strArrSplit.length != 2 ? new com.google.ads.interactivemedia.v3.impl.data.zzbw(0, 0) : new com.google.ads.interactivemedia.v3.impl.data.zzbw(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
                }
                str2 = str;
                viewZza = zzao.zza(context, zzavVar, zzbkVar, zzekVar.zzb(strSrc, zzbwVar), str2, listZza, this.zzn);
            } else if (iOrdinal != 2) {
                str2 = str;
            } else {
                str2 = str;
                viewZza = zzag.zza(viewGroup.getContext(), zzavVar, zzbkVar, listZza, this.zzn);
            }
        } else {
            str2 = str;
            viewZza = zzag.zza(viewGroup.getContext(), zzavVar, zzbkVar, listZza, this.zzn);
        }
        if (viewZza != null) {
            viewZza.setTag(str2);
            zzadVar.zzb(str2);
            viewGroup.addView(viewZza);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzat
    public final void zzk(zzcp zzcpVar) {
        this.zzh.zzg(zzcpVar);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzat
    public final void zzl() {
        this.zzh.zzh();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzat
    public final void zzm(com.google.ads.interactivemedia.v3.api.zza zzaVar) {
        this.zzj = zzaVar;
        com.google.ads.interactivemedia.v3.impl.data.zzc zzcVar = this.zzi;
        if (zzcVar != null) {
            zzcVar.setAdUi(zzaVar);
        }
    }

    public final void zzn() {
        this.zza.zzo(this.zzb);
        this.zzc.clear();
        this.zzd.zzb();
    }

    public final void zzo(JavaScriptMessage.MsgChannel msgChannel, JavaScriptMessage.MsgType msgType, Object obj) {
        this.zza.zzp(new JavaScriptMessage(msgChannel, msgType, this.zzb, obj));
    }

    public final void zzp(JavaScriptMessage.MsgType msgType) {
        this.zza.zzp(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, msgType, this.zzb, null));
    }

    public final void zzq(com.google.ads.interactivemedia.v3.impl.data.zzc zzcVar) {
        this.zzi = zzcVar;
        if (zzcVar != null) {
            zzcVar.setAdUi(this.zzj);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void init(AdsRenderingSettings adsRenderingSettings) {
        if (adsRenderingSettings != null) {
            this.zzl = adsRenderingSettings;
            this.zzn.zza(adsRenderingSettings);
        }
        Map mapZzb = zzb(this.zzl);
        this.zza.zzp(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.init, this.zzb, mapZzb));
        this.zzh.zzd();
    }
}
