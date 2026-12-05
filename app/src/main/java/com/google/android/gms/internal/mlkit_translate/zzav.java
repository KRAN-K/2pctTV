package com.google.android.gms.internal.mlkit_translate;

import defpackage.cd2;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzav extends zzbh {
    private zzav() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzbh
    public final File zza() {
        File file = new File(zzh.JAVA_IO_TMPDIR.zza());
        String str = System.currentTimeMillis() + "-";
        for (int i = 0; i < 10000; i++) {
            File file2 = new File(file, str + i);
            if (file2.mkdir()) {
                return file2;
            }
        }
        throw new IllegalStateException(cd2.B("Failed to create directory within 10000 attempts (tried ", str, "0 to ", str, "9999)"));
    }

    public /* synthetic */ zzav(zzau zzauVar) {
        super(null);
    }
}
