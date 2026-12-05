package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c54 {
    public final String i;
    public final b00 j;
    public final e20 k;
    public final qk5 l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public um s;
    public final mw0 u;
    public final ea x;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final s14 v = new s14(3);
    public final ka2 w = new ka2(1);

    public c54(Context context, String str, a30 a30Var, b00 b00Var) throws n30 {
        int i;
        List listSingletonList;
        int[] outputFormats;
        long[] jArr;
        int[] iArr;
        boolean z;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        str.getClass();
        this.i = str;
        b00Var.getClass();
        this.j = b00Var;
        this.l = new qk5(28, (byte) 0);
        this.u = mw0.b(context);
        try {
            e20 e20VarB = a30Var.b(str);
            this.k = e20VarB;
            Integer num = (Integer) e20VarB.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.m = num != null ? num.intValue() : 2;
            int[] iArr2 = (int[]) e20VarB.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr2 != null) {
                for (int i2 : iArr2) {
                    if (i2 == 3) {
                        this.n = true;
                    } else if (i2 == 6) {
                        this.o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i2 == 16) {
                        this.r = true;
                    }
                }
            }
            this.x = new ea(this.k);
            ArrayList arrayList = this.a;
            int i3 = this.m;
            boolean z2 = this.n;
            boolean z3 = this.o;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            d54 d54Var = new d54();
            e54 e54Var = e54.MAXIMUM;
            cd2.v(1, e54Var, 0L, d54Var);
            d54 d54VarJ = cd2.j(arrayList3, d54Var);
            cd2.v(3, e54Var, 0L, d54VarJ);
            d54 d54VarJ2 = cd2.j(arrayList3, d54VarJ);
            cd2.v(2, e54Var, 0L, d54VarJ2);
            d54 d54VarJ3 = cd2.j(arrayList3, d54VarJ2);
            e54 e54Var2 = e54.PREVIEW;
            d54VarJ3.a(new pm(1, e54Var2, 0L));
            cd2.v(3, e54Var, 0L, d54VarJ3);
            d54 d54VarJ4 = cd2.j(arrayList3, d54VarJ3);
            d54VarJ4.a(new pm(2, e54Var2, 0L));
            cd2.v(3, e54Var, 0L, d54VarJ4);
            d54 d54VarJ5 = cd2.j(arrayList3, d54VarJ4);
            d54VarJ5.a(new pm(1, e54Var2, 0L));
            cd2.v(1, e54Var2, 0L, d54VarJ5);
            d54 d54VarJ6 = cd2.j(arrayList3, d54VarJ5);
            d54VarJ6.a(new pm(1, e54Var2, 0L));
            cd2.v(2, e54Var2, 0L, d54VarJ6);
            d54 d54VarJ7 = cd2.j(arrayList3, d54VarJ6);
            d54VarJ7.a(new pm(1, e54Var2, 0L));
            d54VarJ7.a(new pm(2, e54Var2, 0L));
            cd2.v(3, e54Var, 0L, d54VarJ7);
            arrayList3.add(d54VarJ7);
            arrayList2.addAll(arrayList3);
            e54 e54Var3 = e54.RECORD;
            if (i3 == 0 || i3 == 1 || i3 == 3) {
                ArrayList arrayList4 = new ArrayList();
                d54 d54Var2 = new d54();
                d54Var2.a(new pm(1, e54Var2, 0L));
                cd2.v(1, e54Var3, 0L, d54Var2);
                d54 d54VarJ8 = cd2.j(arrayList4, d54Var2);
                d54VarJ8.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var3, 0L, d54VarJ8);
                d54 d54VarJ9 = cd2.j(arrayList4, d54VarJ8);
                d54VarJ9.a(new pm(2, e54Var2, 0L));
                cd2.v(2, e54Var3, 0L, d54VarJ9);
                d54 d54VarJ10 = cd2.j(arrayList4, d54VarJ9);
                d54VarJ10.a(new pm(1, e54Var2, 0L));
                d54VarJ10.a(new pm(1, e54Var3, 0L));
                cd2.v(3, e54Var3, 0L, d54VarJ10);
                d54 d54VarJ11 = cd2.j(arrayList4, d54VarJ10);
                d54VarJ11.a(new pm(1, e54Var2, 0L));
                d54VarJ11.a(new pm(2, e54Var3, 0L));
                i = 3;
                cd2.v(3, e54Var3, 0L, d54VarJ11);
                d54 d54VarJ12 = cd2.j(arrayList4, d54VarJ11);
                d54VarJ12.a(new pm(2, e54Var2, 0L));
                d54VarJ12.a(new pm(2, e54Var2, 0L));
                cd2.v(3, e54Var, 0L, d54VarJ12);
                arrayList4.add(d54VarJ12);
                arrayList2.addAll(arrayList4);
            } else {
                i = 3;
            }
            e54 e54Var4 = e54.VGA;
            if (i3 == 1 || i3 == i) {
                ArrayList arrayList5 = new ArrayList();
                d54 d54Var3 = new d54();
                d54Var3.a(new pm(1, e54Var2, 0L));
                cd2.v(1, e54Var, 0L, d54Var3);
                d54 d54VarJ13 = cd2.j(arrayList5, d54Var3);
                d54VarJ13.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ13);
                d54 d54VarJ14 = cd2.j(arrayList5, d54VarJ13);
                d54VarJ14.a(new pm(2, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ14);
                d54 d54VarJ15 = cd2.j(arrayList5, d54VarJ14);
                d54VarJ15.a(new pm(1, e54Var2, 0L));
                d54VarJ15.a(new pm(1, e54Var2, 0L));
                cd2.v(3, e54Var, 0L, d54VarJ15);
                d54 d54VarJ16 = cd2.j(arrayList5, d54VarJ15);
                d54VarJ16.a(new pm(2, e54Var4, 0L));
                d54VarJ16.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ16);
                d54 d54VarJ17 = cd2.j(arrayList5, d54VarJ16);
                d54VarJ17.a(new pm(2, e54Var4, 0L));
                d54VarJ17.a(new pm(2, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ17);
                arrayList5.add(d54VarJ17);
                arrayList2.addAll(arrayList5);
            }
            if (z2) {
                ArrayList arrayList6 = new ArrayList();
                d54 d54Var4 = new d54();
                cd2.v(5, e54Var, 0L, d54Var4);
                d54 d54VarJ18 = cd2.j(arrayList6, d54Var4);
                d54VarJ18.a(new pm(1, e54Var2, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ18);
                d54 d54VarJ19 = cd2.j(arrayList6, d54VarJ18);
                d54VarJ19.a(new pm(2, e54Var2, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ19);
                d54 d54VarJ20 = cd2.j(arrayList6, d54VarJ19);
                d54VarJ20.a(new pm(1, e54Var2, 0L));
                d54VarJ20.a(new pm(1, e54Var2, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ20);
                d54 d54VarJ21 = cd2.j(arrayList6, d54VarJ20);
                d54VarJ21.a(new pm(1, e54Var2, 0L));
                d54VarJ21.a(new pm(2, e54Var2, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ21);
                d54 d54VarJ22 = cd2.j(arrayList6, d54VarJ21);
                d54VarJ22.a(new pm(2, e54Var2, 0L));
                d54VarJ22.a(new pm(2, e54Var2, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ22);
                d54 d54VarJ23 = cd2.j(arrayList6, d54VarJ22);
                d54VarJ23.a(new pm(1, e54Var2, 0L));
                d54VarJ23.a(new pm(3, e54Var, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ23);
                d54 d54VarJ24 = cd2.j(arrayList6, d54VarJ23);
                d54VarJ24.a(new pm(2, e54Var2, 0L));
                d54VarJ24.a(new pm(3, e54Var, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ24);
                arrayList6.add(d54VarJ24);
                arrayList2.addAll(arrayList6);
            }
            if (z3 && i3 == 0) {
                ArrayList arrayList7 = new ArrayList();
                d54 d54Var5 = new d54();
                d54Var5.a(new pm(1, e54Var2, 0L));
                cd2.v(1, e54Var, 0L, d54Var5);
                d54 d54VarJ25 = cd2.j(arrayList7, d54Var5);
                d54VarJ25.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ25);
                d54 d54VarJ26 = cd2.j(arrayList7, d54VarJ25);
                d54VarJ26.a(new pm(2, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ26);
                arrayList7.add(d54VarJ26);
                arrayList2.addAll(arrayList7);
            }
            if (i3 == 3) {
                ArrayList arrayList8 = new ArrayList();
                d54 d54Var6 = new d54();
                d54Var6.a(new pm(1, e54Var2, 0L));
                d54Var6.a(new pm(1, e54Var4, 0L));
                d54Var6.a(new pm(2, e54Var, 0L));
                cd2.v(5, e54Var, 0L, d54Var6);
                d54 d54VarJ27 = cd2.j(arrayList8, d54Var6);
                d54VarJ27.a(new pm(1, e54Var2, 0L));
                d54VarJ27.a(new pm(1, e54Var4, 0L));
                d54VarJ27.a(new pm(3, e54Var, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ27);
                arrayList8.add(d54VarJ27);
                arrayList2.addAll(arrayList8);
            }
            arrayList.addAll(arrayList2);
            qk5 qk5Var = this.l;
            String str2 = this.i;
            if (((ExtraSupportedSurfaceCombinationsQuirk) qk5Var.S) == null) {
                listSingletonList = new ArrayList();
            } else {
                d54 d54Var7 = ExtraSupportedSurfaceCombinationsQuirk.a;
                String str3 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str3) || "heroqltetmo".equalsIgnoreCase(str3)) {
                    ArrayList arrayList9 = new ArrayList();
                    listSingletonList = arrayList9;
                    if (str2.equals("1")) {
                        arrayList9.add(ExtraSupportedSurfaceCombinationsQuirk.a);
                        listSingletonList = arrayList9;
                    }
                } else {
                    listSingletonList = ((!"google".equalsIgnoreCase(Build.BRAND) ? false : ExtraSupportedSurfaceCombinationsQuirk.c.contains(Build.MODEL.toUpperCase(Locale.US))) || ExtraSupportedSurfaceCombinationsQuirk.b()) ? Collections.singletonList(ExtraSupportedSurfaceCombinationsQuirk.b) : Collections.EMPTY_LIST;
                }
            }
            arrayList.addAll(listSingletonList);
            if (this.r) {
                ArrayList arrayList10 = this.b;
                ArrayList arrayList11 = new ArrayList();
                d54 d54Var8 = new d54();
                e54 e54Var5 = e54.ULTRA_MAXIMUM;
                d54Var8.a(new pm(2, e54Var5, 0L));
                d54Var8.a(new pm(1, e54Var2, 0L));
                cd2.v(1, e54Var3, 0L, d54Var8);
                d54 d54VarJ28 = cd2.j(arrayList11, d54Var8);
                d54VarJ28.a(new pm(3, e54Var5, 0L));
                d54VarJ28.a(new pm(1, e54Var2, 0L));
                cd2.v(1, e54Var3, 0L, d54VarJ28);
                d54 d54VarJ29 = cd2.j(arrayList11, d54VarJ28);
                d54VarJ29.a(new pm(5, e54Var5, 0L));
                d54VarJ29.a(new pm(1, e54Var2, 0L));
                cd2.v(1, e54Var3, 0L, d54VarJ29);
                d54 d54VarJ30 = cd2.j(arrayList11, d54VarJ29);
                d54VarJ30.a(new pm(2, e54Var5, 0L));
                d54VarJ30.a(new pm(1, e54Var2, 0L));
                cd2.v(3, e54Var, 0L, d54VarJ30);
                d54 d54VarJ31 = cd2.j(arrayList11, d54VarJ30);
                d54VarJ31.a(new pm(3, e54Var5, 0L));
                d54VarJ31.a(new pm(1, e54Var2, 0L));
                cd2.v(3, e54Var, 0L, d54VarJ31);
                d54 d54VarJ32 = cd2.j(arrayList11, d54VarJ31);
                d54VarJ32.a(new pm(5, e54Var5, 0L));
                d54VarJ32.a(new pm(1, e54Var2, 0L));
                cd2.v(3, e54Var, 0L, d54VarJ32);
                d54 d54VarJ33 = cd2.j(arrayList11, d54VarJ32);
                d54VarJ33.a(new pm(2, e54Var5, 0L));
                d54VarJ33.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ33);
                d54 d54VarJ34 = cd2.j(arrayList11, d54VarJ33);
                d54VarJ34.a(new pm(3, e54Var5, 0L));
                d54VarJ34.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ34);
                d54 d54VarJ35 = cd2.j(arrayList11, d54VarJ34);
                d54VarJ35.a(new pm(5, e54Var5, 0L));
                d54VarJ35.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ35);
                d54 d54VarJ36 = cd2.j(arrayList11, d54VarJ35);
                d54VarJ36.a(new pm(2, e54Var5, 0L));
                d54VarJ36.a(new pm(1, e54Var2, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ36);
                d54 d54VarJ37 = cd2.j(arrayList11, d54VarJ36);
                d54VarJ37.a(new pm(3, e54Var5, 0L));
                d54VarJ37.a(new pm(1, e54Var2, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ37);
                d54 d54VarJ38 = cd2.j(arrayList11, d54VarJ37);
                d54VarJ38.a(new pm(5, e54Var5, 0L));
                d54VarJ38.a(new pm(1, e54Var2, 0L));
                cd2.v(5, e54Var, 0L, d54VarJ38);
                arrayList11.add(d54VarJ38);
                arrayList10.addAll(arrayList11);
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.p = zHasSystemFeature;
            e54 e54Var6 = e54.s1440p;
            if (zHasSystemFeature) {
                ArrayList arrayList12 = this.c;
                ArrayList arrayList13 = new ArrayList();
                d54 d54Var9 = new d54();
                cd2.v(2, e54Var6, 0L, d54Var9);
                d54 d54VarJ39 = cd2.j(arrayList13, d54Var9);
                cd2.v(1, e54Var6, 0L, d54VarJ39);
                d54 d54VarJ40 = cd2.j(arrayList13, d54VarJ39);
                cd2.v(3, e54Var6, 0L, d54VarJ40);
                d54 d54VarJ41 = cd2.j(arrayList13, d54VarJ40);
                e54 e54Var7 = e54.s720p;
                d54VarJ41.a(new pm(2, e54Var7, 0L));
                cd2.v(3, e54Var6, 0L, d54VarJ41);
                d54 d54VarJ42 = cd2.j(arrayList13, d54VarJ41);
                d54VarJ42.a(new pm(1, e54Var7, 0L));
                cd2.v(3, e54Var6, 0L, d54VarJ42);
                d54 d54VarJ43 = cd2.j(arrayList13, d54VarJ42);
                d54VarJ43.a(new pm(2, e54Var7, 0L));
                cd2.v(2, e54Var6, 0L, d54VarJ43);
                d54 d54VarJ44 = cd2.j(arrayList13, d54VarJ43);
                d54VarJ44.a(new pm(2, e54Var7, 0L));
                cd2.v(1, e54Var6, 0L, d54VarJ44);
                d54 d54VarJ45 = cd2.j(arrayList13, d54VarJ44);
                d54VarJ45.a(new pm(1, e54Var7, 0L));
                cd2.v(2, e54Var6, 0L, d54VarJ45);
                d54 d54VarJ46 = cd2.j(arrayList13, d54VarJ45);
                d54VarJ46.a(new pm(1, e54Var7, 0L));
                cd2.v(1, e54Var6, 0L, d54VarJ46);
                arrayList13.add(d54VarJ46);
                arrayList12.addAll(arrayList13);
            }
            if (this.x.S) {
                ArrayList arrayList14 = this.f;
                ArrayList arrayList15 = new ArrayList();
                d54 d54Var10 = new d54();
                cd2.v(1, e54Var, 0L, d54Var10);
                d54 d54VarJ47 = cd2.j(arrayList15, d54Var10);
                cd2.v(2, e54Var, 0L, d54VarJ47);
                d54 d54VarJ48 = cd2.j(arrayList15, d54VarJ47);
                d54VarJ48.a(new pm(1, e54Var2, 0L));
                cd2.v(3, e54Var, 0L, d54VarJ48);
                d54 d54VarJ49 = cd2.j(arrayList15, d54VarJ48);
                d54VarJ49.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ49);
                d54 d54VarJ50 = cd2.j(arrayList15, d54VarJ49);
                d54VarJ50.a(new pm(2, e54Var2, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ50);
                d54 d54VarJ51 = cd2.j(arrayList15, d54VarJ50);
                d54VarJ51.a(new pm(1, e54Var2, 0L));
                cd2.v(1, e54Var3, 0L, d54VarJ51);
                d54 d54VarJ52 = cd2.j(arrayList15, d54VarJ51);
                d54VarJ52.a(new pm(1, e54Var2, 0L));
                d54VarJ52.a(new pm(1, e54Var3, 0L));
                cd2.v(2, e54Var3, 0L, d54VarJ52);
                d54 d54VarJ53 = cd2.j(arrayList15, d54VarJ52);
                d54VarJ53.a(new pm(1, e54Var2, 0L));
                d54VarJ53.a(new pm(1, e54Var3, 0L));
                cd2.v(3, e54Var3, 0L, d54VarJ53);
                arrayList15.add(d54VarJ53);
                arrayList14.addAll(arrayList15);
            }
            b11 b11Var = (b11) this.k.b().S;
            b11Var.getClass();
            try {
                outputFormats = ((StreamConfigurationMap) b11Var.S).getOutputFormats();
            } catch (IllegalArgumentException | NullPointerException unused) {
                ej5.i("StreamConfigurationMapCompatBaseImpl");
                outputFormats = null;
            }
            int[] iArr3 = outputFormats != null ? (int[]) outputFormats.clone() : null;
            if (iArr3 != null) {
                for (int i4 : iArr3) {
                    if (i4 == 4101) {
                        ArrayList arrayList16 = this.g;
                        ArrayList arrayList17 = new ArrayList();
                        d54 d54Var11 = new d54();
                        cd2.v(4, e54Var, 0L, d54Var11);
                        d54 d54VarJ54 = cd2.j(arrayList17, d54Var11);
                        d54VarJ54.a(new pm(1, e54Var2, 0L));
                        cd2.v(4, e54Var, 0L, d54VarJ54);
                        arrayList17.add(d54VarJ54);
                        arrayList16.addAll(arrayList17);
                        break;
                    }
                }
            }
            e20 e20Var = this.k;
            pl plVar = m14.a;
            int i5 = Build.VERSION.SDK_INT;
            boolean z4 = (i5 < 33 || (jArr = (long[]) e20Var.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
            this.q = z4;
            if (z4 && i5 >= 33) {
                ArrayList arrayList18 = this.h;
                ArrayList arrayList19 = new ArrayList();
                d54 d54Var12 = new d54();
                cd2.v(1, e54Var6, 4L, d54Var12);
                d54 d54VarJ55 = cd2.j(arrayList19, d54Var12);
                cd2.v(2, e54Var6, 4L, d54VarJ55);
                d54 d54VarJ56 = cd2.j(arrayList19, d54VarJ55);
                cd2.v(1, e54Var3, 3L, d54VarJ56);
                d54 d54VarJ57 = cd2.j(arrayList19, d54VarJ56);
                cd2.v(2, e54Var3, 3L, d54VarJ57);
                d54 d54VarJ58 = cd2.j(arrayList19, d54VarJ57);
                cd2.v(3, e54Var, 2L, d54VarJ58);
                d54 d54VarJ59 = cd2.j(arrayList19, d54VarJ58);
                cd2.v(2, e54Var, 2L, d54VarJ59);
                d54 d54VarJ60 = cd2.j(arrayList19, d54VarJ59);
                d54VarJ60.a(new pm(1, e54Var2, 1L));
                cd2.v(3, e54Var, 2L, d54VarJ60);
                d54 d54VarJ61 = cd2.j(arrayList19, d54VarJ60);
                d54VarJ61.a(new pm(1, e54Var2, 1L));
                cd2.v(2, e54Var, 2L, d54VarJ61);
                d54 d54VarJ62 = cd2.j(arrayList19, d54VarJ61);
                d54VarJ62.a(new pm(1, e54Var2, 1L));
                cd2.v(1, e54Var3, 3L, d54VarJ62);
                d54 d54VarJ63 = cd2.j(arrayList19, d54VarJ62);
                d54VarJ63.a(new pm(1, e54Var2, 1L));
                cd2.v(2, e54Var3, 3L, d54VarJ63);
                d54 d54VarJ64 = cd2.j(arrayList19, d54VarJ63);
                d54VarJ64.a(new pm(1, e54Var2, 1L));
                cd2.v(2, e54Var2, 1L, d54VarJ64);
                d54 d54VarJ65 = cd2.j(arrayList19, d54VarJ64);
                d54VarJ65.a(new pm(1, e54Var2, 1L));
                d54VarJ65.a(new pm(1, e54Var3, 3L));
                cd2.v(3, e54Var3, 2L, d54VarJ65);
                d54 d54VarJ66 = cd2.j(arrayList19, d54VarJ65);
                d54VarJ66.a(new pm(1, e54Var2, 1L));
                d54VarJ66.a(new pm(2, e54Var3, 3L));
                cd2.v(3, e54Var3, 2L, d54VarJ66);
                d54 d54VarJ67 = cd2.j(arrayList19, d54VarJ66);
                d54VarJ67.a(new pm(1, e54Var2, 1L));
                d54VarJ67.a(new pm(2, e54Var2, 1L));
                cd2.v(3, e54Var, 2L, d54VarJ67);
                arrayList19.add(d54VarJ67);
                arrayList18.addAll(arrayList19);
            }
            e20 e20Var2 = this.k;
            if (i5 < 33 || (iArr = (int[]) e20Var2.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) == null || iArr.length == 0) {
                z = false;
                break;
            }
            int length = iArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    z = false;
                    break;
                } else {
                    if (iArr[i6] == 2) {
                        z = true;
                        break;
                    }
                    i6++;
                }
            }
            if (z && Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList20 = this.d;
                ArrayList arrayList21 = new ArrayList();
                d54 d54Var13 = new d54();
                cd2.v(1, e54Var6, 0L, d54Var13);
                d54 d54VarJ68 = cd2.j(arrayList21, d54Var13);
                cd2.v(2, e54Var6, 0L, d54VarJ68);
                d54 d54VarJ69 = cd2.j(arrayList21, d54VarJ68);
                d54VarJ69.a(new pm(1, e54Var6, 0L));
                cd2.v(3, e54Var, 0L, d54VarJ69);
                d54 d54VarJ70 = cd2.j(arrayList21, d54VarJ69);
                d54VarJ70.a(new pm(2, e54Var6, 0L));
                cd2.v(3, e54Var, 0L, d54VarJ70);
                d54 d54VarJ71 = cd2.j(arrayList21, d54VarJ70);
                d54VarJ71.a(new pm(1, e54Var6, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ71);
                d54 d54VarJ72 = cd2.j(arrayList21, d54VarJ71);
                d54VarJ72.a(new pm(2, e54Var6, 0L));
                cd2.v(2, e54Var, 0L, d54VarJ72);
                d54 d54VarJ73 = cd2.j(arrayList21, d54VarJ72);
                d54VarJ73.a(new pm(1, e54Var2, 0L));
                cd2.v(1, e54Var6, 0L, d54VarJ73);
                d54 d54VarJ74 = cd2.j(arrayList21, d54VarJ73);
                d54VarJ74.a(new pm(2, e54Var2, 0L));
                cd2.v(1, e54Var6, 0L, d54VarJ74);
                d54 d54VarJ75 = cd2.j(arrayList21, d54VarJ74);
                d54VarJ75.a(new pm(1, e54Var2, 0L));
                cd2.v(2, e54Var6, 0L, d54VarJ75);
                d54 d54VarJ76 = cd2.j(arrayList21, d54VarJ75);
                d54VarJ76.a(new pm(2, e54Var2, 0L));
                cd2.v(2, e54Var6, 0L, d54VarJ76);
                arrayList21.add(d54VarJ76);
                arrayList20.addAll(arrayList21);
            }
            b();
        } catch (l10 e) {
            throw new n30(e);
        }
    }

    public static Size c(StreamConfigurationMap streamConfigurationMap, int i, boolean z) {
        Size[] highResolutionOutputSizes;
        Size[] outputSizes = i == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        wd0 wd0Var = new wd0(false);
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), wd0Var);
        Size size2 = qw3.a;
        if (z && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i)) != null && highResolutionOutputSizes.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), wd0Var);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), wd0Var);
    }

    public static int e(Range range, Range range2) {
        n26.f("Ranges must not intersect", (range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true);
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int f(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public final boolean a(om omVar, List list) {
        List list2;
        HashMap map = this.e;
        if (map.containsKey(omVar)) {
            list2 = (List) map.get(omVar);
        } else {
            ArrayList arrayList = new ArrayList();
            boolean z = omVar.d;
            int i = omVar.a;
            if (!z) {
                int i2 = omVar.b;
                if (i2 == 8) {
                    if (i != 1) {
                        ArrayList arrayList2 = this.a;
                        if (i != 2) {
                            if (omVar.c) {
                                arrayList2 = this.d;
                            }
                            arrayList.addAll(arrayList2);
                        } else {
                            arrayList.addAll(this.b);
                            arrayList.addAll(arrayList2);
                        }
                    } else {
                        arrayList = this.c;
                    }
                } else if (i2 == 10 && i == 0) {
                    arrayList.addAll(this.f);
                }
            } else if (i == 0) {
                arrayList.addAll(this.g);
            }
            map.put(omVar, arrayList);
            list2 = arrayList;
        }
        Iterator it = list2.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 = ((d54) it.next()).c(list) != null;
            if (z2) {
                break;
            }
        }
        return z2;
    }

    public final void b() {
        Size size;
        Size size2;
        Size size3;
        Size sizeE = this.u.e();
        try {
            int i = Integer.parseInt(this.i);
            b00 b00Var = this.j;
            CamcorderProfile camcorderProfileB = null;
            CamcorderProfile camcorderProfileB2 = b00Var.f(i, 1) ? b00Var.b(i, 1) : null;
            if (camcorderProfileB2 == null) {
                Size size4 = qw3.c;
                if (b00Var.f(i, 10)) {
                    camcorderProfileB = b00Var.b(i, 10);
                } else if (b00Var.f(i, 8)) {
                    camcorderProfileB = b00Var.b(i, 8);
                } else if (b00Var.f(i, 12)) {
                    camcorderProfileB = b00Var.b(i, 12);
                } else if (b00Var.f(i, 6)) {
                    camcorderProfileB = b00Var.b(i, 6);
                } else if (b00Var.f(i, 5)) {
                    camcorderProfileB = b00Var.b(i, 5);
                } else if (b00Var.f(i, 4)) {
                    camcorderProfileB = b00Var.b(i, 4);
                }
                if (camcorderProfileB != null) {
                    size2 = new Size(camcorderProfileB.videoFrameWidth, camcorderProfileB.videoFrameHeight);
                } else {
                    size3 = size4;
                }
                this.s = new um(qw3.b, new HashMap(), sizeE, new HashMap(), size3, new HashMap(), new HashMap());
            }
            size2 = new Size(camcorderProfileB2.videoFrameWidth, camcorderProfileB2.videoFrameHeight);
        } catch (NumberFormatException unused) {
            Size[] outputSizes = ((StreamConfigurationMap) ((b11) this.k.b().S).S).getOutputSizes(MediaRecorder.class);
            if (outputSizes == null) {
                size = qw3.c;
            } else {
                Arrays.sort(outputSizes, new wd0(true));
                int length = outputSizes.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        Size size5 = outputSizes[i2];
                        int width = size5.getWidth();
                        Size size6 = qw3.e;
                        if (width <= size6.getWidth() && size5.getHeight() <= size6.getHeight()) {
                            size2 = size5;
                            break;
                        }
                        i2++;
                    } else {
                        size = qw3.c;
                    }
                }
            }
            size2 = size;
            break;
        }
        size3 = size2;
        this.s = new um(qw3.b, new HashMap(), sizeE, new HashMap(), size3, new HashMap(), new HashMap());
    }

    public final List d(om omVar, List list) {
        pl plVar = m14.a;
        if (omVar.a != 0 || omVar.b != 8) {
            return null;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            List listC = ((d54) obj).c(list);
            if (listC != null) {
                return listC;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:298:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:308:0x07f1 A[LOOP:27: B:307:0x07ef->B:308:0x07f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:312:0x0807  */
    /* JADX WARN: Code duplicated, block: B:407:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:472:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:554:0x0d93  */
    /* JADX WARN: Code duplicated, block: B:556:0x0da5  */
    /* JADX WARN: Code duplicated, block: B:558:0x0db7  */
    /* JADX WARN: Code duplicated, block: B:560:0x0dc3  */
    /* JADX WARN: Code duplicated, block: B:562:0x0dc9  */
    /* JADX WARN: Code duplicated, block: B:564:0x0dd5  */
    /* JADX WARN: Code duplicated, block: B:566:0x0ddd  */
    /* JADX WARN: Code duplicated, block: B:574:0x0df9  */
    /* JADX WARN: Code duplicated, block: B:576:0x0dfd  */
    /* JADX WARN: Code duplicated, block: B:578:0x0e0a  */
    /* JADX WARN: Code duplicated, block: B:580:0x0e22  */
    /* JADX WARN: Code duplicated, block: B:629:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x084e A[EDGE_INSN: B:686:0x084e->B:317:0x084e BREAK  A[LOOP:25: B:267:0x06fd->B:315:0x081a, LOOP_LABEL: LOOP:25: B:267:0x06fd->B:315:0x081a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x081a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:0x0e35 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x0df3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x0ded A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:0x0de7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:0x0e2f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x023b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0245  */
    public final Pair g(int i, ArrayList arrayList, HashMap map, boolean z, boolean z2) {
        boolean z3;
        int i2;
        boolean z4;
        String str;
        HashMap map2;
        ArrayList arrayList2;
        int i3;
        HashMap map3;
        HashMap map4;
        ArrayList arrayList3;
        HashMap map5;
        HashMap map6;
        Range range;
        ArrayList arrayList4;
        List list;
        int i4;
        String str2;
        String str3;
        ArrayList arrayList5;
        int i5;
        ArrayList arrayList6;
        HashMap map7;
        HashMap map8;
        String str4;
        List list2;
        List list3;
        HashMap map9;
        Range range2;
        HashMap map10;
        int i6;
        int i7;
        HashMap map11;
        int i8;
        long j;
        HashMap map12;
        xv4 xv4Var;
        nm nmVar;
        h10 h10VarA;
        fl flVar;
        h10 h10VarA2;
        Size size;
        qc0 qc0Var;
        Range range3;
        e01 e01Var;
        Range range4;
        Range[] rangeArr;
        HashMap map13;
        List list4;
        long[] jArr;
        HashSet hashSet;
        int i9;
        Iterator it;
        int i10;
        int outputMinFrameDuration;
        Rational rational;
        Size sizeB;
        e01 e01Var2;
        String str5;
        int outputMinFrameDuration2;
        int i11;
        int i12;
        e01 e01VarL;
        Iterator it2;
        e01 e01Var3;
        e01 e01VarB;
        int i13;
        ArrayList arrayList7 = arrayList;
        e01 e01Var4 = e01.c;
        e01 e01Var5 = e01.d;
        int i14 = 0;
        mw0 mw0Var = this.u;
        mw0Var.b = mw0Var.a();
        if (this.s == null) {
            b();
        } else {
            Size sizeE = this.u.e();
            um umVar = this.s;
            this.s = new um(umVar.a, umVar.b, sizeE, umVar.d, umVar.e, umVar.f, umVar.g);
        }
        ArrayList arrayList8 = new ArrayList(map.keySet());
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        int size2 = arrayList8.size();
        int i15 = 0;
        while (i15 < size2) {
            Object obj = arrayList8.get(i15);
            i15++;
            Integer num = (Integer) ((xv4) obj).b(xv4.J, 0);
            num.getClass();
            if (!arrayList10.contains(num)) {
                arrayList10.add(num);
            }
        }
        Collections.sort(arrayList10);
        Collections.reverse(arrayList10);
        int size3 = arrayList10.size();
        int i16 = 0;
        while (i16 < size3) {
            Object obj2 = arrayList10.get(i16);
            i16++;
            int iIntValue = ((Integer) obj2).intValue();
            int size4 = arrayList8.size();
            int i17 = i14;
            while (i17 < size4) {
                Object obj3 = arrayList8.get(i17);
                i17++;
                xv4 xv4Var2 = (xv4) obj3;
                ArrayList arrayList11 = arrayList10;
                if (iIntValue == ((Integer) xv4Var2.b(xv4.J, 0)).intValue()) {
                    arrayList9.add(Integer.valueOf(arrayList8.indexOf(xv4Var2)));
                }
                arrayList10 = arrayList11;
                i14 = 0;
            }
        }
        ea eaVar = this.x;
        qk5 qk5Var = (qk5) eaVar.U;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size5 = arrayList7.size();
        int i18 = 0;
        while (i18 < size5) {
            Object obj4 = arrayList7.get(i18);
            i18++;
            linkedHashSet.add(((fl) obj4).d);
        }
        Set setB = ((h01) qk5Var.S).b();
        HashSet hashSet2 = new HashSet(setB);
        Iterator it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            ea.r(hashSet2, (e01) it3.next(), qk5Var);
        }
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        int size6 = arrayList9.size();
        int i19 = 0;
        while (i19 < size6) {
            Object obj5 = arrayList9.get(i19);
            int i20 = i19 + 1;
            xv4 xv4Var3 = (xv4) arrayList8.get(((Integer) obj5).intValue());
            e01 e01Var6 = (e01) xv4Var3.b(ss1.m, e01Var4);
            e01Var6.getClass();
            if (e01Var6.equals(e01Var4)) {
                arrayList14.add(xv4Var3);
                i13 = size6;
            } else {
                i13 = size6;
                int i21 = e01Var6.a;
                int i22 = e01Var6.b;
                if (i21 == 2 || ((i21 != 0 && i22 == 0) || (i21 == 0 && i22 != 0))) {
                    arrayList13.add(xv4Var3);
                } else {
                    arrayList12.add(xv4Var3);
                }
            }
            i19 = i20;
            size6 = i13;
        }
        HashMap map14 = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList15 = new ArrayList();
        arrayList15.addAll(arrayList12);
        arrayList15.addAll(arrayList13);
        arrayList15.addAll(arrayList14);
        int size7 = arrayList15.size();
        int i23 = 0;
        while (i23 < size7) {
            Object obj6 = arrayList15.get(i23);
            int i24 = i23 + 1;
            xv4 xv4Var4 = (xv4) obj6;
            ArrayList arrayList16 = arrayList15;
            e01 e01Var7 = (e01) xv4Var4.b(ss1.m, e01Var4);
            e01Var7.getClass();
            e01 e01Var8 = e01Var4;
            if (!e01Var7.b()) {
                int i25 = e01Var7.a;
                i11 = size7;
                int i26 = e01Var7.b;
                i12 = i24;
                if (i25 == 1 && i26 == 0) {
                    if (!hashSet2.contains(e01Var5)) {
                        e01VarL = null;
                        break;
                    }
                    e01VarL = e01Var5;
                } else {
                    e01VarL = ea.l(e01Var7, linkedHashSet, hashSet2);
                    if (e01VarL == null) {
                        e01VarL = ea.l(e01Var7, linkedHashSet2, hashSet2);
                        if (e01VarL != null) {
                            e01Var7.toString();
                            e01VarL.toString();
                            ej5.a("DynamicRangeResolver");
                        } else if (ea.e(e01Var7, e01Var5, hashSet2)) {
                            e01Var7.toString();
                            e01Var5.toString();
                            ej5.a("DynamicRangeResolver");
                            e01VarL = e01Var5;
                        } else if (i25 == 2 && (i26 == 10 || i26 == 0)) {
                            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                            if (Build.VERSION.SDK_INT >= 33 && (e01VarB = g01.b((e20) eaVar.T)) != null) {
                                linkedHashSet3.add(e01VarB);
                            }
                            linkedHashSet3.add(e01.e);
                            e01 e01VarL2 = ea.l(e01Var7, linkedHashSet3, hashSet2);
                            if (e01VarL2 == null) {
                                it2 = hashSet2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        e01VarL = null;
                                        break;
                                    }
                                    e01Var3 = (e01) it2.next();
                                    Iterator it4 = it2;
                                    n26.f("Candidate dynamic range must be fully specified.", e01Var3.b());
                                    if (!e01Var3.equals(e01Var5)) {
                                        e01Var7.toString();
                                        e01Var3.toString();
                                        ej5.a("DynamicRangeResolver");
                                        e01VarL = e01Var3;
                                        break;
                                    }
                                    it2 = it4;
                                }
                            } else {
                                e01Var7.toString();
                                e01VarL2.toString();
                                ej5.a("DynamicRangeResolver");
                                e01VarL = e01VarL2;
                            }
                        } else {
                            it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    e01VarL = null;
                                    break;
                                }
                                e01Var3 = (e01) it2.next();
                                Iterator it5 = it2;
                                n26.f("Candidate dynamic range must be fully specified.", e01Var3.b());
                                if (!e01Var3.equals(e01Var5) && ea.a(e01Var7, e01Var3)) {
                                    e01Var7.toString();
                                    e01Var3.toString();
                                    ej5.a("DynamicRangeResolver");
                                    e01VarL = e01Var3;
                                    break;
                                }
                                it2 = it5;
                            }
                        }
                    } else {
                        e01Var7.toString();
                        e01VarL.toString();
                        ej5.a("DynamicRangeResolver");
                    }
                }
            } else {
                if (!hashSet2.contains(e01Var7)) {
                    i11 = size7;
                    i12 = i24;
                    e01VarL = null;
                    break;
                }
                i11 = size7;
                i12 = i24;
                e01VarL = e01Var7;
            }
            if (e01VarL == null) {
                throw new IllegalArgumentException("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  " + ((String) xv4Var4.e(c94.C)) + "\nRequested dynamic range:\n  " + e01Var7 + "\nSupported dynamic ranges:\n  " + TextUtils.join("\n  ", setB) + "\nConstrained set of concurrent dynamic ranges:\n  " + TextUtils.join("\n  ", hashSet2));
            }
            ea.r(hashSet2, e01VarL, qk5Var);
            map14.put(xv4Var4, e01VarL);
            if (!linkedHashSet.contains(e01VarL)) {
                linkedHashSet2.add(e01VarL);
            }
            arrayList15 = arrayList16;
            e01Var4 = e01Var8;
            size7 = i11;
            i23 = i12;
        }
        int size8 = arrayList7.size();
        int i27 = 0;
        while (true) {
            if (i27 >= size8) {
                Iterator it6 = map.keySet().iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z3 = false;
                        break;
                    }
                    if (((xv4) it6.next()).p() == 4101) {
                    }
                }
            } else {
                Object obj7 = arrayList7.get(i27);
                i27++;
                if (((fl) obj7).b == 4101) {
                }
            }
            z3 = true;
            break;
        }
        HashMap map15 = map14;
        String str6 = this.i;
        Iterator it7 = map15.values().iterator();
        while (true) {
            if (!it7.hasNext()) {
                i2 = 8;
                break;
            }
            if (((e01) it7.next()).b == 10) {
                i2 = 10;
                break;
            }
        }
        if (i != 0 && z3) {
            throw new IllegalArgumentException(cd2.B("Camera device id is ", str6, ". Ultra HDR is not currently supported in ", i != 1 ? i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
        }
        if (i != 0 && i2 == 10) {
            throw new IllegalArgumentException(cd2.B("Camera device id is ", str6, ". 10 bit dynamic range is not currently supported in ", i != 1 ? i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
        }
        om omVar = new om(i, i2, z, z3);
        ArrayList arrayList17 = new ArrayList();
        int size9 = arrayList7.size();
        int i28 = 0;
        while (i28 < size9) {
            Object obj8 = arrayList7.get(i28);
            i28++;
            arrayList17.add(((fl) obj8).a);
        }
        wd0 wd0Var = new wd0(false);
        for (xv4 xv4Var5 : map.keySet()) {
            List list5 = (List) map.get(xv4Var5);
            HashMap map16 = map15;
            n26.a("No available output size is found for " + xv4Var5 + ".", (list5 == null || list5.isEmpty()) ? false : true);
            Size size10 = (Size) Collections.min(list5, wd0Var);
            int iP = xv4Var5.p();
            arrayList17.add(pm.b(omVar.a, iP, size10, i(iP)));
            map15 = map16;
        }
        HashMap map17 = map;
        HashMap map18 = map15;
        boolean zA = a(omVar, arrayList17);
        String str7 = " New configs: ";
        String str8 = "No supported surface combination is found for camera device - Id : ";
        if (!zA) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.i + ".  May be attempting to bind too many use cases. Existing surfaces: " + arrayList7 + " New configs: " + arrayList8);
        }
        int size11 = arrayList7.size();
        int i29 = 0;
        Range rangeIntersect = null;
        while (i29 < size11) {
            Object obj9 = arrayList7.get(i29);
            i29++;
            Range range5 = ((fl) obj9).g;
            if (rangeIntersect == null) {
                rangeIntersect = range5;
            } else if (range5 != null) {
                try {
                    rangeIntersect = rangeIntersect.intersect(range5);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        int size12 = arrayList9.size();
        Range range6 = rangeIntersect;
        int i30 = 0;
        while (i30 < size12) {
            Object obj10 = arrayList9.get(i30);
            i30++;
            String str9 = str8;
            boolean z5 = zA;
            Range rangeIntersect2 = (Range) ((xv4) arrayList8.get(((Integer) obj10).intValue())).b(xv4.K, null);
            if (range6 == null) {
                range6 = rangeIntersect2;
            } else if (rangeIntersect2 != null) {
                try {
                    rangeIntersect2 = range6.intersect(rangeIntersect2);
                    range6 = rangeIntersect2;
                } catch (IllegalArgumentException unused2) {
                }
            }
            str8 = str9;
            zA = z5;
        }
        String str10 = str8;
        boolean z6 = zA;
        HashMap map19 = new HashMap();
        Iterator it8 = map17.keySet().iterator();
        while (it8.hasNext()) {
            xv4 xv4Var6 = (xv4) it8.next();
            ArrayList arrayList18 = new ArrayList();
            HashMap map20 = new HashMap();
            for (Size size13 : (List) map17.get(xv4Var6)) {
                Iterator it9 = it8;
                Range range7 = range6;
                int iP2 = xv4Var6.p();
                e54 e54Var = pm.b(omVar.a, iP2, size13, i(iP2)).b;
                if (range7 != null) {
                    e01Var2 = e01Var5;
                    try {
                        str5 = str7;
                        try {
                            outputMinFrameDuration2 = (int) (1.0E9d / ((StreamConfigurationMap) this.k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(iP2, size13));
                        } catch (Exception unused3) {
                            outputMinFrameDuration2 = 0;
                        }
                    } catch (Exception unused4) {
                        str5 = str7;
                    }
                } else {
                    e01Var2 = e01Var5;
                    str5 = str7;
                    outputMinFrameDuration2 = Integer.MAX_VALUE;
                }
                Set hashSet3 = (Set) map20.get(e54Var);
                if (hashSet3 == null) {
                    hashSet3 = new HashSet();
                    map20.put(e54Var, hashSet3);
                }
                if (!hashSet3.contains(Integer.valueOf(outputMinFrameDuration2))) {
                    arrayList18.add(size13);
                    hashSet3.add(Integer.valueOf(outputMinFrameDuration2));
                }
                range6 = range7;
                it8 = it9;
                e01Var5 = e01Var2;
                str7 = str5;
            }
            map19.put(xv4Var6, arrayList18);
            map17 = map;
        }
        Range range8 = range6;
        e01 e01Var9 = e01Var5;
        String str11 = str7;
        ArrayList arrayList19 = new ArrayList();
        int size14 = arrayList9.size();
        int i31 = 0;
        while (i31 < size14) {
            Object obj11 = arrayList9.get(i31);
            i31++;
            xv4 xv4Var7 = (xv4) arrayList8.get(((Integer) obj11).intValue());
            List<Size> list6 = (List) map19.get(xv4Var7);
            int iP3 = xv4Var7.p();
            s14 s14Var = this.v;
            e20 e20Var = this.k;
            s14Var.getClass();
            if (((Nexus4AndroidLTargetAspectRatioQuirk) vu0.a.h(Nexus4AndroidLTargetAspectRatioQuirk.class)) == null && ((AspectRatioLegacyApi21Quirk) w56.d(e20Var).h(AspectRatioLegacyApi21Quirk.class)) == null) {
                rational = null;
            } else {
                Size size15 = (Size) i(256).f.get(256);
                rational = new Rational(size15.getWidth(), size15.getHeight());
            }
            if (rational != null) {
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                for (Size size16 : list6) {
                    if (ch.a(rational, size16)) {
                        arrayList20.add(size16);
                    } else {
                        arrayList21.add(size16);
                    }
                }
                arrayList21.addAll(0, arrayList20);
                list6 = arrayList21;
            }
            ka2 ka2Var = this.w;
            int iA = pm.a(iP3);
            if (ka2Var.a != null && (sizeB = ExtraCroppingQuirk.b(iA)) != null) {
                ArrayList arrayList22 = new ArrayList();
                arrayList22.add(sizeB);
                for (Size size17 : list6) {
                    if (!size17.equals(sizeB)) {
                        arrayList22.add(size17);
                    }
                }
                list6 = arrayList22;
            }
            arrayList19.add(list6);
        }
        int size18 = arrayList19.size();
        int i32 = 0;
        int size19 = 1;
        while (i32 < size18) {
            Object obj12 = arrayList19.get(i32);
            i32++;
            size19 *= ((List) obj12).size();
        }
        if (size19 == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList23 = new ArrayList();
        for (int i33 = 0; i33 < size19; i33++) {
            arrayList23.add(new ArrayList());
        }
        int size20 = size19 / ((List) arrayList19.get(0)).size();
        int i34 = size19;
        for (int i35 = 0; i35 < arrayList19.size(); i35++) {
            List list7 = (List) arrayList19.get(i35);
            for (int i36 = 0; i36 < size19; i36++) {
                ((List) arrayList23.get(i36)).add((Size) list7.get((i36 % i34) / size20));
            }
            if (i35 < arrayList19.size() - 1) {
                i34 = size20;
                size20 /= ((List) arrayList19.get(i35 + 1)).size();
            }
        }
        HashMap map21 = new HashMap();
        HashMap map22 = new HashMap();
        ArrayList arrayList24 = arrayList9;
        HashMap map23 = new HashMap();
        HashMap map24 = new HashMap();
        pl plVar = m14.a;
        int size21 = arrayList7.size();
        int i37 = 0;
        while (true) {
            if (i37 >= size21) {
                int size22 = arrayList8.size();
                int i38 = 0;
                while (true) {
                    if (i38 >= size22) {
                        z4 = false;
                        break;
                    }
                    Object obj13 = arrayList8.get(i38);
                    i38++;
                    xv4 xv4Var8 = (xv4) obj13;
                    if (m14.c(xv4Var8, xv4Var8.x())) {
                    }
                }
            } else {
                Object obj14 = arrayList7.get(i37);
                i37++;
                fl flVar2 = (fl) obj14;
                if (m14.c(flVar2.f, (zv4) flVar2.e.get(0))) {
                }
            }
            z4 = true;
            break;
        }
        int size23 = arrayList7.size();
        int i39 = 0;
        int iMin = Integer.MAX_VALUE;
        while (i39 < size23) {
            Object obj15 = arrayList7.get(i39);
            int i40 = i39 + 1;
            fl flVar3 = (fl) obj15;
            int i41 = size23;
            try {
                outputMinFrameDuration = (int) (1.0E9d / ((StreamConfigurationMap) this.k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(flVar3.b, flVar3.c));
            } catch (Exception unused5) {
                outputMinFrameDuration = 0;
            }
            iMin = Math.min(iMin, outputMinFrameDuration);
            arrayList7 = arrayList;
            size23 = i41;
            i39 = i40;
        }
        String str12 = "SurfaceConfig does not map to any use case";
        if (!this.q || z4) {
            str = str10;
            map2 = map21;
            arrayList2 = arrayList;
            i3 = iMin;
            map3 = map23;
            map4 = map24;
            arrayList3 = arrayList23;
            map5 = map22;
            map6 = map18;
            range = range8;
            arrayList4 = arrayList24;
            list = null;
        } else {
            int size24 = arrayList23.size();
            int i42 = 0;
            List list8 = null;
            loop25: while (true) {
                if (i42 >= size24) {
                    HashMap map25 = map21;
                    str = str10;
                    map2 = map25;
                    arrayList2 = arrayList;
                    i3 = iMin;
                    map3 = map23;
                    map4 = map24;
                    arrayList3 = arrayList23;
                    map5 = map22;
                    map6 = map18;
                    range = range8;
                    arrayList4 = arrayList24;
                    break;
                }
                int i43 = i42 + 1;
                HashMap map26 = map21;
                str = str10;
                map2 = map26;
                int i44 = size24;
                map6 = map18;
                range = range8;
                Pair pairH = h(i, arrayList, (List) arrayList23.get(i42), arrayList8, arrayList24, iMin, map23, map24);
                HashMap map27 = map24;
                int i45 = iMin;
                map3 = map23;
                map4 = map27;
                arrayList2 = arrayList;
                List listD = d(omVar, (List) pairH.first);
                if (listD != null) {
                    zv4 zv4Var = zv4.V;
                    arrayList4 = arrayList24;
                    i3 = i45;
                    int i46 = 0;
                    while (true) {
                        if (i46 < listD.size()) {
                            arrayList3 = arrayList23;
                            long j2 = ((pm) listD.get(i46)).c;
                            List list9 = listD;
                            if (map3.containsKey(Integer.valueOf(i46))) {
                                List list10 = ((fl) map3.get(Integer.valueOf(i46))).e;
                                i10 = i46;
                                map5 = map22;
                                if (m14.b(list10.size() == 1 ? (zv4) list10.get(0) : zv4Var, j2, list10)) {
                                    i46 = i10 + 1;
                                    arrayList23 = arrayList3;
                                    listD = list9;
                                    map22 = map5;
                                } else {
                                    list8 = null;
                                }
                            } else {
                                i10 = i46;
                                map5 = map22;
                                if (!map4.containsKey(Integer.valueOf(i10))) {
                                    throw new AssertionError("SurfaceConfig does not map to any use case");
                                }
                                xv4 xv4Var9 = (xv4) map4.get(Integer.valueOf(i10));
                                if (m14.b(xv4Var9.x(), j2, xv4Var9.x() == zv4Var ? (List) ((l14) xv4Var9).e(l14.S) : Collections.EMPTY_LIST)) {
                                    i46 = i10 + 1;
                                    arrayList23 = arrayList3;
                                    listD = list9;
                                    map22 = map5;
                                } else {
                                    list8 = null;
                                }
                            }
                        }
                        if (list8 != null) {
                            e20 e20Var2 = this.k;
                            if (Build.VERSION.SDK_INT >= 33 && (jArr = (long[]) e20Var2.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) != null && jArr.length != 0) {
                                hashSet = new HashSet();
                                for (long j3 : jArr) {
                                    hashSet.add(Long.valueOf(j3));
                                }
                                it = list8.iterator();
                                do {
                                    if (it.hasNext()) {
                                        break loop25;
                                    }
                                } while (hashSet.contains(Long.valueOf(((pm) it.next()).c)));
                            }
                            list8 = null;
                        }
                        map3.clear();
                        map4.clear();
                        map21 = map2;
                        str10 = str;
                        map24 = map4;
                        range8 = range;
                        arrayList24 = arrayList4;
                        i42 = i43;
                        arrayList23 = arrayList3;
                        map18 = map6;
                        map22 = map5;
                        size24 = i44;
                        map23 = map3;
                        iMin = i3;
                    }
                } else {
                    arrayList4 = arrayList24;
                    i3 = i45;
                }
                arrayList3 = arrayList23;
                map5 = map22;
                list8 = listD;
                if (list8 != null) {
                    e20 e20Var3 = this.k;
                    if (Build.VERSION.SDK_INT >= 33) {
                        hashSet = new HashSet();
                        while (i9 < r8) {
                            hashSet.add(Long.valueOf(j3));
                        }
                        it = list8.iterator();
                        do {
                            if (it.hasNext()) {
                                break loop25;
                                break loop25;
                            }
                        } while (hashSet.contains(Long.valueOf(((pm) it.next()).c)));
                    }
                    list8 = null;
                }
                map3.clear();
                map4.clear();
                map21 = map2;
                str10 = str;
                map24 = map4;
                range8 = range;
                arrayList24 = arrayList4;
                i42 = i43;
                arrayList23 = arrayList3;
                map18 = map6;
                map22 = map5;
                size24 = i44;
                map23 = map3;
                iMin = i3;
            }
            if (list8 == null && !z6) {
                throw new IllegalArgumentException(str + this.i + ".  May be attempting to bind too many use cases. Existing surfaces: " + arrayList2 + str11 + arrayList8);
            }
            list = list8;
        }
        int size25 = arrayList3.size();
        int i47 = Integer.MAX_VALUE;
        int i48 = 0;
        int iIntValue2 = Integer.MAX_VALUE;
        boolean z7 = false;
        boolean z8 = false;
        List list11 = null;
        List list12 = null;
        while (true) {
            if (i48 >= size25) {
                i4 = i47;
                str2 = str;
                str3 = str12;
                arrayList5 = arrayList4;
                i5 = 0;
                arrayList6 = arrayList2;
                map7 = map3;
                map8 = map4;
                str4 = str11;
                list2 = list11;
                list3 = list12;
                break;
            }
            ArrayList arrayList25 = arrayList3;
            int i49 = i48 + 1;
            List list13 = (List) arrayList25.get(i48);
            arrayList3 = arrayList25;
            str2 = str;
            int i50 = size25;
            i4 = i47;
            map7 = map3;
            int i51 = i3;
            arrayList6 = arrayList2;
            str3 = str12;
            map8 = map4;
            arrayList5 = arrayList4;
            str4 = str11;
            int i52 = iIntValue2;
            i5 = 0;
            Pair pairH2 = h(i, arrayList6, list13, arrayList8, arrayList5, i51, null, null);
            List list14 = (List) pairH2.first;
            iIntValue2 = ((Integer) pairH2.second).intValue();
            boolean z9 = range == null || i51 <= iIntValue2 || iIntValue2 >= ((Integer) range.getLower()).intValue();
            if (z7 || !a(omVar, list14)) {
                list4 = list13;
            } else {
                list4 = list13;
                if (i52 == Integer.MAX_VALUE || i52 < iIntValue2) {
                    i52 = iIntValue2;
                    list11 = list4;
                }
                if (z9) {
                    if (z8) {
                        list3 = list12;
                        list2 = list4;
                        break;
                    }
                    i52 = iIntValue2;
                    list11 = list4;
                    z7 = true;
                }
            }
            if (list != null && !z8 && d(omVar, list14) != null) {
                if (i4 == Integer.MAX_VALUE || i4 < iIntValue2) {
                    i4 = iIntValue2;
                    list12 = list4;
                }
                if (z9) {
                    i4 = iIntValue2;
                    if (z7) {
                        iIntValue2 = i52;
                        list2 = list11;
                        list3 = list4;
                        break;
                    }
                    list12 = list4;
                    z8 = true;
                } else {
                    continue;
                }
            }
            arrayList2 = arrayList6;
            iIntValue2 = i52;
            i47 = i4;
            map4 = map8;
            str11 = str4;
            str12 = str3;
            size25 = i50;
            arrayList4 = arrayList5;
            i3 = i51;
            map3 = map7;
            str = str2;
            i48 = i49;
        }
        if (list2 == null) {
            throw new IllegalArgumentException(str2 + this.i + " and Hardware level: " + this.m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + arrayList6 + str4 + arrayList8);
        }
        if (range != null) {
            Range range9 = nm.f;
            if (range.equals(range9) || (rangeArr = (Range[]) this.k.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) == null) {
                map9 = map8;
                range2 = range9;
            } else {
                Range range10 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), iIntValue2)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), iIntValue2)));
                int length = rangeArr.length;
                int iF = i5;
                Range range11 = range9;
                int i53 = iF;
                while (i53 < length) {
                    int i54 = i53;
                    Range range12 = rangeArr[i54];
                    int i55 = length;
                    if (iIntValue2 >= ((Integer) range12.getLower()).intValue()) {
                        if (range11.equals(nm.f)) {
                            range11 = range12;
                        }
                        if (range12.equals(range10)) {
                            range11 = range12;
                            break;
                        }
                        try {
                            int iF2 = f(range12.intersect(range10));
                            if (iF == 0) {
                                iF = iF2;
                                map13 = map8;
                            } else {
                                if (iF2 >= iF) {
                                    map13 = map8;
                                    double dF = f(range11.intersect(range10));
                                    try {
                                        double dF2 = f(range12.intersect(range10));
                                        double dF3 = dF2 / ((double) f(range12));
                                        double dF4 = dF / ((double) f(range11));
                                        if (dF2 > dF) {
                                            if (dF3 >= 0.5d || dF3 >= dF4) {
                                                range11 = range12;
                                            }
                                        } else if (dF2 == dF) {
                                            if (dF3 > dF4 || (dF3 == dF4 && ((Integer) range12.getLower()).intValue() > ((Integer) range11.getLower()).intValue())) {
                                                range11 = range12;
                                            }
                                        } else if (dF4 < 0.5d && dF3 > dF4) {
                                            range11 = range12;
                                        }
                                        iF = f(range10.intersect(range11));
                                    } catch (IllegalArgumentException unused6) {
                                        if (iF != 0 || (e(range12, range10) >= e(range11, range10) && (e(range12, range10) != e(range11, range10) || (((Integer) range12.getLower()).intValue() <= ((Integer) range11.getUpper()).intValue() && f(range12) >= f(range11))))) {
                                            iF = iF;
                                        } else {
                                            iF = iF;
                                        }
                                        i53 = i54 + 1;
                                        length = i55;
                                        map8 = map13;
                                    }
                                } else {
                                    map13 = map8;
                                }
                                range12 = range11;
                            }
                        } catch (IllegalArgumentException unused7) {
                            map13 = map8;
                        }
                        range11 = range12;
                    } else {
                        map13 = map8;
                    }
                    i53 = i54 + 1;
                    length = i55;
                    map8 = map13;
                }
                map9 = map8;
                range2 = range11;
            }
        } else {
            map9 = map8;
            range2 = null;
        }
        int size26 = arrayList8.size();
        int i56 = i5;
        while (i56 < size26) {
            Object obj16 = arrayList8.get(i56);
            int i57 = i56 + 1;
            xv4 xv4Var10 = (xv4) obj16;
            int i58 = size26;
            Size size27 = (Size) list2.get(arrayList5.indexOf(Integer.valueOf(arrayList8.indexOf(xv4Var10))));
            Range range13 = nm.f;
            ArrayList arrayList26 = arrayList5;
            qc0 qc0Var2 = new qc0(5);
            if (size27 == null) {
                throw new NullPointerException("Null resolution");
            }
            qc0Var2.S = size27;
            Range range14 = nm.f;
            if (range14 == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            qc0Var2.U = range14;
            e01 e01Var10 = e01Var9;
            qc0Var2.T = e01Var10;
            qc0Var2.W = Boolean.FALSE;
            map6 = map6;
            e01 e01Var11 = (e01) map6.get(xv4Var10);
            e01Var11.getClass();
            qc0Var2.T = e01Var11;
            co2 co2VarJ = co2.j();
            pl plVar2 = h10.V;
            if (xv4Var10.h(plVar2)) {
                co2VarJ.m(plVar2, (Long) xv4Var10.e(plVar2));
            }
            pl plVar3 = xv4.L;
            if (xv4Var10.h(plVar3)) {
                co2VarJ.m(plVar3, (Boolean) xv4Var10.e(plVar3));
            }
            pl plVar4 = ls1.S;
            if (xv4Var10.h(plVar4)) {
                co2VarJ.m(plVar4, (Integer) xv4Var10.e(plVar4));
            }
            pl plVar5 = ss1.l;
            if (xv4Var10.h(plVar5)) {
                co2VarJ.m(plVar5, (Integer) xv4Var10.e(plVar5));
            }
            qc0Var2.V = new h10(co2VarJ, 15);
            qc0Var2.W = Boolean.valueOf(z2);
            if (range2 != null) {
                qc0Var2.U = range2;
            }
            map5.put(xv4Var10, qc0Var2.c());
            e01Var9 = e01Var10;
            i56 = i57;
            arrayList5 = arrayList26;
            size26 = i58;
        }
        e01 e01Var12 = e01Var9;
        HashMap map28 = map5;
        if (list == null || iIntValue2 != i4 || list2.size() != list3.size()) {
            map10 = map2;
            break;
        }
        int i59 = i5;
        while (true) {
            if (i59 >= list2.size()) {
                e20 e20Var4 = this.k;
                if (Build.VERSION.SDK_INT >= 33) {
                    ArrayList arrayList27 = new ArrayList(map28.keySet());
                    int size28 = arrayList6.size();
                    int i60 = i5;
                    while (i60 < size28) {
                        Object obj17 = arrayList6.get(i60);
                        i60++;
                        ((fl) obj17).f.getClass();
                    }
                    int size29 = arrayList27.size();
                    int i61 = i5;
                    while (i61 < size29) {
                        Object obj18 = arrayList27.get(i61);
                        i61++;
                        nm nmVar2 = (nm) map28.get((xv4) obj18);
                        nmVar2.getClass();
                        nmVar2.d.getClass();
                    }
                    long[] jArr2 = (long[]) e20Var4.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
                    if (jArr2 != null && jArr2.length != 0) {
                        HashSet hashSet4 = new HashSet();
                        int length2 = jArr2.length;
                        for (int i62 = i5; i62 < length2; i62++) {
                            hashSet4.add(Long.valueOf(jArr2[i62]));
                        }
                        HashSet hashSet5 = new HashSet();
                        Iterator it10 = arrayList6.iterator();
                        long j4 = 0;
                        if (it10.hasNext()) {
                            fl flVar4 = (fl) it10.next();
                            gg0 gg0Var = flVar4.f;
                            pl plVar6 = h10.V;
                            if (gg0Var.h(plVar6) && ((Long) flVar4.f.e(plVar6)).longValue() != 0) {
                                i7 = i5;
                                i6 = 1;
                            } else {
                                i6 = i5;
                                i7 = 1;
                            }
                        } else {
                            i6 = i5;
                            i7 = i6;
                        }
                        int size30 = arrayList27.size();
                        int i63 = i6;
                        int i64 = i5;
                        while (i64 < size30) {
                            Object obj19 = arrayList27.get(i64);
                            int i65 = i64 + 1;
                            long j5 = j4;
                            xv4 xv4Var11 = (xv4) obj19;
                            pl plVar7 = h10.V;
                            int i66 = i7;
                            if (xv4Var11.h(plVar7)) {
                                Long l = (Long) xv4Var11.e(plVar7);
                                if (l.longValue() != j5) {
                                    if (i66 != 0) {
                                        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                    }
                                    hashSet5.add(l);
                                    i7 = i66;
                                    i63 = 1;
                                } else if (i63 != 0) {
                                    throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                }
                                i64 = i65;
                                j4 = j5;
                            } else if (i63 != 0) {
                                throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                            }
                            i7 = 1;
                            i64 = i65;
                            j4 = j5;
                        }
                        if (i7 != 0) {
                            map10 = map2;
                            i8 = i5;
                            while (i8 < list.size()) {
                                j = ((pm) list.get(i8)).c;
                                if (map7.containsKey(Integer.valueOf(i8))) {
                                    flVar = (fl) map7.get(Integer.valueOf(i8));
                                    h10VarA2 = m14.a(flVar.f, j);
                                    if (h10VarA2 != null) {
                                        size = flVar.c;
                                        Range range15 = nm.f;
                                        qc0Var = new qc0(5);
                                        if (size != null) {
                                            throw new NullPointerException("Null resolution");
                                        }
                                        qc0Var.S = size;
                                        range3 = nm.f;
                                        if (range3 != null) {
                                            throw new NullPointerException("Null expectedFrameRateRange");
                                        }
                                        qc0Var.U = range3;
                                        qc0Var.T = e01Var12;
                                        qc0Var.W = Boolean.FALSE;
                                        e01Var = flVar.d;
                                        if (e01Var != null) {
                                            throw new NullPointerException("Null dynamicRange");
                                        }
                                        qc0Var.T = e01Var;
                                        qc0Var.V = h10VarA2;
                                        range4 = flVar.g;
                                        if (range4 != null) {
                                            qc0Var.U = range4;
                                        }
                                        map10.put(flVar, qc0Var.c());
                                    }
                                    map12 = map9;
                                } else {
                                    map12 = map9;
                                    if (map12.containsKey(Integer.valueOf(i8))) {
                                        throw new AssertionError(str3);
                                    }
                                    xv4Var = (xv4) map12.get(Integer.valueOf(i8));
                                    nmVar = (nm) map28.get(xv4Var);
                                    h10VarA = m14.a(nmVar.d, j);
                                    if (h10VarA != null) {
                                        qc0 qc0VarA = nmVar.a();
                                        qc0VarA.V = h10VarA;
                                        map28.put(xv4Var, qc0VarA.c());
                                    }
                                }
                                i8++;
                                map9 = map12;
                            }
                            break;
                            break;
                        }
                        Iterator it11 = hashSet5.iterator();
                        do {
                            if (!it11.hasNext()) {
                                int size31 = arrayList6.size();
                                int i67 = i5;
                                while (i67 < size31) {
                                    Object obj20 = arrayList6.get(i67);
                                    i67++;
                                    fl flVar5 = (fl) obj20;
                                    gg0 gg0Var2 = flVar5.f;
                                    h10 h10VarA3 = m14.a(gg0Var2, ((Long) gg0Var2.e(h10.V)).longValue());
                                    if (h10VarA3 != null) {
                                        Size size32 = flVar5.c;
                                        Range range16 = nm.f;
                                        qc0 qc0Var3 = new qc0(5);
                                        if (size32 == null) {
                                            throw new NullPointerException("Null resolution");
                                        }
                                        qc0Var3.S = size32;
                                        Range range17 = nm.f;
                                        if (range17 == null) {
                                            throw new NullPointerException("Null expectedFrameRateRange");
                                        }
                                        qc0Var3.U = range17;
                                        qc0Var3.T = e01Var12;
                                        qc0Var3.W = Boolean.FALSE;
                                        e01 e01Var13 = flVar5.d;
                                        if (e01Var13 == null) {
                                            throw new NullPointerException("Null dynamicRange");
                                        }
                                        qc0Var3.T = e01Var13;
                                        qc0Var3.V = h10VarA3;
                                        Range range18 = flVar5.g;
                                        if (range18 != null) {
                                            qc0Var3.U = range18;
                                        }
                                        map11 = map2;
                                        map11.put(flVar5, qc0Var3.c());
                                    } else {
                                        map11 = map2;
                                    }
                                    map2 = map11;
                                }
                                map10 = map2;
                                int size33 = arrayList27.size();
                                int i68 = i5;
                                while (i68 < size33) {
                                    Object obj21 = arrayList27.get(i68);
                                    i68++;
                                    xv4 xv4Var12 = (xv4) obj21;
                                    nm nmVar3 = (nm) map28.get(xv4Var12);
                                    gg0 gg0Var3 = nmVar3.d;
                                    h10 h10VarA4 = m14.a(gg0Var3, ((Long) gg0Var3.e(h10.V)).longValue());
                                    if (h10VarA4 != null) {
                                        qc0 qc0VarA2 = nmVar3.a();
                                        qc0VarA2.V = h10VarA4;
                                        map28.put(xv4Var12, qc0VarA2.c());
                                    }
                                }
                                break;
                            }
                        } while (hashSet4.contains((Long) it11.next()));
                        map10 = map2;
                        i8 = i5;
                        while (i8 < list.size()) {
                            j = ((pm) list.get(i8)).c;
                            if (map7.containsKey(Integer.valueOf(i8))) {
                                flVar = (fl) map7.get(Integer.valueOf(i8));
                                h10VarA2 = m14.a(flVar.f, j);
                                if (h10VarA2 != null) {
                                    size = flVar.c;
                                    Range range19 = nm.f;
                                    qc0Var = new qc0(5);
                                    if (size != null) {
                                        throw new NullPointerException("Null resolution");
                                    }
                                    qc0Var.S = size;
                                    range3 = nm.f;
                                    if (range3 != null) {
                                        throw new NullPointerException("Null expectedFrameRateRange");
                                    }
                                    qc0Var.U = range3;
                                    qc0Var.T = e01Var12;
                                    qc0Var.W = Boolean.FALSE;
                                    e01Var = flVar.d;
                                    if (e01Var != null) {
                                        throw new NullPointerException("Null dynamicRange");
                                    }
                                    qc0Var.T = e01Var;
                                    qc0Var.V = h10VarA2;
                                    range4 = flVar.g;
                                    if (range4 != null) {
                                        qc0Var.U = range4;
                                    }
                                    map10.put(flVar, qc0Var.c());
                                }
                                map12 = map9;
                            } else {
                                map12 = map9;
                                if (map12.containsKey(Integer.valueOf(i8))) {
                                    throw new AssertionError(str3);
                                }
                                xv4Var = (xv4) map12.get(Integer.valueOf(i8));
                                nmVar = (nm) map28.get(xv4Var);
                                h10VarA = m14.a(nmVar.d, j);
                                if (h10VarA != null) {
                                    qc0 qc0VarA3 = nmVar.a();
                                    qc0VarA3.V = h10VarA;
                                    map28.put(xv4Var, qc0VarA3.c());
                                }
                            }
                            i8++;
                            map9 = map12;
                        }
                        break;
                        break;
                    }
                    map10 = map2;
                    i8 = i5;
                    while (i8 < list.size()) {
                        j = ((pm) list.get(i8)).c;
                        if (map7.containsKey(Integer.valueOf(i8))) {
                            flVar = (fl) map7.get(Integer.valueOf(i8));
                            h10VarA2 = m14.a(flVar.f, j);
                            if (h10VarA2 != null) {
                                size = flVar.c;
                                Range range110 = nm.f;
                                qc0Var = new qc0(5);
                                if (size != null) {
                                    throw new NullPointerException("Null resolution");
                                }
                                qc0Var.S = size;
                                range3 = nm.f;
                                if (range3 != null) {
                                    throw new NullPointerException("Null expectedFrameRateRange");
                                }
                                qc0Var.U = range3;
                                qc0Var.T = e01Var12;
                                qc0Var.W = Boolean.FALSE;
                                e01Var = flVar.d;
                                if (e01Var != null) {
                                    throw new NullPointerException("Null dynamicRange");
                                }
                                qc0Var.T = e01Var;
                                qc0Var.V = h10VarA2;
                                range4 = flVar.g;
                                if (range4 != null) {
                                    qc0Var.U = range4;
                                }
                                map10.put(flVar, qc0Var.c());
                            }
                            map12 = map9;
                        } else {
                            map12 = map9;
                            if (map12.containsKey(Integer.valueOf(i8))) {
                                throw new AssertionError(str3);
                            }
                            xv4Var = (xv4) map12.get(Integer.valueOf(i8));
                            nmVar = (nm) map28.get(xv4Var);
                            h10VarA = m14.a(nmVar.d, j);
                            if (h10VarA != null) {
                                qc0 qc0VarA4 = nmVar.a();
                                qc0VarA4.V = h10VarA;
                                map28.put(xv4Var, qc0VarA4.c());
                            }
                        }
                        i8++;
                        map9 = map12;
                    }
                    break;
                    break;
                }
                map10 = map2;
                i8 = i5;
                while (i8 < list.size()) {
                    j = ((pm) list.get(i8)).c;
                    if (map7.containsKey(Integer.valueOf(i8))) {
                        flVar = (fl) map7.get(Integer.valueOf(i8));
                        h10VarA2 = m14.a(flVar.f, j);
                        if (h10VarA2 != null) {
                            size = flVar.c;
                            Range range111 = nm.f;
                            qc0Var = new qc0(5);
                            if (size != null) {
                                throw new NullPointerException("Null resolution");
                            }
                            qc0Var.S = size;
                            range3 = nm.f;
                            if (range3 != null) {
                                throw new NullPointerException("Null expectedFrameRateRange");
                            }
                            qc0Var.U = range3;
                            qc0Var.T = e01Var12;
                            qc0Var.W = Boolean.FALSE;
                            e01Var = flVar.d;
                            if (e01Var != null) {
                                throw new NullPointerException("Null dynamicRange");
                            }
                            qc0Var.T = e01Var;
                            qc0Var.V = h10VarA2;
                            range4 = flVar.g;
                            if (range4 != null) {
                                qc0Var.U = range4;
                            }
                            map10.put(flVar, qc0Var.c());
                        }
                        map12 = map9;
                    } else {
                        map12 = map9;
                        if (map12.containsKey(Integer.valueOf(i8))) {
                            throw new AssertionError(str3);
                        }
                        xv4Var = (xv4) map12.get(Integer.valueOf(i8));
                        nmVar = (nm) map28.get(xv4Var);
                        h10VarA = m14.a(nmVar.d, j);
                        if (h10VarA != null) {
                            qc0 qc0VarA5 = nmVar.a();
                            qc0VarA5.V = h10VarA;
                            map28.put(xv4Var, qc0VarA5.c());
                        }
                    }
                    i8++;
                    map9 = map12;
                }
                break;
            }
            if (!((Size) list2.get(i59)).equals(list3.get(i59))) {
                map10 = map2;
                break;
            }
            i59++;
        }
        return new Pair(map28, map10);
    }

    public final Pair h(int i, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i2, HashMap map, HashMap map2) {
        int outputMinFrameDuration;
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            fl flVar = (fl) obj;
            arrayList4.add(flVar.a);
            if (map != null) {
                map.put(Integer.valueOf(arrayList4.size() - 1), flVar);
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            Size size2 = (Size) list.get(i4);
            xv4 xv4Var = (xv4) arrayList2.get(((Integer) arrayList3.get(i4)).intValue());
            int iP = xv4Var.p();
            arrayList4.add(pm.b(i, iP, size2, i(iP)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList4.size() - 1), xv4Var);
            }
            try {
                outputMinFrameDuration = (int) (1.0E9d / ((StreamConfigurationMap) this.k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(xv4Var.p(), size2));
            } catch (Exception unused) {
                outputMinFrameDuration = 0;
            }
            i2 = Math.min(i2, outputMinFrameDuration);
        }
        return new Pair(arrayList4, Integer.valueOf(i2));
    }

    public final um i(int i) {
        StreamConfigurationMap streamConfigurationMap;
        Integer numValueOf = Integer.valueOf(i);
        ArrayList arrayList = this.t;
        if (!arrayList.contains(numValueOf)) {
            j(this.s.b, qw3.d, i);
            j(this.s.d, qw3.f, i);
            HashMap map = this.s.f;
            e20 e20Var = this.k;
            Size sizeC = c((StreamConfigurationMap) ((b11) e20Var.b().S).S, i, true);
            if (sizeC != null) {
                map.put(Integer.valueOf(i), sizeC);
            }
            HashMap map2 = this.s.g;
            if (Build.VERSION.SDK_INT >= 31 && this.r && (streamConfigurationMap = (StreamConfigurationMap) e20Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) != null) {
                map2.put(Integer.valueOf(i), c(streamConfigurationMap, i, true));
            }
            arrayList.add(Integer.valueOf(i));
        }
        return this.s;
    }

    public final void j(HashMap map, Size size, int i) {
        if (this.p) {
            Size sizeC = c((StreamConfigurationMap) ((b11) this.k.b().S).S, i, false);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeC != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeC), new wd0(false));
            }
            map.put(numValueOf, size);
        }
    }
}
