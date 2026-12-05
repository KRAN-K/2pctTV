package com.google.android.gms.internal.mlkit_translate;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzbf extends zzbh {
    private zzbf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzbh
    public final File zza() {
        throw new IllegalStateException("Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().");
    }

    public /* synthetic */ zzbf(zzbe zzbeVar) {
        super(null);
    }
}
