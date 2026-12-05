package defpackage;

import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class m06 {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static ba4 a(int i, jx2 jx2Var, String str) {
        int iG = jx2Var.g();
        if (jx2Var.g() == 1684108385 && iG >= 22) {
            jx2Var.H(10);
            int iA = jx2Var.A();
            if (iA > 0) {
                String strL = cd2.l(iA, "");
                int iA2 = jx2Var.A();
                if (iA2 > 0) {
                    strL = cd2.m(iA2, strL, "/");
                }
                return new ba4(str, null, st1.q(strL));
            }
        }
        qi5.g("Failed to parse index/count attribute: " + zh.b(i));
        return null;
    }

    public static int b(jx2 jx2Var) {
        int iG = jx2Var.g();
        if (jx2Var.g() == 1684108385) {
            jx2Var.H(8);
            int i = iG - 16;
            if (i == 1) {
                return jx2Var.u();
            }
            if (i == 2) {
                return jx2Var.A();
            }
            if (i == 3) {
                return jx2Var.x();
            }
            if (i == 4 && (jx2Var.a[jx2Var.b] & 128) == 0) {
                return jx2Var.y();
            }
        }
        qi5.g("Failed to parse data atom to int");
        return -1;
    }

    public static or1 c(int i, String str, jx2 jx2Var, boolean z, boolean z2) {
        int iB = b(jx2Var);
        if (z2) {
            iB = Math.min(1, iB);
        }
        if (iB >= 0) {
            return z ? new ba4(str, null, st1.q(Integer.toString(iB))) : new rd0("und", str, Integer.toString(iB));
        }
        qi5.g("Failed to parse uint8 attribute: " + zh.b(i));
        return null;
    }

    public static c90 d(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!t72.d(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw nx2.a(null, "Couldn't find xmp metadata");
        }
        qt1 qt1Var = st1.S;
        dj3 dj3VarE = dj3.V;
        long j = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (t72.d(xmlPullParserNewPullParser, "rdf:Description")) {
                int i = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    String strB = t72.b(xmlPullParserNewPullParser, a[i2]);
                    if (strB != null) {
                        if (Integer.parseInt(strB) != 1) {
                            break loop0;
                        }
                        int i3 = 0;
                        while (true) {
                            if (i3 < 4) {
                                String strB2 = t72.b(xmlPullParserNewPullParser, b[i3]);
                                if (strB2 != null) {
                                    j = Long.parseLong(strB2);
                                    if (j != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i3++;
                            }
                            j = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i >= 2) {
                                qt1 qt1Var2 = st1.S;
                                dj3VarE = dj3.V;
                                break;
                            }
                            String strB3 = t72.b(xmlPullParserNewPullParser, c[i]);
                            if (strB3 != null) {
                                dj3VarE = st1.r(new vm2(0L, 0L, "image/jpeg"), new vm2(Long.parseLong(strB3), 0L, "video/mp4"));
                                break;
                            }
                            i++;
                        }
                    }
                }
                return null;
            }
            if (t72.d(xmlPullParserNewPullParser, "Container:Directory")) {
                dj3VarE = e(xmlPullParserNewPullParser, "Container", "Item");
            } else if (t72.d(xmlPullParserNewPullParser, "GContainer:Directory")) {
                dj3VarE = e(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!t72.c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (dj3VarE.isEmpty()) {
            break loop0;
        }
        return new c90(j, dj3VarE, 4);
        return null;
    }

    public static dj3 e(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        pt1 pt1VarL = st1.l();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (t72.d(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strB = t72.b(xmlPullParser, strConcat3);
                String strB2 = t72.b(xmlPullParser, strConcat4);
                String strB3 = t72.b(xmlPullParser, strConcat5);
                String strB4 = t72.b(xmlPullParser, strConcat6);
                if (strB == null || strB2 == null) {
                    return dj3.V;
                }
                pt1VarL.a(new vm2(strB3 != null ? Long.parseLong(strB3) : 0L, strB4 != null ? Long.parseLong(strB4) : 0L, strB));
            }
        } while (!t72.c(xmlPullParser, strConcat2));
        return pt1VarL.f();
    }

    public static ba4 f(int i, jx2 jx2Var, String str) {
        int iG = jx2Var.g();
        if (jx2Var.g() == 1684108385) {
            jx2Var.H(8);
            return new ba4(str, null, st1.q(jx2Var.q(iG - 16)));
        }
        qi5.g("Failed to parse text attribute: " + zh.b(i));
        return null;
    }

    public static int g(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 5;
        }
        if (i != 4) {
            return i != 5 ? 0 : 7;
        }
        return 6;
    }
}
