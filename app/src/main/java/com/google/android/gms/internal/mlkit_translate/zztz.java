package com.google.android.gms.internal.mlkit_translate;

import android.util.Log;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.gk3;
import defpackage.im0;
import defpackage.kw4;
import defpackage.ok5;
import defpackage.rk1;
import defpackage.sk1;
import defpackage.tj2;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.zc6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zztz {
    private static final tj2 zzb;
    public final zzua zza;
    private final ut2 zzc;
    private zzuh zzd;
    private final zzue zze;
    private final String zzf;

    static {
        Pattern pattern = tj2.d;
        zzb = ok5.c("application/json; charset=utf-8");
    }

    public zztz(zzua zzuaVar, zzue zzueVar) {
        tt2 tt2Var = new tt2();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        tt2Var.b(ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS, timeUnit);
        tt2Var.e(ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS, timeUnit);
        tt2Var.z = kw4.b("timeout", ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS, timeUnit);
        this.zzc = new ut2(tt2Var);
        this.zza = zzuaVar;
        this.zze = zzueVar;
        this.zzd = null;
        this.zzf = "https://firebaseinstallations.googleapis.com/v1";
    }

    private static long zze(long j, String str) {
        return (Long.parseLong(str.replaceFirst("s$", "")) * 1000) + j;
    }

    private final String zzf(sk1 sk1Var, String str, String str2, zzud zzudVar, zzud zzudVar2) {
        String strQ;
        tj2 tj2Var = zzb;
        xv1.f(str2, "content");
        gk3 gk3VarN = im0.n(str2, tj2Var);
        ck3 ck3Var = new ck3();
        ck3Var.e(sk1Var);
        ck3Var.h(str);
        ck3Var.f("POST", gk3VarN);
        try {
            ul3 ul3VarG = this.zzc.b(ck3Var.b()).g();
            wl3 wl3Var = ul3VarG.X;
            int i = ul3VarG.U;
            zzudVar2.zzf(i);
            if (i >= 200) {
                try {
                    if (i < 300) {
                        try {
                            String strQ2 = wl3Var.q();
                            wl3Var.close();
                            return strQ2;
                        } catch (Throwable th) {
                            if (wl3Var != null) {
                                try {
                                    wl3Var.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    Log.e("MLKitFbInstsRestClient", "Error retrieving response body from HTTPS POST request to <" + str + ">", e);
                    zzsi zzsiVar = zzsi.RPC_ERROR;
                    zzudVar2.zzd(zzsiVar);
                    zzudVar.zzb(zzsiVar);
                    return null;
                }
            }
            Log.e("MLKitFbInstsRestClient", "Got HTTP status " + i + " from HTTPS POST request to <" + str + ">");
            try {
                try {
                    strQ = wl3Var.q();
                    wl3Var.close();
                } catch (Throwable th3) {
                    if (wl3Var != null) {
                        try {
                            wl3Var.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (IOException unused) {
                strQ = "<none>";
            }
            "HTTP Response Body:\n".concat(strQ);
            zzsi zzsiVar2 = zzsi.RPC_ERROR;
            zzudVar2.zzd(zzsiVar2);
            zzudVar.zzb(zzsiVar2);
            return null;
        } catch (IOException e2) {
            Log.e("MLKitFbInstsRestClient", "Connection error (or timeout) sending HTTPS POST request to <" + str + ">", e2);
            zzudVar2.zzd(zzsi.NO_CONNECTION);
            zzudVar.zzb(zzsi.NO_CONNECTION);
            return null;
        }
    }

    public final zzuh zza() {
        return this.zzd;
    }

    public final boolean zzb(zztw zztwVar, zzud zzudVar) throws zzwf, InterruptedException, IOException {
        String strQ = cd2.q(this.zzf, "/projects/", this.zza.zzc(), "/installations");
        ArrayList arrayList = new ArrayList(20);
        String strZza = this.zza.zza();
        xv1.f(strZza, "value");
        zc6.a("x-goog-api-key");
        zc6.b(strZza, "x-goog-api-key");
        arrayList.add("x-goog-api-key");
        arrayList.add(c24.p0(strZza).toString());
        boolean z = false;
        sk1 sk1Var = new sk1((String[]) arrayList.toArray(new String[0]));
        String strB = cd2.B("{fid: '", zztwVar.zza(), "', appId: '", this.zza.zzb(), "', authVersion: 'FIS_v2', sdkVersion: 'o:a:mlkit:1.0.0'}");
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzud zzudVar2 = new zzud();
        zzudVar2.zzg();
        String strZzf = zzf(sk1Var, strQ, strB, zzudVar, zzudVar2);
        zzudVar2.zze();
        try {
            if (strZzf != null) {
                try {
                    zzce zzceVarZzb = zzcg.zzb(strZzf).zzb();
                    try {
                        zzceVarZzb.zzd("name").zze();
                        zztw zztwVar2 = new zztw(zzceVarZzb.zzd("fid").zze());
                        String strZze = zzceVarZzb.zzd("refreshToken").zze();
                        zzce zzceVarZzc = zzceVarZzb.zzc("authToken");
                        String strZze2 = zzceVarZzc.zzd("token").zze();
                        long jZze = zze(jCurrentTimeMillis, zzceVarZzc.zzd("expiresIn").zze());
                        zztwVar2.zza();
                        String.valueOf(zzceVarZzc);
                        this.zzd = new zzuh(zztwVar2, strZze, strZze2, jZze);
                        z = true;
                    } catch (ClassCastException | IllegalStateException | NullPointerException e) {
                        Log.e("MLKitFbInstsRestClient", "Error traversing JSON object returned from url <" + strQ + ">:\nraw json:\n" + strZzf + "\nparsed json:\n" + zzceVarZzb.toString(), e);
                        zzsi zzsiVar = zzsi.RPC_RETURNED_INVALID_RESULT;
                        zzudVar2.zzd(zzsiVar);
                        zzudVar.zzb(zzsiVar);
                    }
                } catch (zzci e2) {
                    e = e2;
                    Log.e("MLKitFbInstsRestClient", "Error parsing JSON object returned from <" + strQ + ">:\n" + strZzf, e);
                    zzsi zzsiVar2 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                    zzudVar2.zzd(zzsiVar2);
                    zzudVar.zzb(zzsiVar2);
                } catch (IllegalStateException e3) {
                    e = e3;
                    Log.e("MLKitFbInstsRestClient", "Error parsing JSON object returned from <" + strQ + ">:\n" + strZzf, e);
                    zzsi zzsiVar3 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                    zzudVar2.zzd(zzsiVar3);
                    zzudVar.zzb(zzsiVar3);
                } catch (NullPointerException e4) {
                    e = e4;
                    Log.e("MLKitFbInstsRestClient", "Error parsing JSON object returned from <" + strQ + ">:\n" + strZzf, e);
                    zzsi zzsiVar4 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                    zzudVar2.zzd(zzsiVar4);
                    zzudVar.zzb(zzsiVar4);
                }
            }
            return z;
        } finally {
            this.zze.zza(zzoq.INSTALLATION_ID_FIS_CREATE_INSTALLATION, zzudVar2);
        }
    }

    public final boolean zzc(final zzud zzudVar) throws InterruptedException {
        if (this.zzd == null) {
            return false;
        }
        boolean zZza = zzwh.zza(new zzwg() { // from class: com.google.android.gms.internal.mlkit_translate.zztx
            @Override // com.google.android.gms.internal.mlkit_translate.zzwg
            public final boolean zza() {
                return this.zza.zzd(zzudVar);
            }
        });
        if (!zZza) {
            zzudVar.zzc(zzsi.RPC_EXPONENTIAL_BACKOFF_FAILED);
        }
        return zZza;
    }

    public final boolean zzd(zzud zzudVar) {
        StringBuilder sbU = cd2.u(this.zzf, "/projects/", this.zza.zzc(), "/installations/", this.zzd.zzb().zza());
        sbU.append("/authTokens:generate");
        String string = sbU.toString();
        rk1 rk1Var = new rk1();
        rk1Var.a("authorization", "FIS_v2 ".concat(String.valueOf(this.zzd.zzc())));
        rk1Var.a("x-goog-api-key", this.zza.zza());
        sk1 sk1VarE = rk1Var.e();
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzud zzudVar2 = new zzud();
        zzudVar2.zzg();
        String strZzf = zzf(sk1VarE, string, "{installation:{sdkVersion:'o:a:mlkit:1.0.0'}}", zzudVar, zzudVar2);
        zzudVar2.zze();
        boolean z = false;
        try {
            if (strZzf != null) {
                try {
                    zzce zzceVarZzb = zzcg.zzb(strZzf).zzb();
                    try {
                        this.zzd = new zzuh(this.zzd.zzb(), this.zzd.zzc(), zzceVarZzb.zzd("token").zze(), zze(jCurrentTimeMillis, zzceVarZzb.zzd("expiresIn").zze()));
                        z = true;
                    } catch (ClassCastException | IllegalStateException | NullPointerException e) {
                        zzsi zzsiVar = zzsi.RPC_RETURNED_INVALID_RESULT;
                        zzudVar2.zzd(zzsiVar);
                        zzudVar.zzb(zzsiVar);
                        Log.e("MLKitFbInstsRestClient", "Error traversing JSON object returned from <" + string + ">:\nraw json:\n" + strZzf + "\nparsed json:\n" + zzceVarZzb.toString(), e);
                    }
                } catch (zzci e2) {
                    Log.e("MLKitFbInstsRestClient", "Error parsing JSON object returned from <" + string + ">:\n" + strZzf, e2);
                    zzsi zzsiVar2 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                    zzudVar2.zzd(zzsiVar2);
                    zzudVar.zzb(zzsiVar2);
                }
            }
            return z;
        } finally {
            this.zze.zza(zzoq.INSTALLATION_ID_FIS_GENERATE_AUTH_TOKEN, zzudVar2);
        }
    }
}
