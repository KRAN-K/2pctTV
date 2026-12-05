package com.google.ads.interactivemedia.v3.api;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer;
import com.google.ads.interactivemedia.v3.impl.AdsRequestImpl;
import com.google.ads.interactivemedia.v3.impl.ImaSdkSettingsImpl;
import com.google.ads.interactivemedia.v3.impl.data.zzbo;
import com.google.ads.interactivemedia.v3.impl.data.zzbp;
import com.google.ads.interactivemedia.v3.impl.data.zzby;
import com.google.ads.interactivemedia.v3.impl.data.zzh;
import com.google.ads.interactivemedia.v3.impl.zzad;
import com.google.ads.interactivemedia.v3.impl.zzam;
import com.google.ads.interactivemedia.v3.impl.zzbq;
import com.google.ads.interactivemedia.v3.impl.zzbs;
import com.google.ads.interactivemedia.v3.impl.zzc;
import com.google.ads.interactivemedia.v3.impl.zzu;
import com.google.ads.interactivemedia.v3.impl.zzy;
import com.google.ads.interactivemedia.v3.internal.zzec;
import com.google.ads.interactivemedia.v3.internal.zztj;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ImaSdkFactory {
    private static ImaSdkFactory zza;

    private ImaSdkFactory() {
    }

    private AdsLoader createAdsLoader(Context context, Uri uri, BaseDisplayContainer baseDisplayContainer, ImaSdkSettings imaSdkSettings) {
        zzec zzecVar = new zzec();
        zzecVar.zze(zzby.EVENT_NATIVE_API_ADSLOADER_CONSTRUCTOR_START);
        if (uri == null) {
            uri = zzb(imaSdkSettings);
        }
        zzu zzuVar = new zzu(context, uri, imaSdkSettings, baseDisplayContainer, zzecVar, zza());
        zzuVar.zzp();
        zzecVar.zze(zzby.EVENT_NATIVE_API_ADSLOADER_CONSTRUCTOR_END);
        return zzuVar;
    }

    public static ImaSdkFactory getInstance() {
        if (zza == null) {
            zza = new ImaSdkFactory();
        }
        return zza;
    }

    private static ExecutorService zza() {
        zztj zztjVar = new zztj();
        zztjVar.zza("imasdk-%d");
        return Executors.newCachedThreadPool(zztjVar.zzb());
    }

    private static final Uri zzb(ImaSdkSettings imaSdkSettings) {
        return (imaSdkSettings == null || !imaSdkSettings.isDebugMode()) ? zzam.zza : zzam.zzb;
    }

    @Deprecated
    public AdDisplayContainer createAdDisplayContainer() {
        return new zzc(null, null);
    }

    public AdsRenderingSettings createAdsRenderingSettings() {
        return new zzh();
    }

    public AdsRequest createAdsRequest() {
        return new AdsRequestImpl();
    }

    @Deprecated
    public AdDisplayContainer createAudioAdDisplayContainer(Context context) {
        context.getClass();
        return new zzy(context, null);
    }

    public CompanionAdSlot createCompanionAdSlot() {
        return new zzad();
    }

    public FriendlyObstruction createFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        zzbo zzboVarBuilder = zzbp.builder();
        zzboVarBuilder.view(view);
        zzboVarBuilder.purpose(friendlyObstructionPurpose);
        zzboVarBuilder.detailedReason(str);
        return zzboVarBuilder.build();
    }

    public ImaSdkSettings createImaSdkSettings() {
        return new ImaSdkSettingsImpl();
    }

    public StreamRequest createLiveStreamRequest(String str, String str2) {
        zzbs zzbsVar = new zzbs();
        zzbsVar.zzd(str);
        zzbsVar.zzc(str2);
        return zzbsVar;
    }

    public StreamRequest createPodStreamRequest(String str, String str2, String str3) {
        zzbs zzbsVar = new zzbs();
        zzbsVar.zzi(str);
        zzbsVar.zzg(str2);
        zzbsVar.zzc(str3);
        return zzbsVar;
    }

    public StreamRequest createPodVodStreamRequest(String str) {
        zzbs zzbsVar = new zzbs();
        zzbsVar.zzi(str);
        return zzbsVar;
    }

    @Deprecated
    public StreamDisplayContainer createStreamDisplayContainer() {
        return new zzbq(null, null);
    }

    public StreamRequest createVideoStitcherLiveStreamRequest(String str, String str2, String str3, String str4, String str5, String str6) {
        zzbs zzbsVar = new zzbs();
        zzbsVar.zzi(str);
        zzbsVar.zzg(str2);
        zzbsVar.zzh(str3);
        zzbsVar.zzl(str4);
        zzbsVar.zzk(str5);
        zzbsVar.zzj(str6);
        return zzbsVar;
    }

    public StreamRequest createVideoStitcherVodStreamRequest(String str, String str2, String str3, String str4, String str5) {
        zzbs zzbsVar = new zzbs();
        zzbsVar.zzi(str);
        zzbsVar.zzl(str2);
        zzbsVar.zzk(str3);
        zzbsVar.zzj(str4);
        zzbsVar.zzn(str5);
        return zzbsVar;
    }

    public StreamRequest createVodStreamRequest(String str, String str2, String str3) {
        zzbs zzbsVar = new zzbs();
        zzbsVar.zze(str);
        zzbsVar.zzm(str2);
        zzbsVar.zzc(str3);
        return zzbsVar;
    }

    public static AdDisplayContainer createAdDisplayContainer(ViewGroup viewGroup, VideoAdPlayer videoAdPlayer) {
        viewGroup.getClass();
        videoAdPlayer.getClass();
        return new zzc(viewGroup, videoAdPlayer);
    }

    public static StreamDisplayContainer createStreamDisplayContainer(ViewGroup viewGroup, VideoStreamPlayer videoStreamPlayer) {
        viewGroup.getClass();
        videoStreamPlayer.getClass();
        return new zzbq(viewGroup, videoStreamPlayer);
    }

    public static AdDisplayContainer createAudioAdDisplayContainer(Context context, VideoAdPlayer videoAdPlayer) {
        context.getClass();
        videoAdPlayer.getClass();
        return new zzy(context, videoAdPlayer);
    }

    public StreamRequest createVideoStitcherVodStreamRequest(String str, String str2, String str3, String str4, String str5, String str6) {
        zzbs zzbsVar = new zzbs();
        zzbsVar.zzf(str);
        zzbsVar.zzi(str2);
        zzbsVar.zzl(str3);
        zzbsVar.zzk(str4);
        zzbsVar.zzj(str5);
        zzbsVar.zzb(str6);
        return zzbsVar;
    }

    public AdsLoader createAdsLoader(Context context, ImaSdkSettings imaSdkSettings, AdDisplayContainer adDisplayContainer) {
        ExecutorService executorServiceZza = zza();
        zzec zzecVar = new zzec();
        zzecVar.zze(zzby.EVENT_NATIVE_API_ADSLOADER_CONSTRUCTOR_START);
        zzu zzuVar = new zzu(context, zzb(imaSdkSettings), imaSdkSettings, adDisplayContainer, zzecVar, executorServiceZza);
        zzuVar.zzp();
        zzecVar.zze(zzby.EVENT_NATIVE_API_ADSLOADER_CONSTRUCTOR_END);
        return zzuVar;
    }

    public AdsLoader createAdsLoader(Context context, ImaSdkSettings imaSdkSettings, StreamDisplayContainer streamDisplayContainer) {
        ExecutorService executorServiceZza = zza();
        zzec zzecVar = new zzec();
        zzecVar.zze(zzby.EVENT_NATIVE_API_ADSLOADER_CONSTRUCTOR_START);
        zzu zzuVar = new zzu(context, zzb(imaSdkSettings), imaSdkSettings, streamDisplayContainer, zzecVar, executorServiceZza);
        zzuVar.zzp();
        zzecVar.zze(zzby.EVENT_NATIVE_API_ADSLOADER_CONSTRUCTOR_END);
        return zzuVar;
    }
}
