package com.google.mlkit.nl.translate.internal;

import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.mlkit_translate.zzas;
import com.google.android.gms.internal.mlkit_translate.zzat;
import com.google.android.gms.internal.mlkit_translate.zzop;
import com.google.android.gms.internal.mlkit_translate.zzov;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.ModelInfo;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.nl.translate.TranslateRemoteModel;
import defpackage.cd2;
import defpackage.ci1;
import defpackage.g94;
import defpackage.i94;
import defpackage.k26;
import defpackage.q86;
import defpackage.yf3;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzh {
    private static final ci1 zza = new ci1("TranslateDLManager");
    private final Context zzb;
    private final RemoteModelFileManager zzc;
    private final TranslateRemoteModel zzd;
    private final zzs zze;
    private final zzt zzf;
    private final DownloadManager zzg;
    private final ModelFileHelper zzh;
    private final SharedPrefManager zzi;
    private final SharedPreferences zzj;
    private i94 zzk;
    private List zzl;
    private DownloadConditions zzm;
    private BroadcastReceiver zzn;

    public zzh(Context context, RemoteModelFileManager remoteModelFileManager, TranslateRemoteModel translateRemoteModel, zzae zzaeVar, zzs zzsVar, zzt zztVar, DownloadManager downloadManager, ModelFileHelper modelFileHelper, SharedPrefManager sharedPrefManager, zzb zzbVar) {
        this.zzb = context;
        this.zzc = remoteModelFileManager;
        this.zzd = translateRemoteModel;
        this.zze = zzsVar;
        this.zzf = zztVar;
        if (downloadManager == null) {
            zza.a("Download manager service is not available in the service.");
        }
        this.zzg = downloadManager;
        this.zzh = modelFileHelper;
        this.zzi = sharedPrefManager;
        this.zzj = context.getSharedPreferences("com.google.mlkit.translate.download_manager", 0);
        this.zzk = new i94();
    }

    private final int zzk() {
        List list = this.zzl;
        if (list != null && !list.isEmpty()) {
            List list2 = this.zzl;
            k26.h(list2);
            String string = this.zzj.getString("last_uri_for_".concat(String.valueOf(((ModelInfo) list2.get(0)).getModelHash())), null);
            if (string != null) {
                int i = 0;
                while (i < list2.size()) {
                    int i2 = i + 1;
                    if (string.equals(((ModelInfo) list2.get(i)).getModelUri().toString())) {
                        return i2;
                    }
                    i = i2;
                }
                zza.b("TranslateDLManager", "Stored LAST_URI_ATTEMPTED was not found in ModelInfo");
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x0130  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00c0, please report this as an issue */
    private final g94 zzl() {
        DownloadManager.Request request;
        Integer numZzc;
        DownloadManager downloadManager;
        k26.k(this.zzm != null);
        int iZzk = zzk();
        List list = this.zzl;
        if (list == null || iZzk >= list.size()) {
            return q86.e(com.google.android.gms.internal.mlkit_translate.zze.zzb());
        }
        ModelInfo modelInfo = (ModelInfo) this.zzl.get(iZzk);
        try {
            k26.k(this.zzm != null);
            DownloadConditions downloadConditions = this.zzm;
            k26.h(downloadConditions);
            String strZze = zze();
            if (strZze == null || !strZze.equals(modelInfo.getModelHash()) || zzc() == null) {
                ci1 ci1Var = zza;
                ci1Var.a("Need to download a new model.");
                boolean zZzi = zzi(this.zzd, modelInfo.getModelHash());
                zzh();
                request = new DownloadManager.Request(modelInfo.getModelUri());
                if (!zzj() || zZzi) {
                    request.setRequiresCharging(downloadConditions.isChargingRequired());
                    if (downloadConditions.isWifiRequired()) {
                        request.setAllowedNetworkTypes(2);
                    }
                    request.addRequestHeader("User-Agent", "TRANSLATE_OPM5_TEST_1");
                } else {
                    ci1Var.a("Remote model hash is simliar to local model. Skipping download.");
                }
                if (request != null && zzd() == null) {
                    return q86.e(com.google.android.gms.internal.mlkit_translate.zze.zzb());
                }
                if (request != null) {
                    k26.b(MLTaskExecutor.getInstance().getHandler());
                    downloadManager = this.zzg;
                    if (downloadManager == null) {
                        this.zze.zzj();
                    } else {
                        long jEnqueue = downloadManager.enqueue(request);
                        zza.a("Schedule a new downloading task: " + jEnqueue);
                        this.zzi.setDownloadingModelInfo(jEnqueue, modelInfo);
                        this.zzj.edit().putString("last_uri_for_".concat(String.valueOf(modelInfo.getModelHash())), modelInfo.getModelUri().toString()).commit();
                    }
                }
                numZzc = zzc();
                if (numZzc != null || (numZzc.intValue() != 4 && numZzc.intValue() != 1 && numZzc.intValue() != 2)) {
                    MLTaskExecutor.getInstance().getHandler().post(new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zzd
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zzg();
                        }
                    });
                } else if (this.zzn == null) {
                    zzf zzfVar = new zzf(this, this);
                    this.zzn = zzfVar;
                    yf3.f(this.zzb, zzfVar, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), null, 2);
                }
                return this.zzk.a;
            }
            zza.a("New model is already in downloading, do nothing.");
            request = null;
            if (request != null) {
            }
            if (request != null) {
                k26.b(MLTaskExecutor.getInstance().getHandler());
                downloadManager = this.zzg;
                if (downloadManager == null) {
                    this.zze.zzj();
                } else {
                    long jEnqueue2 = downloadManager.enqueue(request);
                    zza.a("Schedule a new downloading task: " + jEnqueue2);
                    this.zzi.setDownloadingModelInfo(jEnqueue2, modelInfo);
                    this.zzj.edit().putString("last_uri_for_".concat(String.valueOf(modelInfo.getModelHash())), modelInfo.getModelUri().toString()).commit();
                }
            }
            numZzc = zzc();
            if (numZzc != null) {
                MLTaskExecutor.getInstance().getHandler().post(new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zzd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzg();
                    }
                });
            } else {
                MLTaskExecutor.getInstance().getHandler().post(new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zzd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzg();
                    }
                });
            }
            return this.zzk.a;
        } catch (MlKitException e) {
            return q86.d(e);
        }
    }

    public final g94 zza(DownloadConditions downloadConditions) {
        try {
            List listZza = this.zzf.zza(this.zzb, this.zzd);
            ModelInfo modelInfo = (ModelInfo) listZza.get(0);
            boolean zZzj = zzj();
            if (!zZzj) {
                this.zzi.clearLatestModelHash(this.zzd);
            }
            boolean zZzi = zzi(this.zzd, modelInfo.getModelHash());
            if (zZzj && !zZzi) {
                listZza = null;
            }
            this.zzl = listZza;
            if (listZza == null || listZza.isEmpty()) {
                zza.a("No model updates for model: ".concat(String.valueOf(zzac.zzb(this.zzd.getLanguage()))));
                return q86.e(com.google.android.gms.internal.mlkit_translate.zze.zzb());
            }
            this.zzk = new i94();
            this.zzm = downloadConditions;
            return zzl();
        } catch (MlKitException e) {
            return q86.d(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x013b A[EDGE_INSN: B:146:0x013b->B:51:0x013b BREAK  A[LOOP:1: B:49:0x0135->B:147:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:16:0x006f, B:18:0x007e, B:29:0x00a4, B:30:0x00ab, B:32:0x00bc, B:33:0x00c3, B:34:0x00ea, B:64:0x015e, B:66:0x0167, B:68:0x0172, B:70:0x0175, B:72:0x017d, B:74:0x0183, B:76:0x0186, B:78:0x0197, B:79:0x019a, B:80:0x01a1, B:83:0x01a4, B:85:0x01aa, B:89:0x01d3, B:90:0x01da, B:91:0x01db, B:92:0x01e2, B:93:0x01e3, B:94:0x01ea, B:95:0x01eb, B:96:0x01f2, B:97:0x01f3, B:98:0x01fa, B:103:0x0203, B:102:0x0200, B:104:0x0204, B:106:0x0211, B:107:0x0214, B:108:0x021e, B:22:0x0088, B:25:0x008f, B:27:0x009a), top: B:130:0x006f, inners: #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:16:0x006f, B:18:0x007e, B:29:0x00a4, B:30:0x00ab, B:32:0x00bc, B:33:0x00c3, B:34:0x00ea, B:64:0x015e, B:66:0x0167, B:68:0x0172, B:70:0x0175, B:72:0x017d, B:74:0x0183, B:76:0x0186, B:78:0x0197, B:79:0x019a, B:80:0x01a1, B:83:0x01a4, B:85:0x01aa, B:89:0x01d3, B:90:0x01da, B:91:0x01db, B:92:0x01e2, B:93:0x01e3, B:94:0x01ea, B:95:0x01eb, B:96:0x01f2, B:97:0x01f3, B:98:0x01fa, B:103:0x0203, B:102:0x0200, B:104:0x0204, B:106:0x0211, B:107:0x0214, B:108:0x021e, B:22:0x0088, B:25:0x008f, B:27:0x009a), top: B:130:0x006f, inners: #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:16:0x006f, B:18:0x007e, B:29:0x00a4, B:30:0x00ab, B:32:0x00bc, B:33:0x00c3, B:34:0x00ea, B:64:0x015e, B:66:0x0167, B:68:0x0172, B:70:0x0175, B:72:0x017d, B:74:0x0183, B:76:0x0186, B:78:0x0197, B:79:0x019a, B:80:0x01a1, B:83:0x01a4, B:85:0x01aa, B:89:0x01d3, B:90:0x01da, B:91:0x01db, B:92:0x01e2, B:93:0x01e3, B:94:0x01ea, B:95:0x01eb, B:96:0x01f2, B:97:0x01f3, B:98:0x01fa, B:103:0x0203, B:102:0x0200, B:104:0x0204, B:106:0x0211, B:107:0x0214, B:108:0x021e, B:22:0x0088, B:25:0x008f, B:27:0x009a), top: B:130:0x006f, inners: #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:16:0x006f, B:18:0x007e, B:29:0x00a4, B:30:0x00ab, B:32:0x00bc, B:33:0x00c3, B:34:0x00ea, B:64:0x015e, B:66:0x0167, B:68:0x0172, B:70:0x0175, B:72:0x017d, B:74:0x0183, B:76:0x0186, B:78:0x0197, B:79:0x019a, B:80:0x01a1, B:83:0x01a4, B:85:0x01aa, B:89:0x01d3, B:90:0x01da, B:91:0x01db, B:92:0x01e2, B:93:0x01e3, B:94:0x01ea, B:95:0x01eb, B:96:0x01f2, B:97:0x01f3, B:98:0x01fa, B:103:0x0203, B:102:0x0200, B:104:0x0204, B:106:0x0211, B:107:0x0214, B:108:0x021e, B:22:0x0088, B:25:0x008f, B:27:0x009a), top: B:130:0x006f, inners: #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe A[Catch: all -> 0x0126, TryCatch #2 {all -> 0x0126, blocks: (B:35:0x00f8, B:37:0x00fe, B:40:0x0105, B:42:0x011c, B:44:0x0122, B:47:0x012a, B:51:0x013b, B:61:0x014d, B:60:0x014a, B:62:0x014e, B:63:0x015d, B:48:0x012f, B:49:0x0135, B:53:0x013f, B:57:0x0145), top: B:131:0x00f8, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x011c A[Catch: all -> 0x0126, TryCatch #2 {all -> 0x0126, blocks: (B:35:0x00f8, B:37:0x00fe, B:40:0x0105, B:42:0x011c, B:44:0x0122, B:47:0x012a, B:51:0x013b, B:61:0x014d, B:60:0x014a, B:62:0x014e, B:63:0x015d, B:48:0x012f, B:49:0x0135, B:53:0x013f, B:57:0x0145), top: B:131:0x00f8, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0122 A[Catch: all -> 0x0126, TryCatch #2 {all -> 0x0126, blocks: (B:35:0x00f8, B:37:0x00fe, B:40:0x0105, B:42:0x011c, B:44:0x0122, B:47:0x012a, B:51:0x013b, B:61:0x014d, B:60:0x014a, B:62:0x014e, B:63:0x015d, B:48:0x012f, B:49:0x0135, B:53:0x013f, B:57:0x0145), top: B:131:0x00f8, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x013f A[Catch: all -> 0x0143, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0143, blocks: (B:48:0x012f, B:49:0x0135, B:53:0x013f), top: B:128:0x012f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0167 A[Catch: all -> 0x0085, IOException -> 0x01a2, TryCatch #4 {IOException -> 0x01a2, blocks: (B:34:0x00ea, B:64:0x015e, B:66:0x0167, B:68:0x0172, B:70:0x0175, B:72:0x017d, B:74:0x0183, B:76:0x0186, B:78:0x0197, B:79:0x019a, B:80:0x01a1, B:83:0x01a4, B:89:0x01d3, B:90:0x01da, B:91:0x01db, B:92:0x01e2, B:93:0x01e3, B:94:0x01ea, B:95:0x01eb, B:96:0x01f2, B:97:0x01f3, B:98:0x01fa, B:103:0x0203, B:102:0x0200), top: B:134:0x00ea, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01f3 A[Catch: all -> 0x0085, IOException -> 0x01a2, TryCatch #4 {IOException -> 0x01a2, blocks: (B:34:0x00ea, B:64:0x015e, B:66:0x0167, B:68:0x0172, B:70:0x0175, B:72:0x017d, B:74:0x0183, B:76:0x0186, B:78:0x0197, B:79:0x019a, B:80:0x01a1, B:83:0x01a4, B:89:0x01d3, B:90:0x01da, B:91:0x01db, B:92:0x01e2, B:93:0x01e3, B:94:0x01ea, B:95:0x01eb, B:96:0x01f2, B:97:0x01f3, B:98:0x01fa, B:103:0x0203, B:102:0x0200), top: B:134:0x00ea, outer: #1 }] */
    public final File zzb() throws MlKitException {
        Cursor cursorQuery;
        int columnIndex;
        ParcelFileDescriptor parcelFileDescriptorOpenDownloadedFile;
        File fileMoveModelToPrivateFolder;
        final String str;
        File fileZza;
        ZipInputStream zipInputStream;
        ZipEntry nextEntry;
        File[] fileArrListFiles;
        String name;
        File file;
        File parentFile;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        int i;
        k26.b(MLTaskExecutor.getInstance().getHandler());
        Long lZzd = zzd();
        String strZze = zze();
        File file2 = null;
        if (lZzd == null || strZze == null) {
            zza.a("No new model is downloading.");
            zzh();
            return null;
        }
        Integer numZzc = zzc();
        if (numZzc == null) {
            zzh();
            this.zzk.a(new MlKitException("No download", 13));
            return null;
        }
        ci1 ci1Var = zza;
        ci1Var.a("Download Status code: ".concat(numZzc.toString()));
        int i2 = 0;
        if (numZzc.intValue() != 8) {
            if (numZzc.intValue() == 16) {
                DownloadManager downloadManager = this.zzg;
                if (downloadManager != null && (cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(lZzd.longValue()))) != null && cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("reason")) != -1) {
                    i2 = cursorQuery.getInt(columnIndex);
                }
                this.zze.zzb(this.zzd, true, i2);
                zzh();
                i94 i94Var = this.zzk;
                Locale locale = Locale.US;
                i94Var.a(new MlKitException(cd2.l(i2, "Downloading error "), 13));
            }
            return null;
        }
        BroadcastReceiver broadcastReceiver = this.zzn;
        if (broadcastReceiver != null) {
            this.zzb.unregisterReceiver(broadcastReceiver);
            this.zzn = null;
        }
        ci1Var.a("Model downloaded successfully");
        this.zze.zza(this.zzd, zzop.NO_ERROR, true, ModelType.TRANSLATE, zzov.SUCCEEDED);
        try {
            k26.b(MLTaskExecutor.getInstance().getHandler());
            if (this.zzg != null) {
                Long lZzd2 = zzd();
                if (lZzd2 != null) {
                    try {
                        parcelFileDescriptorOpenDownloadedFile = this.zzg.openDownloadedFile(lZzd2.longValue());
                    } catch (FileNotFoundException unused) {
                        zza.b("TranslateDLManager", "Downloaded file is not found");
                        parcelFileDescriptorOpenDownloadedFile = null;
                    }
                }
                if (parcelFileDescriptorOpenDownloadedFile == null) {
                    this.zze.zzu();
                } else {
                    zza.a("moving downloaded model from external storage to private folder.");
                    fileMoveModelToPrivateFolder = this.zzc.moveModelToPrivateFolder(parcelFileDescriptorOpenDownloadedFile, strZze, this.zzd);
                    if (fileMoveModelToPrivateFolder == null) {
                        this.zze.zzt();
                    } else {
                        k26.b(MLTaskExecutor.getInstance().getHandler());
                        String strZzb = zzac.zzb(this.zzd.getLanguage());
                        File modelDirUnsafe = this.zzc.getModelDirUnsafe(false);
                        str = String.format("dict.%1$s_%2$s", strZzb, "25");
                        try {
                            fileZza = zzat.zza();
                            zipInputStream = new ZipInputStream(new FileInputStream(fileMoveModelToPrivateFolder));
                            while (true) {
                                try {
                                    nextEntry = zipInputStream.getNextEntry();
                                    if (nextEntry != null) {
                                        zipInputStream.close();
                                        if (fileMoveModelToPrivateFolder.delete()) {
                                            throw new IOException("Zip file could not be deleted.");
                                        }
                                        fileArrListFiles = fileZza.listFiles(new FilenameFilter() { // from class: com.google.mlkit.nl.translate.internal.zza
                                            @Override // java.io.FilenameFilter
                                            public final boolean accept(File file3, String str2) {
                                                return str2.equals(str);
                                            }
                                        });
                                        if (fileArrListFiles != null || fileArrListFiles.length != 1) {
                                            throw new IOException("Unexpected behavior for inZipFolder inside the zip archive.");
                                        }
                                        File file3 = fileArrListFiles[0];
                                        File[] fileArrListFiles2 = file3.listFiles();
                                        if (fileArrListFiles2 == null) {
                                            throw new IOException("Failed to list zip content files.");
                                        }
                                        if (!zzc.zzc(modelDirUnsafe, false)) {
                                            throw new IOException("Unable to delete existing models");
                                        }
                                        int length = fileArrListFiles2.length;
                                        while (i2 < length) {
                                            File file4 = fileArrListFiles2[i2];
                                            if (!file4.renameTo(new File(modelDirUnsafe, file4.getName()))) {
                                                throw new IOException("Zip content file could not be moved.");
                                            }
                                            i2++;
                                        }
                                        if (!file3.delete()) {
                                            throw new IOException("Unzipped folder could not be deleted.");
                                        }
                                        zza.a("Moved the downloaded model to private folder successfully: ".concat(fileMoveModelToPrivateFolder.toString()));
                                        this.zzi.setLatestModelHash(this.zzd, strZze);
                                        file2 = modelDirUnsafe;
                                        break;
                                    }
                                    if (nextEntry.isDirectory()) {
                                        name = nextEntry.getName();
                                        file = new File(fileZza, name);
                                        if (file.getCanonicalPath().startsWith(fileZza.getCanonicalPath())) {
                                            throw new ZipException("Illegal name: ".concat(String.valueOf(name)));
                                        }
                                        parentFile = file.getParentFile();
                                        if (parentFile != null) {
                                            zzc.zza(parentFile);
                                        }
                                        fileOutputStream = new FileOutputStream(file);
                                        try {
                                            int i3 = zzas.zza;
                                            bArr = new byte[8192];
                                            while (true) {
                                                i = zipInputStream.read(bArr);
                                                if (i == -1) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i);
                                            }
                                            fileOutputStream.close();
                                        } catch (Throwable th) {
                                            try {
                                                fileOutputStream.close();
                                                throw th;
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                                throw th;
                                            }
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        zipInputStream.close();
                                        throw th3;
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                        throw th3;
                                    }
                                }
                            }
                        } catch (IOException e) {
                            ci1 ci1Var2 = zza;
                            if (Log.isLoggable(ci1Var2.a, 3)) {
                                ci1Var2.e("Could not unzip translate model file");
                            }
                            this.zze.zzv();
                            throw new MlKitException("Could not unzip translate model file", 13, e);
                        }
                    }
                }
                zzh();
                this.zze.zzn();
                this.zzk.b(com.google.android.gms.internal.mlkit_translate.zze.zzc(lZzd));
                return file2;
            }
            this.zze.zzj();
            parcelFileDescriptorOpenDownloadedFile = null;
            if (parcelFileDescriptorOpenDownloadedFile == null) {
                this.zze.zzu();
            } else {
                zza.a("moving downloaded model from external storage to private folder.");
                fileMoveModelToPrivateFolder = this.zzc.moveModelToPrivateFolder(parcelFileDescriptorOpenDownloadedFile, strZze, this.zzd);
                if (fileMoveModelToPrivateFolder == null) {
                    this.zze.zzt();
                } else {
                    k26.b(MLTaskExecutor.getInstance().getHandler());
                    String strZzb2 = zzac.zzb(this.zzd.getLanguage());
                    File modelDirUnsafe2 = this.zzc.getModelDirUnsafe(false);
                    str = String.format("dict.%1$s_%2$s", strZzb2, "25");
                    fileZza = zzat.zza();
                    zipInputStream = new ZipInputStream(new FileInputStream(fileMoveModelToPrivateFolder));
                    while (true) {
                        nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry != null) {
                            zipInputStream.close();
                            if (fileMoveModelToPrivateFolder.delete()) {
                                throw new IOException("Zip file could not be deleted.");
                            }
                            fileArrListFiles = fileZza.listFiles(new FilenameFilter() { // from class: com.google.mlkit.nl.translate.internal.zza
                                @Override // java.io.FilenameFilter
                                public final boolean accept(File file5, String str2) {
                                    return str2.equals(str);
                                }
                            });
                            if (fileArrListFiles != null) {
                            }
                            throw new IOException("Unexpected behavior for inZipFolder inside the zip archive.");
                        }
                        if (nextEntry.isDirectory()) {
                            name = nextEntry.getName();
                            file = new File(fileZza, name);
                            if (file.getCanonicalPath().startsWith(fileZza.getCanonicalPath())) {
                                throw new ZipException("Illegal name: ".concat(String.valueOf(name)));
                            }
                            parentFile = file.getParentFile();
                            if (parentFile != null) {
                                zzc.zza(parentFile);
                            }
                            fileOutputStream = new FileOutputStream(file);
                            int i4 = zzas.zza;
                            bArr = new byte[8192];
                            while (true) {
                                i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                zipInputStream.close();
                                throw th3;
                            }
                            fileOutputStream.close();
                        }
                    }
                }
            }
            zzh();
            this.zze.zzn();
            this.zzk.b(com.google.android.gms.internal.mlkit_translate.zze.zzc(lZzd));
            return file2;
        } catch (Throwable th5) {
            zzh();
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0071 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007a A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x008c A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006b, B:29:0x0071, B:30:0x0074, B:31:0x007a, B:32:0x0080, B:33:0x0086, B:34:0x008c, B:35:0x0092, B:36:0x0098, B:37:0x009e, B:38:0x00a4, B:39:0x00a9, B:41:0x00b0, B:43:0x00b7, B:45:0x00bd, B:47:0x00c5), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    public final Integer zzc() {
        Integer numValueOf;
        int i;
        if (this.zzg == null) {
            this.zze.zzj();
            return null;
        }
        Long lZzd = zzd();
        if (lZzd != null) {
            Cursor cursorQuery = this.zzg.query(new DownloadManager.Query().setFilterById(lZzd.longValue()));
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("status")));
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                        if (numValueOf.intValue() == 16) {
                            k26.h(cursorQuery);
                            i = cursorQuery.getInt(cursorQuery.getColumnIndex("reason"));
                            if (i < 100 || i > 599) {
                                switch (i) {
                                    case 1001:
                                        this.zze.zzf();
                                        break;
                                    case 1002:
                                        this.zze.zzl();
                                        break;
                                    case 1003:
                                    default:
                                        this.zze.zzm();
                                        break;
                                    case 1004:
                                        this.zze.zzg();
                                        break;
                                    case 1005:
                                        this.zze.zzk();
                                        break;
                                    case 1006:
                                        this.zze.zzi();
                                        break;
                                    case 1007:
                                        this.zze.zzd();
                                        break;
                                    case 1008:
                                        this.zze.zzc();
                                        break;
                                    case 1009:
                                        this.zze.zze();
                                        break;
                                }
                            } else {
                                this.zze.zzh(i);
                            }
                        }
                        Integer num = (numValueOf.intValue() != 2 || numValueOf.intValue() == 4 || numValueOf.intValue() == 1 || numValueOf.intValue() == 8 || numValueOf.intValue() == 16) ? numValueOf : null;
                        cursorQuery.close();
                        return num;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                numValueOf = null;
                if (numValueOf == null) {
                    if (numValueOf.intValue() == 16) {
                        k26.h(cursorQuery);
                        i = cursorQuery.getInt(cursorQuery.getColumnIndex("reason"));
                        if (i < 100) {
                            switch (i) {
                                case 1001:
                                    this.zze.zzf();
                                    break;
                                case 1002:
                                    this.zze.zzl();
                                    break;
                                case 1003:
                                default:
                                    this.zze.zzm();
                                    break;
                                case 1004:
                                    this.zze.zzg();
                                    break;
                                case 1005:
                                    this.zze.zzk();
                                    break;
                                case 1006:
                                    this.zze.zzi();
                                    break;
                                case 1007:
                                    this.zze.zzd();
                                    break;
                                case 1008:
                                    this.zze.zzc();
                                    break;
                                case 1009:
                                    this.zze.zze();
                                    break;
                            }
                        } else {
                            switch (i) {
                                case 1001:
                                    this.zze.zzf();
                                    break;
                                case 1002:
                                    this.zze.zzl();
                                    break;
                                case 1003:
                                default:
                                    this.zze.zzm();
                                    break;
                                case 1004:
                                    this.zze.zzg();
                                    break;
                                case 1005:
                                    this.zze.zzk();
                                    break;
                                case 1006:
                                    this.zze.zzi();
                                    break;
                                case 1007:
                                    this.zze.zzd();
                                    break;
                                case 1008:
                                    this.zze.zzc();
                                    break;
                                case 1009:
                                    this.zze.zze();
                                    break;
                            }
                        }
                    }
                    if (numValueOf.intValue() != 2) {
                    }
                    cursorQuery.close();
                    return num;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return null;
    }

    public final Long zzd() {
        return this.zzi.getDownloadingModelId(this.zzd);
    }

    public final String zze() {
        return this.zzi.getDownloadingModelHash(this.zzd);
    }

    public final void zzf() throws MlKitException {
        zzh();
        this.zzi.clearLatestModelHash(this.zzd);
        String strZzb = zzac.zzb(this.zzd.getLanguage());
        File modelDirUnsafe = this.zzc.getModelDirUnsafe(false);
        String[] strArrZzd = zzac.zzd(strZzb);
        zzae.zzg(modelDirUnsafe, strArrZzd[0], strArrZzd[1]);
        zzae.zzg(modelDirUnsafe, strArrZzd[1], strArrZzd[0]);
        com.google.android.gms.internal.mlkit_translate.zzq zzqVar = new com.google.android.gms.internal.mlkit_translate.zzq();
        com.google.android.gms.internal.mlkit_translate.zzt zztVarZza = zzac.zza(strZzb);
        int size = zztVarZza.size();
        for (int i = 0; i < size; i++) {
            String str = (String) zztVarZza.get(i);
            File file = new File(modelDirUnsafe, str);
            if (file.exists() && !file.delete()) {
                zzqVar.zzc(str);
            }
        }
        com.google.android.gms.internal.mlkit_translate.zzt zztVarZzd = zzqVar.zzd();
        if (!zztVarZzd.isEmpty()) {
            throw new MlKitException("Couldn't delete model files ".concat(String.valueOf(TextUtils.join(", ", zztVarZzd))), 13);
        }
        this.zzk.c(new MlKitException("Download canceled", 1));
    }

    public final void zzg() {
        List list;
        Integer numZzc = zzc();
        if (numZzc != null) {
            try {
                if (numZzc.intValue() == 16 && (list = this.zzl) != null && list.size() > zzk()) {
                    this.zzi.clearDownloadingModelInfo(this.zzd);
                    zzl();
                    return;
                }
            } catch (MlKitException e) {
                this.zzk.a(e);
                return;
            }
        }
        zzb();
    }

    @SuppressLint({"ApplySharedPref"})
    public final void zzh() throws MlKitException {
        k26.b(MLTaskExecutor.getInstance().getHandler());
        if (this.zzg == null) {
            this.zze.zzj();
            return;
        }
        Long lZzd = zzd();
        if (lZzd == null) {
            return;
        }
        zza.a("Cancel or remove existing downloading task: ".concat(lZzd.toString()));
        if (this.zzg.remove(lZzd.longValue()) > 0 || zzc() == null) {
            this.zzh.deleteTempFilesInPrivateFolder(TranslateRemoteModel.zza(zzac.zzb(this.zzd.getLanguage())), this.zzd.getModelType());
            this.zzi.clearDownloadingModelInfo(this.zzd);
            List list = this.zzl;
            if (list == null || list.isEmpty()) {
                return;
            }
            this.zzj.edit().remove("last_uri_for_".concat(String.valueOf(((ModelInfo) this.zzl.get(0)).getModelHash()))).commit();
        }
    }

    public final boolean zzi(RemoteModel remoteModel, String str) {
        return !str.equals(this.zzi.getLatestModelHash(remoteModel));
    }

    public final boolean zzj() {
        String strZzb = zzac.zzb(this.zzd.getLanguage());
        File modelDirUnsafe = this.zzc.getModelDirUnsafe(false);
        com.google.android.gms.internal.mlkit_translate.zzt zztVarZza = zzac.zza(strZzb);
        int size = zztVarZza.size();
        int i = 0;
        while (i < size) {
            boolean zExists = new File(modelDirUnsafe, (String) zztVarZza.get(i)).exists();
            i++;
            if (!zExists) {
                return false;
            }
        }
        return true;
    }
}
