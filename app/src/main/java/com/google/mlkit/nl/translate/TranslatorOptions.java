package com.google.mlkit.nl.translate;

import com.google.android.gms.internal.mlkit_translate.zztc;
import com.google.android.gms.internal.mlkit_translate.zzte;
import defpackage.ga5;
import defpackage.k26;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class TranslatorOptions {

    @TranslateLanguage.Language
    private final String zza;

    @TranslateLanguage.Language
    private final String zzb;
    private final Executor zzc;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class Builder {

        @TranslateLanguage.Language
        private String zza;

        @TranslateLanguage.Language
        private String zzb;
        private Executor zzc;

        public TranslatorOptions build() {
            String str = this.zza;
            k26.h(str);
            String str2 = this.zzb;
            k26.h(str2);
            return new TranslatorOptions(str, str2, this.zzc, null);
        }

        public Builder setExecutor(Executor executor) {
            this.zzc = executor;
            return this;
        }

        public Builder setSourceLanguage(@TranslateLanguage.Language String str) {
            this.zza = str;
            return this;
        }

        public Builder setTargetLanguage(@TranslateLanguage.Language String str) {
            this.zzb = str;
            return this;
        }
    }

    public /* synthetic */ TranslatorOptions(String str, String str2, Executor executor, zzl zzlVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = executor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslatorOptions)) {
            return false;
        }
        TranslatorOptions translatorOptions = (TranslatorOptions) obj;
        return ga5.a(translatorOptions.zza, this.zza) && ga5.a(translatorOptions.zzb, this.zzb) && ga5.a(translatorOptions.zzc, this.zzc);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc});
    }

    public final zzte zza() {
        zztc zztcVar = new zztc();
        zztcVar.zza(this.zza);
        zztcVar.zzb(this.zzb);
        return zztcVar.zzc();
    }

    public final String zzb() {
        return TranslateLanguage.zza(this.zza);
    }

    public final String zzc() {
        return TranslateLanguage.zza(this.zzb);
    }

    @TranslateLanguage.Language
    public final String zzd() {
        return this.zza;
    }

    @TranslateLanguage.Language
    public final String zze() {
        return this.zzb;
    }

    public final Executor zzf() {
        return this.zzc;
    }
}
