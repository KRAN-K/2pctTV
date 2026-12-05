package com.google.ads.interactivemedia.v3.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.ads.interactivemedia.v3.api.BaseRequest;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.api.Status;
import defpackage.ag;
import defpackage.cv;
import defpackage.g91;
import defpackage.g94;
import defpackage.h94;
import defpackage.j85;
import defpackage.j94;
import defpackage.n34;
import defpackage.nc;
import defpackage.p76;
import defpackage.pi6;
import defpackage.q86;
import defpackage.sp5;
import defpackage.y06;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzeh {
    private final Context zza;
    private final boolean zzb;
    private final long zzc;
    private final TestingConfiguration zzd;
    private final zzee zze;
    private final zzds zzf;

    public zzeh(Context context, zzee zzeeVar, zzel zzelVar, Map map, TestingConfiguration testingConfiguration) {
        int i;
        this.zza = context;
        this.zzb = !zzeeVar.zza;
        long j = zzeeVar.zzb;
        this.zzc = j <= 0 ? 150L : j;
        this.zze = zzeeVar;
        this.zzd = testingConfiguration;
        int i2 = zzeeVar.zze;
        if (map != null) {
            try {
                i = Integer.parseInt((String) map.get("IDENTITY_TOKEN_CUSTOM_TIMEOUT_AND_MEASUREMENT"));
            } catch (NumberFormatException unused) {
                i = 0;
            }
            if (i > 0) {
                i2 = i;
            }
        }
        this.zzf = new zzds(new zzdr(context, i2, zzelVar));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final com.google.ads.interactivemedia.v3.impl.data.zzbv zza(BaseRequest baseRequest, String str) {
        String str2;
        boolean zIsLimitAdTrackingEnabled;
        String string;
        String str3;
        String str4;
        int i;
        String str5;
        g94 g94VarD;
        String strZza = "";
        int i2 = 0;
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.zza);
            String id = advertisingIdInfo.getId();
            str3 = "adid";
            zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            string = id;
        } catch (Exception | NoClassDefFoundError unused) {
            try {
                ContentResolver contentResolver = this.zza.getContentResolver();
                string = Settings.Secure.getString(contentResolver, "advertising_id");
                boolean z = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") == 1;
                str3 = "afai";
                zIsLimitAdTrackingEnabled = z;
            } catch (Settings.SettingNotFoundException unused2) {
                zzeo.zzd("Failed to get advertising ID.");
                str2 = "";
                zIsLimitAdTrackingEnabled = false;
                string = "";
            }
        }
        str2 = str3;
        if (this.zzb) {
            try {
                sp5 sp5Var = new sp5(this.zza, 21);
                p76 p76Var = (p76) sp5Var.R;
                if (p76Var.b.c(p76Var.a, 212800000) == 0) {
                    cv cvVarA = h94.a();
                    cvVarA.e = new g91[]{y06.a};
                    cvVarA.d = new n34(p76Var);
                    cvVarA.c = false;
                    cvVarA.b = 27601;
                    g94VarD = p76Var.doRead(cvVarA.a());
                } else {
                    g94VarD = q86.d(new nc(new Status(17, null, null, null)));
                }
                j85 j85Var = new j85(sp5Var, 8);
                pi6 pi6Var = (pi6) g94VarD;
                pi6Var.getClass();
                ag agVar = (ag) q86.b(pi6Var.h(j94.a, j85Var), this.zzc, TimeUnit.MILLISECONDS);
                str4 = agVar.a;
                try {
                    i2 = agVar.b;
                } catch (InterruptedException | ExecutionException | TimeoutException unused3) {
                    zzeo.zzd("Timeout getting AppSet ID.");
                } catch (Exception | NoClassDefFoundError | NoSuchMethodError unused4) {
                    zzeo.zzd("Unable to contact the App Set SDK.");
                }
            } catch (InterruptedException | ExecutionException | TimeoutException unused5) {
                str4 = "";
            } catch (Exception | NoClassDefFoundError | NoSuchMethodError unused6) {
                str4 = "";
            }
            i = i2;
            str5 = str4;
        } else {
            str5 = "";
            i = 0;
        }
        boolean zZzb = zzdt.zzb(this.zza, this.zzd);
        if (baseRequest.zza().zza(this.zze, this.zza, zIsLimitAdTrackingEnabled, zZzb)) {
            strZza = this.zzf.zza(zZzb ? com.google.ads.interactivemedia.v3.impl.zzal.GTV : null, str);
        }
        return com.google.ads.interactivemedia.v3.impl.data.zzbv.create(string, str2, zIsLimitAdTrackingEnabled, str5, i, strZza);
    }
}
