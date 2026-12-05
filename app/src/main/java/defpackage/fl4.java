package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fl4 implements q34 {
    public static final Pattern S = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern T = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern U = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern V = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern W = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    public static final Pattern X = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern Y = Pattern.compile("^(\\d+) (\\d+)$");
    public static final bq3 Z = new bq3(1, 30.0f, 1);
    public final XmlPullParserFactory R;

    public fl4() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.R = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static hl4 a(hl4 hl4Var) {
        return hl4Var == null ? new hl4() : hl4Var;
    }

    public static boolean b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals(TMDb3.Params.Key.REGION) || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int c(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = Y.matcher(attributeValue);
        if (!matcher.matches()) {
            qi5.g("Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z = true;
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i2 = Integer.parseInt(strGroup2);
            if (i == 0 || i2 == 0) {
                z = false;
            }
            r26.b("Invalid cell resolution " + i + " " + i2, z);
            return i2;
        } catch (NumberFormatException unused) {
            qi5.g("Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void d(String str, hl4 hl4Var) throws e34 {
        Matcher matcher;
        int i = lw4.a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = U;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new e34(sc0.h(new StringBuilder("Invalid number of entries for fontSize: "), strArrSplit.length, "."));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            qi5.g("Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new e34(cd2.p("Invalid expression for fontSize: '", str, "'."));
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                hl4Var.j = 3;
                break;
            case "em":
                hl4Var.j = 2;
                break;
            case "px":
                hl4Var.j = 1;
                break;
            default:
                throw new e34(cd2.p("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        hl4Var.k = Float.parseFloat(strGroup2);
    }

    public static bq3 e(XmlPullParser xmlPullParser) {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i2 = lw4.a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            r26.b("frameRateMultiplier doesn't have 2 parts", strArrSplit.length == 2);
            f = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f = 1.0f;
        }
        bq3 bq3Var = Z;
        int i3 = bq3Var.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i3 = Integer.parseInt(attributeValue3);
        }
        int i4 = bq3Var.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i4 = Integer.parseInt(attributeValue4);
        }
        return new bq3(i3, i * f, i4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x011b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0123  */
    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    /* JADX WARN: Code duplicated, block: B:54:0x0165  */
    /* JADX WARN: Code duplicated, block: B:57:0x016e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0171  */
    /* JADX WARN: Code duplicated, block: B:59:0x0178  */
    /* JADX WARN: Code duplicated, block: B:62:0x0188  */
    /* JADX WARN: Code duplicated, block: B:65:0x0197  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01be A[PHI: r13
  0x01be: PHI (r13v2 int) = (r13v1 int), (r13v0 int) binds: [B:81:0x01c1, B:77:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e4  */
    public static void f(XmlPullParser xmlPullParser, HashMap map, int i, ru0 ru0Var, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strB;
        float f;
        float f2;
        String strB2;
        Matcher matcher;
        Matcher matcher2;
        float f3;
        float f4;
        String strB3;
        int i2;
        String strB4;
        int i3;
        gl4 gl4Var;
        String strB5;
        String strB6;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (t72.d(xmlPullParser, "style")) {
                String strB7 = t72.b(xmlPullParser, "style");
                hl4 hl4VarI = i(xmlPullParser, new hl4());
                if (strB7 != null) {
                    String strTrim = strB7.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i4 = lw4.a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str : strArrSplit) {
                        hl4VarI.a((hl4) map.get(str));
                    }
                }
                String str2 = hl4VarI.l;
                if (str2 != null) {
                    map.put(str2, hl4VarI);
                }
            } else if (t72.d(xmlPullParser, TMDb3.Params.Key.REGION)) {
                String strB8 = t72.b(xmlPullParser, TranslateLanguage.INDONESIAN);
                if (strB8 != null) {
                    String strB9 = t72.b(xmlPullParser, "origin");
                    if (strB9 != null) {
                        Pattern pattern = W;
                        Matcher matcher3 = pattern.matcher(strB9);
                        Pattern pattern2 = X;
                        Matcher matcher4 = pattern2.matcher(strB9);
                        int i5 = 2;
                        if (matcher3.matches()) {
                            try {
                                String strGroup = matcher3.group(1);
                                strGroup.getClass();
                                float f5 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher3.group(2);
                                strGroup2.getClass();
                                f = Float.parseFloat(strGroup2) / 100.0f;
                                f2 = f5;
                                strB2 = t72.b(xmlPullParser, "extent");
                                if (strB2 != null) {
                                    matcher = pattern.matcher(strB2);
                                    matcher2 = pattern2.matcher(strB2);
                                    if (matcher.matches()) {
                                        try {
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            f3 = Float.parseFloat(strGroup3) / 100.0f;
                                            String strGroup4 = matcher.group(2);
                                            strGroup4.getClass();
                                            f4 = Float.parseFloat(strGroup4) / 100.0f;
                                        } catch (NumberFormatException unused) {
                                            qi5.g("Ignoring region with malformed extent: ".concat(strB9));
                                            gl4Var = null;
                                        }
                                    } else if (matcher2.matches()) {
                                        qi5.g("Ignoring region with unsupported extent: ".concat(strB9));
                                    } else if (ru0Var == null) {
                                        qi5.g("Ignoring region with missing tts:extent: ".concat(strB9));
                                    } else {
                                        try {
                                            String strGroup5 = matcher2.group(1);
                                            strGroup5.getClass();
                                            int i6 = Integer.parseInt(strGroup5);
                                            String strGroup6 = matcher2.group(2);
                                            strGroup6.getClass();
                                            int i7 = Integer.parseInt(strGroup6);
                                            float f6 = i6 / ru0Var.a;
                                            f4 = i7 / ru0Var.b;
                                            f3 = f6;
                                        } catch (NumberFormatException unused2) {
                                            qi5.g("Ignoring region with malformed extent: ".concat(strB9));
                                            gl4Var = null;
                                        }
                                    }
                                    strB3 = t72.b(xmlPullParser, "displayAlign");
                                    if (strB3 != null) {
                                        strB6 = p26.b(strB3);
                                        strB6.getClass();
                                        if (!strB6.equals("center")) {
                                            f += f4 / 2.0f;
                                            i2 = 1;
                                        } else if (strB6.equals("after")) {
                                            f += f4;
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    float f7 = 1.0f / i;
                                    strB4 = t72.b(xmlPullParser, "writingMode");
                                    if (strB4 != null) {
                                        strB5 = p26.b(strB4);
                                        strB5.getClass();
                                        switch (strB5) {
                                            case "tb":
                                            case "tblr":
                                                i3 = i5;
                                                break;
                                            case "tbrl":
                                                i3 = 1;
                                                break;
                                            default:
                                                i5 = Integer.MIN_VALUE;
                                                i3 = i5;
                                                break;
                                        }
                                    } else {
                                        i5 = Integer.MIN_VALUE;
                                        i3 = i5;
                                    }
                                    gl4Var = new gl4(strB8, f2, f, 0, i2, f3, f4, 1, f7, i3);
                                } else {
                                    qi5.g("Ignoring region without an extent");
                                }
                            } catch (NumberFormatException unused3) {
                                qi5.g("Ignoring region with malformed origin: ".concat(strB9));
                            }
                        } else if (!matcher4.matches()) {
                            qi5.g("Ignoring region with unsupported origin: ".concat(strB9));
                        } else if (ru0Var == null) {
                            qi5.g("Ignoring region with missing tts:extent: ".concat(strB9));
                        } else {
                            try {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i8 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                int i9 = Integer.parseInt(strGroup8);
                                f2 = i8 / ru0Var.a;
                                f = i9 / ru0Var.b;
                                strB2 = t72.b(xmlPullParser, "extent");
                                if (strB2 != null) {
                                    matcher = pattern.matcher(strB2);
                                    matcher2 = pattern2.matcher(strB2);
                                    if (matcher.matches()) {
                                        String strGroup9 = matcher.group(1);
                                        strGroup9.getClass();
                                        f3 = Float.parseFloat(strGroup9) / 100.0f;
                                        String strGroup10 = matcher.group(2);
                                        strGroup10.getClass();
                                        f4 = Float.parseFloat(strGroup10) / 100.0f;
                                    } else if (matcher2.matches()) {
                                        qi5.g("Ignoring region with unsupported extent: ".concat(strB9));
                                    } else if (ru0Var == null) {
                                        qi5.g("Ignoring region with missing tts:extent: ".concat(strB9));
                                    } else {
                                        String strGroup11 = matcher2.group(1);
                                        strGroup11.getClass();
                                        int i10 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher2.group(2);
                                        strGroup12.getClass();
                                        int i11 = Integer.parseInt(strGroup12);
                                        float f8 = i10 / ru0Var.a;
                                        f4 = i11 / ru0Var.b;
                                        f3 = f8;
                                    }
                                    strB3 = t72.b(xmlPullParser, "displayAlign");
                                    if (strB3 != null) {
                                        strB6 = p26.b(strB3);
                                        strB6.getClass();
                                        if (!strB6.equals("center")) {
                                            f += f4 / 2.0f;
                                            i2 = 1;
                                        } else if (strB6.equals("after")) {
                                            i2 = 0;
                                        } else {
                                            f += f4;
                                            i2 = 2;
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    float f9 = 1.0f / i;
                                    strB4 = t72.b(xmlPullParser, "writingMode");
                                    if (strB4 != null) {
                                        strB5 = p26.b(strB4);
                                        strB5.getClass();
                                        switch (strB5) {
                                            case 3694:
                                                if (strB5.equals("tb")) {
                                                }
                                                break;
                                            case 3553396:
                                                if (strB5.equals("tblr")) {
                                                }
                                                break;
                                            case 3553576:
                                                if (strB5.equals("tbrl")) {
                                                }
                                                break;
                                        }
                                        /*  JADX ERROR: Method code generation error
                                            java.lang.NullPointerException: Switch insn not found in header
                                            	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:216)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 608
                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl4.f(org.xmlpull.v1.XmlPullParser, java.util.HashMap, int, ru0, java.util.HashMap, java.util.HashMap):void");
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:6:0x003c  */
                                    public static el4 g(XmlPullParser xmlPullParser, el4 el4Var, HashMap map, bq3 bq3Var) throws e34 {
                                        long j;
                                        String[] strArrSplit;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        String[] strArr = null;
                                        hl4 hl4VarI = i(xmlPullParser, null);
                                        String strSubstring = null;
                                        String str = "";
                                        long j2 = -9223372036854775807L;
                                        long j3 = -9223372036854775807L;
                                        long j4 = -9223372036854775807L;
                                        for (int i = 0; i < attributeCount; i++) {
                                            String attributeName = xmlPullParser.getAttributeName(i);
                                            String attributeValue = xmlPullParser.getAttributeValue(i);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "region":
                                                    if (map.containsKey(attributeValue)) {
                                                        str = attributeValue;
                                                        continue;
                                                    }
                                                    break;
                                                case "dur":
                                                    j4 = j(attributeValue, bq3Var);
                                                    break;
                                                case "end":
                                                    j3 = j(attributeValue, bq3Var);
                                                    break;
                                                case "begin":
                                                    j2 = j(attributeValue, bq3Var);
                                                    break;
                                                case "style":
                                                    String strTrim = attributeValue.trim();
                                                    if (strTrim.isEmpty()) {
                                                        strArrSplit = new String[0];
                                                    } else {
                                                        int i2 = lw4.a;
                                                        strArrSplit = strTrim.split("\\s+", -1);
                                                    }
                                                    if (strArrSplit.length > 0) {
                                                        strArr = strArrSplit;
                                                        break;
                                                    }
                                                    break;
                                                case "backgroundImage":
                                                    if (attributeValue.startsWith("#")) {
                                                        strSubstring = attributeValue.substring(1);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                        if (el4Var != null) {
                                            long j5 = el4Var.d;
                                            if (j5 != -9223372036854775807L) {
                                                if (j2 != -9223372036854775807L) {
                                                    j2 += j5;
                                                }
                                                if (j3 != -9223372036854775807L) {
                                                    j3 += j5;
                                                }
                                            }
                                        }
                                        if (j3 != -9223372036854775807L) {
                                            j = j3;
                                        } else {
                                            if (j4 != -9223372036854775807L) {
                                                j3 = j2 + j4;
                                            } else if (el4Var != null) {
                                                long j6 = el4Var.e;
                                                if (j6 != -9223372036854775807L) {
                                                    j = j6;
                                                }
                                            }
                                            j = j3;
                                        }
                                        return new el4(xmlPullParser.getName(), null, j2, j, hl4VarI, strArr, str, strSubstring, el4Var);
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:112:0x0186  */
                                    /* JADX WARN: Code duplicated, block: B:139:0x01fe  */
                                    /* JADX WARN: Code duplicated, block: B:141:0x0212  */
                                    /* JADX WARN: Code duplicated, block: B:147:0x0220  */
                                    /* JADX WARN: Code duplicated, block: B:150:0x022e  */
                                    /* JADX WARN: Code duplicated, block: B:155:0x024d  */
                                    /* JADX WARN: Code duplicated, block: B:157:0x025e  */
                                    /* JADX WARN: Code duplicated, block: B:160:0x0264  */
                                    /* JADX WARN: Code duplicated, block: B:163:0x026e  */
                                    /* JADX WARN: Code duplicated, block: B:167:0x0284  */
                                    /* JADX WARN: Code duplicated, block: B:169:0x0289  */
                                    /* JADX WARN: Code duplicated, block: B:172:0x028f  */
                                    /* JADX WARN: Code duplicated, block: B:175:0x0299  */
                                    /* JADX WARN: Code duplicated, block: B:177:0x02a1  */
                                    /* JADX WARN: Code duplicated, block: B:178:0x02a3  */
                                    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
                                    /* JADX WARN: Code duplicated, block: B:72:0x0102  */
                                    public static hl4 i(XmlPullParser xmlPullParser, hl4 hl4Var) {
                                        byte b;
                                        int i;
                                        yt3 yt3VarE;
                                        yt3 yt3VarE2;
                                        yt3 yt3VarE3;
                                        String str;
                                        int iHashCode;
                                        String str2;
                                        int iHashCode2;
                                        int i2;
                                        z94 z94Var;
                                        String str3;
                                        int iHashCode3;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        hl4 hl4VarA = hl4Var;
                                        for (int i3 = 0; i3 < attributeCount; i3++) {
                                            String attributeValue = xmlPullParser.getAttributeValue(i3);
                                            String attributeName = xmlPullParser.getAttributeName(i3);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "fontStyle":
                                                    b = 0;
                                                    break;
                                                case "fontFamily":
                                                    b = 1;
                                                    break;
                                                case "textAlign":
                                                    b = 2;
                                                    break;
                                                case "textDecoration":
                                                    b = 3;
                                                    break;
                                                case "fontWeight":
                                                    b = 4;
                                                    break;
                                                case "id":
                                                    b = 5;
                                                    break;
                                                case "ruby":
                                                    b = 6;
                                                    break;
                                                case "color":
                                                    b = 7;
                                                    break;
                                                case "shear":
                                                    b = 8;
                                                    break;
                                                case "textCombine":
                                                    b = 9;
                                                    break;
                                                case "fontSize":
                                                    b = 10;
                                                    break;
                                                case "textEmphasis":
                                                    b = 11;
                                                    break;
                                                case "rubyPosition":
                                                    b = 12;
                                                    break;
                                                case "backgroundColor":
                                                    b = 13;
                                                    break;
                                                case "multiRowAlign":
                                                    b = 14;
                                                    break;
                                                default:
                                                    b = -1;
                                                    break;
                                            }
                                            Layout.Alignment alignment = null;
                                            switch (b) {
                                                case 0:
                                                    hl4VarA = a(hl4VarA);
                                                    hl4VarA.i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 1:
                                                    hl4VarA = a(hl4VarA);
                                                    hl4VarA.a = attributeValue;
                                                    break;
                                                case 2:
                                                    hl4VarA = a(hl4VarA);
                                                    String strB = p26.b(attributeValue);
                                                    strB.getClass();
                                                    switch (strB) {
                                                        case "center":
                                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                                            break;
                                                        case "end":
                                                        case "right":
                                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                            break;
                                                        case "left":
                                                        case "start":
                                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                                            break;
                                                    }
                                                    hl4VarA.o = alignment;
                                                    break;
                                                case 3:
                                                    String strB2 = p26.b(attributeValue);
                                                    strB2.getClass();
                                                    switch (strB2) {
                                                        case "nounderline":
                                                            hl4VarA = a(hl4VarA);
                                                            hl4VarA.g = 0;
                                                            break;
                                                        case "underline":
                                                            hl4VarA = a(hl4VarA);
                                                            hl4VarA.g = 1;
                                                            break;
                                                        case "nolinethrough":
                                                            hl4VarA = a(hl4VarA);
                                                            hl4VarA.f = 0;
                                                            break;
                                                        case "linethrough":
                                                            hl4VarA = a(hl4VarA);
                                                            hl4VarA.f = 1;
                                                            break;
                                                    }
                                                    break;
                                                case 4:
                                                    hl4VarA = a(hl4VarA);
                                                    hl4VarA.h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 5:
                                                    if ("style".equals(xmlPullParser.getName())) {
                                                        hl4VarA = a(hl4VarA);
                                                        hl4VarA.l = attributeValue;
                                                    }
                                                    break;
                                                case 6:
                                                    String strB3 = p26.b(attributeValue);
                                                    strB3.getClass();
                                                    switch (strB3) {
                                                        case "baseContainer":
                                                        case "base":
                                                            hl4VarA = a(hl4VarA);
                                                            hl4VarA.m = 2;
                                                            break;
                                                        case "container":
                                                            hl4VarA = a(hl4VarA);
                                                            hl4VarA.m = 1;
                                                            break;
                                                        case "delimiter":
                                                            hl4VarA = a(hl4VarA);
                                                            hl4VarA.m = 4;
                                                            break;
                                                        case "textContainer":
                                                        case "text":
                                                            hl4VarA = a(hl4VarA);
                                                            hl4VarA.m = 3;
                                                            break;
                                                    }
                                                    break;
                                                case 7:
                                                    hl4VarA = a(hl4VarA);
                                                    try {
                                                        hl4VarA.b = tc0.a(attributeValue, false);
                                                        hl4VarA.c = true;
                                                    } catch (IllegalArgumentException unused) {
                                                        sc0.q("Failed parsing color value: ", attributeValue);
                                                    }
                                                    break;
                                                case 8:
                                                    hl4 hl4VarA2 = a(hl4VarA);
                                                    Matcher matcher = V.matcher(attributeValue);
                                                    float fMin = Float.MAX_VALUE;
                                                    if (matcher.matches()) {
                                                        try {
                                                            String strGroup = matcher.group(1);
                                                            strGroup.getClass();
                                                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                                                        } catch (NumberFormatException e) {
                                                            qi5.h("Failed to parse shear: " + attributeValue, e);
                                                        }
                                                    } else {
                                                        sc0.q("Invalid value for shear: ", attributeValue);
                                                    }
                                                    hl4VarA2.s = fMin;
                                                    hl4VarA = hl4VarA2;
                                                    break;
                                                case 9:
                                                    String strB4 = p26.b(attributeValue);
                                                    strB4.getClass();
                                                    if (strB4.equals("all")) {
                                                        hl4VarA = a(hl4VarA);
                                                        hl4VarA.q = 1;
                                                    } else if (strB4.equals("none")) {
                                                        hl4VarA = a(hl4VarA);
                                                        hl4VarA.q = 0;
                                                    }
                                                    break;
                                                case 10:
                                                    try {
                                                        hl4VarA = a(hl4VarA);
                                                        d(attributeValue, hl4VarA);
                                                    } catch (e34 unused2) {
                                                        sc0.q("Failed parsing fontSize value: ", attributeValue);
                                                    }
                                                    break;
                                                case 11:
                                                    hl4VarA = a(hl4VarA);
                                                    Pattern pattern = z94.d;
                                                    if (attributeValue == null) {
                                                        z94Var = null;
                                                    } else {
                                                        String strB5 = p26.b(attributeValue.trim());
                                                        if (strB5.isEmpty()) {
                                                            z94Var = null;
                                                        } else {
                                                            String[] strArrSplit = TextUtils.split(strB5, z94.d);
                                                            int length = strArrSplit.length;
                                                            wt1 wt1VarL = length != 0 ? length != 1 ? wt1.l(strArrSplit.length, (Object[]) strArrSplit.clone()) : new jw3(strArrSplit[0]) : jj3.a0;
                                                            String str4 = (String) ft4.d(s66.e(z94.h, wt1VarL), "outside");
                                                            int iHashCode4 = str4.hashCode();
                                                            if (iHashCode4 != -1392885889) {
                                                                if (iHashCode4 != -1106037339) {
                                                                    if (iHashCode4 == 92734940 && str4.equals("after")) {
                                                                        i = 2;
                                                                    }
                                                                } else if (str4.equals("outside")) {
                                                                    i = -2;
                                                                }
                                                                yt3VarE = s66.e(z94.e, wt1VarL);
                                                                if (yt3VarE.isEmpty()) {
                                                                    yt3VarE2 = s66.e(z94.g, wt1VarL);
                                                                    yt3VarE3 = s66.e(z94.f, wt1VarL);
                                                                    if (yt3VarE2.isEmpty() || !yt3VarE3.isEmpty()) {
                                                                        str = (String) ft4.d(yt3VarE2, "filled");
                                                                        iHashCode = str.hashCode();
                                                                        if (iHashCode != -1274499742) {
                                                                            int i4 = (iHashCode != 3417674 && str.equals("open")) ? 2 : 1;
                                                                            str2 = (String) ft4.d(yt3VarE3, "circle");
                                                                            iHashCode2 = str2.hashCode();
                                                                            if (iHashCode2 != -1360216880) {
                                                                                if (iHashCode2 != -905816648) {
                                                                                    if (iHashCode2 == 99657 && str2.equals("dot")) {
                                                                                        i2 = 2;
                                                                                    }
                                                                                } else if (str2.equals("sesame")) {
                                                                                    i2 = 3;
                                                                                }
                                                                                z94Var = new z94(i2, i4, i);
                                                                            } else {
                                                                                str2.equals("circle");
                                                                            }
                                                                            i2 = 1;
                                                                            z94Var = new z94(i2, i4, i);
                                                                        } else {
                                                                            str.equals("filled");
                                                                        }
                                                                        str2 = (String) ft4.d(yt3VarE3, "circle");
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i2 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i2 = 3;
                                                                            }
                                                                            z94Var = new z94(i2, i4, i);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i2 = 1;
                                                                        z94Var = new z94(i2, i4, i);
                                                                    } else {
                                                                        z94Var = new z94(-1, 0, i);
                                                                    }
                                                                } else {
                                                                    str3 = (String) new mw1(yt3VarE).next();
                                                                    iHashCode3 = str3.hashCode();
                                                                    if (iHashCode3 != 3005871) {
                                                                        int i5 = (iHashCode3 != 3387192 && str3.equals("none")) ? 0 : -1;
                                                                        z94Var = new z94(i5, 0, i);
                                                                    } else {
                                                                        str3.equals("auto");
                                                                    }
                                                                    z94Var = new z94(i5, 0, i);
                                                                }
                                                            } else {
                                                                str4.equals("before");
                                                            }
                                                            i = 1;
                                                            yt3VarE = s66.e(z94.e, wt1VarL);
                                                            if (yt3VarE.isEmpty()) {
                                                                str3 = (String) new mw1(yt3VarE).next();
                                                                iHashCode3 = str3.hashCode();
                                                                if (iHashCode3 != 3005871) {
                                                                    if (iHashCode3 != 3387192) {
                                                                    }
                                                                    z94Var = new z94(i5, 0, i);
                                                                } else {
                                                                    str3.equals("auto");
                                                                }
                                                                z94Var = new z94(i5, 0, i);
                                                            } else {
                                                                yt3VarE2 = s66.e(z94.g, wt1VarL);
                                                                yt3VarE3 = s66.e(z94.f, wt1VarL);
                                                                if (yt3VarE2.isEmpty()) {
                                                                    str = (String) ft4.d(yt3VarE2, "filled");
                                                                    iHashCode = str.hashCode();
                                                                    if (iHashCode != -1274499742) {
                                                                        if (iHashCode != 3417674) {
                                                                        }
                                                                        str2 = (String) ft4.d(yt3VarE3, "circle");
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i2 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i2 = 3;
                                                                            }
                                                                            z94Var = new z94(i2, i4, i);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i2 = 1;
                                                                        z94Var = new z94(i2, i4, i);
                                                                    } else {
                                                                        str.equals("filled");
                                                                    }
                                                                    str2 = (String) ft4.d(yt3VarE3, "circle");
                                                                    iHashCode2 = str2.hashCode();
                                                                    if (iHashCode2 != -1360216880) {
                                                                        if (iHashCode2 != -905816648) {
                                                                            if (iHashCode2 == 99657) {
                                                                                i2 = 2;
                                                                            }
                                                                        } else if (str2.equals("sesame")) {
                                                                            i2 = 3;
                                                                        }
                                                                        z94Var = new z94(i2, i4, i);
                                                                    } else {
                                                                        str2.equals("circle");
                                                                    }
                                                                    i2 = 1;
                                                                    z94Var = new z94(i2, i4, i);
                                                                } else {
                                                                    str = (String) ft4.d(yt3VarE2, "filled");
                                                                    iHashCode = str.hashCode();
                                                                    if (iHashCode != -1274499742) {
                                                                        if (iHashCode != 3417674) {
                                                                        }
                                                                        str2 = (String) ft4.d(yt3VarE3, "circle");
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i2 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i2 = 3;
                                                                            }
                                                                            z94Var = new z94(i2, i4, i);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i2 = 1;
                                                                        z94Var = new z94(i2, i4, i);
                                                                    } else {
                                                                        str.equals("filled");
                                                                    }
                                                                    str2 = (String) ft4.d(yt3VarE3, "circle");
                                                                    iHashCode2 = str2.hashCode();
                                                                    if (iHashCode2 != -1360216880) {
                                                                        if (iHashCode2 != -905816648) {
                                                                            if (iHashCode2 == 99657) {
                                                                                i2 = 2;
                                                                            }
                                                                        } else if (str2.equals("sesame")) {
                                                                            i2 = 3;
                                                                        }
                                                                        z94Var = new z94(i2, i4, i);
                                                                    } else {
                                                                        str2.equals("circle");
                                                                    }
                                                                    i2 = 1;
                                                                    z94Var = new z94(i2, i4, i);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    hl4VarA.r = z94Var;
                                                    break;
                                                case 12:
                                                    String strB6 = p26.b(attributeValue);
                                                    strB6.getClass();
                                                    if (strB6.equals("before")) {
                                                        hl4VarA = a(hl4VarA);
                                                        hl4VarA.n = 1;
                                                    } else if (strB6.equals("after")) {
                                                        hl4VarA = a(hl4VarA);
                                                        hl4VarA.n = 2;
                                                    }
                                                    break;
                                                case 13:
                                                    hl4VarA = a(hl4VarA);
                                                    try {
                                                        hl4VarA.d = tc0.a(attributeValue, false);
                                                        hl4VarA.e = true;
                                                    } catch (IllegalArgumentException unused3) {
                                                        sc0.q("Failed parsing background value: ", attributeValue);
                                                    }
                                                    break;
                                                case 14:
                                                    hl4VarA = a(hl4VarA);
                                                    String strB7 = p26.b(attributeValue);
                                                    strB7.getClass();
                                                    switch (strB7) {
                                                        case "center":
                                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                                            break;
                                                        case "end":
                                                        case "right":
                                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                            break;
                                                        case "left":
                                                        case "start":
                                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                                            break;
                                                    }
                                                    hl4VarA.p = alignment;
                                                    break;
                                            }
                                        }
                                        return hl4VarA;
                                    }

                                    public static long j(String str, bq3 bq3Var) throws e34 {
                                        double d;
                                        double d2;
                                        Matcher matcher = S.matcher(str);
                                        if (matcher.matches()) {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            double d3 = Long.parseLong(strGroup) * 3600;
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            double d4 = d3 + (Long.parseLong(strGroup2) * 60);
                                            String strGroup3 = matcher.group(3);
                                            strGroup3.getClass();
                                            double d5 = d4 + Long.parseLong(strGroup3);
                                            String strGroup4 = matcher.group(4);
                                            double d6 = d5 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
                                            String strGroup5 = matcher.group(5);
                                            double d7 = d6 + (strGroup5 != null ? Long.parseLong(strGroup5) / bq3Var.a : 0.0d);
                                            String strGroup6 = matcher.group(6);
                                            return (long) ((d7 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) bq3Var.b)) / ((double) bq3Var.a) : 0.0d)) * 1000000.0d);
                                        }
                                        Matcher matcher2 = T.matcher(str);
                                        if (!matcher2.matches()) {
                                            throw new e34(t00.z("Malformed time expression: ", str));
                                        }
                                        String strGroup7 = matcher2.group(1);
                                        strGroup7.getClass();
                                        double d8 = Double.parseDouble(strGroup7);
                                        String strGroup8 = matcher2.group(2);
                                        strGroup8.getClass();
                                        switch (strGroup8) {
                                            case "f":
                                                d = bq3Var.a;
                                                d8 /= d;
                                                return (long) (d8 * 1000000.0d);
                                            case "h":
                                                d2 = 3600.0d;
                                                break;
                                            case "m":
                                                d2 = 60.0d;
                                                break;
                                            case "t":
                                                d = bq3Var.c;
                                                d8 /= d;
                                                return (long) (d8 * 1000000.0d);
                                            case "ms":
                                                d = 1000.0d;
                                                d8 /= d;
                                                return (long) (d8 * 1000000.0d);
                                            default:
                                                return (long) (d8 * 1000000.0d);
                                        }
                                        d8 *= d2;
                                        return (long) (d8 * 1000000.0d);
                                    }

                                    public static ru0 k(XmlPullParser xmlPullParser) {
                                        String strB = t72.b(xmlPullParser, "extent");
                                        if (strB == null) {
                                            return null;
                                        }
                                        Matcher matcher = X.matcher(strB);
                                        if (!matcher.matches()) {
                                            qi5.g("Ignoring non-pixel tts extent: ".concat(strB));
                                            return null;
                                        }
                                        try {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            int i = Integer.parseInt(strGroup);
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            return new ru0(i, Integer.parseInt(strGroup2));
                                        } catch (NumberFormatException unused) {
                                            qi5.g("Ignoring malformed tts extent: ".concat(strB));
                                            return null;
                                        }
                                    }

                                    @Override // defpackage.q34
                                    public final x24 h(int i, byte[] bArr, int i2) {
                                        try {
                                            XmlPullParser xmlPullParserNewPullParser = this.R.newPullParser();
                                            HashMap map = new HashMap();
                                            HashMap map2 = new HashMap();
                                            HashMap map3 = new HashMap();
                                            map2.put("", new gl4("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
                                            ru0 ru0VarK = null;
                                            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
                                            ArrayDeque arrayDeque = new ArrayDeque();
                                            bq3 bq3VarE = Z;
                                            int i3 = 0;
                                            int iC = 15;
                                            qc0 qc0Var = null;
                                            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                                                el4 el4Var = (el4) arrayDeque.peek();
                                                if (i3 == 0) {
                                                    String name = xmlPullParserNewPullParser.getName();
                                                    if (eventType == 2) {
                                                        if ("tt".equals(name)) {
                                                            bq3VarE = e(xmlPullParserNewPullParser);
                                                            iC = c(xmlPullParserNewPullParser);
                                                            ru0VarK = k(xmlPullParserNewPullParser);
                                                        }
                                                        bq3 bq3Var = bq3VarE;
                                                        ru0 ru0Var = ru0VarK;
                                                        int i4 = iC;
                                                        if (b(name)) {
                                                            if ("head".equals(name)) {
                                                                f(xmlPullParserNewPullParser, map, i4, ru0Var, map2, map3);
                                                            } else {
                                                                try {
                                                                    el4 el4VarG = g(xmlPullParserNewPullParser, el4Var, map2, bq3Var);
                                                                    arrayDeque.push(el4VarG);
                                                                    if (el4Var != null) {
                                                                        if (el4Var.m == null) {
                                                                            el4Var.m = new ArrayList();
                                                                        }
                                                                        el4Var.m.add(el4VarG);
                                                                    }
                                                                } catch (e34 e) {
                                                                    qi5.h("Suppressing parser error", e);
                                                                    i3++;
                                                                }
                                                            }
                                                            iC = i4;
                                                            ru0VarK = ru0Var;
                                                            bq3VarE = bq3Var;
                                                        } else {
                                                            qi5.f("Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                                                        }
                                                        i3++;
                                                        iC = i4;
                                                        ru0VarK = ru0Var;
                                                        bq3VarE = bq3Var;
                                                    } else if (eventType == 4) {
                                                        el4Var.getClass();
                                                        el4 el4VarA = el4.a(xmlPullParserNewPullParser.getText());
                                                        if (el4Var.m == null) {
                                                            el4Var.m = new ArrayList();
                                                        }
                                                        el4Var.m.add(el4VarA);
                                                    } else if (eventType == 3) {
                                                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                                            el4 el4Var2 = (el4) arrayDeque.peek();
                                                            el4Var2.getClass();
                                                            qc0Var = new qc0(el4Var2, map, map2, map3);
                                                        }
                                                        arrayDeque.pop();
                                                    }
                                                } else if (eventType == 2) {
                                                    i3++;
                                                } else if (eventType == 3) {
                                                    i3--;
                                                }
                                                xmlPullParserNewPullParser.next();
                                            }
                                            qc0Var.getClass();
                                            return qc0Var;
                                        } catch (IOException e2) {
                                            throw new IllegalStateException("Unexpected error when reading input.", e2);
                                        } catch (XmlPullParserException e3) {
                                            throw new IllegalStateException("Unable to decode source", e3);
                                        }
                                    }

                                    @Override // defpackage.q34
                                    public final void q(byte[] bArr, int i, int i2, p34 p34Var, ri0 ri0Var) {
                                        ki5.b(h(i, bArr, i2), p34Var, ri0Var);
                                    }

                                    @Override // defpackage.q34
                                    public final int s() {
                                        return 1;
                                    }
                                }
