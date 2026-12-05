package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import defpackage.cv;
import defpackage.di1;
import defpackage.f34;
import defpackage.fc;
import defpackage.g91;
import defpackage.g94;
import defpackage.gi1;
import defpackage.h94;
import defpackage.iv2;
import defpackage.j94;
import defpackage.k26;
import defpackage.kb5;
import defpackage.kd5;
import defpackage.km2;
import defpackage.l01;
import defpackage.mm2;
import defpackage.n01;
import defpackage.n95;
import defpackage.ne1;
import defpackage.p06;
import defpackage.ph5;
import defpackage.pi6;
import defpackage.q86;
import defpackage.qu2;
import defpackage.rc;
import defpackage.tc5;
import defpackage.ve5;
import defpackage.wd5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class OptionalModuleUtils {
    public static final String BARCODE = "barcode";
    public static final String BARCODE_MODULE_ID = "com.google.android.gms.vision.barcode";
    public static final String CUSTOM_ICA = "custom_ica";
    public static final String CUSTOM_ICA_MODULE_ID = "com.google.android.gms.vision.custom.ica";
    public static final String DEPRECATED_DYNAMITE_MODULE_ID = "com.google.android.gms.vision.dynamite";
    public static final String DOCSCAN_CROP_MODULE_ID = "com.google.android.gms.mlkit_docscan_crop";
    public static final String DOCSCAN_DETECT_MODULE_ID = "com.google.android.gms.mlkit_docscan_detect";
    public static final String DOCSCAN_ENHANCE_MODULE_ID = "com.google.android.gms.mlkit_docscan_enhance";
    public static final String DOCSCAN_SHADOW_REMOVAL_MODULE_ID = "com.google.android.gms.mlkit_docscan_shadow";
    public static final String DOCSCAN_STAIN_REMOVAL_MODULE_ID = "com.google.android.gms.mlkit_docscan_stain";
    public static final g91[] EMPTY_FEATURES = new g91[0];
    public static final String FACE = "face";
    public static final String FACE_MODULE_ID = "com.google.android.gms.vision.face";
    public static final g91 FEATURE_BARCODE;
    public static final g91 FEATURE_CUSTOM_ICA;
    public static final g91 FEATURE_DOCSCAN_CROP;
    public static final g91 FEATURE_DOCSCAN_DETECT;
    public static final g91 FEATURE_DOCSCAN_ENHANCE;
    public static final g91 FEATURE_DOCSCAN_SHADOW_REMOVAL;
    public static final g91 FEATURE_DOCSCAN_STAIN_REMOVAL;
    public static final g91 FEATURE_DOCSCAN_UI;
    public static final g91 FEATURE_FACE;
    public static final g91 FEATURE_ICA;
    public static final g91 FEATURE_IMAGE_CAPTION;
    public static final g91 FEATURE_IMAGE_QUALITY_AESTHETIC;
    public static final g91 FEATURE_IMAGE_QUALITY_TECHNICAL;
    public static final g91 FEATURE_LANGID;
    public static final g91 FEATURE_MLKIT_BARCODE_UI;
    public static final g91 FEATURE_NLCLASSIFIER;
    public static final g91 FEATURE_OCR;
    public static final g91 FEATURE_OCR_CHINESE;
    public static final g91 FEATURE_OCR_COMMON;
    public static final g91 FEATURE_OCR_DEVANAGARI;
    public static final g91 FEATURE_OCR_JAPANESE;
    public static final g91 FEATURE_OCR_KOREAN;
    public static final g91 FEATURE_SMART_REPLY;
    public static final g91 FEATURE_SUBJECT_SEGMENTATION;
    public static final g91 FEATURE_TFLITE_DYNAMITE;
    public static final String ICA = "ica";
    public static final String ICA_MODULE_ID = "com.google.android.gms.vision.ica";
    public static final String IMAGE_CAPTION_MODULE_ID = "com.google.android.gms.mlkit_image_caption";
    public static final String IMAGE_QUALITY_AESTHETIC_MODULE_ID = "com.google.android.gms.mlkit_quality_aesthetic";
    public static final String IMAGE_QUALITY_TECHNICAL_MODULE_ID = "com.google.android.gms.mlkit_quality_technical";
    public static final String LANGID = "langid";
    public static final String LANGID_MODULE_ID = "com.google.android.gms.mlkit.langid";
    public static final String MLKIT_BARCODE_UI = "barcode_ui";
    public static final String NLCLASSIFIER = "nlclassifier";
    public static final String NLCLASSIFIER_MODULE_ID = "com.google.android.gms.mlkit.nlclassifier";
    public static final String OCR = "ocr";
    public static final String OCR_CHINESE_MODULE_ID = "com.google.android.gms.mlkit_ocr_chinese";
    public static final String OCR_COMMON_MODULE_ID = "com.google.android.gms.mlkit_ocr_common";
    public static final String OCR_DEVANAGARI_MODULE_ID = "com.google.android.gms.mlkit_ocr_devanagari";
    public static final String OCR_JAPANESE_MODULE_ID = "com.google.android.gms.mlkit_ocr_japanese";
    public static final String OCR_KOREAN_MODULE_ID = "com.google.android.gms.mlkit_ocr_korean";
    public static final String OCR_MODULE_ID = "com.google.android.gms.vision.ocr";
    public static final String SMART_REPLY = "smart_reply";
    public static final String SMART_REPLY_MODULE_ID = "com.google.android.gms.mlkit_smartreply";
    public static final String SUBJECT_SEGMENTATION_MODULE_ID = "com.google.android.gms.mlkit_subject_segmentation";
    public static final String TFLITE_DYNAMITE = "tflite_dynamite";
    public static final String TFLITE_DYNAMITE_MODULE_ID = "com.google.android.gms.tflite_dynamite";
    private static final wd5 zza;
    private static final wd5 zzb;

    static {
        g91 g91Var = new g91(1L, "vision.barcode");
        FEATURE_BARCODE = g91Var;
        g91 g91Var2 = new g91(1L, "vision.custom.ica");
        FEATURE_CUSTOM_ICA = g91Var2;
        g91 g91Var3 = new g91(1L, "vision.face");
        FEATURE_FACE = g91Var3;
        g91 g91Var4 = new g91(1L, "vision.ica");
        FEATURE_ICA = g91Var4;
        g91 g91Var5 = new g91(1L, "vision.ocr");
        FEATURE_OCR = g91Var5;
        FEATURE_OCR_CHINESE = new g91(1L, "mlkit.ocr.chinese");
        FEATURE_OCR_COMMON = new g91(1L, "mlkit.ocr.common");
        FEATURE_OCR_DEVANAGARI = new g91(1L, "mlkit.ocr.devanagari");
        FEATURE_OCR_JAPANESE = new g91(1L, "mlkit.ocr.japanese");
        FEATURE_OCR_KOREAN = new g91(1L, "mlkit.ocr.korean");
        g91 g91Var6 = new g91(1L, "mlkit.langid");
        FEATURE_LANGID = g91Var6;
        g91 g91Var7 = new g91(1L, "mlkit.nlclassifier");
        FEATURE_NLCLASSIFIER = g91Var7;
        g91 g91Var8 = new g91(1L, TFLITE_DYNAMITE);
        FEATURE_TFLITE_DYNAMITE = g91Var8;
        g91 g91Var9 = new g91(1L, "mlkit.barcode.ui");
        FEATURE_MLKIT_BARCODE_UI = g91Var9;
        g91 g91Var10 = new g91(1L, "mlkit.smartreply");
        FEATURE_SMART_REPLY = g91Var10;
        FEATURE_IMAGE_CAPTION = new g91(1L, "mlkit.image.caption");
        FEATURE_DOCSCAN_DETECT = new g91(1L, "mlkit.docscan.detect");
        FEATURE_DOCSCAN_CROP = new g91(1L, "mlkit.docscan.crop");
        FEATURE_DOCSCAN_ENHANCE = new g91(1L, "mlkit.docscan.enhance");
        FEATURE_DOCSCAN_UI = new g91(1L, "mlkit.docscan.ui");
        FEATURE_DOCSCAN_STAIN_REMOVAL = new g91(1L, "mlkit.docscan.stain");
        FEATURE_DOCSCAN_SHADOW_REMOVAL = new g91(1L, "mlkit.docscan.shadow");
        FEATURE_IMAGE_QUALITY_AESTHETIC = new g91(1L, "mlkit.quality.aesthetic");
        FEATURE_IMAGE_QUALITY_TECHNICAL = new g91(1L, "mlkit.quality.technical");
        FEATURE_SUBJECT_SEGMENTATION = new g91(1L, "mlkit.segmentation.subject");
        ne1 ne1Var = new ne1(17, (byte) 0);
        ne1Var.H(BARCODE, g91Var);
        ne1Var.H(CUSTOM_ICA, g91Var2);
        ne1Var.H(FACE, g91Var3);
        ne1Var.H(ICA, g91Var4);
        ne1Var.H(OCR, g91Var5);
        ne1Var.H(LANGID, g91Var6);
        ne1Var.H(NLCLASSIFIER, g91Var7);
        ne1Var.H(TFLITE_DYNAMITE, g91Var8);
        ne1Var.H(MLKIT_BARCODE_UI, g91Var9);
        ne1Var.H(SMART_REPLY, g91Var10);
        kd5 kd5Var = (kd5) ne1Var.U;
        if (kd5Var != null) {
            throw kd5Var.a();
        }
        ve5 ve5VarA = ve5.a(ne1Var.S, (Object[]) ne1Var.T, ne1Var);
        kd5 kd5Var2 = (kd5) ne1Var.U;
        if (kd5Var2 != null) {
            throw kd5Var2.a();
        }
        zza = ve5VarA;
        ne1 ne1Var2 = new ne1(17, (byte) 0);
        ne1Var2.H(BARCODE_MODULE_ID, g91Var);
        ne1Var2.H(CUSTOM_ICA_MODULE_ID, g91Var2);
        ne1Var2.H(FACE_MODULE_ID, g91Var3);
        ne1Var2.H(ICA_MODULE_ID, g91Var4);
        ne1Var2.H(OCR_MODULE_ID, g91Var5);
        ne1Var2.H(LANGID_MODULE_ID, g91Var6);
        ne1Var2.H(NLCLASSIFIER_MODULE_ID, g91Var7);
        ne1Var2.H(TFLITE_DYNAMITE_MODULE_ID, g91Var8);
        ne1Var2.H(SMART_REPLY_MODULE_ID, g91Var10);
        kd5 kd5Var3 = (kd5) ne1Var2.U;
        if (kd5Var3 != null) {
            throw kd5Var3.a();
        }
        ve5 ve5VarA2 = ve5.a(ne1Var2.S, (Object[]) ne1Var2.T, ne1Var2);
        kd5 kd5Var4 = (kd5) ne1Var2.U;
        if (kd5Var4 != null) {
            throw kd5Var4.a();
        }
        zzb = ve5VarA2;
    }

    private OptionalModuleUtils() {
    }

    @Deprecated
    public static boolean areAllRequiredModulesAvailable(Context context, List<String> list) throws Throwable {
        gi1.b.getClass();
        if (gi1.a(context) >= 221500000) {
            return areAllRequiredModulesAvailable(context, zza(zzb, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                n01.b(context, n01.b, it.next());
            }
            return true;
        } catch (l01 unused) {
            return false;
        }
    }

    @Deprecated
    public static void requestDownload(Context context, List<String> list) {
        gi1.b.getClass();
        if (gi1.a(context) >= 221500000) {
            requestDownload(context, zza(zza, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    private static g91[] zza(Map map, List list) {
        g91[] g91VarArr = new g91[list.size()];
        for (int i = 0; i < list.size(); i++) {
            g91 g91Var = (g91) map.get(list.get(i));
            k26.h(g91Var);
            g91VarArr[i] = g91Var;
        }
        return g91VarArr;
    }

    public static boolean areAllRequiredModulesAvailable(Context context, final g91[] g91VarArr) {
        try {
            g94 g94VarB = new n95(context, n95.b, fc.a, di1.c).b(new iv2() { // from class: com.google.mlkit.common.sdkinternal.zzq
                @Override // defpackage.iv2
                public final g91[] getOptionalFeatures() {
                    g91[] g91VarArr2 = OptionalModuleUtils.EMPTY_FEATURES;
                    return g91VarArr;
                }
            });
            qu2 qu2Var = new qu2() { // from class: com.google.mlkit.common.sdkinternal.zzr
                @Override // defpackage.qu2
                public final void onFailure(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            };
            pi6 pi6Var = (pi6) g94VarB;
            pi6Var.getClass();
            pi6Var.e(j94.a, qu2Var);
            return ((km2) q86.a(pi6Var)).R;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
            return false;
        }
    }

    @Deprecated
    public static void requestDownload(Context context, String str) {
        kb5 kb5Var = tc5.U;
        Object[] objArr = {str};
        ph5.b(1, objArr);
        requestDownload(context, tc5.j(1, objArr));
    }

    public static void requestDownload(Context context, final g91[] g91VarArr) {
        g94 g94VarDoRead;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new iv2() { // from class: com.google.mlkit.common.sdkinternal.zzo
            @Override // defpackage.iv2
            public final g91[] getOptionalFeatures() {
                g91[] g91VarArr2 = OptionalModuleUtils.EMPTY_FEATURES;
                return g91VarArr;
            }
        });
        k26.a("APIs must not be empty.", !arrayList.isEmpty());
        n95 n95Var = new n95(context, n95.b, fc.a, di1.c);
        rc rcVarD = rc.d(arrayList, true);
        if (rcVarD.R.isEmpty()) {
            g94VarDoRead = q86.e(new mm2(0, false));
        } else {
            cv cvVarA = h94.a();
            cvVarA.e = new g91[]{p06.a};
            cvVarA.c = true;
            cvVarA.b = 27304;
            cvVarA.d = new f34(n95Var, rcVarD);
            g94VarDoRead = n95Var.doRead(cvVarA.a());
        }
        g94VarDoRead.d(new qu2() { // from class: com.google.mlkit.common.sdkinternal.zzp
            @Override // defpackage.qu2
            public final void onFailure(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }
}
