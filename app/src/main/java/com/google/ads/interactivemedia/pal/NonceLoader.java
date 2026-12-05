package com.google.ads.interactivemedia.pal;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import com.google.mlkit.common.MlKitException;
import defpackage.ag;
import defpackage.ag5;
import defpackage.aw5;
import defpackage.bh5;
import defpackage.eh5;
import defpackage.er5;
import defpackage.ew5;
import defpackage.ft2;
import defpackage.g94;
import defpackage.gi1;
import defpackage.hr5;
import defpackage.hx5;
import defpackage.i94;
import defpackage.j94;
import defpackage.jw1;
import defpackage.mu2;
import defpackage.nd5;
import defpackage.ng5;
import defpackage.od5;
import defpackage.oj3;
import defpackage.pf5;
import defpackage.pi6;
import defpackage.pq5;
import defpackage.px5;
import defpackage.q82;
import defpackage.q86;
import defpackage.qu2;
import defpackage.rg5;
import defpackage.rj0;
import defpackage.rq5;
import defpackage.sc0;
import defpackage.ug5;
import defpackage.uq5;
import defpackage.uw5;
import defpackage.vx5;
import defpackage.wq5;
import defpackage.wv5;
import defpackage.xf5;
import defpackage.zf5;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class NonceLoader {
    public static final /* synthetic */ int zza = 0;
    private static final Random zzb = new Random();
    private final Context zzc;
    private final nd5 zzd;
    private final nd5 zze;
    private final g94 zzf;
    private final pf5 zzg;
    private final bh5 zzh;
    private final bh5 zzi;
    private final bh5 zzj;
    private final rg5 zzk;
    private final zzx zzl;
    private final long zzm;
    private long zzn;
    private final String zzo;

    /* JADX WARN: Code duplicated, block: B:16:0x009b  */
    public NonceLoader(final Context context, ConsentSettings consentSettings) {
        bh5 ug5Var;
        context.getClass();
        consentSettings.getClass();
        zzaj zzajVar = new zzaj();
        zzai zzaiVar = new zzai();
        String strZzf = zzf();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        final i94 i94Var = new i94();
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.google.ads.interactivemedia.pal.zzy
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                i94 i94Var2 = i94Var;
                pq5 pq5Var = new pq5();
                er5 rq5Var = null;
                if (gi1.b.c(context2, 12800000) == 0) {
                    try {
                        IBinder iBinderG0 = ((hr5) uq5.a.getRemoteCreatorInstance(context2)).G0(new ft2(context2));
                        if (iBinderG0 != null) {
                            IInterface iInterfaceQueryLocalInterface = iBinderG0.queryLocalInterface("com.google.android.gms.ads.adshield.internal.IAdShieldClient");
                            rq5Var = iInterfaceQueryLocalInterface instanceof er5 ? (er5) iInterfaceQueryLocalInterface : new wq5(iBinderG0, "com.google.android.gms.ads.adshield.internal.IAdShieldClient", 3);
                        }
                    } catch (RemoteException | LinkageError | oj3 unused) {
                    }
                }
                if (rq5Var == null) {
                    rq5Var = new rq5(context2);
                }
                pq5Var.a = rq5Var;
                i94Var2.b(pq5Var);
            }
        });
        String strZzh = zzh(context);
        zze zzeVar = new zze();
        zzeVar.zzb(zzat.zza);
        zzeVar.zzc(strZzh);
        zzeVar.zza(strZzf);
        zzx zzxVar = new zzx(new zzs(zzeVar.zzd()), zzx.zza);
        Handler handlerZza = zzaj.zza();
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        pi6 pi6Var = i94Var.a;
        pf5 pf5Var = new pf5(handlerZza, executorServiceNewSingleThreadExecutor2, context, pi6Var, zzxVar);
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        boolean z = uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
        if (consentSettings.zza().booleanValue()) {
            Boolean boolZzc = consentSettings.zzc();
            if (boolZzc != null ? boolZzc.booleanValue() : z) {
                ug5Var = new eh5(zzaj.zza(), Executors.newSingleThreadExecutor(), context, zzxVar);
            } else {
                ug5Var = new ug5(zzaj.zza(), Executors.newSingleThreadExecutor());
            }
        } else {
            ug5Var = new ug5(zzaj.zza(), Executors.newSingleThreadExecutor());
        }
        bh5 ug5Var2 = (!consentSettings.zza().booleanValue() || consentSettings.zzb().booleanValue()) ? new ug5(zzaj.zza(), Executors.newSingleThreadExecutor()) : new xf5(zzaj.zza(), Executors.newSingleThreadExecutor(), context);
        bh5 zf5Var = consentSettings.zza().booleanValue() ? new zf5(zzaj.zza(), Executors.newSingleThreadExecutor(), context) : new ug5(zzaj.zza(), Executors.newSingleThreadExecutor());
        rg5 rg5Var = new rg5(zzaj.zza(), Executors.newSingleThreadExecutor(), od5.b(2L));
        bh5 bh5Var = ug5Var2;
        this.zzn = -1L;
        this.zzc = context;
        this.zzd = zzajVar;
        this.zze = zzaiVar;
        this.zzf = pi6Var;
        this.zzg = pf5Var;
        this.zzh = ug5Var;
        this.zzi = bh5Var;
        this.zzj = zf5Var;
        this.zzk = rg5Var;
        this.zzl = zzxVar;
        this.zzo = strZzf;
        this.zzm = System.currentTimeMillis();
        rg5Var.c();
        pf5Var.c();
        bh5Var.c();
        zf5Var.c();
        ug5Var.c();
        q86.h(bh5Var.b(), zf5Var.b(), pf5Var.b(), ug5Var.b(), rg5Var.b()).b(new mu2() { // from class: com.google.ads.interactivemedia.pal.zzad
            @Override // defpackage.mu2
            public final void onComplete(g94 g94Var) {
                this.zza.zzd(g94Var);
            }
        });
    }

    public static /* synthetic */ Map zzb(hx5 hx5Var, g94 g94Var, g94 g94Var2, g94 g94Var3, g94 g94Var4, g94 g94Var5) throws Exception {
        ew5 ew5VarA = zze(g94Var).a(new aw5() { // from class: com.google.ads.interactivemedia.pal.zzaf
            @Override // defpackage.aw5
            public final Object zza(Object obj) {
                ag5 ag5Var = (ag5) obj;
                int i = NonceLoader.zza;
                String strZza = zzak.ADVERTISING_ID.zza();
                String str = ag5Var.a;
                String strZza2 = zzak.ID_TYPE.zza();
                String str2 = ag5Var.b;
                String strZza3 = zzak.LIMIT_AD_TRACKING.zza();
                String str3 = true != ag5Var.c ? "0" : "1";
                q82.p(strZza, str);
                q82.p(strZza2, str2);
                q82.p(strZza3, str3);
                return vx5.b(3, new Object[]{strZza, str, strZza2, str2, strZza3, str3}, null);
            }
        });
        vx5 vx5Var = vx5.X;
        hx5Var.b((Map) ew5VarA.c(vx5Var));
        hx5Var.b(((Boolean) zze(g94Var).a(new aw5() { // from class: com.google.ads.interactivemedia.pal.zzab
            @Override // defpackage.aw5
            public final Object zza(Object obj) {
                char c;
                ag5 ag5Var = (ag5) obj;
                int i = NonceLoader.zza;
                boolean z = false;
                if (!ag5Var.c) {
                    String str = ag5Var.a;
                    int length = str.length();
                    if (str != "00000000-0000-0000-0000-000000000000") {
                        if (length != 36) {
                            z = true;
                            break;
                        }
                        for (int i2 = 0; i2 < length; i2++) {
                            char cCharAt = str.charAt(i2);
                            char cCharAt2 = "00000000-0000-0000-0000-000000000000".charAt(i2);
                            if (cCharAt != cCharAt2 && ((c = (char) ((cCharAt | ' ') - 97)) >= 26 || c != ((char) ((cCharAt2 | ' ') - 97)))) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }).c(Boolean.FALSE)).booleanValue() ? vx5Var : (vx5) zze(g94Var2).a(new aw5() { // from class: com.google.ads.interactivemedia.pal.zzac
            @Override // defpackage.aw5
            public final Object zza(Object obj) {
                ag agVar = (ag) obj;
                int i = NonceLoader.zza;
                String strZza = zzak.PER_VENDOR_ID.zza();
                String str = agVar.a;
                String strZza2 = zzak.PER_VENDOR_ID_SCOPE.zza();
                String strValueOf = String.valueOf(agVar.b);
                q82.p(strZza, str);
                q82.p(strZza2, strValueOf);
                return vx5.b(2, new Object[]{strZza, str, strZza2, strValueOf}, null);
            }
        }).c(vx5Var));
        hx5Var.b((Map) zze(g94Var3).a(new aw5() { // from class: com.google.ads.interactivemedia.pal.zzag
            @Override // defpackage.aw5
            public final Object zza(Object obj) {
                String str = (String) obj;
                int i = NonceLoader.zza;
                String strZza = zzak.MOBILE_SPAM.zza();
                q82.p(strZza, str);
                return vx5.b(1, new Object[]{strZza, str}, null);
            }
        }).c(vx5Var));
        hx5Var.b((Map) zze(g94Var4).a(new aw5() { // from class: com.google.ads.interactivemedia.pal.zzah
            @Override // defpackage.aw5
            public final Object zza(Object obj) {
                String str = (String) obj;
                int i = NonceLoader.zza;
                String strZza = zzak.ADS_IDENTITY_TOKEN.zza();
                q82.p(strZza, str);
                return vx5.b(1, new Object[]{strZza, str}, null);
            }
        }).c(vx5Var));
        return hx5Var.c();
    }

    private static ew5 zze(g94 g94Var) {
        return !g94Var.l() ? wv5.R : (ew5) g94Var.j();
    }

    private static String zzf() {
        return Integer.toString(zzb.nextInt(Integer.MAX_VALUE));
    }

    private static String zzg(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            Log.e("NonceGenerator", "Failed to encode the input string.");
            return "";
        }
    }

    private static String zzh(Context context) {
        return "h.3.2.2/n.android.3.2.2/".concat(String.valueOf(context.getApplicationContext().getPackageName()));
    }

    public g94 loadNonceManager(final NonceRequest nonceRequest) {
        if (nonceRequest == null) {
            this.zzl.zza(103);
            return q86.d(NonceLoaderException.zzb(103));
        }
        final String strZzf = zzf();
        final hx5 hx5Var = new hx5();
        if (nonceRequest.zzi().length() <= 500) {
            hx5Var.a(zzak.DESCRIPTION_URL.zza(), zzg(nonceRequest.zzi()));
        }
        if (nonceRequest.zzo().length() <= 200) {
            hx5Var.a(zzak.PPID.zza(), zzg(nonceRequest.zzo()));
        }
        if (nonceRequest.zzl().length() > 0 && nonceRequest.zzl().length() <= 200) {
            hx5Var.a(zzak.OMID_VERSION.zza(), zzg(nonceRequest.zzl()));
        }
        if (nonceRequest.zzm().length() <= 200) {
            hx5Var.a(zzak.PLAYER_TYPE.zza(), zzg(nonceRequest.zzm()));
        }
        if (nonceRequest.zzn().length() <= 200) {
            hx5Var.a(zzak.PLAYER_VERSION.zza(), zzg(nonceRequest.zzn()));
        }
        String strF = (nonceRequest.zzj().length() == 0 || nonceRequest.zzj().length() > 200 || nonceRequest.zzk().length() == 0 || nonceRequest.zzk().length() > 200) ? "" : sc0.f(nonceRequest.zzj(), "/", nonceRequest.zzk());
        hx5Var.a(zzak.OMID_PARTNER.zza(), zzg(strF));
        TreeSet treeSet = new TreeSet(nonceRequest.zzq());
        if (!strF.isEmpty()) {
            treeSet.add(7);
        }
        String strZza = zzak.API_FRAMEWORKS.zza();
        Iterator it = treeSet.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) ",");
                    Object next2 = it.next();
                    next2.getClass();
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            hx5Var.a(strZza, sb.toString());
            Integer numZzg = nonceRequest.zzg();
            if (numZzg != null) {
                String strZza2 = zzak.PLAYER_HEIGHT.zza();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(numZzg);
                hx5Var.a(strZza2, sb2.toString());
            }
            Integer numZzh = nonceRequest.zzh();
            if (numZzh != null) {
                String strZza3 = zzak.PLAYER_WIDTH.zza();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(numZzh);
                hx5Var.a(strZza3, sb3.toString());
            }
            if (numZzg != null && numZzh != null) {
                hx5Var.a(zzak.ORIENTATION.zza(), numZzg.intValue() <= numZzh.intValue() ? "l" : "p");
            }
            Boolean boolZzd = nonceRequest.zzd();
            if (boolZzd != null) {
                hx5Var.a(zzak.PLAY_ACTIVATION.zza(), true != boolZzd.booleanValue() ? "click" : "auto");
            }
            hx5Var.a(zzak.WTA_SUPPORTED.zza(), true != nonceRequest.zzc().booleanValue() ? "0" : "1");
            Boolean boolZze = nonceRequest.zze();
            if (boolZze != null) {
                hx5Var.a(zzak.PLAY_MUTED.zza(), true == boolZze.booleanValue() ? "1" : "0");
            }
            Boolean boolZzb = nonceRequest.zzb();
            if (boolZzb != null) {
                hx5Var.a(zzak.CONTINUOUS_PLAYBACK.zza(), true == boolZzb.booleanValue() ? "2" : "1");
            }
            hx5Var.a(zzak.SESSION_ID.zza(), nonceRequest.zzp());
            final hx5 hx5Var2 = new hx5();
            hx5Var2.a(zzak.PAL_VERSION.zza(), zzat.zza);
            hx5Var2.a(zzak.SDK_VERSION.zza(), zzh(this.zzc));
            hx5Var2.a(zzak.APP_NAME.zza(), this.zzc.getApplicationContext().getPackageName());
            hx5Var2.a(zzak.PAGE_CORRELATOR.zza(), this.zzo);
            hx5Var2.a(zzak.AD_SPAM_CAPABILITIES.zza(), "3");
            hx5Var2.a(zzak.SPAM_CORRELATOR.zza(), strZzf);
            final pi6 pi6VarB = this.zzi.b();
            final pi6 pi6VarB2 = this.zzj.b();
            final pi6 pi6VarB3 = this.zzg.b();
            final pi6 pi6VarB4 = this.zzh.b();
            pi6 pi6VarH = q86.h(pi6VarB, pi6VarB2, pi6VarB3, pi6VarB4);
            rj0 rj0Var = new rj0() { // from class: com.google.ads.interactivemedia.pal.zzae
                @Override // defpackage.rj0
                public final Object then(g94 g94Var) {
                    return NonceLoader.zzb(hx5Var2, pi6VarB, pi6VarB2, pi6VarB3, pi6VarB4, g94Var);
                }
            };
            jw1 jw1Var = j94.a;
            final pi6 pi6VarG = pi6VarH.g(jw1Var, rj0Var);
            PlatformSignalCollector platformSignalCollectorZza = nonceRequest.zza();
            g94 g94VarE = platformSignalCollectorZza == null ? q86.e(vx5.X) : platformSignalCollectorZza.collectSignals(this.zzc, Executors.newSingleThreadExecutor());
            final pi6 pi6VarB5 = this.zzk.b();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final g94 g94Var = g94VarE;
            pi6 pi6VarG2 = q86.h(pi6VarG, pi6VarB5, g94VarE).g(Executors.newSingleThreadExecutor(), new rj0() { // from class: com.google.ads.interactivemedia.pal.zzz
                @Override // defpackage.rj0
                public final Object then(g94 g94Var2) {
                    return this.zza.zza(hx5Var, pi6VarG, g94Var, pi6VarB5, nonceRequest, strZzf, jCurrentTimeMillis, g94Var2);
                }
            });
            pi6VarG2.e(jw1Var, new qu2() { // from class: com.google.ads.interactivemedia.pal.zzaa
                @Override // defpackage.qu2
                public final void onFailure(Exception exc) {
                    this.zza.zzc(exc);
                }
            });
            return pi6VarG2;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public void release() {
        this.zzg.c.removeCallbacksAndMessages(null);
        this.zzh.c.removeCallbacksAndMessages(null);
        this.zzi.c.removeCallbacksAndMessages(null);
        this.zzj.c.removeCallbacksAndMessages(null);
        this.zzk.c.removeCallbacksAndMessages(null);
    }

    public final NonceManager zza(hx5 hx5Var, g94 g94Var, g94 g94Var2, g94 g94Var3, NonceRequest nonceRequest, String str, long j, g94 g94Var4) throws Exception {
        hx5Var.b((Map) g94Var.j());
        if (g94Var2.l()) {
            hx5Var.b((Map) g94Var2.j());
        }
        ng5 ng5Var = (ng5) ((ew5) g94Var3.j()).b();
        vx5 vx5VarC = hx5Var.c();
        StringBuilder sb = new StringBuilder();
        uw5 uw5VarListIterator = ((px5) vx5VarC.entrySet()).h().listIterator(0);
        while (uw5VarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) uw5VarListIterator.next();
            if (entry.getValue() != null && ((String) entry.getValue()).length() != 0) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append((String) entry.getKey());
                sb.append("=");
                sb.append((String) entry.getValue());
            }
        }
        String string = sb.toString();
        ng5Var.getClass();
        try {
            String strEncodeToString = Base64.encodeToString(ng5Var.a.zza(string.getBytes("UTF-8"), new byte[0]), 10);
            Integer numZzf = nonceRequest.zzf();
            if (numZzf != null && strEncodeToString.length() > numZzf.intValue()) {
                Log.e("NonceGenerator", "Nonce length limit crossed.");
                throw NonceLoaderException.zzb(104);
            }
            String strZzh = zzh(this.zzc);
            String str2 = this.zzo;
            zze zzeVar = new zze();
            zzeVar.zzb(zzat.zza);
            zzeVar.zzc(strZzh);
            zzeVar.zza(str2);
            zzax zzaxVar = new zzax(new zzs(zzeVar.zzd()), str);
            int length = strEncodeToString.length();
            zzh zzhVar = new zzh();
            od5 od5Var = od5.S;
            zzhVar.zzc(od5Var);
            zzhVar.zzd(od5.a(j - this.zzm));
            zzhVar.zzb(od5.a(System.currentTimeMillis() - this.zzm));
            zzhVar.zzf(od5Var);
            zzhVar.zze(od5.a(this.zzn - this.zzm));
            zzhVar.zza(length);
            this.zzl.zzb(zzhVar.zzg());
            return new NonceManager(this.zzc, zzaj.zza(), Executors.newSingleThreadExecutor(), this.zzf, zzaxVar, strEncodeToString);
        } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException e) {
            Log.e("NonceGenerator", "Failed to encrypt the string.", e);
            throw new NonceLoaderException(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, e);
        }
    }

    public final /* synthetic */ void zzc(Exception exc) {
        if (exc instanceof NonceLoaderException) {
            this.zzl.zza(((NonceLoaderException) exc).zza());
        } else {
            this.zzl.zza(100);
        }
    }

    public final void zzd(g94 g94Var) {
        this.zzn = System.currentTimeMillis();
    }
}
