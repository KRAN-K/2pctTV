package com.google.mlkit.nl.translate;

import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import com.google.mlkit.nl.translate.internal.zzac;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class TranslateRemoteModel extends RemoteModel {
    public static final /* synthetic */ int zzb = 0;

    @TranslateLanguage.Language
    private final String zzc;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class Builder {

        @TranslateLanguage.Language
        private final String zza;

        public Builder(@TranslateLanguage.Language String str) {
            this.zza = str;
        }

        public TranslateRemoteModel build() {
            return new TranslateRemoteModel(this.zza, null);
        }
    }

    public /* synthetic */ TranslateRemoteModel(String str, zzk zzkVar) {
        super(null, BaseModel.TRANSLATE, ModelType.TRANSLATE);
        this.zzc = str;
    }

    public static String zza(String str) {
        return "COM.GOOGLE.BASE_TRANSLATE:".concat(String.valueOf(str));
    }

    @Override // com.google.mlkit.common.model.RemoteModel
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TranslateRemoteModel) && super.equals(obj) && getLanguage() == ((TranslateRemoteModel) obj).getLanguage();
    }

    @TranslateLanguage.Language
    public String getLanguage() {
        return this.zzc;
    }

    @Override // com.google.mlkit.common.model.RemoteModel
    public final String getModelNameForBackend() {
        return zzac.zzb(getLanguage());
    }

    @Override // com.google.mlkit.common.model.RemoteModel
    public final String getUniqueModelNameForPersist() {
        return zza(zzac.zzb(getLanguage()));
    }

    @Override // com.google.mlkit.common.model.RemoteModel
    public int hashCode() {
        return getLanguage().hashCode() + (super.hashCode() * 31);
    }
}
