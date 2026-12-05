package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.util.Log;
import defpackage.ah2;
import defpackage.b96;
import defpackage.cf0;
import defpackage.gj0;
import defpackage.me0;
import defpackage.nt0;
import defpackage.sw1;
import defpackage.tw1;
import defpackage.ze0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzwd {
    private static final Object zza;
    private final Context zzb;

    static {
        b96 b96VarA = me0.a(zzwd.class);
        b96VarA.a(new nt0(1, 0, Context.class));
        b96VarA.e = new cf0() { // from class: com.google.android.gms.internal.mlkit_translate.zzwc
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new zzwd((Context) ze0Var.a(Context.class));
            }
        };
        b96VarA.b();
        zza = new Object();
    }

    public zzwd(Context context) {
        this.zzb = context;
    }

    private final File zzc() {
        File fileC = gj0.c(this.zzb);
        if ((fileC == null || !fileC.isDirectory()) && (fileC = this.zzb.getFilesDir()) != null && !fileC.isDirectory()) {
            try {
                if (!fileC.mkdirs()) {
                    fileC.toString();
                }
            } catch (SecurityException unused) {
                "mkdirs threw an exception: ".concat(fileC.toString());
            }
        }
        return new File(fileC, "com.google.mlkit.RemoteConfig");
    }

    public final zzvq zza(zzud zzudVar) {
        zzvq zzvqVar;
        synchronized (zza) {
            File fileZzc = zzc();
            zzvqVar = null;
            try {
                String str = new String(new ah2(fileZzc).P(), Charset.forName("UTF-8"));
                try {
                    tw1 tw1Var = new tw1(str);
                    try {
                        zzvqVar = new zzvq(tw1Var.i("configs_key"), new Date(tw1Var.j("fetch_time_key")), tw1Var.h("abt_experiments_key"));
                    } catch (sw1 e) {
                        zzudVar.zzc(zzsi.FILE_READ_RETURNED_INVALID_DATA);
                        Log.e("MLKitRemoteConfigSaver", "Error parsing remote config settings JSON object:\n".concat(tw1Var.toString()), e);
                    }
                } catch (sw1 e2) {
                    zzudVar.zzc(zzsi.FILE_READ_RETURNED_MALFORMED_DATA);
                    Log.e("MLKitRemoteConfigSaver", "Error parsing remote config settings JSON string:\n".concat(str), e2);
                }
            } catch (IOException unused) {
                if (!fileZzc.exists()) {
                    fileZzc.toString();
                    return null;
                }
                zzudVar.zzc(zzsi.FILE_READ_FAILED);
                fileZzc.toString();
                return null;
            }
        }
        return zzvqVar;
    }

    public final void zzb(zzvq zzvqVar, zzud zzudVar) {
        File fileZzc;
        String string = zzvqVar.toString();
        synchronized (zza) {
            try {
                try {
                    fileZzc = zzc();
                    try {
                        fileZzc.toString();
                        ah2 ah2Var = new ah2(fileZzc);
                        FileOutputStream fileOutputStreamW = ah2Var.W();
                        try {
                            PrintWriter printWriter = new PrintWriter(fileOutputStreamW);
                            printWriter.println(string);
                            printWriter.flush();
                            ah2Var.J(fileOutputStreamW);
                            fileZzc.toString();
                        } catch (Throwable th) {
                            ah2Var.I(fileOutputStreamW);
                            throw th;
                        }
                    } catch (IOException e) {
                        e = e;
                        zzudVar.zzc(zzsi.FILE_WRITE_FAILED);
                        Log.e("MLKitRemoteConfigSaver", "Error writing to remote config settings file ".concat(String.valueOf(fileZzc)), e);
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileZzc = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
