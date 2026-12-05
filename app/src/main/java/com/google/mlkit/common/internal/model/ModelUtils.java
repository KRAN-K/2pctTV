package com.google.mlkit.common.internal.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import defpackage.bu5;
import defpackage.ci1;
import defpackage.k26;
import defpackage.nv5;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ModelUtils {
    private static final ci1 zza = new ci1("ModelUtils");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static abstract class AutoMLManifest {
        public abstract String getLabelsFile();

        public abstract String getModelFile();

        public abstract String getModelType();
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static abstract class ModelLoggingInfo {
        public static ModelLoggingInfo zza(long j, String str, boolean z) {
            if (str == null) {
                str = "";
            }
            return new AutoValue_ModelUtils_ModelLoggingInfo(j, str, z);
        }

        public abstract String getHash();

        public abstract long getSize();

        public abstract boolean isManifestModel();
    }

    private ModelUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098 A[Catch: all -> 0x00a1, IOException -> 0x00a3, TRY_ENTER, TryCatch #13 {IOException -> 0x00a3, all -> 0x00a1, blocks: (B:45:0x0098, B:51:0x00a7, B:52:0x00b2), top: B:98:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7 A[Catch: all -> 0x00a1, IOException -> 0x00a3, TryCatch #13 {IOException -> 0x00a3, all -> 0x00a1, blocks: (B:45:0x0098, B:51:0x00a7, B:52:0x00b2), top: B:98:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b2 A[Catch: all -> 0x00a1, IOException -> 0x00a3, TRY_LEAVE, TryCatch #13 {IOException -> 0x00a3, all -> 0x00a1, blocks: (B:45:0x0098, B:51:0x00a7, B:52:0x00b2), top: B:98:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb A[Catch: all -> 0x00c4, IOException -> 0x00c6, TryCatch #1 {all -> 0x00c4, blocks: (B:54:0x00bf, B:61:0x00cb, B:62:0x00ce, B:72:0x00e9), top: B:98:0x0096 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public static ModelLoggingInfo getModelLoggingInfo(Context context, LocalModel localModel) throws Throwable {
        long length;
        SharedPrefManager sharedPrefManager;
        String string;
        String strZzb;
        Throwable th;
        IOException e;
        InputStream inputStreamB;
        String strZzc;
        ModelLoggingInfo modelLoggingInfoZza;
        String assetFilePath = localModel.getAssetFilePath();
        String absoluteFilePath = localModel.getAbsoluteFilePath();
        Uri uri = localModel.getUri();
        ?? r5 = 0;
        if (assetFilePath == null) {
            if (absoluteFilePath != null) {
                if (!localModel.isManifestFile() || (absoluteFilePath = zzb(context, absoluteFilePath, false)) != null) {
                    length = new File(absoluteFilePath).length();
                }
            } else {
                if (uri == null) {
                    zza.b("ModelUtils", "Local model doesn't have any valid path.");
                    return null;
                }
                try {
                    AssetFileDescriptor assetFileDescriptorA = nv5.a(uri, context);
                    try {
                        length = assetFileDescriptorA.getLength();
                        assetFileDescriptorA.close();
                    } catch (Throwable th2) {
                        if (assetFileDescriptorA != null) {
                            try {
                                assetFileDescriptorA.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (IOException e2) {
                    zza.c("ModelUtils", "Failed to open model file", e2);
                    return null;
                }
            }
            sharedPrefManager = (SharedPrefManager) MlKitContext.getInstance().get(SharedPrefManager.class);
            if (assetFilePath != null) {
                string = assetFilePath;
            } else if (absoluteFilePath != null) {
                string = absoluteFilePath;
            } else {
                k26.h(uri);
                string = uri.toString();
            }
            strZzb = sharedPrefManager.zzb(string, length);
            if (strZzb != null) {
                return ModelLoggingInfo.zza(length, strZzb, localModel.isManifestFile());
            }
            if (assetFilePath != null) {
                inputStreamB = context.getAssets().open(assetFilePath);
            } else if (absoluteFilePath != null) {
                inputStreamB = new FileInputStream(new File(absoluteFilePath));
            } else {
                k26.h(uri);
                String[] strArr = nv5.a;
                inputStreamB = nv5.b(context, uri, bu5.c);
            }
            if (inputStreamB != null) {
                strZzc = zzc(inputStreamB);
            } else {
                strZzc = null;
            }
            if (strZzc != null) {
                sharedPrefManager.zzc(string, length, strZzc);
            }
            modelLoggingInfoZza = ModelLoggingInfo.zza(length, strZzc, localModel.isManifestFile());
            if (inputStreamB != null) {
                inputStreamB.close();
                return modelLoggingInfoZza;
            }
            return modelLoggingInfoZza;
        }
        if (!localModel.isManifestFile() || (assetFilePath = zzb(context, assetFilePath, true)) != null) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(assetFilePath);
                try {
                    length = assetFileDescriptorOpenFd.getLength();
                    assetFileDescriptorOpenFd.close();
                    sharedPrefManager = (SharedPrefManager) MlKitContext.getInstance().get(SharedPrefManager.class);
                    if (assetFilePath != null) {
                        string = assetFilePath;
                    } else if (absoluteFilePath != null) {
                        string = absoluteFilePath;
                    } else {
                        k26.h(uri);
                        string = uri.toString();
                    }
                    strZzb = sharedPrefManager.zzb(string, length);
                    if (strZzb != null) {
                        return ModelLoggingInfo.zza(length, strZzb, localModel.isManifestFile());
                    }
                    try {
                        try {
                            if (assetFilePath != null) {
                                inputStreamB = context.getAssets().open(assetFilePath);
                            } else if (absoluteFilePath != null) {
                                inputStreamB = new FileInputStream(new File(absoluteFilePath));
                            } else {
                                k26.h(uri);
                                String[] strArr2 = nv5.a;
                                inputStreamB = nv5.b(context, uri, bu5.c);
                            }
                            if (inputStreamB != null) {
                                try {
                                    strZzc = zzc(inputStreamB);
                                } catch (IOException e3) {
                                    e = e3;
                                    zza.c("ModelUtils", "Failed to open model file", e);
                                    if (inputStreamB != null) {
                                        try {
                                            inputStreamB.close();
                                        } catch (IOException e4) {
                                            zza.c("ModelUtils", "Failed to close model file", e4);
                                        }
                                    }
                                    return null;
                                }
                            } else {
                                strZzc = null;
                            }
                            if (strZzc != null) {
                                sharedPrefManager.zzc(string, length, strZzc);
                            }
                            modelLoggingInfoZza = ModelLoggingInfo.zza(length, strZzc, localModel.isManifestFile());
                            if (inputStreamB != null) {
                                try {
                                    inputStreamB.close();
                                    return modelLoggingInfoZza;
                                } catch (IOException e5) {
                                    zza.c("ModelUtils", "Failed to close model file", e5);
                                }
                            }
                            return modelLoggingInfoZza;
                        } catch (Throwable th4) {
                            th = th4;
                            r5 = context;
                            if (r5 != 0) {
                                try {
                                    r5.close();
                                } catch (IOException e6) {
                                    zza.c("ModelUtils", "Failed to close model file", e6);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        inputStreamB = null;
                    } catch (Throwable th5) {
                        th = th5;
                        if (r5 != 0) {
                            r5.close();
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                    }
                    throw th6;
                }
            } catch (IOException e8) {
                zza.c("ModelUtils", "Failed to open model file", e8);
                return null;
            }
        }
        return null;
    }

    public static String getSHA256(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String strZzc = zzc(fileInputStream);
                fileInputStream.close();
                return strZzc;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            zza.b("ModelUtils", "Failed to create FileInputStream for model: ".concat(e.toString()));
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (new java.io.File(r6).exists() == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.mlkit.common.internal.model.ModelUtils.AutoMLManifest parseManifestFile(java.lang.String r6, boolean r7, android.content.Context r8) {
        /*
            java.lang.String r0 = "Json string from the manifest file: "
            java.lang.String r1 = java.lang.String.valueOf(r6)
            ci1 r2 = com.google.mlkit.common.internal.model.ModelUtils.zza
            java.lang.String r3 = "Manifest file path: "
            java.lang.String r1 = r3.concat(r1)
            r2.a(r1)
            r1 = 0
            java.lang.String r3 = "ModelUtils"
            if (r7 == 0) goto L24
            android.content.res.AssetManager r4 = r8.getAssets()     // Catch: java.io.IOException -> L2f
            java.io.InputStream r4 = r4.open(r6)     // Catch: java.io.IOException -> L2f
            if (r4 == 0) goto L37
            r4.close()     // Catch: java.io.IOException -> L2f
            goto L37
        L24:
            java.io.File r4 = new java.io.File
            r4.<init>(r6)
            boolean r4 = r4.exists()
            if (r4 != 0) goto L37
        L2f:
            ci1 r6 = com.google.mlkit.common.internal.model.ModelUtils.zza
            java.lang.String r7 = "Manifest file does not exist."
            r6.b(r3, r7)
            return r1
        L37:
            boolean r4 = r6.isEmpty()     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            r5 = 0
            if (r4 == 0) goto L45
            byte[] r6 = new byte[r5]     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            goto L68
        L41:
            r6 = move-exception
            goto L9f
        L43:
            r6 = move-exception
            goto L9f
        L45:
            if (r7 == 0) goto L50
            android.content.res.AssetManager r7 = r8.getAssets()     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            java.io.InputStream r6 = r7.open(r6)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            goto L5b
        L50:
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            java.io.File r8 = new java.io.File     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            r8.<init>(r6)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            r7.<init>(r8)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            r6 = r7
        L5b:
            int r7 = r6.available()     // Catch: java.lang.Throwable -> L93
            byte[] r8 = new byte[r7]     // Catch: java.lang.Throwable -> L93
            r6.read(r8, r5, r7)     // Catch: java.lang.Throwable -> L93
            r6.close()     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            r6 = r8
        L68:
            java.lang.String r7 = new java.lang.String     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            java.lang.String r8 = "UTF-8"
            r7.<init>(r6, r8)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            java.lang.String r6 = r0.concat(r7)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            r2.a(r6)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            tw1 r6 = new tw1     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            r6.<init>(r7)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            java.lang.String r7 = "modelType"
            java.lang.String r7 = r6.k(r7)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            java.lang.String r8 = "modelFile"
            java.lang.String r8 = r6.k(r8)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            java.lang.String r0 = "labelsFile"
            java.lang.String r6 = r6.k(r0)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            com.google.mlkit.common.internal.model.AutoValue_ModelUtils_AutoMLManifest r0 = new com.google.mlkit.common.internal.model.AutoValue_ModelUtils_AutoMLManifest     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            r0.<init>(r7, r8, r6)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
            return r0
        L93:
            r7 = move-exception
            if (r6 == 0) goto L9e
            r6.close()     // Catch: java.lang.Throwable -> L9a
            goto L9e
        L9a:
            r6 = move-exception
            r7.addSuppressed(r6)     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
        L9e:
            throw r7     // Catch: java.io.IOException -> L41 defpackage.sw1 -> L43
        L9f:
            ci1 r7 = com.google.mlkit.common.internal.model.ModelUtils.zza
            java.lang.String r8 = "Error parsing the manifest file."
            r7.c(r3, r8, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.internal.model.ModelUtils.parseManifestFile(java.lang.String, boolean, android.content.Context):com.google.mlkit.common.internal.model.ModelUtils$AutoMLManifest");
    }

    public static boolean zza(File file, String str) {
        String sha256 = getSHA256(file);
        zza.a("Calculated hash value is: ".concat(String.valueOf(sha256)));
        return str.equals(sha256);
    }

    private static String zzb(Context context, String str, boolean z) {
        AutoMLManifest manifestFile = parseManifestFile(str, z, context);
        if (manifestFile != null) {
            return new File(new File(str).getParent(), manifestFile.getModelFile()).toString();
        }
        zza.b("ModelUtils", "Failed to parse manifest file.");
        return null;
    }

    private static String zzc(InputStream inputStream) {
        int i;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[1048576];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (IOException unused) {
            zza.b("ModelUtils", "Failed to read model file");
            return null;
        } catch (NoSuchAlgorithmException unused2) {
            zza.b("ModelUtils", "Do not have SHA-256 algorithm");
            return null;
        }
    }
}
