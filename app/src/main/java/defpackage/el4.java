package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class el4 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final hl4 f;
    public final String[] g;
    public final String h;
    public final String i;
    public final el4 j;
    public final HashMap k;
    public final HashMap l;
    public ArrayList m;

    public el4(String str, String str2, long j, long j2, hl4 hl4Var, String[] strArr, String str3, String str4, el4 el4Var) {
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = hl4Var;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        str3.getClass();
        this.h = str3;
        this.j = el4Var;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public static el4 a(String str) {
        return new el4(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            el0 el0Var = new el0();
            el0Var.a = new SpannableStringBuilder();
            treeMap.put(str, el0Var);
        }
        CharSequence charSequence = ((el0) treeMap.get(str)).a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final el4 b(int i) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (el4) arrayList.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z) {
        String str = this.a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z || zEquals || (zEquals2 && this.i != null)) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i = 0; i < this.m.size(); i++) {
            ((el4) this.m.get(i)).d(treeSet, z || zEquals);
        }
    }

    public final boolean f(long j) {
        long j2 = this.d;
        long j3 = this.e;
        if (j2 == -9223372036854775807L && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    public final void g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j) && "div".equals(this.a) && (str2 = this.i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i = 0; i < c(); i++) {
            b(i).g(j, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    public final void h(long j, Map map, HashMap map2, String str, TreeMap treeMap) {
        int i;
        el4 el4Var;
        hl4 hl4VarE;
        int i2;
        int i3;
        int i4;
        int i5;
        Map map3 = map;
        if (f(j)) {
            String str2 = this.h;
            String str3 = "".equals(str2) ? str : str2;
            for (Map.Entry entry : this.l.entrySet()) {
                String str4 = (String) entry.getKey();
                HashMap map4 = this.k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    el0 el0Var = (el0) treeMap.get(str4);
                    el0Var.getClass();
                    gl4 gl4Var = (gl4) map2.get(str3);
                    gl4Var.getClass();
                    int i6 = gl4Var.j;
                    hl4 hl4VarE2 = w96.e(this.f, this.g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) el0Var.a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        el0Var.a = spannableStringBuilder;
                    }
                    if (hl4VarE2 != null) {
                        int i7 = hl4VarE2.h;
                        int i8 = 1;
                        if (((i7 == -1 && hl4VarE2.i == -1) ? -1 : (i7 == 1 ? (char) 1 : (char) 0) | (hl4VarE2.i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i9 = hl4VarE2.h;
                            if (i9 != -1) {
                                if (i9 == i8) {
                                    i3 = i8;
                                } else {
                                    i3 = 0;
                                }
                                if (hl4VarE2.i == i8) {
                                    i4 = 2;
                                } else {
                                    i4 = 0;
                                }
                                i5 = i3 | i4;
                            } else if (hl4VarE2.i == -1) {
                                i5 = -1;
                                i8 = 1;
                            } else {
                                i8 = 1;
                                if (i9 == i8) {
                                    i3 = i8;
                                } else {
                                    i3 = 0;
                                }
                                if (hl4VarE2.i == i8) {
                                    i4 = 2;
                                } else {
                                    i4 = 0;
                                }
                                i5 = i3 | i4;
                            }
                            StyleSpan styleSpan = new StyleSpan(i5);
                            i = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i = 33;
                        }
                        if (hl4VarE2.f == i8) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i);
                        }
                        if (hl4VarE2.g == i8) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i);
                        }
                        if (hl4VarE2.c) {
                            if (!hl4VarE2.c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            b76.a(spannableStringBuilder, new ForegroundColorSpan(hl4VarE2.b), iIntValue, iIntValue2);
                        }
                        if (hl4VarE2.e) {
                            if (!hl4VarE2.e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            b76.a(spannableStringBuilder, new BackgroundColorSpan(hl4VarE2.d), iIntValue, iIntValue2);
                        }
                        if (hl4VarE2.a != null) {
                            b76.a(spannableStringBuilder, new TypefaceSpan(hl4VarE2.a), iIntValue, iIntValue2);
                        }
                        z94 z94Var = hl4VarE2.r;
                        if (z94Var != null) {
                            int i10 = z94Var.a;
                            if (i10 == -1) {
                                i10 = (i6 == 2 || i6 == 1) ? 3 : 1;
                                i2 = 1;
                            } else {
                                i2 = z94Var.b;
                            }
                            int i11 = z94Var.c;
                            if (i11 == -2) {
                                i11 = 1;
                            }
                            b76.a(spannableStringBuilder, new aa4(i10, i2, i11), iIntValue, iIntValue2);
                        }
                        int i12 = hl4VarE2.m;
                        if (i12 == 2) {
                            el4 el4Var2 = this.j;
                            while (true) {
                                if (el4Var2 == null) {
                                    el4Var2 = null;
                                    break;
                                }
                                hl4 hl4VarE3 = w96.e(el4Var2.f, el4Var2.g, map3);
                                if (hl4VarE3 != null && hl4VarE3.m == 1) {
                                    break;
                                } else {
                                    el4Var2 = el4Var2.j;
                                }
                            }
                            if (el4Var2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(el4Var2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        el4Var = null;
                                        break;
                                    }
                                    el4 el4Var3 = (el4) arrayDeque.pop();
                                    hl4 hl4VarE4 = w96.e(el4Var3.f, el4Var3.g, map3);
                                    if (hl4VarE4 != null && hl4VarE4.m == 3) {
                                        el4Var = el4Var3;
                                        break;
                                    }
                                    for (int iC = el4Var3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(el4Var3.b(iC));
                                    }
                                }
                                if (el4Var != null) {
                                    if (el4Var.c() != 1 || el4Var.b(0).b == null) {
                                        qi5.f("Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = el4Var.b(0).b;
                                        int i13 = lw4.a;
                                        hl4 hl4VarE5 = w96.e(el4Var.f, el4Var.g, map3);
                                        int i14 = hl4VarE5 != null ? hl4VarE5.n : -1;
                                        if (i14 == -1 && (hl4VarE = w96.e(el4Var2.f, el4Var2.g, map3)) != null) {
                                            i14 = hl4VarE.n;
                                        }
                                        spannableStringBuilder.setSpan(new vn3(str5, i14), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                        } else if (i12 == 3 || i12 == 4) {
                            spannableStringBuilder.setSpan(new jt0(), iIntValue, iIntValue2, 33);
                        }
                        if (hl4VarE2.q == 1) {
                            b76.a(spannableStringBuilder, new gn1(), iIntValue, iIntValue2);
                        }
                        int i15 = hl4VarE2.j;
                        if (i15 == 1) {
                            b76.a(spannableStringBuilder, new AbsoluteSizeSpan((int) hl4VarE2.k, true), iIntValue, iIntValue2);
                        } else if (i15 == 2) {
                            b76.a(spannableStringBuilder, new RelativeSizeSpan(hl4VarE2.k), iIntValue, iIntValue2);
                        } else if (i15 == 3) {
                            b76.a(spannableStringBuilder, new RelativeSizeSpan(hl4VarE2.k / 100.0f), iIntValue, iIntValue2);
                        }
                        if ("p".equals(this.a)) {
                            float f = hl4VarE2.s;
                            if (f != Float.MAX_VALUE) {
                                el0Var.q = (f * (-90.0f)) / 100.0f;
                            }
                            Layout.Alignment alignment = hl4VarE2.o;
                            if (alignment != null) {
                                el0Var.c = alignment;
                            }
                            Layout.Alignment alignment2 = hl4VarE2.p;
                            if (alignment2 != null) {
                                el0Var.d = alignment2;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            int i16 = 0;
            while (i16 < c()) {
                b(i16).h(j, map3, map2, str3, treeMap);
                i16++;
                map3 = map;
            }
        }
    }

    public final void i(long j, boolean z, String str, TreeMap treeMap) {
        HashMap map = this.k;
        map.clear();
        HashMap map2 = this.l;
        map2.clear();
        String str2 = this.a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.c && z) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((el0) entry.getValue()).a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i = 0; i < c(); i++) {
                b(i).i(j, z || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((el0) entry2.getValue()).a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
