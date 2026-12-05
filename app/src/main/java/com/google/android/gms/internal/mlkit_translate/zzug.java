package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.util.Log;
import defpackage.ah2;
import defpackage.b96;
import defpackage.cf0;
import defpackage.gj0;
import defpackage.me0;
import defpackage.nt0;
import defpackage.ze0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzug {
    private static final Object zza;
    private final Context zzb;

    static {
        b96 b96VarA = me0.a(zzug.class);
        b96VarA.a(new nt0(1, 0, Context.class));
        b96VarA.e = new cf0() { // from class: com.google.android.gms.internal.mlkit_translate.zzuf
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new zzug((Context) ze0Var.a(Context.class));
            }
        };
        b96VarA.b();
        zza = new Object();
    }

    public zzug(Context context) {
        this.zzb = context;
    }

    public final zzuh zza(zzud zzudVar) {
        zzuh zzuhVar;
        synchronized (zza) {
            try {
                File fileZzb = zzb(zzudVar);
                zzuhVar = null;
                try {
                    String str = new String(new ah2(fileZzb).P(), Charset.forName("UTF-8"));
                    try {
                        zzcb zzcbVarZzb = zzcg.zzb(str);
                        if (zzcbVarZzb instanceof zzce) {
                            zzce zzceVarZzb = zzcbVarZzb.zzb();
                            try {
                                zzuhVar = new zzuh(new zztw(zzceVarZzb.zzd("fid").zze()), zzceVarZzb.zzd("refreshToken").zze(), zzceVarZzb.zzd("temporaryToken").zze(), zzceVarZzb.zzd("temporaryTokenExpiryTimestamp").zzc());
                            } catch (ClassCastException | IllegalStateException | NullPointerException e) {
                                zzudVar.zzc(zzsi.FILE_READ_RETURNED_INVALID_DATA);
                                Log.e("MLKitInstallationIdSaver", "Error traversing installation info JSON object:\nraw json:\n" + str + "\nparsed json:\n" + zzceVarZzb.toString(), e);
                            }
                        } else {
                            Log.e("MLKitInstallationIdSaver", "Error parsing installation info JSON element:\n".concat(String.valueOf(zzcbVarZzb)));
                            zzudVar.zzc(zzsi.FILE_READ_RETURNED_MALFORMED_DATA);
                        }
                    } catch (zzci e2) {
                        Log.e("MLKitInstallationIdSaver", "Error parsing installation info JSON object:\n".concat(str), e2);
                        zzudVar.zzc(zzsi.FILE_READ_RETURNED_MALFORMED_DATA);
                    }
                } catch (IOException unused) {
                    if (!fileZzb.exists()) {
                        fileZzb.toString();
                        return null;
                    }
                    zzudVar.zzc(zzsi.FILE_READ_FAILED);
                    fileZzb.toString();
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzuhVar;
    }

    public final File zzb(zzud zzudVar) {
        File fileC = gj0.c(this.zzb);
        if ((fileC == null || !fileC.isDirectory()) && (fileC = this.zzb.getFilesDir()) != null && !fileC.isDirectory()) {
            try {
                if (!fileC.mkdirs()) {
                    fileC.toString();
                    zzudVar.zzd(zzsi.DIRECTORY_CREATION_FAILED);
                }
            } catch (SecurityException unused) {
                "mkdirs threw an exception: ".concat(fileC.toString());
                zzudVar.zzd(zzsi.DIRECTORY_CREATION_FAILED);
            }
        }
        return new File(fileC, "com.google.mlkit.InstallationId");
    }

    public final void zzc(zzuh zzuhVar, zzud zzudVar) {
        File fileZzb;
        String str = String.format("{\n \"fid\": \"%s\",\n \"refreshToken\": \"%s\",\n \"temporaryToken\": \"%s\",\n \"temporaryTokenExpiryTimestamp\": \"%d\"\n}\n", zzuhVar.zzb().zza(), zzuhVar.zzc(), zzuhVar.zzd(), Long.valueOf(zzuhVar.zza()));
        synchronized (zza) {
            try {
                try {
                    fileZzb = zzb(zzudVar);
                    try {
                        fileZzb.toString();
                        ah2 ah2Var = new ah2(fileZzb);
                        FileOutputStream fileOutputStreamW = ah2Var.W();
                        try {
                            PrintWriter printWriter = new PrintWriter(fileOutputStreamW);
                            printWriter.println(str);
                            printWriter.flush();
                            ah2Var.J(fileOutputStreamW);
                            fileZzb.toString();
                        } catch (Throwable th) {
                            ah2Var.I(fileOutputStreamW);
                            throw th;
                        }
                    } catch (IOException e) {
                        e = e;
                        zzudVar.zzc(zzsi.FILE_WRITE_FAILED);
                        Log.e("MLKitInstallationIdSaver", "Error writing to installation id file ".concat(String.valueOf(fileZzb)), e);
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileZzb = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
