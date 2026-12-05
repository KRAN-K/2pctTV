package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.text.TextUtils;
import defpackage.b75;
import defpackage.ni1;
import defpackage.sw1;
import defpackage.tw1;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class zzle implements SharedPreferences.OnSharedPreferenceChangeListener {
    private Context zzg;
    private final Object zzb = new Object();
    private final ConditionVariable zzc = new ConditionVariable();
    private volatile boolean zzd = false;
    volatile boolean zza = false;
    private SharedPreferences zze = null;
    private Bundle zzf = new Bundle();
    private tw1 zzh = new tw1();
    private boolean zzi = false;

    private final void zze(final SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return;
        }
        try {
            this.zzh = new tw1((String) zzlh.zza(new zzph() { // from class: com.google.ads.interactivemedia.v3.internal.zzlb
                @Override // com.google.ads.interactivemedia.v3.internal.zzph
                public final Object zza() {
                    return sharedPreferences.getString("flag_configuration", "{}");
                }
            }));
        } catch (sw1 unused) {
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            zze(sharedPreferences);
        }
    }

    public final Object zza(final zzkx zzkxVar) {
        if (!this.zzc.block(5000L)) {
            synchronized (this.zzb) {
                try {
                    if (!this.zza) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!this.zzd || this.zze == null) {
            synchronized (this.zzb) {
                if (this.zzd && this.zze != null) {
                }
                return zzkxVar.zzk();
            }
        }
        if (zzkxVar.zzd() == 2) {
            Bundle bundle = this.zzf;
            return bundle == null ? zzkxVar.zzk() : zzkxVar.zzb(bundle);
        }
        if (zzkxVar.zzd() == 1) {
            if (this.zzh.a.containsKey(zzkxVar.zzl())) {
                return zzkxVar.zza(this.zzh);
            }
        }
        return zzlh.zza(new zzph() { // from class: com.google.ads.interactivemedia.v3.internal.zzlc
            @Override // com.google.ads.interactivemedia.v3.internal.zzph
            public final Object zza() {
                return this.zza.zzb(zzkxVar);
            }
        });
    }

    public final /* synthetic */ Object zzb(zzkx zzkxVar) {
        return zzkxVar.zzc(this.zze);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00bf A[Catch: all -> 0x000f, TRY_ENTER, TryCatch #4 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:13:0x0012, B:15:0x0017, B:16:0x0019, B:18:0x002b, B:19:0x002f, B:20:0x0031, B:50:0x00bf, B:51:0x00c6, B:59:0x00ed, B:60:0x00f4, B:62:0x00f6, B:63:0x00fd, B:22:0x004c, B:24:0x0051, B:29:0x005e, B:35:0x006b, B:37:0x0074, B:38:0x007c, B:48:0x00bb, B:53:0x00c8, B:55:0x00df, B:57:0x00e3, B:58:0x00e6, B:41:0x008d, B:43:0x009b, B:45:0x00a3, B:46:0x00ae), top: B:76:0x0009, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8 A[Catch: all -> 0x0066, TRY_ENTER, TryCatch #3 {all -> 0x0066, blocks: (B:22:0x004c, B:24:0x0051, B:29:0x005e, B:35:0x006b, B:37:0x0074, B:38:0x007c, B:48:0x00bb, B:53:0x00c8, B:55:0x00df, B:57:0x00e3, B:58:0x00e6, B:41:0x008d, B:43:0x009b, B:45:0x00a3, B:46:0x00ae), top: B:74:0x004c, outer: #4 }] */
    public final void zzc(Context context) {
        Context applicationContext;
        final SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        if (this.zzd) {
            return;
        }
        synchronized (this.zzb) {
            try {
                if (this.zzd) {
                    return;
                }
                if (!this.zza) {
                    this.zza = true;
                }
                this.zzi = TextUtils.equals(context.getPackageName(), "com.google.android.gms");
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.zzg = context;
                try {
                    this.zzf = b75.a(context).R.getPackageManager().getApplicationInfo(this.zzg.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                }
                try {
                    Context context2 = this.zzg;
                    int i = ni1.c;
                    SharedPreferences sharedPreferencesZza = null;
                    try {
                        applicationContext = context2.createPackageContext("com.google.android.gms", 3);
                    } catch (PackageManager.NameNotFoundException unused2) {
                        applicationContext = null;
                    }
                    if (applicationContext != null || context2 == null || (applicationContext = context2.getApplicationContext()) != null) {
                        context2 = applicationContext;
                    }
                    if (context2 != null) {
                        zzkq.zzb();
                        sharedPreferencesZza = zzkz.zza(context2);
                    }
                    if (sharedPreferencesZza != null) {
                        zzlo.zzc(new zzld(this, sharedPreferencesZza));
                    }
                    Context context3 = this.zzg;
                    if (!((Boolean) zzlj.zzh.zzb()).booleanValue()) {
                        if (((Boolean) zzlj.zzi.zzb()).booleanValue() && (sharedPreferences = context3.getSharedPreferences("admob", 0)) != null) {
                            try {
                                if (new tw1((String) zzlh.zza(new zzph() { // from class: com.google.ads.interactivemedia.v3.internal.zzla
                                    @Override // com.google.ads.interactivemedia.v3.internal.zzph
                                    public final Object zza() {
                                        return sharedPreferences.getString("app_settings_json", "{}");
                                    }
                                })).p("local_flags_enabled", false)) {
                                }
                            } catch (sw1 unused3) {
                            }
                        }
                        if (context2 == null) {
                            this.zza = false;
                            this.zzc.open();
                            return;
                        }
                        zzkq.zzb();
                        this.zze = zzkz.zza(context2);
                        if (!((Boolean) zzlj.zza.zzb()).booleanValue() && (sharedPreferences2 = this.zze) != null) {
                            sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                        }
                        zze(this.zze);
                        this.zzd = true;
                        this.zza = false;
                        this.zzc.open();
                    }
                    context2 = this.zzg;
                    if (context2 == null) {
                        this.zza = false;
                        this.zzc.open();
                        return;
                    }
                    zzkq.zzb();
                    this.zze = zzkz.zza(context2);
                    if (!((Boolean) zzlj.zza.zzb()).booleanValue()) {
                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                    }
                    zze(this.zze);
                    this.zzd = true;
                    this.zza = false;
                    this.zzc.open();
                } catch (Throwable th) {
                    this.zza = false;
                    this.zzc.open();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean zzd() {
        return this.zzi;
    }
}
