package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gz3 implements q34 {
    public static final Pattern X = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean R;
    public final fz3 S;
    public LinkedHashMap U;
    public float V = -3.4028235E38f;
    public float W = -3.4028235E38f;
    public final jx2 T = new jx2();

    public gz3(List list) {
        if (list == null || list.isEmpty()) {
            this.R = false;
            this.S = null;
            return;
        }
        this.R = true;
        String strM = lw4.m((byte[]) list.get(0));
        r26.c(strM.startsWith("Format:"));
        fz3 fz3VarB = fz3.b(strM);
        fz3VarB.getClass();
        this.S = fz3VarB;
        b(new jx2((byte[]) list.get(1)), v80.c);
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i, Long.valueOf(j));
        arrayList2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i - 1)));
        return i;
    }

    public static long c(String str) {
        Matcher matcher = X.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        int i = lw4.a;
        return (Long.parseLong(matcher.group(4)) * ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02c4  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(jx2 jx2Var, Charset charset) {
        int i;
        jz3 jz3Var;
        while (true) {
            String strH = jx2Var.h(charset);
            if (strH == null) {
                return;
            }
            int i2 = 2;
            int i3 = 0;
            char c = '[';
            if ("[Script Info]".equalsIgnoreCase(strH)) {
                while (true) {
                    String strH2 = jx2Var.h(charset);
                    if (strH2 == null || (jx2Var.a() != 0 && jx2Var.c(charset) == '[')) {
                        break;
                    }
                    String[] strArrSplit = strH2.split(":");
                    if (strArrSplit.length == 2) {
                        String strB = p26.b(strArrSplit[0].trim());
                        strB.getClass();
                        if (strB.equals("playresx")) {
                            this.V = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strB.equals("playresy")) {
                            try {
                                this.W = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strH)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    hz3 hz3Var = null;
                    while (true) {
                        String strH3 = jx2Var.h(charset);
                        if (strH3 != null && (jx2Var.a() == 0 || jx2Var.c(charset) != c)) {
                            int i4 = -1;
                            if (strH3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strH3.substring(7), ",");
                                int i5 = -1;
                                int i6 = -1;
                                int i7 = -1;
                                int i8 = -1;
                                int i9 = -1;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                int i13 = -1;
                                int i14 = -1;
                                for (int i15 = i3; i15 < strArrSplit2.length; i15++) {
                                    String strB2 = p26.b(strArrSplit2[i15].trim());
                                    strB2.getClass();
                                    switch (strB2.hashCode()) {
                                        case -1178781136:
                                            i = strB2.equals("italic") ? i3 : -1;
                                            break;
                                        case -1026963764:
                                            i = strB2.equals("underline") ? 1 : -1;
                                            break;
                                        case -192095652:
                                            i = strB2.equals("strikeout") ? i2 : -1;
                                            break;
                                        case -70925746:
                                            i = strB2.equals("primarycolour") ? 3 : -1;
                                            break;
                                        case 3029637:
                                            i = strB2.equals("bold") ? 4 : -1;
                                            break;
                                        case 3373707:
                                            i = strB2.equals("name") ? 5 : -1;
                                            break;
                                        case 366554320:
                                            i = strB2.equals("fontsize") ? 6 : -1;
                                            break;
                                        case 767321349:
                                            i = strB2.equals("borderstyle") ? 7 : -1;
                                            break;
                                        case 1767875043:
                                            i = strB2.equals("alignment") ? 8 : -1;
                                            break;
                                        case 1988365454:
                                            i = strB2.equals("outlinecolour") ? 9 : -1;
                                            break;
                                        default:
                                            i = -1;
                                            break;
                                    }
                                    switch (i) {
                                        case 0:
                                            i11 = i15;
                                            break;
                                        case 1:
                                            i12 = i15;
                                            break;
                                        case 2:
                                            i13 = i15;
                                            break;
                                        case 3:
                                            i7 = i15;
                                            break;
                                        case 4:
                                            i10 = i15;
                                            break;
                                        case 5:
                                            i5 = i15;
                                            break;
                                        case 6:
                                            i9 = i15;
                                            break;
                                        case 7:
                                            i14 = i15;
                                            break;
                                        case 8:
                                            i6 = i15;
                                            break;
                                        case 9:
                                            i8 = i15;
                                            break;
                                    }
                                }
                                if (i5 != -1) {
                                    hz3Var = new hz3(i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, strArrSplit2.length);
                                }
                            } else {
                                if (strH3.startsWith("Style:")) {
                                    if (hz3Var == null) {
                                        qi5.g("Skipping 'Style:' line before 'Format:' line: ".concat(strH3));
                                    } else {
                                        r26.c(strH3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strH3.substring(6), ",");
                                        int length = strArrSplit3.length;
                                        int i16 = hz3Var.k;
                                        if (length != i16) {
                                            int length2 = strArrSplit3.length;
                                            int i17 = lw4.a;
                                            Locale locale = Locale.US;
                                            StringBuilder sbK = sc0.k(i16, length2, "Skipping malformed 'Style:' line (expected ", " values, found ", "): '");
                                            sbK.append(strH3);
                                            sbK.append("'");
                                            qi5.g(sbK.toString());
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[hz3Var.a].trim();
                                                int i18 = hz3Var.b;
                                                int iA = i18 != -1 ? jz3.a(strArrSplit3[i18].trim()) : -1;
                                                int i19 = hz3Var.c;
                                                Integer numC = i19 != -1 ? jz3.c(strArrSplit3[i19].trim()) : null;
                                                int i20 = hz3Var.d;
                                                Integer numC2 = i20 != -1 ? jz3.c(strArrSplit3[i20].trim()) : null;
                                                int i21 = hz3Var.e;
                                                float f = -3.4028235E38f;
                                                if (i21 != -1) {
                                                    String strTrim2 = strArrSplit3[i21].trim();
                                                    try {
                                                        f = Float.parseFloat(strTrim2);
                                                    } catch (NumberFormatException e) {
                                                        qi5.h("Failed to parse font size: '" + strTrim2 + "'", e);
                                                    }
                                                }
                                                float f2 = f;
                                                int i22 = hz3Var.f;
                                                boolean z = i22 != -1 && jz3.b(strArrSplit3[i22].trim());
                                                int i23 = hz3Var.g;
                                                boolean z2 = i23 != -1 && jz3.b(strArrSplit3[i23].trim());
                                                int i24 = hz3Var.h;
                                                boolean z3 = i24 != -1 && jz3.b(strArrSplit3[i24].trim());
                                                int i25 = hz3Var.i;
                                                boolean z4 = i25 != -1 && jz3.b(strArrSplit3[i25].trim());
                                                int i26 = hz3Var.j;
                                                if (i26 != -1) {
                                                    String strTrim3 = strArrSplit3[i26].trim();
                                                    try {
                                                        int i27 = Integer.parseInt(strTrim3.trim());
                                                        if (i27 == 1 || i27 == 3) {
                                                            i4 = i27;
                                                        } else {
                                                            qi5.g("Ignoring unknown BorderStyle: " + strTrim3);
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                }
                                                jz3Var = new jz3(strTrim, iA, numC, numC2, f2, z, z2, z3, z4, i4);
                                            } catch (RuntimeException e2) {
                                                qi5.h("Skipping malformed 'Style:' line: '" + strH3 + "'", e2);
                                                jz3Var = null;
                                            }
                                            if (jz3Var != null) {
                                                linkedHashMap.put(jz3Var.a, jz3Var);
                                            }
                                        }
                                        jz3Var = null;
                                        if (jz3Var != null) {
                                            linkedHashMap.put(jz3Var.a, jz3Var);
                                        }
                                    }
                                }
                                i2 = 2;
                                i3 = 0;
                                c = '[';
                            }
                        }
                    }
                }
                this.U = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strH)) {
                qi5.f("[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strH)) {
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.q34
    public final void q(byte[] bArr, int i, int i2, p34 p34Var, ri0 ri0Var) {
        long j;
        SpannableString spannableString;
        int i3;
        float f;
        int i4;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i5;
        int i6;
        int i7;
        float f2;
        float f3;
        float f4;
        int i8;
        int i9;
        float f5;
        int i10;
        float f6;
        int i11;
        int i12;
        int iA;
        int i13;
        gz3 gz3Var = this;
        long j2 = p34Var.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jx2 jx2Var = gz3Var.T;
        jx2Var.E(i + i2, bArr);
        jx2Var.G(i);
        Charset charsetC = jx2Var.C();
        if (charsetC == null) {
            charsetC = v80.c;
        }
        boolean z = gz3Var.R;
        if (!z) {
            gz3Var.b(jx2Var, charsetC);
        }
        fz3 fz3VarB = z ? gz3Var.S : null;
        while (true) {
            String strH = jx2Var.h(charsetC);
            if (strH == null) {
                long j3 = j2;
                ArrayList arrayList3 = (j3 == -9223372036854775807L || !p34Var.a) ? null : new ArrayList();
                int i14 = 0;
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    List list = (List) arrayList.get(i15);
                    if (!list.isEmpty() || i15 == 0) {
                        if (i15 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i15)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i15 + 1)).longValue() - ((Long) arrayList2.get(i15)).longValue();
                        if (j3 == -9223372036854775807L || jLongValue >= j3) {
                            ri0Var.accept(new kl0(jLongValue, jLongValue2, list));
                        } else if (arrayList3 != null) {
                            arrayList3.add(new kl0(jLongValue, jLongValue2, list));
                        }
                    }
                }
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i14 < size) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        ri0Var.accept((kl0) obj);
                    }
                    return;
                }
                return;
            }
            if (strH.startsWith("Format:")) {
                fz3VarB = fz3.b(strH);
            } else {
                if (strH.startsWith("Dialogue:")) {
                    if (fz3VarB == null) {
                        qi5.g("Skipping dialogue line before complete format: ".concat(strH));
                    } else {
                        int i16 = fz3VarB.e;
                        r26.c(strH.startsWith("Dialogue:"));
                        String[] strArrSplit = strH.substring(9).split(",", i16);
                        if (strArrSplit.length != i16) {
                            qi5.g("Skipping dialogue line with fewer columns than format: ".concat(strH));
                        } else {
                            long jC = c(strArrSplit[fz3VarB.a]);
                            if (jC == -9223372036854775807L) {
                                qi5.g("Skipping invalid timing: ".concat(strH));
                            } else {
                                j = j2;
                                long jC2 = c(strArrSplit[fz3VarB.b]);
                                if (jC2 == -9223372036854775807L) {
                                    qi5.g("Skipping invalid timing: ".concat(strH));
                                    fz3VarB = fz3VarB;
                                    jx2Var = jx2Var;
                                } else {
                                    LinkedHashMap linkedHashMap = gz3Var.U;
                                    jz3 jz3Var = (linkedHashMap == null || (i13 = fz3VarB.c) == -1) ? null : (jz3) linkedHashMap.get(strArrSplit[i13].trim());
                                    String str = strArrSplit[fz3VarB.d];
                                    Matcher matcher = iz3.a.matcher(str);
                                    int i17 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        Charset charset = charsetC;
                                        String strGroup = matcher.group(1);
                                        Matcher matcher2 = matcher;
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = iz3.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused) {
                                        }
                                        try {
                                            Matcher matcher3 = iz3.d.matcher(strGroup);
                                            if (matcher3.find()) {
                                                String strGroup2 = matcher3.group(1);
                                                strGroup2.getClass();
                                                iA = jz3.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i17 = iA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        matcher = matcher2;
                                        charsetC = charset;
                                    }
                                    charsetC = charsetC;
                                    String strReplace = iz3.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f7 = gz3Var.V;
                                    float f8 = gz3Var.W;
                                    SpannableString spannableString2 = new SpannableString(strReplace);
                                    if (jz3Var != null) {
                                        boolean z2 = jz3Var.g;
                                        Integer num = jz3Var.d;
                                        Integer num2 = jz3Var.c;
                                        if (num2 != null) {
                                            i8 = 33;
                                            i9 = 0;
                                            spannableString2.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString2.length(), 33);
                                        } else {
                                            i8 = 33;
                                            i9 = 0;
                                        }
                                        if (jz3Var.j == 3 && num != null) {
                                            spannableString2.setSpan(new BackgroundColorSpan(num.intValue()), i9, spannableString2.length(), i8);
                                        }
                                        float f9 = jz3Var.e;
                                        if (f9 == -3.4028235E38f || f8 == -3.4028235E38f) {
                                            f5 = -3.4028235E38f;
                                            i10 = Integer.MIN_VALUE;
                                        } else {
                                            f5 = f9 / f8;
                                            i10 = 1;
                                        }
                                        boolean z3 = jz3Var.f;
                                        if (z3 && z2) {
                                            f6 = f5;
                                            i11 = i10;
                                            i12 = 33;
                                            i3 = 0;
                                            spannableString2.setSpan(new StyleSpan(3), 0, spannableString2.length(), 33);
                                            spannableString = spannableString2;
                                        } else {
                                            f6 = f5;
                                            i11 = i10;
                                            i12 = 33;
                                            i3 = 0;
                                            if (z3) {
                                                spannableString = spannableString2;
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else {
                                                spannableString = spannableString2;
                                                if (z2 != 0) {
                                                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                }
                                            }
                                        }
                                        if (jz3Var.h) {
                                            spannableString.setSpan(new UnderlineSpan(), i3, spannableString.length(), i12);
                                        }
                                        if (jz3Var.i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i3, spannableString.length(), i12);
                                        }
                                        f = f6;
                                        i4 = i11;
                                    } else {
                                        fz3VarB = fz3VarB;
                                        jx2Var = jx2Var;
                                        spannableString = spannableString2;
                                        i3 = 0;
                                        f = -3.4028235E38f;
                                        i4 = Integer.MIN_VALUE;
                                    }
                                    if (i17 == -1) {
                                        i17 = jz3Var != null ? jz3Var.b : -1;
                                    }
                                    switch (i17) {
                                        case 0:
                                        default:
                                            cd2.w(i17, "Unknown alignment: ");
                                        case -1:
                                            alignment2 = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            alignment2 = alignment;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            alignment2 = alignment;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            alignment2 = alignment;
                                            break;
                                    }
                                    int i18 = Integer.MIN_VALUE;
                                    switch (i17) {
                                        case 0:
                                        default:
                                            cd2.w(i17, "Unknown alignment: ");
                                        case -1:
                                            i5 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i5 = i3;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i5 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i5 = 2;
                                            break;
                                    }
                                    switch (i17) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            cd2.w(i17, "Unknown alignment: ");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i18 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i18 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i18 = i3;
                                            break;
                                    }
                                    if (pointF == 0 || f8 == -3.4028235E38f || f7 == -3.4028235E38f) {
                                        float f10 = 0.95f;
                                        if (i5 != 0) {
                                            i7 = 1;
                                            if (i5 != 1) {
                                                i6 = 2;
                                                f2 = i5 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i6 = 2;
                                                f2 = 0.5f;
                                            }
                                        } else {
                                            i6 = 2;
                                            i7 = 1;
                                            f2 = 0.05f;
                                        }
                                        if (i18 == 0) {
                                            f10 = 0.05f;
                                        } else if (i18 == i7) {
                                            f10 = 0.5f;
                                        } else if (i18 != i6) {
                                            f10 = -3.4028235E38f;
                                        }
                                        f3 = f10;
                                        f4 = f2;
                                    } else {
                                        float f11 = pointF.x / f7;
                                        f3 = pointF.y / f8;
                                        f4 = f11;
                                    }
                                    fl0 fl0Var = new fl0(spannableString, alignment2, null, null, f3, i3, i18, f4, i5, i4, f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
                                    int iA2 = a(jC2, arrayList2, arrayList);
                                    for (int iA3 = a(jC, arrayList2, arrayList); iA3 < iA2; iA3++) {
                                        ((List) arrayList.get(iA3)).add(fl0Var);
                                    }
                                }
                            }
                        }
                    }
                    j = j2;
                    fz3VarB = fz3VarB;
                    jx2Var = jx2Var;
                } else {
                    j = j2;
                    fz3VarB = fz3VarB;
                    jx2Var = jx2Var;
                }
                gz3Var = this;
                charsetC = charsetC;
                j2 = j;
                fz3VarB = fz3VarB;
                jx2Var = jx2Var;
            }
        }
    }

    @Override // defpackage.q34
    public final int s() {
        return 1;
    }
}
