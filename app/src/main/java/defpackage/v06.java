package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureResult;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.ActionMode;
import android.view.Menu;
import android.view.ViewGroup;
import com.google.android.gms.common.api.Status;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class v06 implements s10, x11, q34, lj3 {
    public static v06 U;
    public final /* synthetic */ int R;
    public Object S;
    public Object T;

    public /* synthetic */ v06(int i, Object obj, Object obj2, boolean z) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    public static final SharedPreferences B(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    public static v06 C() {
        return new v06(new jl2());
    }

    public static final void D(Context context) {
        if (B(context).edit().putLong("app_set_id_last_used_time", System.currentTimeMillis()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID last used time for App ".concat(strValueOf) : new String("Failed to store app set ID last used time for App "));
        throw new hz5("Failed to store the app set ID last used time.");
    }

    public static int p(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    public void A(CameraManager.AvailabilityCallback availabilityCallback) {
        z20 z20Var;
        if (availabilityCallback != null) {
            e30 e30Var = (e30) this.T;
            synchronized (e30Var.a) {
                z20Var = (z20) e30Var.a.remove(availabilityCallback);
            }
        } else {
            z20Var = null;
        }
        if (z20Var != null) {
            synchronized (z20Var.c) {
                z20Var.d = true;
            }
        }
        ((CameraManager) this.S).unregisterAvailabilityCallback(z20Var);
    }

    @Override // defpackage.s10
    public x84 a() {
        return (x84) this.S;
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        mi5 mi5Var = (mi5) this.S;
        String str = (String) this.T;
        i94 i94Var = (i94) obj2;
        mi5Var.d();
        md5 md5Var = (md5) ((nj6) obj).getService();
        Parcel parcelA0 = md5Var.A0();
        parcelA0.writeString(str);
        md5Var.D0(5, parcelA0);
        synchronized (mi5Var.i) {
            try {
                if (mi5Var.f != null) {
                    i94Var.a(j26.d(new Status(2001, null, null, null)));
                } else {
                    mi5Var.f = i94Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s10
    public long b() {
        Long l = (Long) ((CaptureResult) this.T).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    @Override // defpackage.s10
    public r10 c() {
        Integer num = (Integer) ((CaptureResult) this.T).get(CaptureResult.CONTROL_AWB_STATE);
        r10 r10Var = r10.R;
        if (num == null) {
            return r10Var;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return r10.S;
        }
        if (iIntValue == 1) {
            return r10.T;
        }
        if (iIntValue == 2) {
            return r10.U;
        }
        if (iIntValue == 3) {
            return r10.V;
        }
        ej5.b("C2CameraCaptureResult", "Undefined awb state: " + num);
        return r10Var;
    }

    @Override // defpackage.x11
    public Object d() {
        return (wu4) this.S;
    }

    @Override // defpackage.s10
    public p10 e() {
        Integer num = (Integer) ((CaptureResult) this.T).get(CaptureResult.CONTROL_AE_STATE);
        p10 p10Var = p10.R;
        if (num == null) {
            return p10Var;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return p10.S;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return p10.V;
            }
            if (iIntValue == 3) {
                return p10.W;
            }
            if (iIntValue == 4) {
                return p10.U;
            }
            if (iIntValue != 5) {
                ej5.b("C2CameraCaptureResult", "Undefined ae state: " + num);
                return p10Var;
            }
        }
        return p10.T;
    }

    @Override // defpackage.s10
    public CaptureResult f() {
        return (CaptureResult) this.T;
    }

    @Override // defpackage.x11
    public boolean g(CharSequence charSequence, int i, int i2, nt4 nt4Var) {
        if ((nt4Var.c & 4) > 0) {
            return true;
        }
        if (((wu4) this.S) == null) {
            this.S = new wu4(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((gl0) this.T).getClass();
        ((wu4) this.S).setSpan(new ot4(nt4Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.s10
    public q10 i() {
        Integer num = (Integer) ((CaptureResult) this.T).get(CaptureResult.CONTROL_AF_STATE);
        q10 q10Var = q10.R;
        if (num == null) {
            return q10Var;
        }
        switch (num.intValue()) {
            case 0:
                return q10.S;
            case 1:
            case 3:
                return q10.T;
            case 2:
                return q10.U;
            case 4:
                return q10.W;
            case 5:
                return q10.X;
            case 6:
                return q10.V;
            default:
                ej5.b("C2CameraCaptureResult", "Undefined af state: " + num);
                return q10Var;
        }
    }

    public void j(String str, String str2) {
        xv1.f(str, "name");
        xv1.f(str2, "value");
        ((ArrayList) this.S).add(hl0.z(0, 0, 91, str, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
        ((ArrayList) this.T).add(hl0.z(0, 0, 91, str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
    }

    public du k() {
        if (((du) this.T) == null) {
            r74 r74Var = (r74) this.S;
            du duVar = (du) r74Var.V;
            if (duVar == null) {
                wy2 wy2Var = (wy2) r74Var.S;
                int i = wy2Var.a;
                int i2 = wy2Var.b;
                int i3 = 0;
                boolean z = true;
                if (i < 40 || i2 < 40) {
                    int[] iArr = (int[]) r74Var.U;
                    du duVar2 = new du(i, i2);
                    if (((byte[]) r74Var.T).length < i) {
                        r74Var.T = new byte[i];
                    }
                    for (int i4 = 0; i4 < 32; i4++) {
                        iArr[i4] = 0;
                    }
                    for (int i5 = 1; i5 < 5; i5++) {
                        byte[] bArrB = wy2Var.b((i2 * i5) / 5, (byte[]) r74Var.T);
                        int i6 = (i * 4) / 5;
                        for (int i7 = i / 5; i7 < i6; i7++) {
                            int i8 = (bArrB[i7] & 255) >> 3;
                            iArr[i8] = iArr[i8] + 1;
                        }
                    }
                    int length = iArr.length;
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        int i13 = iArr[i12];
                        if (i13 > i9) {
                            i11 = i12;
                            i9 = i13;
                        }
                        if (i13 > i10) {
                            i10 = i13;
                        }
                    }
                    int i14 = 0;
                    int i15 = 0;
                    for (int i16 = 0; i16 < length; i16++) {
                        int i17 = i16 - i11;
                        int i18 = iArr[i16] * i17 * i17;
                        if (i18 > i15) {
                            i14 = i16;
                            i15 = i18;
                        }
                    }
                    if (i11 <= i14) {
                        int i19 = i11;
                        i11 = i14;
                        i14 = i19;
                    }
                    if (i11 - i14 <= length / 16) {
                        throw zq2.a();
                    }
                    int i20 = i11 - 1;
                    int i21 = -1;
                    int i22 = i20;
                    while (i20 > i14) {
                        int i23 = i20 - i14;
                        int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
                        if (i24 > i21) {
                            i22 = i20;
                            i21 = i24;
                        }
                        i20--;
                    }
                    int i25 = i22 << 3;
                    byte[] bArrA = wy2Var.a();
                    for (int i26 = 0; i26 < i2; i26++) {
                        int i27 = i26 * i;
                        for (int i28 = 0; i28 < i; i28++) {
                            if ((bArrA[i27 + i28] & 255) < i25) {
                                duVar2.c(i28, i26);
                            }
                        }
                    }
                    r74Var.V = duVar2;
                } else {
                    byte[] bArrA2 = wy2Var.a();
                    int i29 = i >> 3;
                    if ((i & 7) != 0) {
                        i29++;
                    }
                    int i30 = i2 >> 3;
                    if ((i2 & 7) != 0) {
                        i30++;
                    }
                    int i31 = i2 - 8;
                    int i32 = i - 8;
                    int i33 = 2;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i30, i29);
                    int i34 = 0;
                    while (true) {
                        int i35 = 8;
                        if (i34 >= i30) {
                            break;
                        }
                        int i36 = i3;
                        int i37 = i34 << 3;
                        if (i37 > i31) {
                            i37 = i31;
                        }
                        boolean z2 = z;
                        int i38 = i36;
                        while (i38 < i29) {
                            int i39 = i33;
                            int i40 = i38 << 3;
                            if (i40 > i32) {
                                i40 = i32;
                            }
                            int i41 = (i37 * i) + i40;
                            int i42 = i36;
                            int i43 = i42;
                            int i44 = i43;
                            int i45 = 255;
                            while (i42 < i35) {
                                byte[] bArr = bArrA2;
                                int i46 = i37;
                                int i47 = i36;
                                int i48 = i44;
                                int i49 = i45;
                                while (i47 < i35) {
                                    int i50 = i47;
                                    int i51 = bArr[i41 + i47] & 255;
                                    i43 += i51;
                                    if (i51 < i49) {
                                        i49 = i51;
                                    }
                                    if (i51 > i48) {
                                        i48 = i51;
                                    }
                                    i47 = i50 + 1;
                                    i35 = 8;
                                }
                                if (i48 - i49 > 24) {
                                    while (true) {
                                        i42++;
                                        i41 += i;
                                        if (i42 < 8) {
                                            int i52 = i36;
                                            for (int i53 = 8; i52 < i53; i53 = 8) {
                                                i43 += bArr[i41 + i52] & 255;
                                                i52++;
                                                i49 = i49;
                                            }
                                        }
                                    }
                                }
                                i42++;
                                i41 += i;
                                i45 = i49;
                                bArrA2 = bArr;
                                i37 = i46;
                                i35 = 8;
                                i44 = i48;
                            }
                            byte[] bArr2 = bArrA2;
                            int i54 = i37;
                            int i55 = i43 >> 6;
                            int i56 = i45;
                            if (i44 - i56 <= 24) {
                                i55 = i56 / 2;
                                if (i34 > 0 && i38 > 0) {
                                    int[] iArr3 = iArr2[i34 - 1];
                                    int i57 = i38 - 1;
                                    int i58 = (((iArr2[i34][i57] * 2) + iArr3[i38]) + iArr3[i57]) / 4;
                                    if (i56 < i58) {
                                        i55 = i58;
                                    }
                                }
                            }
                            iArr2[i34][i38] = i55;
                            i38++;
                            i33 = i39;
                            bArrA2 = bArr2;
                            i37 = i54;
                            i35 = 8;
                        }
                        i34++;
                        i3 = i36;
                        z = z2;
                    }
                    byte[] bArr3 = bArrA2;
                    int i59 = i3;
                    int i60 = i33;
                    du duVar3 = new du(i, i2);
                    int i61 = i59;
                    while (i61 < i30) {
                        int i62 = i61 << 3;
                        if (i62 > i31) {
                            i62 = i31;
                        }
                        int iMin = i61 < i60 ? 2 : Math.min(i61, i30 - 3);
                        int i63 = i59;
                        while (i63 < i29) {
                            int i64 = i63 << 3;
                            if (i64 > i32) {
                                i64 = i32;
                            }
                            int iMin2 = i63 < 2 ? 2 : Math.min(i63, i29 - 3);
                            int i65 = i61;
                            int i66 = -2;
                            int i67 = i59;
                            for (int i68 = 2; i66 <= i68; i68 = 2) {
                                int[] iArr4 = iArr2[iMin + i66];
                                i67 = iArr4[iMin2 - 2] + iArr4[iMin2 - 1] + iArr4[iMin2] + iArr4[iMin2 + 1] + iArr4[iMin2 + 2] + i67;
                                i66++;
                            }
                            int i69 = i67 / 25;
                            int i70 = (i62 * i) + i64;
                            int i71 = i29;
                            int i72 = i59;
                            while (true) {
                                if (i72 < 8) {
                                    int i73 = i62;
                                    int i74 = i59;
                                    for (int i75 = 8; i74 < i75; i75 = 8) {
                                        int i76 = i74;
                                        if ((bArr3[i70 + i74] & 255) <= i69) {
                                            duVar3.c(i64 + i76, i73 + i72);
                                        }
                                        i74 = i76 + 1;
                                    }
                                    i72++;
                                    i70 += i;
                                    i62 = i73;
                                }
                            }
                            i63++;
                            i61 = i65;
                            i29 = i71;
                        }
                        i60 = 2;
                        i61++;
                    }
                    r74Var.V = duVar3;
                }
                duVar = (du) r74Var.V;
            }
            this.T = duVar;
        }
        return (du) this.T;
    }

    public CameraCharacteristics l(String str) throws l10 {
        try {
            return ((CameraManager) this.S).getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw new l10(e);
        }
    }

    public Set m() {
        return Collections.EMPTY_SET;
    }

    public synchronized List n(String str) {
        List arrayList;
        try {
            if (!((ArrayList) this.S).contains(str)) {
                ((ArrayList) this.S).add(str);
            }
            arrayList = (List) ((HashMap) this.T).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.T).put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized ArrayList o(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            List<el3> list = (List) ((HashMap) this.T).get((String) obj);
            if (list != null) {
                for (el3 el3Var : list) {
                    if ((el3Var.a.isAssignableFrom(cls) && cls2.isAssignableFrom(el3Var.b)) && !arrayList.contains(el3Var.b)) {
                        arrayList.add(el3Var.b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0232  */
    /* JADX WARN: Code duplicated, block: B:129:0x0253  */
    /* JADX WARN: Code duplicated, block: B:130:0x025e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0267  */
    /* JADX WARN: Code duplicated, block: B:133:0x0271  */
    /* JADX WARN: Code duplicated, block: B:135:0x0279  */
    /* JADX WARN: Code duplicated, block: B:137:0x0281  */
    /* JADX WARN: Code duplicated, block: B:138:0x0285  */
    /* JADX WARN: Code duplicated, block: B:140:0x028d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0294  */
    /* JADX WARN: Code duplicated, block: B:143:0x029c  */
    /* JADX WARN: Code duplicated, block: B:149:0x02af  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:163:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:168:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:170:0x0302  */
    /* JADX WARN: Code duplicated, block: B:172:0x030a  */
    /* JADX WARN: Code duplicated, block: B:174:0x031a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0332  */
    /* JADX WARN: Code duplicated, block: B:178:0x0343  */
    /* JADX WARN: Code duplicated, block: B:181:0x034c  */
    /* JADX WARN: Code duplicated, block: B:182:0x034e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0357  */
    /* JADX WARN: Code duplicated, block: B:186:0x0359  */
    /* JADX WARN: Code duplicated, block: B:189:0x0362  */
    /* JADX WARN: Code duplicated, block: B:193:0x036c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0371  */
    /* JADX WARN: Code duplicated, block: B:195:0x0376  */
    /* JADX WARN: Code duplicated, block: B:197:0x0389  */
    /* JADX WARN: Code duplicated, block: B:238:0x0366 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x031a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v16 */
    @Override // defpackage.q34
    public void q(byte[] bArr, int i, int i2, p34 p34Var, ri0 ri0Var) {
        b45 b45VarD;
        String strTrim;
        int i3;
        String string;
        int i4;
        Matcher matcher;
        String strGroup;
        byte b;
        boolean z;
        v06 v06Var = this;
        jx2 jx2Var = (jx2) v06Var.S;
        jx2Var.E(i + i2, bArr);
        jx2Var.G(i);
        ArrayList arrayList = new ArrayList();
        try {
            i45.d(jx2Var);
            while (!TextUtils.isEmpty(jx2Var.h(v80.c))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z2 = false;
                int i5 = -1;
                int i6 = 0;
                byte b2 = -1;
                while (true) {
                    int i7 = 1;
                    if (b2 == -1) {
                        i6 = jx2Var.b;
                        String strH = jx2Var.h(v80.c);
                        if (strH == null) {
                            b2 = 0;
                        } else if ("STYLE".equals(strH)) {
                            b2 = 2;
                        } else {
                            b2 = strH.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        jx2Var.G(i6);
                        if (b2 == 0) {
                            ki5.b(new j45(arrayList2), p34Var, ri0Var);
                            return;
                        }
                        if (b2 == 1) {
                            while (!TextUtils.isEmpty(jx2Var.h(v80.c))) {
                            }
                        } else {
                            String str = null;
                            if (b2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    throw new IllegalArgumentException("A style block was found after the first cue.");
                                }
                                jx2Var.h(v80.c);
                                z35 z35Var = (z35) v06Var.T;
                                jx2 jx2Var2 = z35Var.a;
                                StringBuilder sb = z35Var.b;
                                sb.setLength(0);
                                int i8 = jx2Var.b;
                                while (!TextUtils.isEmpty(jx2Var.h(v80.c))) {
                                }
                                jx2Var2.E(jx2Var.b, jx2Var.a);
                                jx2Var2.G(i8);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    z35.c(jx2Var2);
                                    if (jx2Var2.a() >= 5 && "::cue".equals(jx2Var2.s(5, v80.c))) {
                                        int i9 = jx2Var2.b;
                                        String strB = z35.b(jx2Var2, sb);
                                        if (strB == null) {
                                            strTrim = str;
                                        } else if ("{".equals(strB)) {
                                            jx2Var2.G(i9);
                                            strTrim = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i10 = jx2Var2.b;
                                                int i11 = jx2Var2.c;
                                                int i12 = z2 ? 1 : 0;
                                                while (i10 < i11 && i12 == 0) {
                                                    int i13 = i10 + 1;
                                                    i12 = ((char) jx2Var2.a[i10]) == ')' ? i7 : z2 ? 1 : 0;
                                                    i10 = i13;
                                                }
                                                strTrim = jx2Var2.s((i10 - 1) - jx2Var2.b, v80.c).trim();
                                            } else {
                                                strTrim = str;
                                            }
                                            if (!")".equals(z35.b(jx2Var2, sb))) {
                                                strTrim = str;
                                            }
                                        }
                                    } else {
                                        strTrim = str;
                                    }
                                    if (strTrim != null && "{".equals(z35.b(jx2Var2, sb))) {
                                        a45 a45Var = new a45();
                                        a45Var.a = "";
                                        a45Var.b = "";
                                        a45Var.c = Collections.EMPTY_SET;
                                        a45Var.d = "";
                                        a45Var.e = str;
                                        a45Var.g = z2;
                                        a45Var.i = z2;
                                        a45Var.j = i5;
                                        a45Var.k = i5;
                                        a45Var.l = i5;
                                        a45Var.m = i5;
                                        a45Var.n = i5;
                                        a45Var.p = i5;
                                        a45Var.q = z2;
                                        if (!"".equals(strTrim)) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i5) {
                                                Matcher matcher2 = z35.c.matcher(strTrim.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i7);
                                                    strGroup2.getClass();
                                                    a45Var.d = strGroup2;
                                                }
                                                strTrim = strTrim.substring(z2 ? 1 : 0, iIndexOf);
                                            }
                                            int i14 = lw4.a;
                                            String[] strArrSplit = strTrim.split("\\.", i5);
                                            String str2 = strArrSplit[z2 ? 1 : 0];
                                            int iIndexOf2 = str2.indexOf(35);
                                            if (iIndexOf2 != i5) {
                                                a45Var.b = str2.substring(z2 ? 1 : 0, iIndexOf2);
                                                a45Var.a = str2.substring(iIndexOf2 + 1);
                                            } else {
                                                a45Var.b = str2;
                                            }
                                            if (strArrSplit.length > i7) {
                                                int length = strArrSplit.length;
                                                r26.c(length <= strArrSplit.length ? i7 : z2 ? 1 : 0);
                                                a45Var.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i7, length)));
                                            }
                                        }
                                        ?? r7 = z2 ? 1 : 0;
                                        String strB2 = null;
                                        while (r7 == 0) {
                                            int i15 = jx2Var2.b;
                                            strB2 = z35.b(jx2Var2, sb);
                                            ?? r14 = (strB2 == null || "}".equals(strB2)) ? i7 : z2;
                                            if (r14 == 0) {
                                                jx2Var2.G(i15);
                                                z35.c(jx2Var2);
                                                String strA = z35.a(jx2Var2, sb);
                                                if (!"".equals(strA) && ":".equals(z35.b(jx2Var2, sb))) {
                                                    z35.c(jx2Var2);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (z3) {
                                                            string = sb2.toString();
                                                        } else {
                                                            int i16 = jx2Var2.b;
                                                            boolean z4 = z3;
                                                            String strB3 = z35.b(jx2Var2, sb);
                                                            if (strB3 == null) {
                                                                string = null;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                jx2Var2.G(i16);
                                                                z3 = true;
                                                            } else {
                                                                sb2.append(strB3);
                                                                z3 = z4;
                                                            }
                                                        }
                                                    }
                                                    if (string == null || "".equals(string)) {
                                                        i3 = 1;
                                                    } else {
                                                        int i17 = jx2Var2.b;
                                                        String strB4 = z35.b(jx2Var2, sb);
                                                        if (";".equals(strB4)) {
                                                            if ("color".equals(strA)) {
                                                                i4 = 1;
                                                                a45Var.f = tc0.a(string, true);
                                                                a45Var.g = true;
                                                            } else {
                                                                i4 = 1;
                                                                if ("background-color".equals(strA)) {
                                                                    a45Var.h = tc0.a(string, true);
                                                                    a45Var.i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string)) {
                                                                            z = true;
                                                                        } else {
                                                                            z = true;
                                                                        }
                                                                        a45Var.q = z;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if ("underline".equals(string)) {
                                                                            i4 = 1;
                                                                            a45Var.k = 1;
                                                                        }
                                                                    } else if ("font-family".equals(strA)) {
                                                                        a45Var.e = p26.b(string);
                                                                    } else if ("font-weight".equals(strA)) {
                                                                        i4 = 1;
                                                                        if ("font-style".equals(strA)) {
                                                                            if ("italic".equals(string)) {
                                                                                a45Var.m = 1;
                                                                            }
                                                                        } else if ("font-size".equals(strA)) {
                                                                            matcher = z35.d.matcher(p26.b(string));
                                                                            if (matcher.matches()) {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case 37:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b = 0;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup3 = matcher.group(i3);
                                                                                        strGroup3.getClass();
                                                                                        a45Var.o = Float.parseFloat(strGroup3);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b = 1;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup4 = matcher.group(i3);
                                                                                        strGroup4.getClass();
                                                                                        a45Var.o = Float.parseFloat(strGroup4);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals("px")) {
                                                                                            b = 2;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup5 = matcher.group(i3);
                                                                                        strGroup5.getClass();
                                                                                        a45Var.o = Float.parseFloat(strGroup5);
                                                                                        break;
                                                                                }
                                                                                b = -1;
                                                                                switch (b) {
                                                                                    case 0:
                                                                                        i3 = 1;
                                                                                        a45Var.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i3 = 1;
                                                                                        a45Var.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i3 = 1;
                                                                                        a45Var.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup6 = matcher.group(i3);
                                                                                strGroup6.getClass();
                                                                                a45Var.o = Float.parseFloat(strGroup6);
                                                                            } else {
                                                                                qi5.g("Invalid font-size: '" + string + "'.");
                                                                            }
                                                                        }
                                                                    } else if ("bold".equals(string)) {
                                                                        i4 = 1;
                                                                        a45Var.l = 1;
                                                                    }
                                                                    i3 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    a45Var.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    a45Var.p = 2;
                                                                    i3 = 1;
                                                                } else {
                                                                    i3 = 1;
                                                                }
                                                            }
                                                            i3 = i4;
                                                        } else if ("}".equals(strB4)) {
                                                            jx2Var2.G(i17);
                                                            if ("color".equals(strA)) {
                                                                i4 = 1;
                                                                a45Var.f = tc0.a(string, true);
                                                                a45Var.g = true;
                                                            } else {
                                                                i4 = 1;
                                                                if ("background-color".equals(strA)) {
                                                                    a45Var.h = tc0.a(string, true);
                                                                    a45Var.i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string) || string.startsWith("digits")) {
                                                                            z = true;
                                                                        } else {
                                                                            z = false;
                                                                        }
                                                                        a45Var.q = z;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if ("underline".equals(string)) {
                                                                            i4 = 1;
                                                                            a45Var.k = 1;
                                                                        }
                                                                    } else if ("font-family".equals(strA)) {
                                                                        a45Var.e = p26.b(string);
                                                                    } else if ("font-weight".equals(strA)) {
                                                                        i4 = 1;
                                                                        if ("font-style".equals(strA)) {
                                                                            if ("italic".equals(string)) {
                                                                                a45Var.m = 1;
                                                                            }
                                                                        } else if ("font-size".equals(strA)) {
                                                                            matcher = z35.d.matcher(p26.b(string));
                                                                            if (matcher.matches()) {
                                                                                qi5.g("Invalid font-size: '" + string + "'.");
                                                                            } else {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case 37:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b = 0;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup7 = matcher.group(i3);
                                                                                        strGroup7.getClass();
                                                                                        a45Var.o = Float.parseFloat(strGroup7);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b = 1;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup8 = matcher.group(i3);
                                                                                        strGroup8.getClass();
                                                                                        a45Var.o = Float.parseFloat(strGroup8);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals("px")) {
                                                                                            b = 2;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                a45Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup9 = matcher.group(i3);
                                                                                        strGroup9.getClass();
                                                                                        a45Var.o = Float.parseFloat(strGroup9);
                                                                                        break;
                                                                                }
                                                                                b = -1;
                                                                                switch (b) {
                                                                                    case 0:
                                                                                        i3 = 1;
                                                                                        a45Var.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i3 = 1;
                                                                                        a45Var.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i3 = 1;
                                                                                        a45Var.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup10 = matcher.group(i3);
                                                                                strGroup10.getClass();
                                                                                a45Var.o = Float.parseFloat(strGroup10);
                                                                            }
                                                                        }
                                                                    } else if ("bold".equals(string)) {
                                                                        i4 = 1;
                                                                        a45Var.l = 1;
                                                                    }
                                                                    i3 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    a45Var.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    a45Var.p = 2;
                                                                    i3 = 1;
                                                                } else {
                                                                    i3 = 1;
                                                                }
                                                            }
                                                            i3 = i4;
                                                        } else {
                                                            i3 = 1;
                                                        }
                                                    }
                                                } else {
                                                    i3 = i7;
                                                }
                                            } else {
                                                i3 = i7;
                                            }
                                            i7 = i3;
                                            r7 = r14;
                                            z2 = false;
                                        }
                                        int i18 = i7;
                                        if ("}".equals(strB2)) {
                                            arrayList3.add(a45Var);
                                        }
                                        i7 = i18;
                                        z2 = false;
                                        i5 = -1;
                                        str = null;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b2 == 3) {
                                Pattern pattern = g45.a;
                                Charset charset = v80.c;
                                String strH2 = jx2Var.h(charset);
                                if (strH2 == null) {
                                    b45VarD = null;
                                } else {
                                    Pattern pattern2 = g45.a;
                                    Matcher matcher3 = pattern2.matcher(strH2);
                                    if (matcher3.matches()) {
                                        b45VarD = g45.d(null, matcher3, jx2Var, arrayList);
                                    } else {
                                        b45VarD = null;
                                        String strH3 = jx2Var.h(charset);
                                        if (strH3 != null) {
                                            Matcher matcher4 = pattern2.matcher(strH3);
                                            if (matcher4.matches()) {
                                                b45VarD = g45.d(strH2.trim(), matcher4, jx2Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (b45VarD != null) {
                                    arrayList2.add(b45VarD);
                                }
                            }
                            v06Var = this;
                        }
                    }
                }
            }
        } catch (nx2 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public void r() {
        ((SparseIntArray) this.S).clear();
    }

    @Override // defpackage.q34
    public int s() {
        return 1;
    }

    public void t(o4 o4Var) {
        r74 r74Var = (r74) this.S;
        ((ActionMode.Callback) r74Var.S).onDestroyActionMode(r74Var.M(o4Var));
        xd xdVar = (xd) this.T;
        if (xdVar.n0 != null) {
            xdVar.c0.getDecorView().removeCallbacks(xdVar.o0);
        }
        if (xdVar.m0 != null) {
            f15 f15Var = xdVar.p0;
            if (f15Var != null) {
                f15Var.b();
            }
            f15 f15VarA = zz4.a(xdVar.m0);
            f15VarA.a(0.0f);
            xdVar.p0 = f15VarA;
            f15VarA.d(new md(this, 2));
        }
        xdVar.l0 = null;
        ViewGroup viewGroup = xdVar.s0;
        WeakHashMap weakHashMap = zz4.a;
        lz4.c(viewGroup);
        xdVar.L();
    }

    public String toString() {
        switch (this.R) {
            case 2:
                try {
                    return k().toString();
                } catch (zq2 unused) {
                    return "";
                }
            case 12:
                return "<" + ((String) this.S) + ">: " + ((String) this.T);
            default:
                return super.toString();
        }
    }

    public boolean u(o4 o4Var, Menu menu) {
        ViewGroup viewGroup = ((xd) this.T).s0;
        WeakHashMap weakHashMap = zz4.a;
        lz4.c(viewGroup);
        r74 r74Var = (r74) this.S;
        ActionMode.Callback callback = (ActionMode.Callback) r74Var.S;
        p44 p44VarM = r74Var.M(o4Var);
        vv3 vv3Var = (vv3) r74Var.V;
        Menu tk2Var = (Menu) vv3Var.getOrDefault(menu, null);
        if (tk2Var == null) {
            tk2Var = new tk2((Context) r74Var.T, (zj2) menu);
            vv3Var.put(menu, tk2Var);
        }
        return callback.onPrepareActionMode(p44VarM, tk2Var);
    }

    public void v(Exception exc, boolean z) {
        this.T = null;
        HashSet hashSet = (HashSet) this.S;
        st1 st1VarM = st1.m(hashSet);
        hashSet.clear();
        qt1 qt1VarListIterator = st1VarM.listIterator(0);
        while (qt1VarListIterator.hasNext()) {
            cq0 cq0Var = (cq0) qt1VarListIterator.next();
            cq0Var.getClass();
            cq0Var.j(z ? 1 : 3, exc);
        }
    }

    public void w(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        executor.getClass();
        stateCallback.getClass();
        try {
            ((CameraManager) this.S).openCamera(str, new q00(executor, stateCallback), ((e30) this.T).b);
        } catch (CameraAccessException e) {
            throw new l10(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0109 A[Catch: IOException -> 0x0091, XmlPullParserException -> 0x0094, TryCatch #2 {IOException -> 0x0091, XmlPullParserException -> 0x0094, blocks: (B:20:0x0062, B:97:0x0209, B:28:0x0074, B:29:0x0082, B:31:0x0087, B:38:0x0097, B:46:0x00b1, B:41:0x00a0, B:44:0x00a9, B:47:0x00bf, B:51:0x00ce, B:53:0x00d6, B:54:0x00e0, B:63:0x0109, B:64:0x0110, B:65:0x0128, B:57:0x00e9, B:59:0x00f1, B:60:0x00ff, B:66:0x0129, B:68:0x0131, B:69:0x013f, B:72:0x0149, B:73:0x0154, B:74:0x016c, B:75:0x016d, B:78:0x0177, B:79:0x0182, B:80:0x019a, B:81:0x019b, B:83:0x01a3, B:84:0x01ac, B:87:0x01b6, B:88:0x01c0, B:89:0x01d8, B:90:0x01d9, B:93:0x01e3, B:94:0x01ed, B:95:0x0205, B:96:0x0206), top: B:105:0x0062 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void x(Context context, XmlResourceParser xmlResourceParser) {
        ei0 ei0Var = new ei0();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlResourceParser.getAttributeName(i);
            String attributeValue = xmlResourceParser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && TranslateLanguage.INDONESIAN.equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), TranslateLanguage.INDONESIAN, context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlResourceParser.getEventType();
                    zh0 zh0VarD = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlResourceParser.getName();
                        } else if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        if (zh0VarD == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        zh0VarD.d.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        if (zh0VarD == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        zh0VarD.c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        zh0VarD = ei0.d(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        if (zh0VarD == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        zh0VarD.b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        if (zh0VarD == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        zh0VarD.e.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        zh0VarD = ei0.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        zh0VarD.d.a = true;
                                    }
                                    break;
                                case 366511058:
                                    if (name.equals("CustomMethod")) {
                                        if (zh0VarD != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        ph0.a(context, xmlResourceParser, zh0VarD.f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        zh0VarD = ei0.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        zh0VarD.d.h0 = 1;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        if (zh0VarD != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        ph0.a(context, xmlResourceParser, zh0VarD.f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        zh0VarD = ei0.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    }
                                    break;
                            }
                        } else if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        ei0Var.c.put(Integer.valueOf(zh0VarD.a), zh0VarD);
                                        zh0VarD = null;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        ei0Var.c.put(Integer.valueOf(zh0VarD.a), zh0VarD);
                                        zh0VarD = null;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        ei0Var.c.put(Integer.valueOf(zh0VarD.a), zh0VarD);
                                        zh0VarD = null;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        ((SparseArray) this.T).put(identifier, ei0Var);
                                        return;
                                    }
                                    break;
                                    break;
                                default:
                                    break;
                            }
                        }
                        eventType = xmlResourceParser.next();
                    }
                } catch (IOException e) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e);
                } catch (XmlPullParserException e2) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e2);
                }
                ((SparseArray) this.T).put(identifier, ei0Var);
                return;
            }
        }
    }

    public void y(cq0 cq0Var) {
        ((HashSet) this.S).add(cq0Var);
        if (((cq0) this.T) != null) {
            return;
        }
        this.T = cq0Var;
        o61 o61VarD = cq0Var.b.d();
        cq0Var.x = o61VarD;
        aq0 aq0Var = cq0Var.r;
        int i = lw4.a;
        o61VarD.getClass();
        aq0Var.getClass();
        aq0Var.obtainMessage(1, new bq0(r52.f.getAndIncrement(), true, SystemClock.elapsedRealtime(), o61VarD)).sendToTarget();
    }

    public void z(ds3 ds3Var, r00 r00Var) {
        z20 z20Var;
        e30 e30Var = (e30) this.T;
        synchronized (e30Var.a) {
            try {
                z20Var = (z20) e30Var.a.get(r00Var);
                if (z20Var == null) {
                    z20Var = new z20(ds3Var, r00Var);
                    e30Var.a.put(r00Var, z20Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((CameraManager) this.S).registerAvailabilityCallback(z20Var, e30Var.b);
    }

    public /* synthetic */ v06(int i, boolean z) {
        this.R = i;
    }

    public /* synthetic */ v06(Object obj, Object obj2, int i) {
        this.R = i;
        this.T = obj;
        this.S = obj2;
    }

    public v06(jl2 jl2Var) {
        this.R = 19;
        this.T = new db6();
        this.S = jl2Var;
        df6.z();
    }

    public v06(Context context) {
        this.R = 0;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.T = Executors.newSingleThreadExecutor();
        this.S = context;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new ii4(this, 16), 0L, 86400L, TimeUnit.SECONDS);
    }

    public v06(s80 s80Var, String str) {
        this.R = 12;
        s80Var.getClass();
        this.S = s80Var.w();
        this.T = str;
    }

    public v06(s80 s80Var, String str, Object[] objArr) {
        this.R = 12;
        s80Var.getClass();
        this.S = s80Var.w();
        this.T = String.format(str, objArr);
    }

    public v06(r74 r74Var) {
        this.R = 2;
        this.S = r74Var;
    }

    public v06(Context context, e30 e30Var) {
        this.R = 4;
        this.S = (CameraManager) context.getSystemService("camera");
        this.T = e30Var;
    }

    public v06(int i) {
        this.R = i;
        switch (i) {
            case 8:
                this.S = new ArrayList();
                this.T = new ArrayList();
                break;
            case 9:
                this.S = new SparseIntArray();
                this.T = new SparseIntArray();
                break;
            case 10:
            case 12:
            case 14:
            default:
                this.S = new HashSet();
                break;
            case 11:
                this.S = new AtomicReference();
                this.T = new tg();
                break;
            case 13:
                this.S = new ArrayList();
                this.T = new HashMap();
                break;
            case 15:
                this.S = new jx2();
                this.T = new z35();
                break;
            case 16:
                fi1 fi1Var = fi1.d;
                this.S = new SparseIntArray();
                this.T = fi1Var;
                break;
        }
    }
}
