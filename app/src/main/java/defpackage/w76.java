package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class w76 {
    public static qw2 a(String str) {
        int iH = c24.H(str, "-->", 0, false, 6);
        if (iH < 0) {
            return null;
        }
        String strSubstring = str.substring(0, iH);
        xv1.e(strSubstring, "substring(...)");
        String string = c24.p0(strSubstring).toString();
        String strSubstring2 = str.substring(iH + 3);
        xv1.e(strSubstring2, "substring(...)");
        String string2 = c24.p0(strSubstring2).toString();
        int length = string2.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = string2.charAt(i);
            if (!Character.isDigit(cCharAt) && cCharAt != ':' && cCharAt != '.' && cCharAt != ',') {
                string2 = string2.substring(0, i);
                xv1.e(string2, "substring(...)");
                break;
            }
        }
        Long lB = b(string);
        Long lB2 = b(string2);
        if (lB != null && lB2 != null) {
            return new qw2(lB, lB2);
        }
        b92 b92VarB = b34.l.b(str);
        if (b92VarB == null) {
            return null;
        }
        return new qw2(f((String) ((z82) b92VarB.a()).get(1)), f((String) ((z82) b92VarB.a()).get(2)));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static Long b(String str) {
        long j;
        long[] jArr = new long[4];
        int length = str.length();
        boolean z = false;
        long j2 = -1;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if ('0' > cCharAt || cCharAt >= ':') {
                if (cCharAt != ':' || z) {
                    if ((cCharAt != ',' && cCharAt != '.') || z || j2 < 0) {
                        return null;
                    }
                    jArr[i2] = j2;
                    i2++;
                    z = true;
                } else {
                    if (j2 < 0 || i2 >= 2) {
                        return null;
                    }
                    jArr[i2] = j2;
                    i2++;
                }
                j2 = -1;
            } else {
                if (j2 < 0) {
                    j2 = 0;
                }
                j2 = (j2 * ((long) 10)) + ((long) (cCharAt - '0'));
                if (z) {
                    i++;
                }
            }
        }
        if (!z || j2 < 0 || i == 0 || i > 3) {
            return null;
        }
        if (i != 1) {
            if (i == 2) {
                j = 10;
            }
            if (i2 != 2) {
                return Long.valueOf((((jArr[0] * ((long) 60)) + jArr[1]) * ((long) 1000)) + j2);
            }
            if (i2 != 3) {
                return null;
            }
            return Long.valueOf((((jArr[1] * ((long) 60)) + (jArr[0] * ((long) 3600)) + jArr[2]) * ((long) 1000)) + j2);
        }
        j = 100;
        j2 *= j;
        if (i2 != 2) {
            return Long.valueOf((((jArr[0] * ((long) 60)) + jArr[1]) * ((long) 1000)) + j2);
        }
        if (i2 != 3) {
            return null;
        }
        return Long.valueOf((((jArr[1] * ((long) 60)) + (jArr[0] * ((long) 3600)) + jArr[2]) * ((long) 1000)) + j2);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static ArrayList d(String str) {
        boolean z;
        Object objA;
        CharSequence charSequence;
        xv1.f(str, "raw");
        boolean z2 = false;
        char c = '\n';
        String strS = c24.S(k24.r(k24.q(str, "\r\n", "\n", false), '\r', '\n'), "\\uFEFF");
        ArrayList arrayList = new ArrayList(512);
        byte b = 1;
        List listZ = c24.Z(strS, new char[]{'\n'}, 6);
        int i = 0;
        while (i < listZ.size()) {
            qw2 qw2VarA = a((String) listZ.get(i));
            if (qw2VarA == null) {
                i++;
            } else {
                Long l = (Long) qw2VarA.R;
                Long l2 = (Long) qw2VarA.S;
                StringBuilder sb = new StringBuilder();
                int i2 = i + 1;
                while (i2 < listZ.size() && !c24.J((CharSequence) listZ.get(i2))) {
                    if (sb.length() > 0) {
                        sb.append(c);
                    }
                    sb.append((String) listZ.get(i2));
                    i2++;
                }
                if (l == null || l2 == null || l2.longValue() <= l.longValue() || sb.length() <= 0) {
                    z = z2 ? 1 : 0;
                } else {
                    long jLongValue = l.longValue();
                    long jLongValue2 = l2.longValue();
                    String string = sb.toString();
                    xv1.e(string, "toString(...)");
                    String string2 = c24.p0(b34.m.e(string, "")).toString();
                    boolean zX = c24.x(string2, '<');
                    CharSequence charSequence2 = string2;
                    if (zX) {
                        try {
                            objA = on1.a(k24.q(string2, "\n", "<br>", z2), z2 ? 1 : 0);
                        } catch (Throwable th) {
                            objA = o56.a(th);
                        }
                        Throwable thA = em3.a(objA);
                        Object objE = objA;
                        if (thA != null) {
                            objE = b34.n.e(string2, "");
                        }
                        charSequence2 = (CharSequence) objE;
                    }
                    int length = charSequence2.length();
                    int i3 = z2 ? 1 : 0;
                    int i4 = i3 == true ? 1 : 0;
                    int i5 = i4;
                    while (i4 < length) {
                        byte directionality = Character.getDirectionality(charSequence2.charAt(i4));
                        if (directionality == b || directionality == 2) {
                            i5++;
                        } else if (directionality == 0) {
                            i3++;
                        }
                        i4++;
                        b = 1;
                    }
                    if (i5 == 0 || i5 <= i3) {
                        z = false;
                        charSequence = charSequence2;
                    } else {
                        z = false;
                        z = false;
                        if (charSequence2.length() > 0) {
                            char cCharAt = charSequence2.charAt(0);
                            charSequence = charSequence2;
                            if (cCharAt != 8207) {
                                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((char) 8207).append(charSequence2);
                                xv1.e(spannableStringBuilderAppend, "append(...)");
                                charSequence = spannableStringBuilderAppend;
                            }
                        } else {
                            SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append((char) 8207).append(charSequence2);
                            xv1.e(spannableStringBuilderAppend2, "append(...)");
                            charSequence = spannableStringBuilderAppend2;
                        }
                    }
                    arrayList.add(new a34(jLongValue, jLongValue2, charSequence));
                }
                z2 = z;
                i = i2;
                c = '\n';
                b = 1;
            }
        }
        if (arrayList.size() > 1) {
            nc0.E(arrayList, new p42(21));
        }
        return arrayList;
    }

    public static ArrayList e(String str) {
        xv1.f(str, "raw");
        String strR = k24.r(k24.q(str, "\r\n", "\n", false), '\r', '\n');
        ArrayList arrayList = new ArrayList(512);
        List listZ = c24.Z(strR, new char[]{'\n'}, 6);
        int i = 0;
        while (i < listZ.size()) {
            qw2 qw2VarA = a((String) listZ.get(i));
            if (qw2VarA == null) {
                i++;
            } else {
                Long l = (Long) qw2VarA.R;
                Long l2 = (Long) qw2VarA.S;
                int i2 = i + 1;
                int i3 = i2;
                boolean z = false;
                while (i3 < listZ.size() && !c24.J((CharSequence) listZ.get(i3))) {
                    i3++;
                    z = true;
                }
                if (l != null && l2 != null && l2.longValue() > l.longValue() && z) {
                    arrayList.add(new a34(l.longValue(), l2.longValue(), (CharSequence) listZ.get(i2)));
                }
                i = i3;
            }
        }
        if (arrayList.size() > 1) {
            nc0.E(arrayList, new p42(22));
        }
        return arrayList;
    }

    public static Long f(String str) {
        b92 b92VarB = b34.k.b(str);
        if (b92VarB == null) {
            return null;
        }
        String str2 = (String) ((z82) b92VarB.a()).get(4);
        return Long.valueOf(((Long.parseLong((String) ((z82) b92VarB.a()).get(3)) + (Long.parseLong((String) ((z82) b92VarB.a()).get(2)) * ((long) 60)) + (Long.parseLong((String) ((z82) b92VarB.a()).get(1)) * ((long) 3600))) * ((long) 1000)) + (str2.length() == 2 ? Long.parseLong(str2) * ((long) 10) : Long.parseLong(str2)));
    }

    public abstract void c(dv3 dv3Var, float f, float f2);
}
