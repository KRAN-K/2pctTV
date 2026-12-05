package com.google.mlkit.common.model;

import android.net.Uri;
import defpackage.ga5;
import defpackage.j45;
import defpackage.k26;
import defpackage.o36;
import defpackage.z75;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class LocalModel {
    private final String zza;
    private final String zzb;
    private final Uri zzc;
    private final boolean zzd;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class Builder {
        private String zza = null;
        private String zzb = null;
        private Uri zzc = null;
        private boolean zzd = false;

        public LocalModel build() {
            String str = this.zza;
            boolean z = true;
            if ((str == null || this.zzb != null || this.zzc != null) && ((str != null || this.zzb == null || this.zzc != null) && (str != null || this.zzb != null || this.zzc == null))) {
                z = false;
            }
            k26.a("Set one of filePath, assetFilePath and URI.", z);
            return new LocalModel(this.zza, this.zzb, this.zzc, this.zzd, null);
        }

        public Builder setAbsoluteFilePath(String str) {
            k26.e(str, "Model Source file path can not be empty");
            boolean z = false;
            if (this.zzb == null && this.zzc == null && !this.zzd) {
                z = true;
            }
            k26.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z);
            this.zza = str;
            return this;
        }

        public Builder setAbsoluteManifestFilePath(String str) {
            k26.e(str, "Manifest file path can not be empty");
            boolean z = false;
            if (this.zzb == null && this.zzc == null && (this.zza == null || this.zzd)) {
                z = true;
            }
            k26.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z);
            this.zza = str;
            this.zzd = true;
            return this;
        }

        public Builder setAssetFilePath(String str) {
            k26.e(str, "Model Source file path can not be empty");
            boolean z = false;
            if (this.zza == null && this.zzc == null && !this.zzd) {
                z = true;
            }
            k26.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z);
            this.zzb = str;
            return this;
        }

        public Builder setAssetManifestFilePath(String str) {
            k26.e(str, "Manifest file path can not be empty");
            boolean z = false;
            if (this.zza == null && this.zzc == null && (this.zzb == null || this.zzd)) {
                z = true;
            }
            k26.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z);
            this.zzb = str;
            this.zzd = true;
            return this;
        }

        public Builder setUri(Uri uri) {
            boolean z = false;
            if (this.zza == null && this.zzb == null) {
                z = true;
            }
            k26.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z);
            this.zzc = uri;
            return this;
        }
    }

    public /* synthetic */ LocalModel(String str, String str2, Uri uri, boolean z, zzc zzcVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = uri;
        this.zzd = z;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalModel)) {
            return false;
        }
        LocalModel localModel = (LocalModel) obj;
        return ga5.a(this.zza, localModel.zza) && ga5.a(this.zzb, localModel.zzb) && ga5.a(this.zzc, localModel.zzc) && this.zzd == localModel.zzd;
    }

    public String getAbsoluteFilePath() {
        return this.zza;
    }

    public String getAssetFilePath() {
        return this.zzb;
    }

    public Uri getUri() {
        return this.zzc;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, Boolean.valueOf(this.zzd)});
    }

    public boolean isManifestFile() {
        return this.zzd;
    }

    public String toString() {
        j45 j45Var = new j45(getClass().getSimpleName());
        j45Var.b(this.zza, "absoluteFilePath");
        j45Var.b(this.zzb, "assetFilePath");
        j45Var.b(this.zzc, "uri");
        String strValueOf = String.valueOf(this.zzd);
        o36 o36Var = new o36();
        ((z75) j45Var.U).T = o36Var;
        j45Var.U = o36Var;
        o36Var.S = strValueOf;
        o36Var.R = "isManifestFile";
        return j45Var.toString();
    }
}
