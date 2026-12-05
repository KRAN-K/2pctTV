package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.media.MediaCodecList;
import android.os.Build;
import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bz2 {
    public static final bz2 a = new bz2();
    public static final kg b = new kg();
    public static final SimpleDateFormat c = new SimpleDateFormat("HH:mm:ss", Locale.US);

    public final String a(Context context, int i) {
        Object objA;
        Object objA2;
        int length;
        ArrayList arrayList;
        List listW0;
        Iterator it;
        int length2;
        Object objA3;
        if (i < 200) {
            return "";
        }
        try {
            Object systemService = context.getSystemService("activity");
            xv1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager activityManager = (ActivityManager) systemService;
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem / ((long) 1048576);
            int memoryClass = activityManager.getMemoryClass();
            String[] strArr = Build.SUPPORTED_ABIS;
            xv1.e(strArr, "SUPPORTED_ABIS");
            objA = "RAM " + j + " MB, heap " + memoryClass + " MB, " + ((Object) (strArr.length == 0 ? null : strArr[0]));
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = "";
        }
        String str = (String) objA;
        try {
            String strA0 = ic0.a0(jc0.v("audio/mp4a-latm", "audio/ac3", "audio/eac3", "audio/vnd.dts", "audio/vnd.dts.hd", "audio/true-hd"), " ", null, null, new y(new MediaCodecList(1).getCodecInfos(), 6), 30);
            fj fjVar = fj.c;
            ui uiVar = ui.g;
            int i2 = lw4.a;
            fj fjVarB = fj.b(context, uiVar, null);
            xv1.e(fjVarB, "getCapabilities(...)");
            try {
                objA3 = Boolean.valueOf(FfmpegLibrary.d());
                while (true) {
                    rm3 rm3Var = (rm3) it;
                    if (!rm3Var.S.hasPrevious()) {
                        break;
                    }
                    String str2 = (String) rm3Var.S.previous();
                    if (str2.length() + length2 + 1 > length) {
                        break;
                    }
                    arrayList.add(0, str2);
                    length2 += str2.length() + 1;
                }
            } catch (Throwable th2) {
                objA3 = o56.a(th2);
            }
            Object obj = Boolean.FALSE;
            if (objA3 instanceof dm3) {
                objA3 = obj;
            }
            objA2 = "decoders " + strA0 + " | own decoder " + (((Boolean) objA3).booleanValue() ? "yes" : TranslateLanguage.NORWEGIAN) + " | device says it passes on " + fjVarB;
        } catch (Throwable th3) {
            objA2 = o56.a(th3);
        }
        if (objA2 instanceof dm3) {
            objA2 = "decoders ?";
        }
        String strB = cd2.B("--- tech ---\n", str, "\n", (String) objA2, "\n");
        length = i - strB.length();
        arrayList = new ArrayList();
        synchronized (this) {
            listW0 = ic0.w0(b);
        }
        it = new z82(listW0, 1).iterator();
        length2 = 0;
        return strB.concat(ic0.a0(arrayList, "\n", null, null, null, 62));
    }

    public final synchronized void b(String str) {
        xv1.f(str, "s");
        b.addLast(c.format(new Date()) + " " + c24.m0(220, str));
        while (true) {
            kg kgVar = b;
            if (kgVar.d() > 40) {
                kgVar.removeFirst();
            }
        }
    }
}
