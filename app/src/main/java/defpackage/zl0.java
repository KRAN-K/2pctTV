package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zl0 extends DefaultHandler implements ox2 {
    public static final Pattern S = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern T = Pattern.compile("CC([1-4])=.*");
    public static final Pattern U = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public static final int[] V = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    public final XmlPullParserFactory R;

    public zl0() {
        try {
            this.R = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static long a(ArrayList arrayList, long j, long j2, int i, long j3) {
        int i2;
        if (i >= 0) {
            i2 = i + 1;
        } else {
            int i3 = lw4.a;
            i2 = (int) ((((j3 - j) + j2) - 1) / j2);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            arrayList.add(new hr3(j, j2));
            j += j2;
        }
        return j;
    }

    public static void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i--;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0087 A[PHI: r0
  0x0087: PHI (r0v19 int) = (r0v5 int), (r0v22 int) binds: [B:96:0x0118, B:43:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    public static int c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        int i = 6;
        byte b = 4;
        int i2 = -1;
        switch (attributeValue) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                iBitCount = attributeValue2 == null ? -1 : Integer.parseInt(attributeValue2);
                if (iBitCount > 0 && iBitCount < 33) {
                    i2 = iBitCount;
                    break;
                }
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null) {
                    i2 = Integer.parseInt(attributeValue3);
                    break;
                }
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue4 != null) {
                    String strB = p26.b(attributeValue4);
                    strB.getClass();
                    switch (strB.hashCode()) {
                        case 1596796:
                            b = !strB.equals("4000") ? (byte) -1 : (byte) 0;
                            break;
                        case 2937391:
                            b = !strB.equals("a000") ? (byte) -1 : (byte) 1;
                            break;
                        case 3094034:
                            b = !strB.equals("f800") ? (byte) -1 : (byte) 2;
                            break;
                        case 3094035:
                            b = !strB.equals("f801") ? (byte) -1 : (byte) 3;
                            break;
                        case 3133436:
                            if (!strB.equals("fa01")) {
                                b = -1;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        case 0:
                            i = 1;
                            break;
                        case 1:
                            i = 2;
                            break;
                        case 2:
                            i = 5;
                            break;
                        case 3:
                            break;
                        case 4:
                            i = 8;
                            break;
                        default:
                            i = -1;
                            break;
                    }
                } else {
                    i = -1;
                }
                i2 = i;
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "value");
                int i3 = attributeValue5 == null ? -1 : Integer.parseInt(attributeValue5);
                if (i3 >= 0) {
                    int[] iArr = V;
                    if (i3 < iArr.length) {
                        i2 = iArr[i3];
                    }
                    break;
                }
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                String attributeValue6 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue6 != null && (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue6, 16))) != 0) {
                    i2 = iBitCount;
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!t72.c(xmlPullParser, "AudioChannelConfiguration"));
        return i2;
    }

    public static long d(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public static ArrayList e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : z ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!t72.c(xmlPullParser, "BaseURL"));
        if (text != null && wb6.c(text)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = text;
            }
            return ui5.g(new et(i, i2, text, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            et etVar = (et) arrayList.get(i3);
            String strF = wb6.f(etVar.a, text);
            String str = attributeValue3 == null ? strF : attributeValue3;
            if (z) {
                i = etVar.c;
                i2 = etVar.d;
                str = etVar.b;
            }
            arrayList2.add(new et(i, i2, strF, str));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x013d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0160  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static Pair f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        UUID uuid2;
        ?? text;
        ?? D;
        UUID uuid3;
        String attributeValue2;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue3 != null) {
            String strB = p26.b(attributeValue3);
            strB.getClass();
            switch (strB) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = wy.c;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    D = uuid2;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = wy.e;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    D = uuid2;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = wy.d;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    D = uuid2;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i = 0;
                    while (true) {
                        if (i >= attributeCount) {
                            attributeValue2 = null;
                        } else {
                            String attributeName = xmlPullParser.getAttributeName(i);
                            int iIndexOf = attributeName.indexOf(58);
                            if (iIndexOf != -1) {
                                attributeName = attributeName.substring(iIndexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                attributeValue2 = xmlPullParser.getAttributeValue(i);
                            } else {
                                i++;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(attributeValue2) && !"00000000-0000-0000-0000-000000000000".equals(attributeValue2)) {
                        String[] strArrSplit = attributeValue2.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                            uuidArr[i2] = UUID.fromString(strArrSplit[i2]);
                        }
                        uuid = wy.b;
                        text = 0;
                        D = f46.d(uuid, uuidArr, null);
                        break;
                    } else {
                        qi5.g("Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        uuid2 = uuid;
                        text = uuid2;
                        D = uuid2;
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    uuid = null;
                    uuid2 = uuid;
                    text = uuid2;
                    D = uuid2;
                    break;
            }
        } else {
            attributeValue = null;
            uuid = null;
            uuid2 = uuid;
            text = uuid2;
            D = uuid2;
        }
        do {
            xmlPullParser.next();
            if ((t72.d(xmlPullParser, "clearkey:Laurl") || t72.d(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                D = D;
                text = xmlPullParser.getText();
            } else if (t72.d(xmlPullParser, "ms:laurl")) {
                D = D;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (D == 0 && xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                int iIndexOf2 = name.indexOf(58);
                if (iIndexOf2 != -1) {
                    name = name.substring(iIndexOf2 + 1);
                }
                if (name.equals("pssh") && xmlPullParser.next() == 4) {
                    byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                    ne1 ne1VarE = f46.e(bArrDecode);
                    UUID uuid4 = ne1VarE == null ? null : (UUID) ne1VarE.T;
                    if (uuid4 == null) {
                        qi5.g("Skipping malformed cenc:pssh data");
                        uuid = uuid4;
                        D = 0;
                        text = text;
                    } else {
                        UUID uuid5 = uuid4;
                        D = bArrDecode;
                        uuid = uuid5;
                        text = text;
                    }
                } else if (D == 0) {
                    uuid3 = wy.e;
                    if (!uuid3.equals(uuid)) {
                        b(xmlPullParser);
                        D = D;
                        text = text;
                    } else {
                        b(xmlPullParser);
                        D = D;
                        text = text;
                    }
                } else {
                    b(xmlPullParser);
                    D = D;
                    text = text;
                }
            } else if (D == 0) {
                uuid3 = wy.e;
                if (!uuid3.equals(uuid) && t72.d(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    D = f46.d(uuid3, null, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    b(xmlPullParser);
                    D = D;
                    text = text;
                }
            } else {
                b(xmlPullParser);
                D = D;
                text = text;
            }
        } while (!t72.c(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new ky0(uuid, text, "video/mp4", D) : null);
    }

    public static int g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    public static vt0 h(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, TranslateLanguage.INDONESIAN);
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!t72.c(xmlPullParser, str));
        return new vt0(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        Matcher matcher = lw4.i.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d2 = d + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d3 = d2 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d4 = d3 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d5 = d4 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j2 = (long) ((d5 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j2 : j2;
    }

    public static float j(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = S.matcher(attributeValue);
            if (matcher.matches()) {
                int i = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i / Integer.parseInt(strGroup) : i;
            }
        }
        return f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:291:0x0919  */
    /* JADX WARN: Code duplicated, block: B:293:0x0920  */
    /* JADX WARN: Code duplicated, block: B:295:0x0926  */
    /* JADX WARN: Code duplicated, block: B:296:0x092b  */
    /* JADX WARN: Code duplicated, block: B:301:0x0938  */
    /* JADX WARN: Code duplicated, block: B:304:0x0946  */
    /* JADX WARN: Code duplicated, block: B:306:0x0952  */
    /* JADX WARN: Code duplicated, block: B:307:0x0955  */
    /* JADX WARN: Code duplicated, block: B:310:0x095e  */
    /* JADX WARN: Code duplicated, block: B:313:0x096a  */
    /* JADX WARN: Code duplicated, block: B:315:0x0980  */
    /* JADX WARN: Code duplicated, block: B:317:0x0988  */
    /* JADX WARN: Code duplicated, block: B:328:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:332:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:334:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:336:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:337:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:348:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:350:0x0a0c  */
    /* JADX WARN: Code duplicated, block: B:355:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:357:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:359:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:361:0x0a4d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:362:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:363:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:365:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:366:0x0a5b  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:370:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:373:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:374:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:377:0x0a7a  */
    /* JADX WARN: Code duplicated, block: B:378:0x0a7c  */
    /* JADX WARN: Code duplicated, block: B:381:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:382:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:385:0x0a91  */
    /* JADX WARN: Code duplicated, block: B:388:0x0a97  */
    /* JADX WARN: Code duplicated, block: B:389:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:390:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a9f  */
    /* JADX WARN: Code duplicated, block: B:392:0x0aa2  */
    /* JADX WARN: Code duplicated, block: B:393:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:398:0x0ac9  */
    /* JADX WARN: Code duplicated, block: B:400:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:402:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:413:0x0b3d  */
    /* JADX WARN: Code duplicated, block: B:414:0x0b46  */
    /* JADX WARN: Code duplicated, block: B:417:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:418:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:421:0x0b5d  */
    /* JADX WARN: Code duplicated, block: B:422:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:424:0x0b75  */
    /* JADX WARN: Code duplicated, block: B:425:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:427:0x0b83  */
    /* JADX WARN: Code duplicated, block: B:429:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:432:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:434:0x0ba5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:440:0x0bcc  */
    /* JADX WARN: Code duplicated, block: B:442:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:445:0x0bdc  */
    /* JADX WARN: Code duplicated, block: B:447:0x0bee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:453:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:455:0x0c16  */
    /* JADX WARN: Code duplicated, block: B:457:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:460:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:461:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:464:0x0c43  */
    /* JADX WARN: Code duplicated, block: B:466:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:470:0x0c62  */
    /* JADX WARN: Code duplicated, block: B:472:0x0c66 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:473:0x0c68  */
    /* JADX WARN: Code duplicated, block: B:474:0x0c6a  */
    /* JADX WARN: Code duplicated, block: B:479:0x0c8f A[LOOP:11: B:243:0x0690->B:479:0x0c8f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:513:0x0e39  */
    /* JADX WARN: Code duplicated, block: B:518:0x0e54  */
    /* JADX WARN: Code duplicated, block: B:521:0x0e5e  */
    /* JADX WARN: Code duplicated, block: B:524:0x0e73  */
    /* JADX WARN: Code duplicated, block: B:527:0x0e7b  */
    /* JADX WARN: Code duplicated, block: B:536:0x0ea4  */
    /* JADX WARN: Code duplicated, block: B:539:0x0eac  */
    /* JADX WARN: Code duplicated, block: B:544:0x0ed3  */
    /* JADX WARN: Code duplicated, block: B:548:0x0ee6  */
    /* JADX WARN: Code duplicated, block: B:551:0x0ef1  */
    /* JADX WARN: Code duplicated, block: B:554:0x0ef9  */
    /* JADX WARN: Code duplicated, block: B:565:0x0f22  */
    /* JADX WARN: Code duplicated, block: B:568:0x0f40  */
    /* JADX WARN: Code duplicated, block: B:570:0x0f56  */
    /* JADX WARN: Code duplicated, block: B:572:0x0f64  */
    /* JADX WARN: Code duplicated, block: B:578:0x0fae A[LOOP:5: B:159:0x03fc->B:578:0x0fae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:689:0x1368  */
    /* JADX WARN: Code duplicated, block: B:691:0x136c  */
    /* JADX WARN: Code duplicated, block: B:693:0x1370 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:695:0x1373  */
    /* JADX WARN: Code duplicated, block: B:699:0x1381  */
    /* JADX WARN: Code duplicated, block: B:701:0x1391  */
    /* JADX WARN: Code duplicated, block: B:703:0x1398 A[LOOP:1: B:45:0x00cd->B:703:0x1398, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:705:0x0af7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x0f7f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x1364 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x0e28 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:0x0e9a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:0x0f17 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x0913 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:734:0x099d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:740:0x09e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x0a13 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:0x0b15 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:751:0x0b10 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:753:0x0c12 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:755:0x0bc7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:758:0x0c12 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:760:0x0c0f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static xl0 l(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        int i;
        boolean z;
        int i2;
        int i3;
        long j;
        long j2;
        long j3;
        long j4;
        ArrayList arrayList;
        String str;
        String str2;
        ArrayList arrayList2;
        String str3;
        long j5;
        long j6;
        String str4;
        ByteArrayOutputStream byteArrayOutputStream;
        String str5;
        String str6;
        long j7;
        ByteArrayOutputStream byteArrayOutputStream2;
        long j8;
        int i4;
        String str7;
        ArrayList arrayList3;
        int i5;
        int i6;
        String str8;
        int i7;
        float f;
        int i8;
        String str9;
        long j9;
        long j10;
        ArrayList arrayList4;
        jr3 jr3VarR;
        int i9;
        String str10;
        String strD;
        String str11;
        ArrayList arrayList5;
        String str12;
        int i10;
        int i11;
        ArrayList arrayList6;
        int i12;
        int iN;
        int i13;
        int i14;
        ArrayList arrayList7;
        int i15;
        ArrayList arrayList8;
        Pair pairCreate;
        lc1 lc1Var;
        int iIntValue;
        int iIntValue2;
        int i16;
        int i17;
        int i18;
        String str13;
        int i19;
        int i20;
        String str14;
        jr3 ir3Var;
        ArrayList arrayList9;
        int iH;
        boolean z2;
        vt0 vt0Var;
        String str15;
        String[] strArrSplit;
        vt0 vt0Var2;
        int i21;
        String str16;
        String str17;
        int i22;
        int iN2;
        vt0 vt0Var3;
        vt0 vt0Var4;
        String str18;
        int i23;
        int i24;
        int i25;
        String str19;
        String str20;
        ArrayList arrayList10;
        int i26;
        ArrayList arrayList11;
        lc1 lc1VarA;
        String str21;
        String str22;
        ArrayList arrayList12;
        long j11;
        String str23;
        ArrayList arrayList13;
        mc1 mc1Var;
        st1 st1Var;
        jr3 jr3Var;
        ArrayList arrayList14;
        ArrayList arrayList15;
        Object zj3Var;
        int i27;
        String str24;
        int i28;
        ky0 ky0Var;
        int size;
        ky0 ky0Var2;
        int i29;
        ky0 ky0Var3;
        ky0 ky0Var4;
        int i30 = 0;
        String[] strArrSplit2 = new String[0];
        String str25 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArrSplit2 = attributeValue.split(",");
        }
        int length = strArrSplit2.length;
        int i31 = 0;
        while (true) {
            i = 1;
            if (i31 >= length) {
                z = false;
                break;
            }
            if (strArrSplit2[i31].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z = true;
                break;
            }
            i31++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long j12 = -9223372036854775807L;
        long jT = attributeValue2 == null ? -9223372036854775807L : lw4.T(attributeValue2);
        long jI = i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jI2 = i(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jI3 = zEquals ? i(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jI4 = zEquals ? i(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jI5 = zEquals ? i(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long jT2 = attributeValue3 == null ? -9223372036854775807L : lw4.T(attributeValue3);
        long jD = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListG = ui5.g(new et(z ? 1 : Integer.MIN_VALUE, 1, uri.toString(), uri.toString()));
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        long j13 = zEquals ? -9223372036854775807L : 0L;
        int i32 = 0;
        int i33 = 0;
        mc3 mc3Var = null;
        rt0 rt0Var = null;
        Uri uriH = null;
        mc2 mc2Var = null;
        while (true) {
            xmlPullParser.next();
            String str26 = "BaseURL";
            if (t72.d(xmlPullParser, "BaseURL")) {
                if (i32 == 0) {
                    jD = d(xmlPullParser, jD);
                    i32 = i;
                }
                arrayList17.addAll(e(xmlPullParser, arrayListG, z));
                arrayListG = arrayListG;
                arrayList17 = arrayList17;
                j13 = j13;
                z = z;
                i2 = i30;
                i3 = i;
                arrayList16 = arrayList16;
                j3 = j12;
            } else {
                i2 = i30;
                i3 = i;
                String str27 = "lang";
                if (t72.d(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str25, "moreInformationURL");
                    String str28 = attributeValue4 == null ? str25 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str25, "lang");
                    String str29 = attributeValue5 == null ? str25 : attributeValue5;
                    String strNextText = str25;
                    String strNextText2 = strNextText;
                    String strNextText3 = strNextText2;
                    while (true) {
                        xmlPullParser.next();
                        j = j12;
                        if (t72.d(xmlPullParser, "Title")) {
                            strNextText = xmlPullParser.nextText();
                        } else if (t72.d(xmlPullParser, "Source")) {
                            strNextText2 = xmlPullParser.nextText();
                        } else if (t72.d(xmlPullParser, "Copyright")) {
                            strNextText3 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        String str30 = strNextText;
                        String str31 = strNextText2;
                        String str32 = strNextText3;
                        if (t72.c(xmlPullParser, "ProgramInformation")) {
                            mc3 mc3Var2 = new mc3(str30, str31, str32, str28, str29);
                            arrayListG = arrayListG;
                            arrayList17 = arrayList17;
                            j13 = j13;
                            mc3Var = mc3Var2;
                        } else {
                            strNextText = str30;
                            strNextText2 = str31;
                            strNextText3 = str32;
                            j12 = j;
                        }
                    }
                } else {
                    j = j12;
                    if (t72.d(xmlPullParser, "UTCTiming")) {
                        rt0Var = new rt0(xmlPullParser.getAttributeValue(str25, "schemeIdUri"), xmlPullParser.getAttributeValue(str25, "value"), 17);
                    } else {
                        if (t72.d(xmlPullParser, "Location")) {
                            uriH = wb6.h(uri.toString(), xmlPullParser.nextText());
                        } else if (t72.d(xmlPullParser, "ServiceDescription")) {
                            float f2 = -3.4028235E38f;
                            float f3 = -3.4028235E38f;
                            long j14 = j;
                            long j15 = j14;
                            long j16 = j15;
                            while (true) {
                                xmlPullParser.next();
                                if (t72.d(xmlPullParser, "Latency")) {
                                    arrayListG = arrayListG;
                                    String attributeValue6 = xmlPullParser.getAttributeValue(null, "target");
                                    j14 = attributeValue6 == null ? j : Long.parseLong(attributeValue6);
                                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "min");
                                    j15 = attributeValue7 == null ? j : Long.parseLong(attributeValue7);
                                    String attributeValue8 = xmlPullParser.getAttributeValue(null, "max");
                                    j16 = attributeValue8 == null ? j : Long.parseLong(attributeValue8);
                                } else {
                                    arrayListG = arrayListG;
                                    if (t72.d(xmlPullParser, "PlaybackRate")) {
                                        String attributeValue9 = xmlPullParser.getAttributeValue(null, "min");
                                        f2 = attributeValue9 == null ? -3.4028235E38f : Float.parseFloat(attributeValue9);
                                        String attributeValue10 = xmlPullParser.getAttributeValue(null, "max");
                                        f3 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                    }
                                }
                                long j17 = j14;
                                long j18 = jD;
                                long j19 = j15;
                                long j20 = jI4;
                                long j21 = j16;
                                if (t72.c(xmlPullParser, "ServiceDescription")) {
                                    mc2 mc2Var2 = new mc2();
                                    mc2Var2.a = j17;
                                    mc2Var2.b = j19;
                                    mc2Var2.c = j21;
                                    mc2Var2.d = f2;
                                    mc2Var2.e = f3;
                                    mc2Var = mc2Var2;
                                    j13 = j13;
                                    z = z;
                                    arrayList16 = arrayList16;
                                    jD = j18;
                                    j2 = j20;
                                    j3 = j;
                                    arrayList17 = arrayList17;
                                } else {
                                    j16 = j21;
                                    jI4 = j20;
                                    arrayListG = arrayListG;
                                    j15 = j19;
                                    jD = j18;
                                    j14 = j17;
                                }
                            }
                        } else {
                            arrayListG = arrayListG;
                            long j22 = jD;
                            long j23 = jI4;
                            if (t72.d(xmlPullParser, "Period") && i33 == 0) {
                                ArrayList arrayList18 = !arrayList17.isEmpty() ? arrayList17 : arrayListG;
                                String str33 = TranslateLanguage.INDONESIAN;
                                String attributeValue11 = xmlPullParser.getAttributeValue(null, TranslateLanguage.INDONESIAN);
                                long jI6 = i(xmlPullParser, "start", j13);
                                String str34 = "duration";
                                String str35 = "schemeIdUri";
                                long j24 = jT != j ? jT + jI6 : j;
                                long jI7 = i(xmlPullParser, "duration", j);
                                ArrayList arrayList19 = new ArrayList();
                                ArrayList arrayList20 = new ArrayList();
                                ArrayList arrayList21 = new ArrayList();
                                long j25 = j;
                                String str36 = "value";
                                Object obj = "Period";
                                int i34 = i2;
                                long jD2 = j22;
                                jr3 jr3VarR2 = null;
                                while (true) {
                                    xmlPullParser.next();
                                    if (t72.d(xmlPullParser, str26)) {
                                        if (i34 == 0) {
                                            jD2 = d(xmlPullParser, jD2);
                                            i34 = i3;
                                        }
                                        arrayList21.addAll(e(xmlPullParser, arrayList18, z));
                                        arrayList = arrayList18;
                                        str3 = str33;
                                        j13 = j13;
                                        str26 = str26;
                                        str4 = str34;
                                        str = str35;
                                        j4 = jD2;
                                        str2 = str27;
                                        j5 = j24;
                                        arrayList19 = arrayList19;
                                        j3 = -9223372036854775807L;
                                        arrayList2 = arrayList21;
                                        z = z;
                                        j2 = j23;
                                        j22 = j22;
                                        arrayList17 = arrayList17;
                                        arrayList16 = arrayList16;
                                        j6 = jI7;
                                    } else {
                                        j4 = jD2;
                                        arrayList = arrayList18;
                                        if (t72.d(xmlPullParser, "AdaptationSet")) {
                                            ArrayList arrayList22 = !arrayList21.isEmpty() ? arrayList21 : arrayList;
                                            String str37 = "SegmentTemplate";
                                            String attributeValue12 = xmlPullParser.getAttributeValue(null, str33);
                                            long j26 = attributeValue12 == null ? -1L : Long.parseLong(attributeValue12);
                                            int iG = g(xmlPullParser);
                                            String str38 = "AdaptationSet";
                                            String attributeValue13 = xmlPullParser.getAttributeValue(null, "mimeType");
                                            arrayList2 = arrayList21;
                                            String str39 = "codecs";
                                            String attributeValue14 = xmlPullParser.getAttributeValue(null, "codecs");
                                            ArrayList arrayList23 = arrayList17;
                                            String attributeValue15 = xmlPullParser.getAttributeValue(null, "width");
                                            int i35 = attributeValue15 == null ? -1 : Integer.parseInt(attributeValue15);
                                            j13 = j13;
                                            String attributeValue16 = xmlPullParser.getAttributeValue(null, "height");
                                            int i36 = attributeValue16 == null ? -1 : Integer.parseInt(attributeValue16);
                                            float fJ = j(xmlPullParser, -1.0f);
                                            String str40 = str34;
                                            String attributeValue17 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                            int i37 = attributeValue17 == null ? -1 : Integer.parseInt(attributeValue17);
                                            String attributeValue18 = xmlPullParser.getAttributeValue(null, str27);
                                            str = str35;
                                            String attributeValue19 = xmlPullParser.getAttributeValue(null, "label");
                                            ArrayList arrayList24 = new ArrayList();
                                            ArrayList arrayList25 = new ArrayList();
                                            String str41 = attributeValue19;
                                            ArrayList arrayList26 = new ArrayList();
                                            ArrayList arrayList27 = new ArrayList();
                                            String str42 = "SegmentList";
                                            ArrayList arrayList28 = new ArrayList();
                                            String str43 = "SegmentBase";
                                            ArrayList arrayList29 = new ArrayList();
                                            String str44 = "audioSamplingRate";
                                            ArrayList arrayList30 = new ArrayList();
                                            float f4 = fJ;
                                            ArrayList arrayList31 = new ArrayList();
                                            ArrayList arrayList32 = new ArrayList();
                                            String str45 = str33;
                                            String str46 = "mimeType";
                                            String str47 = "width";
                                            int i38 = i2;
                                            jr3 jr3VarR3 = jr3VarR2;
                                            long j27 = j25;
                                            long jD3 = j4;
                                            String str48 = attributeValue18;
                                            int iC = -1;
                                            String str49 = "height";
                                            int i39 = iG;
                                            String str50 = null;
                                            while (true) {
                                                xmlPullParser.next();
                                                if (t72.d(xmlPullParser, str26)) {
                                                    if (i38 == 0) {
                                                        jD3 = d(xmlPullParser, jD3);
                                                        i38 = i3;
                                                    }
                                                    j8 = jD3;
                                                    arrayList32.addAll(e(xmlPullParser, arrayList22, z));
                                                } else {
                                                    j8 = jD3;
                                                    if (t72.d(xmlPullParser, "ContentProtection")) {
                                                        Pair pairF = f(xmlPullParser);
                                                        Object obj2 = pairF.first;
                                                        if (obj2 != null) {
                                                            str50 = (String) obj2;
                                                        }
                                                        Object obj3 = pairF.second;
                                                        if (obj3 != null) {
                                                            arrayList25.add((ky0) obj3);
                                                        }
                                                    } else {
                                                        if (t72.d(xmlPullParser, "ContentComponent")) {
                                                            String attributeValue20 = xmlPullParser.getAttributeValue(null, str27);
                                                            if (str48 == null) {
                                                                str48 = attributeValue20;
                                                            } else if (attributeValue20 != null) {
                                                                r26.g(str48.equals(attributeValue20));
                                                            }
                                                            int iG2 = g(xmlPullParser);
                                                            if (i39 == -1) {
                                                                i39 = iG2;
                                                            } else if (iG2 != -1) {
                                                                r26.g(i39 == iG2 ? i3 : i2);
                                                            }
                                                            str48 = str48;
                                                            arrayList32 = arrayList32;
                                                            arrayList30 = arrayList30;
                                                            j24 = j24;
                                                            arrayList2 = arrayList2;
                                                            i5 = i39;
                                                            z = z;
                                                            str20 = str38;
                                                            str39 = str39;
                                                            j6 = jI7;
                                                            str7 = str44;
                                                            ArrayList arrayList33 = arrayList23;
                                                            arrayList3 = arrayList27;
                                                            j2 = j23;
                                                            j22 = j22;
                                                            arrayList17 = arrayList33;
                                                            arrayList16 = arrayList16;
                                                        } else {
                                                            if (t72.d(xmlPullParser, "Role")) {
                                                                arrayList28.add(h(xmlPullParser, "Role"));
                                                                i4 = i39;
                                                            } else {
                                                                String str51 = "AudioChannelConfiguration";
                                                                if (t72.d(xmlPullParser, "AudioChannelConfiguration")) {
                                                                    iC = c(xmlPullParser);
                                                                } else {
                                                                    i4 = i39;
                                                                    if (t72.d(xmlPullParser, "Accessibility")) {
                                                                        arrayList27.add(h(xmlPullParser, "Accessibility"));
                                                                    } else {
                                                                        if (t72.d(xmlPullParser, "EssentialProperty")) {
                                                                            arrayList29.add(h(xmlPullParser, "EssentialProperty"));
                                                                        } else {
                                                                            str27 = str27;
                                                                            String str52 = "SupplementalProperty";
                                                                            if (t72.d(xmlPullParser, "SupplementalProperty")) {
                                                                                arrayList30.add(h(xmlPullParser, "SupplementalProperty"));
                                                                                str27 = str27;
                                                                                arrayList32 = arrayList32;
                                                                                arrayList30 = arrayList30;
                                                                                j24 = j24;
                                                                                arrayList2 = arrayList2;
                                                                                z = z;
                                                                                str39 = str39;
                                                                                j6 = jI7;
                                                                                str7 = str44;
                                                                                ArrayList arrayList34 = arrayList23;
                                                                                arrayList3 = arrayList27;
                                                                                j2 = j23;
                                                                                j22 = j22;
                                                                                arrayList17 = arrayList34;
                                                                                arrayList16 = arrayList16;
                                                                                j27 = j27;
                                                                                i5 = i4;
                                                                            } else {
                                                                                arrayList28 = arrayList28;
                                                                                String str53 = "Representation";
                                                                                if (t72.d(xmlPullParser, "Representation")) {
                                                                                    ArrayList arrayList35 = !arrayList32.isEmpty() ? arrayList32 : arrayList22;
                                                                                    String str54 = "ContentProtection";
                                                                                    String str55 = "InbandEventStream";
                                                                                    String str56 = str45;
                                                                                    String str57 = "EssentialProperty";
                                                                                    String attributeValue21 = xmlPullParser.getAttributeValue(null, str56);
                                                                                    str45 = str56;
                                                                                    String attributeValue22 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                                    if (attributeValue22 == null) {
                                                                                        str8 = str46;
                                                                                        i6 = -1;
                                                                                    } else {
                                                                                        String str58 = str46;
                                                                                        i6 = Integer.parseInt(attributeValue22);
                                                                                        str8 = str58;
                                                                                    }
                                                                                    String attributeValue23 = xmlPullParser.getAttributeValue(null, str8);
                                                                                    String str59 = attributeValue23 == null ? attributeValue13 : attributeValue23;
                                                                                    String attributeValue24 = xmlPullParser.getAttributeValue(null, str39);
                                                                                    str46 = str8;
                                                                                    str47 = str47;
                                                                                    String str60 = attributeValue24 == null ? attributeValue14 : attributeValue24;
                                                                                    String attributeValue25 = xmlPullParser.getAttributeValue(null, str47);
                                                                                    if (attributeValue25 == null) {
                                                                                        str49 = str49;
                                                                                        i7 = i35;
                                                                                    } else {
                                                                                        str49 = str49;
                                                                                        i7 = Integer.parseInt(attributeValue25);
                                                                                    }
                                                                                    String attributeValue26 = xmlPullParser.getAttributeValue(null, str49);
                                                                                    if (attributeValue26 == null) {
                                                                                        f = f4;
                                                                                        i8 = i36;
                                                                                    } else {
                                                                                        f = f4;
                                                                                        i8 = Integer.parseInt(attributeValue26);
                                                                                    }
                                                                                    float fJ2 = j(xmlPullParser, f);
                                                                                    f4 = f;
                                                                                    String str61 = str44;
                                                                                    String attributeValue27 = xmlPullParser.getAttributeValue(null, str61);
                                                                                    int i40 = attributeValue27 == null ? i37 : Integer.parseInt(attributeValue27);
                                                                                    ArrayList arrayList36 = new ArrayList();
                                                                                    ArrayList arrayList37 = new ArrayList();
                                                                                    ArrayList arrayList38 = new ArrayList(arrayList29);
                                                                                    arrayList29 = arrayList29;
                                                                                    ArrayList arrayList39 = new ArrayList(arrayList30);
                                                                                    ArrayList arrayList40 = new ArrayList();
                                                                                    int i41 = i40;
                                                                                    str7 = str61;
                                                                                    String str62 = str48;
                                                                                    arrayList25 = arrayList25;
                                                                                    int i42 = i2;
                                                                                    jr3 jr3VarP = jr3VarR3;
                                                                                    long j28 = j27;
                                                                                    int iC2 = iC;
                                                                                    long jD4 = j8;
                                                                                    String str63 = null;
                                                                                    while (true) {
                                                                                        xmlPullParser.next();
                                                                                        if (t72.d(xmlPullParser, str26)) {
                                                                                            if (i42 == 0) {
                                                                                                jD4 = d(xmlPullParser, jD4);
                                                                                                i42 = i3;
                                                                                            }
                                                                                            arrayList22 = arrayList22;
                                                                                            arrayList40.addAll(e(xmlPullParser, arrayList35, z));
                                                                                        } else {
                                                                                            arrayList22 = arrayList22;
                                                                                            if (t72.d(xmlPullParser, str51)) {
                                                                                                iC2 = c(xmlPullParser);
                                                                                            } else {
                                                                                                String str64 = str43;
                                                                                                if (t72.d(xmlPullParser, str64)) {
                                                                                                    jr3VarP = p(xmlPullParser, (ir3) jr3VarP);
                                                                                                    str9 = str64;
                                                                                                    i9 = iC2;
                                                                                                    arrayList4 = arrayList36;
                                                                                                    j10 = jD4;
                                                                                                    z = z;
                                                                                                    j9 = jI7;
                                                                                                    j2 = j23;
                                                                                                    arrayList17 = arrayList23;
                                                                                                    str37 = str37;
                                                                                                    jr3VarR = jr3VarP;
                                                                                                    str10 = str63;
                                                                                                } else {
                                                                                                    str51 = str51;
                                                                                                    String str65 = str42;
                                                                                                    if (t72.d(xmlPullParser, str65)) {
                                                                                                        arrayList32 = arrayList32;
                                                                                                        str26 = str26;
                                                                                                        long jD5 = d(xmlPullParser, j28);
                                                                                                        str42 = str65;
                                                                                                        str9 = str64;
                                                                                                        arrayList40 = arrayList40;
                                                                                                        long j29 = j24;
                                                                                                        arrayList19 = arrayList19;
                                                                                                        arrayList20 = arrayList20;
                                                                                                        str38 = str38;
                                                                                                        arrayList2 = arrayList2;
                                                                                                        str40 = str40;
                                                                                                        str47 = str47;
                                                                                                        str = str;
                                                                                                        arrayList24 = arrayList24;
                                                                                                        str41 = str41;
                                                                                                        arrayList26 = arrayList26;
                                                                                                        str49 = str49;
                                                                                                        arrayList31 = arrayList31;
                                                                                                        i6 = i6;
                                                                                                        str54 = str54;
                                                                                                        str45 = str45;
                                                                                                        str46 = str46;
                                                                                                        arrayList25 = arrayList25;
                                                                                                        str62 = str62;
                                                                                                        i41 = i41;
                                                                                                        ArrayList arrayList41 = arrayList30;
                                                                                                        long j30 = jI7;
                                                                                                        str39 = str39;
                                                                                                        str7 = str7;
                                                                                                        ArrayList arrayList42 = arrayList38;
                                                                                                        str57 = str57;
                                                                                                        ArrayList arrayList43 = arrayList23;
                                                                                                        arrayList27 = arrayList27;
                                                                                                        long j31 = j23;
                                                                                                        j22 = j22;
                                                                                                        arrayList17 = arrayList43;
                                                                                                        arrayList16 = arrayList16;
                                                                                                        arrayList35 = arrayList35;
                                                                                                        str37 = str37;
                                                                                                        j9 = j30;
                                                                                                        j28 = jD5;
                                                                                                        j10 = jD4;
                                                                                                        j24 = j29;
                                                                                                        arrayList30 = arrayList41;
                                                                                                        str53 = str53;
                                                                                                        str55 = str55;
                                                                                                        jr3VarR = q(xmlPullParser, (fr3) jr3VarP, j29, j30, jD4, jD5, j31);
                                                                                                        arrayList38 = arrayList42;
                                                                                                        arrayList39 = arrayList39;
                                                                                                        i9 = iC2;
                                                                                                        z = z;
                                                                                                        str10 = str63;
                                                                                                        j2 = j31;
                                                                                                        arrayList4 = arrayList36;
                                                                                                    } else {
                                                                                                        str42 = str65;
                                                                                                        str9 = str64;
                                                                                                        long j32 = jD4;
                                                                                                        arrayList32 = arrayList32;
                                                                                                        str26 = str26;
                                                                                                        arrayList40 = arrayList40;
                                                                                                        j24 = j24;
                                                                                                        arrayList19 = arrayList19;
                                                                                                        arrayList20 = arrayList20;
                                                                                                        str38 = str38;
                                                                                                        arrayList2 = arrayList2;
                                                                                                        str40 = str40;
                                                                                                        str47 = str47;
                                                                                                        str = str;
                                                                                                        arrayList24 = arrayList24;
                                                                                                        str41 = str41;
                                                                                                        arrayList26 = arrayList26;
                                                                                                        str49 = str49;
                                                                                                        arrayList31 = arrayList31;
                                                                                                        i6 = i6;
                                                                                                        str54 = str54;
                                                                                                        str45 = str45;
                                                                                                        str46 = str46;
                                                                                                        arrayList25 = arrayList25;
                                                                                                        str62 = str62;
                                                                                                        i41 = i41;
                                                                                                        ArrayList arrayList44 = arrayList30;
                                                                                                        j9 = jI7;
                                                                                                        ArrayList arrayList45 = arrayList38;
                                                                                                        str57 = str57;
                                                                                                        long j33 = j23;
                                                                                                        arrayList17 = arrayList23;
                                                                                                        str37 = str37;
                                                                                                        if (t72.d(xmlPullParser, str37)) {
                                                                                                            j2 = j33;
                                                                                                            long jD6 = d(xmlPullParser, j28);
                                                                                                            z = z;
                                                                                                            j10 = j32;
                                                                                                            arrayList30 = arrayList44;
                                                                                                            j28 = jD6;
                                                                                                            jr3VarR = r(xmlPullParser, (gr3) jr3VarP, arrayList44, j24, j9, j10, jD6, j2);
                                                                                                            arrayList4 = arrayList36;
                                                                                                        } else {
                                                                                                            arrayList30 = arrayList44;
                                                                                                            j10 = j32;
                                                                                                            z = z;
                                                                                                            j2 = j33;
                                                                                                            if (t72.d(xmlPullParser, str54)) {
                                                                                                                Pair pairF2 = f(xmlPullParser);
                                                                                                                Object obj4 = pairF2.first;
                                                                                                                if (obj4 != null) {
                                                                                                                    str63 = (String) obj4;
                                                                                                                }
                                                                                                                Object obj5 = pairF2.second;
                                                                                                                if (obj5 != null) {
                                                                                                                    arrayList4 = arrayList36;
                                                                                                                    arrayList4.add((ky0) obj5);
                                                                                                                } else {
                                                                                                                    arrayList4 = arrayList36;
                                                                                                                }
                                                                                                                j28 = j28;
                                                                                                                jr3VarR = jr3VarP;
                                                                                                            } else {
                                                                                                                str55 = str55;
                                                                                                                arrayList4 = arrayList36;
                                                                                                                if (t72.d(xmlPullParser, str55)) {
                                                                                                                    j28 = j28;
                                                                                                                    arrayList37.add(h(xmlPullParser, str55));
                                                                                                                    arrayList38 = arrayList45;
                                                                                                                } else {
                                                                                                                    j28 = j28;
                                                                                                                    ArrayList arrayList46 = arrayList37;
                                                                                                                    if (t72.d(xmlPullParser, str57)) {
                                                                                                                        arrayList37 = arrayList46;
                                                                                                                        arrayList38 = arrayList45;
                                                                                                                        arrayList38.add(h(xmlPullParser, str57));
                                                                                                                    } else {
                                                                                                                        arrayList37 = arrayList46;
                                                                                                                        str52 = str52;
                                                                                                                        arrayList38 = arrayList45;
                                                                                                                        if (t72.d(xmlPullParser, str52)) {
                                                                                                                            j24 = j24;
                                                                                                                            arrayList39 = arrayList39;
                                                                                                                            arrayList39.add(h(xmlPullParser, str52));
                                                                                                                        } else {
                                                                                                                            j24 = j24;
                                                                                                                            arrayList39 = arrayList39;
                                                                                                                            b(xmlPullParser);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    str52 = str52;
                                                                                                                    str53 = str53;
                                                                                                                    jr3VarR = jr3VarP;
                                                                                                                }
                                                                                                                arrayList39 = arrayList39;
                                                                                                                str52 = str52;
                                                                                                                str53 = str53;
                                                                                                                jr3VarR = jr3VarP;
                                                                                                            }
                                                                                                            i9 = iC2;
                                                                                                            str10 = str63;
                                                                                                        }
                                                                                                        arrayList38 = arrayList45;
                                                                                                        arrayList39 = arrayList39;
                                                                                                        i9 = iC2;
                                                                                                        str10 = str63;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            if (t72.c(xmlPullParser, str53)) {
                                                                                                if (nl2.j(str59)) {
                                                                                                    strD = nl2.a(str60);
                                                                                                } else {
                                                                                                    if (nl2.m(str59)) {
                                                                                                        strD = nl2.i(str60);
                                                                                                    } else if (nl2.l(str59) && !nl2.k(str59)) {
                                                                                                        str11 = str59;
                                                                                                        if ("application/mp4".equals(str11)) {
                                                                                                            strD = nl2.d(str60);
                                                                                                            if ("text/vtt".equals(strD)) {
                                                                                                                strD = "application/x-mp4-vtt";
                                                                                                            }
                                                                                                        } else {
                                                                                                            strD = null;
                                                                                                        }
                                                                                                    } else {
                                                                                                        strD = str59;
                                                                                                        str11 = strD;
                                                                                                    }
                                                                                                    if ("audio/eac3".equals(strD)) {
                                                                                                        i24 = i2;
                                                                                                        while (true) {
                                                                                                            str12 = "ec+3";
                                                                                                            if (i24 < arrayList39.size()) {
                                                                                                                vt0 vt0Var5 = (vt0) arrayList39.get(i24);
                                                                                                                i25 = i24;
                                                                                                                str19 = vt0Var5.a;
                                                                                                                String str66 = vt0Var5.b;
                                                                                                                arrayList5 = arrayList39;
                                                                                                                if (("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str19) || !"JOC".equals(str66)) && !("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str19) && "ec+3".equals(str66))) {
                                                                                                                    i24 = i25 + 1;
                                                                                                                    arrayList39 = arrayList5;
                                                                                                                } else {
                                                                                                                    strD = "audio/eac3-joc";
                                                                                                                }
                                                                                                            } else {
                                                                                                                arrayList5 = arrayList39;
                                                                                                                strD = "audio/eac3";
                                                                                                            }
                                                                                                        }
                                                                                                        if (!"audio/eac3-joc".equals(strD)) {
                                                                                                        }
                                                                                                        i10 = i2;
                                                                                                        i11 = i10;
                                                                                                        while (i10 < arrayList28.size()) {
                                                                                                            ArrayList arrayList47 = arrayList28;
                                                                                                            int i43 = i10;
                                                                                                            vt0Var4 = (vt0) arrayList47.get(i10);
                                                                                                            long j34 = j9;
                                                                                                            if (!p26.a("urn:mpeg:dash:role:2011", vt0Var4.a)) {
                                                                                                                str18 = vt0Var4.b;
                                                                                                                if (str18 == null && (str18.equals("forced_subtitle") || str18.equals("forced-subtitle"))) {
                                                                                                                    i23 = 2;
                                                                                                                } else {
                                                                                                                    i23 = i2;
                                                                                                                }
                                                                                                                i11 |= i23;
                                                                                                            }
                                                                                                            i10 = i43 + 1;
                                                                                                            arrayList28 = arrayList47;
                                                                                                            j9 = j34;
                                                                                                        }
                                                                                                        long j35 = j9;
                                                                                                        arrayList6 = arrayList28;
                                                                                                        i12 = i2;
                                                                                                        iN = i12;
                                                                                                        while (i12 < arrayList6.size()) {
                                                                                                            vt0Var3 = (vt0) arrayList6.get(i12);
                                                                                                            int i44 = i12;
                                                                                                            if (p26.a("urn:mpeg:dash:role:2011", vt0Var3.a)) {
                                                                                                                iN |= n(vt0Var3.b);
                                                                                                            }
                                                                                                            i12 = i44 + 1;
                                                                                                        }
                                                                                                        int i45 = iN;
                                                                                                        i13 = i2;
                                                                                                        i14 = i13;
                                                                                                        while (i13 < arrayList27.size()) {
                                                                                                            ArrayList arrayList48 = arrayList27;
                                                                                                            int i46 = i13;
                                                                                                            vt0Var2 = (vt0) arrayList48.get(i13);
                                                                                                            i21 = i14;
                                                                                                            str16 = vt0Var2.a;
                                                                                                            String str67 = str11;
                                                                                                            str17 = vt0Var2.b;
                                                                                                            if (p26.a("urn:mpeg:dash:role:2011", str16)) {
                                                                                                                iN2 = n(str17);
                                                                                                            } else {
                                                                                                                if (p26.a("urn:tva:metadata:cs:AudioPurposeCS:2007", vt0Var2.a)) {
                                                                                                                    i14 = i21;
                                                                                                                } else if (str17 == null) {
                                                                                                                    switch (str17.hashCode()) {
                                                                                                                        case 49:
                                                                                                                            if (str17.equals("1")) {
                                                                                                                                i22 = i2;
                                                                                                                            } else {
                                                                                                                                i22 = -1;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                                                                                                            if (str17.equals("2")) {
                                                                                                                                i22 = i3;
                                                                                                                            } else {
                                                                                                                                i22 = -1;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 51:
                                                                                                                            if (str17.equals("3")) {
                                                                                                                                i22 = 2;
                                                                                                                            } else {
                                                                                                                                i22 = -1;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 52:
                                                                                                                            if (str17.equals("4")) {
                                                                                                                                i22 = 3;
                                                                                                                            } else {
                                                                                                                                i22 = -1;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 53:
                                                                                                                        default:
                                                                                                                            i22 = -1;
                                                                                                                            break;
                                                                                                                        case 54:
                                                                                                                            if (str17.equals("6")) {
                                                                                                                                i22 = 4;
                                                                                                                            } else {
                                                                                                                                i22 = -1;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                    switch (i22) {
                                                                                                                        case 0:
                                                                                                                            iN2 = 512;
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            iN2 = 2048;
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            iN2 = 4;
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            iN2 = 8;
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            iN2 = i3;
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            iN2 = i2;
                                                                                                                            break;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    iN2 = i2;
                                                                                                                }
                                                                                                                i13 = i46 + 1;
                                                                                                                arrayList27 = arrayList48;
                                                                                                                str11 = str67;
                                                                                                            }
                                                                                                            i14 = i21 | iN2;
                                                                                                            i13 = i46 + 1;
                                                                                                            arrayList27 = arrayList48;
                                                                                                            str11 = str67;
                                                                                                        }
                                                                                                        String str68 = str11;
                                                                                                        arrayList7 = arrayList27;
                                                                                                        int iO = i45 | i14 | o(arrayList38) | o(arrayList5);
                                                                                                        i15 = i2;
                                                                                                        while (true) {
                                                                                                            if (i15 < arrayList38.size()) {
                                                                                                                vt0Var = (vt0) arrayList38.get(i15);
                                                                                                                arrayList8 = arrayList38;
                                                                                                                if ((p26.a("http://dashif.org/thumbnail_tile", vt0Var.a) || p26.a("http://dashif.org/guidelines/thumbnail_tile", vt0Var.a)) && (str15 = vt0Var.b) != null) {
                                                                                                                    int i47 = lw4.a;
                                                                                                                    strArrSplit = str15.split("x", -1);
                                                                                                                    if (strArrSplit.length != 2) {
                                                                                                                        continue;
                                                                                                                    } else {
                                                                                                                        try {
                                                                                                                            pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                                        } catch (NumberFormatException unused) {
                                                                                                                            continue;
                                                                                                                            i15++;
                                                                                                                            arrayList38 = arrayList8;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                i15++;
                                                                                                                arrayList38 = arrayList8;
                                                                                                            } else {
                                                                                                                arrayList8 = arrayList38;
                                                                                                                pairCreate = null;
                                                                                                            }
                                                                                                        }
                                                                                                        lc1Var = new lc1();
                                                                                                        lc1Var.a = attributeValue21;
                                                                                                        lc1Var.k = nl2.n(str68);
                                                                                                        lc1Var.l = nl2.n(strD);
                                                                                                        lc1Var.i = str12;
                                                                                                        lc1Var.h = i6;
                                                                                                        lc1Var.e = i11;
                                                                                                        lc1Var.f = iO;
                                                                                                        String str69 = str62;
                                                                                                        lc1Var.d = str69;
                                                                                                        if (pairCreate != null) {
                                                                                                            iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                                        } else {
                                                                                                            iIntValue = -1;
                                                                                                        }
                                                                                                        lc1Var.G = iIntValue;
                                                                                                        if (pairCreate != null) {
                                                                                                            iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                                        } else {
                                                                                                            iIntValue2 = -1;
                                                                                                        }
                                                                                                        lc1Var.H = iIntValue2;
                                                                                                        if (nl2.m(strD)) {
                                                                                                            lc1Var.r = i7;
                                                                                                            lc1Var.s = i8;
                                                                                                            lc1Var.t = fJ2;
                                                                                                        } else {
                                                                                                            i16 = i7;
                                                                                                            i17 = i8;
                                                                                                            if (nl2.j(strD)) {
                                                                                                                lc1Var.z = i9;
                                                                                                                lc1Var.A = i41;
                                                                                                            } else if (nl2.l(strD)) {
                                                                                                                if ("application/cea-608".equals(strD)) {
                                                                                                                    i20 = i2;
                                                                                                                    while (true) {
                                                                                                                        if (i20 < arrayList7.size()) {
                                                                                                                            vt0 vt0Var6 = (vt0) arrayList7.get(i20);
                                                                                                                            str14 = vt0Var6.a;
                                                                                                                            String str70 = vt0Var6.b;
                                                                                                                            if (!"urn:scte:dash:cc:cea-608:2015".equals(str14) && str70 != null) {
                                                                                                                                Matcher matcher = T.matcher(str70);
                                                                                                                                if (matcher.matches()) {
                                                                                                                                    i19 = Integer.parseInt(matcher.group(i3));
                                                                                                                                } else {
                                                                                                                                    qi5.g("Unable to parse CEA-608 channel number from: ".concat(str70));
                                                                                                                                }
                                                                                                                            }
                                                                                                                            i20++;
                                                                                                                            i3 = 1;
                                                                                                                        } else {
                                                                                                                            i19 = -1;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else if ("application/cea-708".equals(strD)) {
                                                                                                                    i18 = i2;
                                                                                                                    while (true) {
                                                                                                                        if (i18 < arrayList7.size()) {
                                                                                                                            vt0 vt0Var7 = (vt0) arrayList7.get(i18);
                                                                                                                            str13 = vt0Var7.a;
                                                                                                                            String str71 = vt0Var7.b;
                                                                                                                            if (!"urn:scte:dash:cc:cea-708:2015".equals(str13) && str71 != null) {
                                                                                                                                Matcher matcher2 = U.matcher(str71);
                                                                                                                                if (matcher2.matches()) {
                                                                                                                                    i19 = Integer.parseInt(matcher2.group(1));
                                                                                                                                } else {
                                                                                                                                    qi5.g("Unable to parse CEA-708 service block number from: ".concat(str71));
                                                                                                                                }
                                                                                                                            }
                                                                                                                            i18++;
                                                                                                                        } else {
                                                                                                                            i19 = -1;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    i19 = -1;
                                                                                                                }
                                                                                                                lc1Var.E = i19;
                                                                                                            } else if (nl2.k(strD)) {
                                                                                                                lc1Var.r = i16;
                                                                                                                lc1Var.s = i17;
                                                                                                            }
                                                                                                        }
                                                                                                        mc1 mc1Var2 = new mc1(lc1Var);
                                                                                                        if (jr3VarR != null) {
                                                                                                            ir3Var = jr3VarR;
                                                                                                        } else {
                                                                                                            ir3Var = new ir3(null, 1L, 0L, 0L, 0L);
                                                                                                        }
                                                                                                        if (arrayList40.isEmpty()) {
                                                                                                            arrayList9 = arrayList35;
                                                                                                        } else {
                                                                                                            arrayList9 = arrayList40;
                                                                                                        }
                                                                                                        yl0 yl0Var = new yl0(mc1Var2, arrayList9, ir3Var, str10, arrayList4, arrayList37, arrayList8, arrayList5);
                                                                                                        iH = nl2.h(mc1Var2.m);
                                                                                                        if (i4 != -1) {
                                                                                                            if (iH != -1) {
                                                                                                                if (i4 == iH) {
                                                                                                                    z2 = 1;
                                                                                                                } else {
                                                                                                                    z2 = i2;
                                                                                                                }
                                                                                                                r26.g(z2);
                                                                                                            }
                                                                                                            iH = i4;
                                                                                                        }
                                                                                                        ArrayList arrayList49 = arrayList31;
                                                                                                        arrayList49.add(yl0Var);
                                                                                                        i5 = iH;
                                                                                                        arrayList31 = arrayList49;
                                                                                                        str48 = str69;
                                                                                                        arrayList3 = arrayList7;
                                                                                                        arrayList28 = arrayList6;
                                                                                                        j6 = j35;
                                                                                                        arrayList24 = arrayList24;
                                                                                                        arrayList26 = arrayList26;
                                                                                                        str43 = str9;
                                                                                                    } else {
                                                                                                        arrayList5 = arrayList39;
                                                                                                    }
                                                                                                    str12 = str60;
                                                                                                    i10 = i2;
                                                                                                    i11 = i10;
                                                                                                    while (i10 < arrayList28.size()) {
                                                                                                        ArrayList arrayList410 = arrayList28;
                                                                                                        int i48 = i10;
                                                                                                        vt0Var4 = (vt0) arrayList410.get(i10);
                                                                                                        long j36 = j9;
                                                                                                        if (!p26.a("urn:mpeg:dash:role:2011", vt0Var4.a)) {
                                                                                                            str18 = vt0Var4.b;
                                                                                                            if (str18 == null) {
                                                                                                                i23 = i2;
                                                                                                            } else {
                                                                                                                i23 = 2;
                                                                                                            }
                                                                                                            i11 |= i23;
                                                                                                        }
                                                                                                        i10 = i48 + 1;
                                                                                                        arrayList28 = arrayList410;
                                                                                                        j9 = j36;
                                                                                                    }
                                                                                                    long j37 = j9;
                                                                                                    arrayList6 = arrayList28;
                                                                                                    i12 = i2;
                                                                                                    iN = i12;
                                                                                                    while (i12 < arrayList6.size()) {
                                                                                                        vt0Var3 = (vt0) arrayList6.get(i12);
                                                                                                        int i49 = i12;
                                                                                                        if (p26.a("urn:mpeg:dash:role:2011", vt0Var3.a)) {
                                                                                                            iN |= n(vt0Var3.b);
                                                                                                        }
                                                                                                        i12 = i49 + 1;
                                                                                                    }
                                                                                                    int i410 = iN;
                                                                                                    i13 = i2;
                                                                                                    i14 = i13;
                                                                                                    while (i13 < arrayList27.size()) {
                                                                                                        ArrayList arrayList411 = arrayList27;
                                                                                                        int i411 = i13;
                                                                                                        vt0Var2 = (vt0) arrayList411.get(i13);
                                                                                                        i21 = i14;
                                                                                                        str16 = vt0Var2.a;
                                                                                                        String str610 = str11;
                                                                                                        str17 = vt0Var2.b;
                                                                                                        if (p26.a("urn:mpeg:dash:role:2011", str16)) {
                                                                                                            iN2 = n(str17);
                                                                                                        } else {
                                                                                                            if (p26.a("urn:tva:metadata:cs:AudioPurposeCS:2007", vt0Var2.a)) {
                                                                                                                i14 = i21;
                                                                                                            } else if (str17 == null) {
                                                                                                                switch (str17.hashCode()) {
                                                                                                                    case 49:
                                                                                                                        if (str17.equals("1")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = i2;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                                                                                                        if (str17.equals("2")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = i3;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 51:
                                                                                                                        if (str17.equals("3")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 2;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 52:
                                                                                                                        if (str17.equals("4")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 3;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 53:
                                                                                                                    default:
                                                                                                                        i22 = -1;
                                                                                                                        break;
                                                                                                                    case 54:
                                                                                                                        if (str17.equals("6")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 4;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                }
                                                                                                                switch (i22) {
                                                                                                                    case 0:
                                                                                                                        iN2 = 512;
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        iN2 = 2048;
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        iN2 = 4;
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        iN2 = 8;
                                                                                                                        break;
                                                                                                                    case 4:
                                                                                                                        iN2 = i3;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        iN2 = i2;
                                                                                                                        break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                iN2 = i2;
                                                                                                            }
                                                                                                            i13 = i411 + 1;
                                                                                                            arrayList27 = arrayList411;
                                                                                                            str11 = str610;
                                                                                                        }
                                                                                                        i14 = i21 | iN2;
                                                                                                        i13 = i411 + 1;
                                                                                                        arrayList27 = arrayList411;
                                                                                                        str11 = str610;
                                                                                                    }
                                                                                                    String str611 = str11;
                                                                                                    arrayList7 = arrayList27;
                                                                                                    int iO2 = i410 | i14 | o(arrayList38) | o(arrayList5);
                                                                                                    i15 = i2;
                                                                                                    while (true) {
                                                                                                        if (i15 < arrayList38.size()) {
                                                                                                            vt0Var = (vt0) arrayList38.get(i15);
                                                                                                            arrayList8 = arrayList38;
                                                                                                            if (p26.a("http://dashif.org/thumbnail_tile", vt0Var.a)) {
                                                                                                                int i412 = lw4.a;
                                                                                                                strArrSplit = str15.split("x", -1);
                                                                                                                if (strArrSplit.length != 2) {
                                                                                                                    continue;
                                                                                                                } else {
                                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                                }
                                                                                                            } else {
                                                                                                                int i413 = lw4.a;
                                                                                                                strArrSplit = str15.split("x", -1);
                                                                                                                if (strArrSplit.length != 2) {
                                                                                                                    continue;
                                                                                                                } else {
                                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                                }
                                                                                                            }
                                                                                                            i15++;
                                                                                                            arrayList38 = arrayList8;
                                                                                                        } else {
                                                                                                            arrayList8 = arrayList38;
                                                                                                            pairCreate = null;
                                                                                                        }
                                                                                                    }
                                                                                                    lc1Var = new lc1();
                                                                                                    lc1Var.a = attributeValue21;
                                                                                                    lc1Var.k = nl2.n(str611);
                                                                                                    lc1Var.l = nl2.n(strD);
                                                                                                    lc1Var.i = str12;
                                                                                                    lc1Var.h = i6;
                                                                                                    lc1Var.e = i11;
                                                                                                    lc1Var.f = iO2;
                                                                                                    String str612 = str62;
                                                                                                    lc1Var.d = str612;
                                                                                                    if (pairCreate != null) {
                                                                                                        iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                                    } else {
                                                                                                        iIntValue = -1;
                                                                                                    }
                                                                                                    lc1Var.G = iIntValue;
                                                                                                    if (pairCreate != null) {
                                                                                                        iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                                    } else {
                                                                                                        iIntValue2 = -1;
                                                                                                    }
                                                                                                    lc1Var.H = iIntValue2;
                                                                                                    if (nl2.m(strD)) {
                                                                                                        lc1Var.r = i7;
                                                                                                        lc1Var.s = i8;
                                                                                                        lc1Var.t = fJ2;
                                                                                                    } else {
                                                                                                        i16 = i7;
                                                                                                        i17 = i8;
                                                                                                        if (nl2.j(strD)) {
                                                                                                            lc1Var.z = i9;
                                                                                                            lc1Var.A = i41;
                                                                                                        } else if (nl2.l(strD)) {
                                                                                                            if ("application/cea-608".equals(strD)) {
                                                                                                                i20 = i2;
                                                                                                                while (true) {
                                                                                                                    if (i20 < arrayList7.size()) {
                                                                                                                        vt0 vt0Var8 = (vt0) arrayList7.get(i20);
                                                                                                                        str14 = vt0Var8.a;
                                                                                                                        String str72 = vt0Var8.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str14)) {
                                                                                                                        }
                                                                                                                        i20++;
                                                                                                                        i3 = 1;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else if ("application/cea-708".equals(strD)) {
                                                                                                                i18 = i2;
                                                                                                                while (true) {
                                                                                                                    if (i18 < arrayList7.size()) {
                                                                                                                        vt0 vt0Var9 = (vt0) arrayList7.get(i18);
                                                                                                                        str13 = vt0Var9.a;
                                                                                                                        String str73 = vt0Var9.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str13)) {
                                                                                                                        }
                                                                                                                        i18++;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                            lc1Var.E = i19;
                                                                                                        } else if (nl2.k(strD)) {
                                                                                                            lc1Var.r = i16;
                                                                                                            lc1Var.s = i17;
                                                                                                        }
                                                                                                    }
                                                                                                    mc1 mc1Var3 = new mc1(lc1Var);
                                                                                                    if (jr3VarR != null) {
                                                                                                        ir3Var = jr3VarR;
                                                                                                    } else {
                                                                                                        ir3Var = new ir3(null, 1L, 0L, 0L, 0L);
                                                                                                    }
                                                                                                    if (arrayList40.isEmpty()) {
                                                                                                        arrayList9 = arrayList40;
                                                                                                    } else {
                                                                                                        arrayList9 = arrayList35;
                                                                                                    }
                                                                                                    yl0 yl0Var2 = new yl0(mc1Var3, arrayList9, ir3Var, str10, arrayList4, arrayList37, arrayList8, arrayList5);
                                                                                                    iH = nl2.h(mc1Var3.m);
                                                                                                    if (i4 != -1) {
                                                                                                        if (iH != -1) {
                                                                                                            if (i4 == iH) {
                                                                                                                z2 = 1;
                                                                                                            } else {
                                                                                                                z2 = i2;
                                                                                                            }
                                                                                                            r26.g(z2);
                                                                                                        }
                                                                                                        iH = i4;
                                                                                                    }
                                                                                                    ArrayList arrayList412 = arrayList31;
                                                                                                    arrayList412.add(yl0Var2);
                                                                                                    i5 = iH;
                                                                                                    arrayList31 = arrayList412;
                                                                                                    str48 = str612;
                                                                                                    arrayList3 = arrayList7;
                                                                                                    arrayList28 = arrayList6;
                                                                                                    j6 = j37;
                                                                                                    arrayList24 = arrayList24;
                                                                                                    arrayList26 = arrayList26;
                                                                                                    str43 = str9;
                                                                                                }
                                                                                                str11 = str59;
                                                                                                if ("audio/eac3".equals(strD)) {
                                                                                                    i24 = i2;
                                                                                                    while (true) {
                                                                                                        str12 = "ec+3";
                                                                                                        if (i24 < arrayList39.size()) {
                                                                                                            vt0 vt0Var10 = (vt0) arrayList39.get(i24);
                                                                                                            i25 = i24;
                                                                                                            str19 = vt0Var10.a;
                                                                                                            String str613 = vt0Var10.b;
                                                                                                            arrayList5 = arrayList39;
                                                                                                            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str19)) {
                                                                                                                i24 = i25 + 1;
                                                                                                                arrayList39 = arrayList5;
                                                                                                            } else {
                                                                                                                i24 = i25 + 1;
                                                                                                                arrayList39 = arrayList5;
                                                                                                            }
                                                                                                            strD = "audio/eac3-joc";
                                                                                                        } else {
                                                                                                            arrayList5 = arrayList39;
                                                                                                            strD = "audio/eac3";
                                                                                                        }
                                                                                                    }
                                                                                                    if (!"audio/eac3-joc".equals(strD)) {
                                                                                                    }
                                                                                                    i10 = i2;
                                                                                                    i11 = i10;
                                                                                                    while (i10 < arrayList28.size()) {
                                                                                                        ArrayList arrayList413 = arrayList28;
                                                                                                        int i414 = i10;
                                                                                                        vt0Var4 = (vt0) arrayList413.get(i10);
                                                                                                        long j38 = j9;
                                                                                                        if (!p26.a("urn:mpeg:dash:role:2011", vt0Var4.a)) {
                                                                                                            str18 = vt0Var4.b;
                                                                                                            if (str18 == null) {
                                                                                                                i23 = i2;
                                                                                                            } else {
                                                                                                                i23 = 2;
                                                                                                            }
                                                                                                            i11 |= i23;
                                                                                                        }
                                                                                                        i10 = i414 + 1;
                                                                                                        arrayList28 = arrayList413;
                                                                                                        j9 = j38;
                                                                                                    }
                                                                                                    long j39 = j9;
                                                                                                    arrayList6 = arrayList28;
                                                                                                    i12 = i2;
                                                                                                    iN = i12;
                                                                                                    while (i12 < arrayList6.size()) {
                                                                                                        vt0Var3 = (vt0) arrayList6.get(i12);
                                                                                                        int i415 = i12;
                                                                                                        if (p26.a("urn:mpeg:dash:role:2011", vt0Var3.a)) {
                                                                                                            iN |= n(vt0Var3.b);
                                                                                                        }
                                                                                                        i12 = i415 + 1;
                                                                                                    }
                                                                                                    int i416 = iN;
                                                                                                    i13 = i2;
                                                                                                    i14 = i13;
                                                                                                    while (i13 < arrayList27.size()) {
                                                                                                        ArrayList arrayList414 = arrayList27;
                                                                                                        int i417 = i13;
                                                                                                        vt0Var2 = (vt0) arrayList414.get(i13);
                                                                                                        i21 = i14;
                                                                                                        str16 = vt0Var2.a;
                                                                                                        String str614 = str11;
                                                                                                        str17 = vt0Var2.b;
                                                                                                        if (p26.a("urn:mpeg:dash:role:2011", str16)) {
                                                                                                            iN2 = n(str17);
                                                                                                        } else {
                                                                                                            if (p26.a("urn:tva:metadata:cs:AudioPurposeCS:2007", vt0Var2.a)) {
                                                                                                                i14 = i21;
                                                                                                            } else if (str17 == null) {
                                                                                                                switch (str17.hashCode()) {
                                                                                                                    case 49:
                                                                                                                        if (str17.equals("1")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = i2;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                                                                                                        if (str17.equals("2")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = i3;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 51:
                                                                                                                        if (str17.equals("3")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 2;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 52:
                                                                                                                        if (str17.equals("4")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 3;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 53:
                                                                                                                    default:
                                                                                                                        i22 = -1;
                                                                                                                        break;
                                                                                                                    case 54:
                                                                                                                        if (str17.equals("6")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 4;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                }
                                                                                                                switch (i22) {
                                                                                                                    case 0:
                                                                                                                        iN2 = 512;
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        iN2 = 2048;
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        iN2 = 4;
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        iN2 = 8;
                                                                                                                        break;
                                                                                                                    case 4:
                                                                                                                        iN2 = i3;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        iN2 = i2;
                                                                                                                        break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                iN2 = i2;
                                                                                                            }
                                                                                                            i13 = i417 + 1;
                                                                                                            arrayList27 = arrayList414;
                                                                                                            str11 = str614;
                                                                                                        }
                                                                                                        i14 = i21 | iN2;
                                                                                                        i13 = i417 + 1;
                                                                                                        arrayList27 = arrayList414;
                                                                                                        str11 = str614;
                                                                                                    }
                                                                                                    String str615 = str11;
                                                                                                    arrayList7 = arrayList27;
                                                                                                    int iO3 = i416 | i14 | o(arrayList38) | o(arrayList5);
                                                                                                    i15 = i2;
                                                                                                    while (true) {
                                                                                                        if (i15 < arrayList38.size()) {
                                                                                                            vt0Var = (vt0) arrayList38.get(i15);
                                                                                                            arrayList8 = arrayList38;
                                                                                                            if (p26.a("http://dashif.org/thumbnail_tile", vt0Var.a)) {
                                                                                                                int i418 = lw4.a;
                                                                                                                strArrSplit = str15.split("x", -1);
                                                                                                                if (strArrSplit.length != 2) {
                                                                                                                    continue;
                                                                                                                } else {
                                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                                }
                                                                                                            } else {
                                                                                                                int i419 = lw4.a;
                                                                                                                strArrSplit = str15.split("x", -1);
                                                                                                                if (strArrSplit.length != 2) {
                                                                                                                    continue;
                                                                                                                } else {
                                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                                }
                                                                                                            }
                                                                                                            i15++;
                                                                                                            arrayList38 = arrayList8;
                                                                                                        } else {
                                                                                                            arrayList8 = arrayList38;
                                                                                                            pairCreate = null;
                                                                                                        }
                                                                                                    }
                                                                                                    lc1Var = new lc1();
                                                                                                    lc1Var.a = attributeValue21;
                                                                                                    lc1Var.k = nl2.n(str615);
                                                                                                    lc1Var.l = nl2.n(strD);
                                                                                                    lc1Var.i = str12;
                                                                                                    lc1Var.h = i6;
                                                                                                    lc1Var.e = i11;
                                                                                                    lc1Var.f = iO3;
                                                                                                    String str616 = str62;
                                                                                                    lc1Var.d = str616;
                                                                                                    if (pairCreate != null) {
                                                                                                        iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                                    } else {
                                                                                                        iIntValue = -1;
                                                                                                    }
                                                                                                    lc1Var.G = iIntValue;
                                                                                                    if (pairCreate != null) {
                                                                                                        iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                                    } else {
                                                                                                        iIntValue2 = -1;
                                                                                                    }
                                                                                                    lc1Var.H = iIntValue2;
                                                                                                    if (nl2.m(strD)) {
                                                                                                        lc1Var.r = i7;
                                                                                                        lc1Var.s = i8;
                                                                                                        lc1Var.t = fJ2;
                                                                                                    } else {
                                                                                                        i16 = i7;
                                                                                                        i17 = i8;
                                                                                                        if (nl2.j(strD)) {
                                                                                                            lc1Var.z = i9;
                                                                                                            lc1Var.A = i41;
                                                                                                        } else if (nl2.l(strD)) {
                                                                                                            if ("application/cea-608".equals(strD)) {
                                                                                                                i20 = i2;
                                                                                                                while (true) {
                                                                                                                    if (i20 < arrayList7.size()) {
                                                                                                                        vt0 vt0Var11 = (vt0) arrayList7.get(i20);
                                                                                                                        str14 = vt0Var11.a;
                                                                                                                        String str74 = vt0Var11.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str14)) {
                                                                                                                        }
                                                                                                                        i20++;
                                                                                                                        i3 = 1;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else if ("application/cea-708".equals(strD)) {
                                                                                                                i18 = i2;
                                                                                                                while (true) {
                                                                                                                    if (i18 < arrayList7.size()) {
                                                                                                                        vt0 vt0Var12 = (vt0) arrayList7.get(i18);
                                                                                                                        str13 = vt0Var12.a;
                                                                                                                        String str75 = vt0Var12.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str13)) {
                                                                                                                        }
                                                                                                                        i18++;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                            lc1Var.E = i19;
                                                                                                        } else if (nl2.k(strD)) {
                                                                                                            lc1Var.r = i16;
                                                                                                            lc1Var.s = i17;
                                                                                                        }
                                                                                                    }
                                                                                                    mc1 mc1Var4 = new mc1(lc1Var);
                                                                                                    if (jr3VarR != null) {
                                                                                                        ir3Var = jr3VarR;
                                                                                                    } else {
                                                                                                        ir3Var = new ir3(null, 1L, 0L, 0L, 0L);
                                                                                                    }
                                                                                                    if (arrayList40.isEmpty()) {
                                                                                                        arrayList9 = arrayList40;
                                                                                                    } else {
                                                                                                        arrayList9 = arrayList35;
                                                                                                    }
                                                                                                    yl0 yl0Var3 = new yl0(mc1Var4, arrayList9, ir3Var, str10, arrayList4, arrayList37, arrayList8, arrayList5);
                                                                                                    iH = nl2.h(mc1Var4.m);
                                                                                                    if (i4 != -1) {
                                                                                                        if (iH != -1) {
                                                                                                            if (i4 == iH) {
                                                                                                                z2 = 1;
                                                                                                            } else {
                                                                                                                z2 = i2;
                                                                                                            }
                                                                                                            r26.g(z2);
                                                                                                        }
                                                                                                        iH = i4;
                                                                                                    }
                                                                                                    ArrayList arrayList415 = arrayList31;
                                                                                                    arrayList415.add(yl0Var3);
                                                                                                    i5 = iH;
                                                                                                    arrayList31 = arrayList415;
                                                                                                    str48 = str616;
                                                                                                    arrayList3 = arrayList7;
                                                                                                    arrayList28 = arrayList6;
                                                                                                    j6 = j39;
                                                                                                    arrayList24 = arrayList24;
                                                                                                    arrayList26 = arrayList26;
                                                                                                    str43 = str9;
                                                                                                } else {
                                                                                                    arrayList5 = arrayList39;
                                                                                                }
                                                                                                str12 = str60;
                                                                                                i10 = i2;
                                                                                                i11 = i10;
                                                                                                while (i10 < arrayList28.size()) {
                                                                                                    ArrayList arrayList416 = arrayList28;
                                                                                                    int i4110 = i10;
                                                                                                    vt0Var4 = (vt0) arrayList416.get(i10);
                                                                                                    long j310 = j9;
                                                                                                    if (!p26.a("urn:mpeg:dash:role:2011", vt0Var4.a)) {
                                                                                                        str18 = vt0Var4.b;
                                                                                                        if (str18 == null) {
                                                                                                            i23 = i2;
                                                                                                        } else {
                                                                                                            i23 = 2;
                                                                                                        }
                                                                                                        i11 |= i23;
                                                                                                    }
                                                                                                    i10 = i4110 + 1;
                                                                                                    arrayList28 = arrayList416;
                                                                                                    j9 = j310;
                                                                                                }
                                                                                                long j311 = j9;
                                                                                                arrayList6 = arrayList28;
                                                                                                i12 = i2;
                                                                                                iN = i12;
                                                                                                while (i12 < arrayList6.size()) {
                                                                                                    vt0Var3 = (vt0) arrayList6.get(i12);
                                                                                                    int i4111 = i12;
                                                                                                    if (p26.a("urn:mpeg:dash:role:2011", vt0Var3.a)) {
                                                                                                        iN |= n(vt0Var3.b);
                                                                                                    }
                                                                                                    i12 = i4111 + 1;
                                                                                                }
                                                                                                int i4112 = iN;
                                                                                                i13 = i2;
                                                                                                i14 = i13;
                                                                                                while (i13 < arrayList27.size()) {
                                                                                                    ArrayList arrayList417 = arrayList27;
                                                                                                    int i4113 = i13;
                                                                                                    vt0Var2 = (vt0) arrayList417.get(i13);
                                                                                                    i21 = i14;
                                                                                                    str16 = vt0Var2.a;
                                                                                                    String str617 = str11;
                                                                                                    str17 = vt0Var2.b;
                                                                                                    if (p26.a("urn:mpeg:dash:role:2011", str16)) {
                                                                                                        iN2 = n(str17);
                                                                                                    } else {
                                                                                                        if (p26.a("urn:tva:metadata:cs:AudioPurposeCS:2007", vt0Var2.a)) {
                                                                                                            i14 = i21;
                                                                                                        } else if (str17 == null) {
                                                                                                            switch (str17.hashCode()) {
                                                                                                                case 49:
                                                                                                                    if (str17.equals("1")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = i2;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                                                                                                    if (str17.equals("2")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = i3;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 51:
                                                                                                                    if (str17.equals("3")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 2;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 52:
                                                                                                                    if (str17.equals("4")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 3;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 53:
                                                                                                                default:
                                                                                                                    i22 = -1;
                                                                                                                    break;
                                                                                                                case 54:
                                                                                                                    if (str17.equals("6")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 4;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            switch (i22) {
                                                                                                                case 0:
                                                                                                                    iN2 = 512;
                                                                                                                    break;
                                                                                                                case 1:
                                                                                                                    iN2 = 2048;
                                                                                                                    break;
                                                                                                                case 2:
                                                                                                                    iN2 = 4;
                                                                                                                    break;
                                                                                                                case 3:
                                                                                                                    iN2 = 8;
                                                                                                                    break;
                                                                                                                case 4:
                                                                                                                    iN2 = i3;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    iN2 = i2;
                                                                                                                    break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            iN2 = i2;
                                                                                                        }
                                                                                                        i13 = i4113 + 1;
                                                                                                        arrayList27 = arrayList417;
                                                                                                        str11 = str617;
                                                                                                    }
                                                                                                    i14 = i21 | iN2;
                                                                                                    i13 = i4113 + 1;
                                                                                                    arrayList27 = arrayList417;
                                                                                                    str11 = str617;
                                                                                                }
                                                                                                String str618 = str11;
                                                                                                arrayList7 = arrayList27;
                                                                                                int iO4 = i4112 | i14 | o(arrayList38) | o(arrayList5);
                                                                                                i15 = i2;
                                                                                                while (true) {
                                                                                                    if (i15 < arrayList38.size()) {
                                                                                                        vt0Var = (vt0) arrayList38.get(i15);
                                                                                                        arrayList8 = arrayList38;
                                                                                                        if (p26.a("http://dashif.org/thumbnail_tile", vt0Var.a)) {
                                                                                                            int i4114 = lw4.a;
                                                                                                            strArrSplit = str15.split("x", -1);
                                                                                                            if (strArrSplit.length != 2) {
                                                                                                                continue;
                                                                                                            } else {
                                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                            }
                                                                                                        } else {
                                                                                                            int i4115 = lw4.a;
                                                                                                            strArrSplit = str15.split("x", -1);
                                                                                                            if (strArrSplit.length != 2) {
                                                                                                                continue;
                                                                                                            } else {
                                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                            }
                                                                                                        }
                                                                                                        i15++;
                                                                                                        arrayList38 = arrayList8;
                                                                                                    } else {
                                                                                                        arrayList8 = arrayList38;
                                                                                                        pairCreate = null;
                                                                                                    }
                                                                                                }
                                                                                                lc1Var = new lc1();
                                                                                                lc1Var.a = attributeValue21;
                                                                                                lc1Var.k = nl2.n(str618);
                                                                                                lc1Var.l = nl2.n(strD);
                                                                                                lc1Var.i = str12;
                                                                                                lc1Var.h = i6;
                                                                                                lc1Var.e = i11;
                                                                                                lc1Var.f = iO4;
                                                                                                String str619 = str62;
                                                                                                lc1Var.d = str619;
                                                                                                if (pairCreate != null) {
                                                                                                    iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                                } else {
                                                                                                    iIntValue = -1;
                                                                                                }
                                                                                                lc1Var.G = iIntValue;
                                                                                                if (pairCreate != null) {
                                                                                                    iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                                } else {
                                                                                                    iIntValue2 = -1;
                                                                                                }
                                                                                                lc1Var.H = iIntValue2;
                                                                                                if (nl2.m(strD)) {
                                                                                                    lc1Var.r = i7;
                                                                                                    lc1Var.s = i8;
                                                                                                    lc1Var.t = fJ2;
                                                                                                } else {
                                                                                                    i16 = i7;
                                                                                                    i17 = i8;
                                                                                                    if (nl2.j(strD)) {
                                                                                                        lc1Var.z = i9;
                                                                                                        lc1Var.A = i41;
                                                                                                    } else if (nl2.l(strD)) {
                                                                                                        if ("application/cea-608".equals(strD)) {
                                                                                                            i20 = i2;
                                                                                                            while (true) {
                                                                                                                if (i20 < arrayList7.size()) {
                                                                                                                    vt0 vt0Var13 = (vt0) arrayList7.get(i20);
                                                                                                                    str14 = vt0Var13.a;
                                                                                                                    String str76 = vt0Var13.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-608:2015".equals(str14)) {
                                                                                                                    }
                                                                                                                    i20++;
                                                                                                                    i3 = 1;
                                                                                                                } else {
                                                                                                                    i19 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else if ("application/cea-708".equals(strD)) {
                                                                                                            i18 = i2;
                                                                                                            while (true) {
                                                                                                                if (i18 < arrayList7.size()) {
                                                                                                                    vt0 vt0Var14 = (vt0) arrayList7.get(i18);
                                                                                                                    str13 = vt0Var14.a;
                                                                                                                    String str77 = vt0Var14.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-708:2015".equals(str13)) {
                                                                                                                    }
                                                                                                                    i18++;
                                                                                                                } else {
                                                                                                                    i19 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            i19 = -1;
                                                                                                        }
                                                                                                        lc1Var.E = i19;
                                                                                                    } else if (nl2.k(strD)) {
                                                                                                        lc1Var.r = i16;
                                                                                                        lc1Var.s = i17;
                                                                                                    }
                                                                                                }
                                                                                                mc1 mc1Var5 = new mc1(lc1Var);
                                                                                                if (jr3VarR != null) {
                                                                                                    ir3Var = jr3VarR;
                                                                                                } else {
                                                                                                    ir3Var = new ir3(null, 1L, 0L, 0L, 0L);
                                                                                                }
                                                                                                if (arrayList40.isEmpty()) {
                                                                                                    arrayList9 = arrayList40;
                                                                                                } else {
                                                                                                    arrayList9 = arrayList35;
                                                                                                }
                                                                                                yl0 yl0Var4 = new yl0(mc1Var5, arrayList9, ir3Var, str10, arrayList4, arrayList37, arrayList8, arrayList5);
                                                                                                iH = nl2.h(mc1Var5.m);
                                                                                                if (i4 != -1) {
                                                                                                    if (iH != -1) {
                                                                                                        if (i4 == iH) {
                                                                                                            z2 = 1;
                                                                                                        } else {
                                                                                                            z2 = i2;
                                                                                                        }
                                                                                                        r26.g(z2);
                                                                                                    }
                                                                                                    iH = i4;
                                                                                                }
                                                                                                ArrayList arrayList418 = arrayList31;
                                                                                                arrayList418.add(yl0Var4);
                                                                                                i5 = iH;
                                                                                                arrayList31 = arrayList418;
                                                                                                str48 = str619;
                                                                                                arrayList3 = arrayList7;
                                                                                                arrayList28 = arrayList6;
                                                                                                j6 = j311;
                                                                                                arrayList24 = arrayList24;
                                                                                                arrayList26 = arrayList26;
                                                                                                str43 = str9;
                                                                                            } else {
                                                                                                long j40 = j9;
                                                                                                iC2 = i9;
                                                                                                str53 = str53;
                                                                                                arrayList39 = arrayList39;
                                                                                                jD4 = j10;
                                                                                                str55 = str55;
                                                                                                arrayList36 = arrayList4;
                                                                                                str57 = str57;
                                                                                                str54 = str54;
                                                                                                arrayList2 = arrayList2;
                                                                                                str39 = str39;
                                                                                                arrayList30 = arrayList30;
                                                                                                j28 = j28;
                                                                                                str49 = str49;
                                                                                                arrayList32 = arrayList32;
                                                                                                str51 = str51;
                                                                                                str46 = str46;
                                                                                                str63 = str10;
                                                                                                arrayList38 = arrayList38;
                                                                                                arrayList22 = arrayList22;
                                                                                                str26 = str26;
                                                                                                arrayList40 = arrayList40;
                                                                                                arrayList20 = arrayList20;
                                                                                                arrayList25 = arrayList25;
                                                                                                arrayList31 = arrayList31;
                                                                                                str62 = str62;
                                                                                                i6 = i6;
                                                                                                i41 = i41;
                                                                                                str43 = str9;
                                                                                                str42 = str42;
                                                                                                str38 = str38;
                                                                                                str40 = str40;
                                                                                                str45 = str45;
                                                                                                i3 = 1;
                                                                                                str7 = str7;
                                                                                                str47 = str47;
                                                                                                jr3VarP = jr3VarR;
                                                                                                jI7 = j40;
                                                                                                arrayList19 = arrayList19;
                                                                                                str41 = str41;
                                                                                                arrayList26 = arrayList26;
                                                                                                str37 = str37;
                                                                                                arrayList35 = arrayList35;
                                                                                                arrayList16 = arrayList16;
                                                                                                ArrayList arrayList50 = arrayList27;
                                                                                                arrayList23 = arrayList17;
                                                                                                j22 = j22;
                                                                                                j23 = j2;
                                                                                                z = z;
                                                                                                arrayList27 = arrayList50;
                                                                                                j24 = j24;
                                                                                                arrayList24 = arrayList24;
                                                                                                str = str;
                                                                                            }
                                                                                        }
                                                                                        str9 = str43;
                                                                                        i9 = iC2;
                                                                                        arrayList4 = arrayList36;
                                                                                        j10 = jD4;
                                                                                        z = z;
                                                                                        j9 = jI7;
                                                                                        j2 = j23;
                                                                                        arrayList17 = arrayList23;
                                                                                        str37 = str37;
                                                                                        jr3VarR = jr3VarP;
                                                                                        str10 = str63;
                                                                                        if (t72.c(xmlPullParser, str53)) {
                                                                                            if (nl2.j(str59)) {
                                                                                                strD = nl2.a(str60);
                                                                                            } else {
                                                                                                if (nl2.m(str59)) {
                                                                                                    strD = nl2.i(str60);
                                                                                                } else if (nl2.l(str59)) {
                                                                                                    strD = str59;
                                                                                                    str11 = strD;
                                                                                                } else {
                                                                                                    str11 = str59;
                                                                                                    if ("application/mp4".equals(str11)) {
                                                                                                        strD = nl2.d(str60);
                                                                                                        if ("text/vtt".equals(strD)) {
                                                                                                            strD = "application/x-mp4-vtt";
                                                                                                        }
                                                                                                    } else {
                                                                                                        strD = null;
                                                                                                    }
                                                                                                }
                                                                                                if ("audio/eac3".equals(strD)) {
                                                                                                    i24 = i2;
                                                                                                    while (true) {
                                                                                                        str12 = "ec+3";
                                                                                                        if (i24 < arrayList39.size()) {
                                                                                                            vt0 vt0Var15 = (vt0) arrayList39.get(i24);
                                                                                                            i25 = i24;
                                                                                                            str19 = vt0Var15.a;
                                                                                                            String str6110 = vt0Var15.b;
                                                                                                            arrayList5 = arrayList39;
                                                                                                            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str19)) {
                                                                                                                i24 = i25 + 1;
                                                                                                                arrayList39 = arrayList5;
                                                                                                            } else {
                                                                                                                i24 = i25 + 1;
                                                                                                                arrayList39 = arrayList5;
                                                                                                            }
                                                                                                            strD = "audio/eac3-joc";
                                                                                                        } else {
                                                                                                            arrayList5 = arrayList39;
                                                                                                            strD = "audio/eac3";
                                                                                                        }
                                                                                                    }
                                                                                                    if (!"audio/eac3-joc".equals(strD)) {
                                                                                                    }
                                                                                                    i10 = i2;
                                                                                                    i11 = i10;
                                                                                                    while (i10 < arrayList28.size()) {
                                                                                                        ArrayList arrayList419 = arrayList28;
                                                                                                        int i4116 = i10;
                                                                                                        vt0Var4 = (vt0) arrayList419.get(i10);
                                                                                                        long j312 = j9;
                                                                                                        if (!p26.a("urn:mpeg:dash:role:2011", vt0Var4.a)) {
                                                                                                            str18 = vt0Var4.b;
                                                                                                            if (str18 == null) {
                                                                                                                i23 = i2;
                                                                                                            } else {
                                                                                                                i23 = 2;
                                                                                                            }
                                                                                                            i11 |= i23;
                                                                                                        }
                                                                                                        i10 = i4116 + 1;
                                                                                                        arrayList28 = arrayList419;
                                                                                                        j9 = j312;
                                                                                                    }
                                                                                                    long j313 = j9;
                                                                                                    arrayList6 = arrayList28;
                                                                                                    i12 = i2;
                                                                                                    iN = i12;
                                                                                                    while (i12 < arrayList6.size()) {
                                                                                                        vt0Var3 = (vt0) arrayList6.get(i12);
                                                                                                        int i4117 = i12;
                                                                                                        if (p26.a("urn:mpeg:dash:role:2011", vt0Var3.a)) {
                                                                                                            iN |= n(vt0Var3.b);
                                                                                                        }
                                                                                                        i12 = i4117 + 1;
                                                                                                    }
                                                                                                    int i4118 = iN;
                                                                                                    i13 = i2;
                                                                                                    i14 = i13;
                                                                                                    while (i13 < arrayList27.size()) {
                                                                                                        ArrayList arrayList4110 = arrayList27;
                                                                                                        int i4119 = i13;
                                                                                                        vt0Var2 = (vt0) arrayList4110.get(i13);
                                                                                                        i21 = i14;
                                                                                                        str16 = vt0Var2.a;
                                                                                                        String str6111 = str11;
                                                                                                        str17 = vt0Var2.b;
                                                                                                        if (p26.a("urn:mpeg:dash:role:2011", str16)) {
                                                                                                            iN2 = n(str17);
                                                                                                        } else {
                                                                                                            if (p26.a("urn:tva:metadata:cs:AudioPurposeCS:2007", vt0Var2.a)) {
                                                                                                                i14 = i21;
                                                                                                            } else if (str17 == null) {
                                                                                                                switch (str17.hashCode()) {
                                                                                                                    case 49:
                                                                                                                        if (str17.equals("1")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = i2;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                                                                                                        if (str17.equals("2")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = i3;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 51:
                                                                                                                        if (str17.equals("3")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 2;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 52:
                                                                                                                        if (str17.equals("4")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 3;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 53:
                                                                                                                    default:
                                                                                                                        i22 = -1;
                                                                                                                        break;
                                                                                                                    case 54:
                                                                                                                        if (str17.equals("6")) {
                                                                                                                            i22 = -1;
                                                                                                                        } else {
                                                                                                                            i22 = 4;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                }
                                                                                                                switch (i22) {
                                                                                                                    case 0:
                                                                                                                        iN2 = 512;
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        iN2 = 2048;
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        iN2 = 4;
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        iN2 = 8;
                                                                                                                        break;
                                                                                                                    case 4:
                                                                                                                        iN2 = i3;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        iN2 = i2;
                                                                                                                        break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                iN2 = i2;
                                                                                                            }
                                                                                                            i13 = i4119 + 1;
                                                                                                            arrayList27 = arrayList4110;
                                                                                                            str11 = str6111;
                                                                                                        }
                                                                                                        i14 = i21 | iN2;
                                                                                                        i13 = i4119 + 1;
                                                                                                        arrayList27 = arrayList4110;
                                                                                                        str11 = str6111;
                                                                                                    }
                                                                                                    String str6112 = str11;
                                                                                                    arrayList7 = arrayList27;
                                                                                                    int iO5 = i4118 | i14 | o(arrayList38) | o(arrayList5);
                                                                                                    i15 = i2;
                                                                                                    while (true) {
                                                                                                        if (i15 < arrayList38.size()) {
                                                                                                            vt0Var = (vt0) arrayList38.get(i15);
                                                                                                            arrayList8 = arrayList38;
                                                                                                            if (p26.a("http://dashif.org/thumbnail_tile", vt0Var.a)) {
                                                                                                                int i41110 = lw4.a;
                                                                                                                strArrSplit = str15.split("x", -1);
                                                                                                                if (strArrSplit.length != 2) {
                                                                                                                    continue;
                                                                                                                } else {
                                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                                }
                                                                                                            } else {
                                                                                                                int i41111 = lw4.a;
                                                                                                                strArrSplit = str15.split("x", -1);
                                                                                                                if (strArrSplit.length != 2) {
                                                                                                                    continue;
                                                                                                                } else {
                                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                                }
                                                                                                            }
                                                                                                            i15++;
                                                                                                            arrayList38 = arrayList8;
                                                                                                        } else {
                                                                                                            arrayList8 = arrayList38;
                                                                                                            pairCreate = null;
                                                                                                        }
                                                                                                    }
                                                                                                    lc1Var = new lc1();
                                                                                                    lc1Var.a = attributeValue21;
                                                                                                    lc1Var.k = nl2.n(str6112);
                                                                                                    lc1Var.l = nl2.n(strD);
                                                                                                    lc1Var.i = str12;
                                                                                                    lc1Var.h = i6;
                                                                                                    lc1Var.e = i11;
                                                                                                    lc1Var.f = iO5;
                                                                                                    String str6113 = str62;
                                                                                                    lc1Var.d = str6113;
                                                                                                    if (pairCreate != null) {
                                                                                                        iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                                    } else {
                                                                                                        iIntValue = -1;
                                                                                                    }
                                                                                                    lc1Var.G = iIntValue;
                                                                                                    if (pairCreate != null) {
                                                                                                        iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                                    } else {
                                                                                                        iIntValue2 = -1;
                                                                                                    }
                                                                                                    lc1Var.H = iIntValue2;
                                                                                                    if (nl2.m(strD)) {
                                                                                                        lc1Var.r = i7;
                                                                                                        lc1Var.s = i8;
                                                                                                        lc1Var.t = fJ2;
                                                                                                    } else {
                                                                                                        i16 = i7;
                                                                                                        i17 = i8;
                                                                                                        if (nl2.j(strD)) {
                                                                                                            lc1Var.z = i9;
                                                                                                            lc1Var.A = i41;
                                                                                                        } else if (nl2.l(strD)) {
                                                                                                            if ("application/cea-608".equals(strD)) {
                                                                                                                i20 = i2;
                                                                                                                while (true) {
                                                                                                                    if (i20 < arrayList7.size()) {
                                                                                                                        vt0 vt0Var16 = (vt0) arrayList7.get(i20);
                                                                                                                        str14 = vt0Var16.a;
                                                                                                                        String str78 = vt0Var16.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str14)) {
                                                                                                                        }
                                                                                                                        i20++;
                                                                                                                        i3 = 1;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else if ("application/cea-708".equals(strD)) {
                                                                                                                i18 = i2;
                                                                                                                while (true) {
                                                                                                                    if (i18 < arrayList7.size()) {
                                                                                                                        vt0 vt0Var17 = (vt0) arrayList7.get(i18);
                                                                                                                        str13 = vt0Var17.a;
                                                                                                                        String str79 = vt0Var17.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str13)) {
                                                                                                                        }
                                                                                                                        i18++;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                            lc1Var.E = i19;
                                                                                                        } else if (nl2.k(strD)) {
                                                                                                            lc1Var.r = i16;
                                                                                                            lc1Var.s = i17;
                                                                                                        }
                                                                                                    }
                                                                                                    mc1 mc1Var6 = new mc1(lc1Var);
                                                                                                    if (jr3VarR != null) {
                                                                                                        ir3Var = jr3VarR;
                                                                                                    } else {
                                                                                                        ir3Var = new ir3(null, 1L, 0L, 0L, 0L);
                                                                                                    }
                                                                                                    if (arrayList40.isEmpty()) {
                                                                                                        arrayList9 = arrayList40;
                                                                                                    } else {
                                                                                                        arrayList9 = arrayList35;
                                                                                                    }
                                                                                                    yl0 yl0Var5 = new yl0(mc1Var6, arrayList9, ir3Var, str10, arrayList4, arrayList37, arrayList8, arrayList5);
                                                                                                    iH = nl2.h(mc1Var6.m);
                                                                                                    if (i4 != -1) {
                                                                                                        if (iH != -1) {
                                                                                                            if (i4 == iH) {
                                                                                                                z2 = 1;
                                                                                                            } else {
                                                                                                                z2 = i2;
                                                                                                            }
                                                                                                            r26.g(z2);
                                                                                                        }
                                                                                                        iH = i4;
                                                                                                    }
                                                                                                    ArrayList arrayList4111 = arrayList31;
                                                                                                    arrayList4111.add(yl0Var5);
                                                                                                    i5 = iH;
                                                                                                    arrayList31 = arrayList4111;
                                                                                                    str48 = str6113;
                                                                                                    arrayList3 = arrayList7;
                                                                                                    arrayList28 = arrayList6;
                                                                                                    j6 = j313;
                                                                                                    arrayList24 = arrayList24;
                                                                                                    arrayList26 = arrayList26;
                                                                                                    str43 = str9;
                                                                                                } else {
                                                                                                    arrayList5 = arrayList39;
                                                                                                }
                                                                                                str12 = str60;
                                                                                                i10 = i2;
                                                                                                i11 = i10;
                                                                                                while (i10 < arrayList28.size()) {
                                                                                                    ArrayList arrayList4112 = arrayList28;
                                                                                                    int i41112 = i10;
                                                                                                    vt0Var4 = (vt0) arrayList4112.get(i10);
                                                                                                    long j314 = j9;
                                                                                                    if (!p26.a("urn:mpeg:dash:role:2011", vt0Var4.a)) {
                                                                                                        str18 = vt0Var4.b;
                                                                                                        if (str18 == null) {
                                                                                                            i23 = i2;
                                                                                                        } else {
                                                                                                            i23 = 2;
                                                                                                        }
                                                                                                        i11 |= i23;
                                                                                                    }
                                                                                                    i10 = i41112 + 1;
                                                                                                    arrayList28 = arrayList4112;
                                                                                                    j9 = j314;
                                                                                                }
                                                                                                long j315 = j9;
                                                                                                arrayList6 = arrayList28;
                                                                                                i12 = i2;
                                                                                                iN = i12;
                                                                                                while (i12 < arrayList6.size()) {
                                                                                                    vt0Var3 = (vt0) arrayList6.get(i12);
                                                                                                    int i41113 = i12;
                                                                                                    if (p26.a("urn:mpeg:dash:role:2011", vt0Var3.a)) {
                                                                                                        iN |= n(vt0Var3.b);
                                                                                                    }
                                                                                                    i12 = i41113 + 1;
                                                                                                }
                                                                                                int i41114 = iN;
                                                                                                i13 = i2;
                                                                                                i14 = i13;
                                                                                                while (i13 < arrayList27.size()) {
                                                                                                    ArrayList arrayList4113 = arrayList27;
                                                                                                    int i41115 = i13;
                                                                                                    vt0Var2 = (vt0) arrayList4113.get(i13);
                                                                                                    i21 = i14;
                                                                                                    str16 = vt0Var2.a;
                                                                                                    String str6114 = str11;
                                                                                                    str17 = vt0Var2.b;
                                                                                                    if (p26.a("urn:mpeg:dash:role:2011", str16)) {
                                                                                                        iN2 = n(str17);
                                                                                                    } else {
                                                                                                        if (p26.a("urn:tva:metadata:cs:AudioPurposeCS:2007", vt0Var2.a)) {
                                                                                                            i14 = i21;
                                                                                                        } else if (str17 == null) {
                                                                                                            switch (str17.hashCode()) {
                                                                                                                case 49:
                                                                                                                    if (str17.equals("1")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = i2;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                                                                                                    if (str17.equals("2")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = i3;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 51:
                                                                                                                    if (str17.equals("3")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 2;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 52:
                                                                                                                    if (str17.equals("4")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 3;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 53:
                                                                                                                default:
                                                                                                                    i22 = -1;
                                                                                                                    break;
                                                                                                                case 54:
                                                                                                                    if (str17.equals("6")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 4;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            switch (i22) {
                                                                                                                case 0:
                                                                                                                    iN2 = 512;
                                                                                                                    break;
                                                                                                                case 1:
                                                                                                                    iN2 = 2048;
                                                                                                                    break;
                                                                                                                case 2:
                                                                                                                    iN2 = 4;
                                                                                                                    break;
                                                                                                                case 3:
                                                                                                                    iN2 = 8;
                                                                                                                    break;
                                                                                                                case 4:
                                                                                                                    iN2 = i3;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    iN2 = i2;
                                                                                                                    break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            iN2 = i2;
                                                                                                        }
                                                                                                        i13 = i41115 + 1;
                                                                                                        arrayList27 = arrayList4113;
                                                                                                        str11 = str6114;
                                                                                                    }
                                                                                                    i14 = i21 | iN2;
                                                                                                    i13 = i41115 + 1;
                                                                                                    arrayList27 = arrayList4113;
                                                                                                    str11 = str6114;
                                                                                                }
                                                                                                String str6115 = str11;
                                                                                                arrayList7 = arrayList27;
                                                                                                int iO6 = i41114 | i14 | o(arrayList38) | o(arrayList5);
                                                                                                i15 = i2;
                                                                                                while (true) {
                                                                                                    if (i15 < arrayList38.size()) {
                                                                                                        vt0Var = (vt0) arrayList38.get(i15);
                                                                                                        arrayList8 = arrayList38;
                                                                                                        if (p26.a("http://dashif.org/thumbnail_tile", vt0Var.a)) {
                                                                                                            int i41116 = lw4.a;
                                                                                                            strArrSplit = str15.split("x", -1);
                                                                                                            if (strArrSplit.length != 2) {
                                                                                                                continue;
                                                                                                            } else {
                                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                            }
                                                                                                        } else {
                                                                                                            int i41117 = lw4.a;
                                                                                                            strArrSplit = str15.split("x", -1);
                                                                                                            if (strArrSplit.length != 2) {
                                                                                                                continue;
                                                                                                            } else {
                                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                            }
                                                                                                        }
                                                                                                        i15++;
                                                                                                        arrayList38 = arrayList8;
                                                                                                    } else {
                                                                                                        arrayList8 = arrayList38;
                                                                                                        pairCreate = null;
                                                                                                    }
                                                                                                }
                                                                                                lc1Var = new lc1();
                                                                                                lc1Var.a = attributeValue21;
                                                                                                lc1Var.k = nl2.n(str6115);
                                                                                                lc1Var.l = nl2.n(strD);
                                                                                                lc1Var.i = str12;
                                                                                                lc1Var.h = i6;
                                                                                                lc1Var.e = i11;
                                                                                                lc1Var.f = iO6;
                                                                                                String str6116 = str62;
                                                                                                lc1Var.d = str6116;
                                                                                                if (pairCreate != null) {
                                                                                                    iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                                } else {
                                                                                                    iIntValue = -1;
                                                                                                }
                                                                                                lc1Var.G = iIntValue;
                                                                                                if (pairCreate != null) {
                                                                                                    iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                                } else {
                                                                                                    iIntValue2 = -1;
                                                                                                }
                                                                                                lc1Var.H = iIntValue2;
                                                                                                if (nl2.m(strD)) {
                                                                                                    lc1Var.r = i7;
                                                                                                    lc1Var.s = i8;
                                                                                                    lc1Var.t = fJ2;
                                                                                                } else {
                                                                                                    i16 = i7;
                                                                                                    i17 = i8;
                                                                                                    if (nl2.j(strD)) {
                                                                                                        lc1Var.z = i9;
                                                                                                        lc1Var.A = i41;
                                                                                                    } else if (nl2.l(strD)) {
                                                                                                        if ("application/cea-608".equals(strD)) {
                                                                                                            i20 = i2;
                                                                                                            while (true) {
                                                                                                                if (i20 < arrayList7.size()) {
                                                                                                                    vt0 vt0Var18 = (vt0) arrayList7.get(i20);
                                                                                                                    str14 = vt0Var18.a;
                                                                                                                    String str710 = vt0Var18.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-608:2015".equals(str14)) {
                                                                                                                    }
                                                                                                                    i20++;
                                                                                                                    i3 = 1;
                                                                                                                } else {
                                                                                                                    i19 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else if ("application/cea-708".equals(strD)) {
                                                                                                            i18 = i2;
                                                                                                            while (true) {
                                                                                                                if (i18 < arrayList7.size()) {
                                                                                                                    vt0 vt0Var19 = (vt0) arrayList7.get(i18);
                                                                                                                    str13 = vt0Var19.a;
                                                                                                                    String str711 = vt0Var19.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-708:2015".equals(str13)) {
                                                                                                                    }
                                                                                                                    i18++;
                                                                                                                } else {
                                                                                                                    i19 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            i19 = -1;
                                                                                                        }
                                                                                                        lc1Var.E = i19;
                                                                                                    } else if (nl2.k(strD)) {
                                                                                                        lc1Var.r = i16;
                                                                                                        lc1Var.s = i17;
                                                                                                    }
                                                                                                }
                                                                                                mc1 mc1Var7 = new mc1(lc1Var);
                                                                                                if (jr3VarR != null) {
                                                                                                    ir3Var = jr3VarR;
                                                                                                } else {
                                                                                                    ir3Var = new ir3(null, 1L, 0L, 0L, 0L);
                                                                                                }
                                                                                                if (arrayList40.isEmpty()) {
                                                                                                    arrayList9 = arrayList40;
                                                                                                } else {
                                                                                                    arrayList9 = arrayList35;
                                                                                                }
                                                                                                yl0 yl0Var6 = new yl0(mc1Var7, arrayList9, ir3Var, str10, arrayList4, arrayList37, arrayList8, arrayList5);
                                                                                                iH = nl2.h(mc1Var7.m);
                                                                                                if (i4 != -1) {
                                                                                                    if (iH != -1) {
                                                                                                        if (i4 == iH) {
                                                                                                            z2 = 1;
                                                                                                        } else {
                                                                                                            z2 = i2;
                                                                                                        }
                                                                                                        r26.g(z2);
                                                                                                    }
                                                                                                    iH = i4;
                                                                                                }
                                                                                                ArrayList arrayList4114 = arrayList31;
                                                                                                arrayList4114.add(yl0Var6);
                                                                                                i5 = iH;
                                                                                                arrayList31 = arrayList4114;
                                                                                                str48 = str6116;
                                                                                                arrayList3 = arrayList7;
                                                                                                arrayList28 = arrayList6;
                                                                                                j6 = j315;
                                                                                                arrayList24 = arrayList24;
                                                                                                arrayList26 = arrayList26;
                                                                                                str43 = str9;
                                                                                            }
                                                                                            str11 = str59;
                                                                                            if ("audio/eac3".equals(strD)) {
                                                                                                i24 = i2;
                                                                                                while (true) {
                                                                                                    str12 = "ec+3";
                                                                                                    if (i24 < arrayList39.size()) {
                                                                                                        vt0 vt0Var110 = (vt0) arrayList39.get(i24);
                                                                                                        i25 = i24;
                                                                                                        str19 = vt0Var110.a;
                                                                                                        String str6117 = vt0Var110.b;
                                                                                                        arrayList5 = arrayList39;
                                                                                                        if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str19)) {
                                                                                                            i24 = i25 + 1;
                                                                                                            arrayList39 = arrayList5;
                                                                                                        } else {
                                                                                                            i24 = i25 + 1;
                                                                                                            arrayList39 = arrayList5;
                                                                                                        }
                                                                                                        strD = "audio/eac3-joc";
                                                                                                    } else {
                                                                                                        arrayList5 = arrayList39;
                                                                                                        strD = "audio/eac3";
                                                                                                    }
                                                                                                }
                                                                                                if (!"audio/eac3-joc".equals(strD)) {
                                                                                                }
                                                                                                i10 = i2;
                                                                                                i11 = i10;
                                                                                                while (i10 < arrayList28.size()) {
                                                                                                    ArrayList arrayList4115 = arrayList28;
                                                                                                    int i41118 = i10;
                                                                                                    vt0Var4 = (vt0) arrayList4115.get(i10);
                                                                                                    long j316 = j9;
                                                                                                    if (!p26.a("urn:mpeg:dash:role:2011", vt0Var4.a)) {
                                                                                                        str18 = vt0Var4.b;
                                                                                                        if (str18 == null) {
                                                                                                            i23 = i2;
                                                                                                        } else {
                                                                                                            i23 = 2;
                                                                                                        }
                                                                                                        i11 |= i23;
                                                                                                    }
                                                                                                    i10 = i41118 + 1;
                                                                                                    arrayList28 = arrayList4115;
                                                                                                    j9 = j316;
                                                                                                }
                                                                                                long j317 = j9;
                                                                                                arrayList6 = arrayList28;
                                                                                                i12 = i2;
                                                                                                iN = i12;
                                                                                                while (i12 < arrayList6.size()) {
                                                                                                    vt0Var3 = (vt0) arrayList6.get(i12);
                                                                                                    int i41119 = i12;
                                                                                                    if (p26.a("urn:mpeg:dash:role:2011", vt0Var3.a)) {
                                                                                                        iN |= n(vt0Var3.b);
                                                                                                    }
                                                                                                    i12 = i41119 + 1;
                                                                                                }
                                                                                                int i411110 = iN;
                                                                                                i13 = i2;
                                                                                                i14 = i13;
                                                                                                while (i13 < arrayList27.size()) {
                                                                                                    ArrayList arrayList4116 = arrayList27;
                                                                                                    int i411111 = i13;
                                                                                                    vt0Var2 = (vt0) arrayList4116.get(i13);
                                                                                                    i21 = i14;
                                                                                                    str16 = vt0Var2.a;
                                                                                                    String str6118 = str11;
                                                                                                    str17 = vt0Var2.b;
                                                                                                    if (p26.a("urn:mpeg:dash:role:2011", str16)) {
                                                                                                        iN2 = n(str17);
                                                                                                    } else {
                                                                                                        if (p26.a("urn:tva:metadata:cs:AudioPurposeCS:2007", vt0Var2.a)) {
                                                                                                            i14 = i21;
                                                                                                        } else if (str17 == null) {
                                                                                                            switch (str17.hashCode()) {
                                                                                                                case 49:
                                                                                                                    if (str17.equals("1")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = i2;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                                                                                                    if (str17.equals("2")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = i3;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 51:
                                                                                                                    if (str17.equals("3")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 2;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 52:
                                                                                                                    if (str17.equals("4")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 3;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 53:
                                                                                                                default:
                                                                                                                    i22 = -1;
                                                                                                                    break;
                                                                                                                case 54:
                                                                                                                    if (str17.equals("6")) {
                                                                                                                        i22 = -1;
                                                                                                                    } else {
                                                                                                                        i22 = 4;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            switch (i22) {
                                                                                                                case 0:
                                                                                                                    iN2 = 512;
                                                                                                                    break;
                                                                                                                case 1:
                                                                                                                    iN2 = 2048;
                                                                                                                    break;
                                                                                                                case 2:
                                                                                                                    iN2 = 4;
                                                                                                                    break;
                                                                                                                case 3:
                                                                                                                    iN2 = 8;
                                                                                                                    break;
                                                                                                                case 4:
                                                                                                                    iN2 = i3;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    iN2 = i2;
                                                                                                                    break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            iN2 = i2;
                                                                                                        }
                                                                                                        i13 = i411111 + 1;
                                                                                                        arrayList27 = arrayList4116;
                                                                                                        str11 = str6118;
                                                                                                    }
                                                                                                    i14 = i21 | iN2;
                                                                                                    i13 = i411111 + 1;
                                                                                                    arrayList27 = arrayList4116;
                                                                                                    str11 = str6118;
                                                                                                }
                                                                                                String str6119 = str11;
                                                                                                arrayList7 = arrayList27;
                                                                                                int iO7 = i411110 | i14 | o(arrayList38) | o(arrayList5);
                                                                                                i15 = i2;
                                                                                                while (true) {
                                                                                                    if (i15 < arrayList38.size()) {
                                                                                                        vt0Var = (vt0) arrayList38.get(i15);
                                                                                                        arrayList8 = arrayList38;
                                                                                                        if (p26.a("http://dashif.org/thumbnail_tile", vt0Var.a)) {
                                                                                                            int i411112 = lw4.a;
                                                                                                            strArrSplit = str15.split("x", -1);
                                                                                                            if (strArrSplit.length != 2) {
                                                                                                                continue;
                                                                                                            } else {
                                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                            }
                                                                                                        } else {
                                                                                                            int i411113 = lw4.a;
                                                                                                            strArrSplit = str15.split("x", -1);
                                                                                                            if (strArrSplit.length != 2) {
                                                                                                                continue;
                                                                                                            } else {
                                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                            }
                                                                                                        }
                                                                                                        i15++;
                                                                                                        arrayList38 = arrayList8;
                                                                                                    } else {
                                                                                                        arrayList8 = arrayList38;
                                                                                                        pairCreate = null;
                                                                                                    }
                                                                                                }
                                                                                                lc1Var = new lc1();
                                                                                                lc1Var.a = attributeValue21;
                                                                                                lc1Var.k = nl2.n(str6119);
                                                                                                lc1Var.l = nl2.n(strD);
                                                                                                lc1Var.i = str12;
                                                                                                lc1Var.h = i6;
                                                                                                lc1Var.e = i11;
                                                                                                lc1Var.f = iO7;
                                                                                                String str61110 = str62;
                                                                                                lc1Var.d = str61110;
                                                                                                if (pairCreate != null) {
                                                                                                    iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                                } else {
                                                                                                    iIntValue = -1;
                                                                                                }
                                                                                                lc1Var.G = iIntValue;
                                                                                                if (pairCreate != null) {
                                                                                                    iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                                } else {
                                                                                                    iIntValue2 = -1;
                                                                                                }
                                                                                                lc1Var.H = iIntValue2;
                                                                                                if (nl2.m(strD)) {
                                                                                                    lc1Var.r = i7;
                                                                                                    lc1Var.s = i8;
                                                                                                    lc1Var.t = fJ2;
                                                                                                } else {
                                                                                                    i16 = i7;
                                                                                                    i17 = i8;
                                                                                                    if (nl2.j(strD)) {
                                                                                                        lc1Var.z = i9;
                                                                                                        lc1Var.A = i41;
                                                                                                    } else if (nl2.l(strD)) {
                                                                                                        if ("application/cea-608".equals(strD)) {
                                                                                                            i20 = i2;
                                                                                                            while (true) {
                                                                                                                if (i20 < arrayList7.size()) {
                                                                                                                    vt0 vt0Var111 = (vt0) arrayList7.get(i20);
                                                                                                                    str14 = vt0Var111.a;
                                                                                                                    String str712 = vt0Var111.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-608:2015".equals(str14)) {
                                                                                                                    }
                                                                                                                    i20++;
                                                                                                                    i3 = 1;
                                                                                                                } else {
                                                                                                                    i19 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else if ("application/cea-708".equals(strD)) {
                                                                                                            i18 = i2;
                                                                                                            while (true) {
                                                                                                                if (i18 < arrayList7.size()) {
                                                                                                                    vt0 vt0Var112 = (vt0) arrayList7.get(i18);
                                                                                                                    str13 = vt0Var112.a;
                                                                                                                    String str713 = vt0Var112.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-708:2015".equals(str13)) {
                                                                                                                    }
                                                                                                                    i18++;
                                                                                                                } else {
                                                                                                                    i19 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            i19 = -1;
                                                                                                        }
                                                                                                        lc1Var.E = i19;
                                                                                                    } else if (nl2.k(strD)) {
                                                                                                        lc1Var.r = i16;
                                                                                                        lc1Var.s = i17;
                                                                                                    }
                                                                                                }
                                                                                                mc1 mc1Var8 = new mc1(lc1Var);
                                                                                                if (jr3VarR != null) {
                                                                                                    ir3Var = jr3VarR;
                                                                                                } else {
                                                                                                    ir3Var = new ir3(null, 1L, 0L, 0L, 0L);
                                                                                                }
                                                                                                if (arrayList40.isEmpty()) {
                                                                                                    arrayList9 = arrayList40;
                                                                                                } else {
                                                                                                    arrayList9 = arrayList35;
                                                                                                }
                                                                                                yl0 yl0Var7 = new yl0(mc1Var8, arrayList9, ir3Var, str10, arrayList4, arrayList37, arrayList8, arrayList5);
                                                                                                iH = nl2.h(mc1Var8.m);
                                                                                                if (i4 != -1) {
                                                                                                    if (iH != -1) {
                                                                                                        if (i4 == iH) {
                                                                                                            z2 = 1;
                                                                                                        } else {
                                                                                                            z2 = i2;
                                                                                                        }
                                                                                                        r26.g(z2);
                                                                                                    }
                                                                                                    iH = i4;
                                                                                                }
                                                                                                ArrayList arrayList4117 = arrayList31;
                                                                                                arrayList4117.add(yl0Var7);
                                                                                                i5 = iH;
                                                                                                arrayList31 = arrayList4117;
                                                                                                str48 = str61110;
                                                                                                arrayList3 = arrayList7;
                                                                                                arrayList28 = arrayList6;
                                                                                                j6 = j317;
                                                                                                arrayList24 = arrayList24;
                                                                                                arrayList26 = arrayList26;
                                                                                                str43 = str9;
                                                                                            } else {
                                                                                                arrayList5 = arrayList39;
                                                                                            }
                                                                                            str12 = str60;
                                                                                            i10 = i2;
                                                                                            i11 = i10;
                                                                                            while (i10 < arrayList28.size()) {
                                                                                                ArrayList arrayList4118 = arrayList28;
                                                                                                int i411114 = i10;
                                                                                                vt0Var4 = (vt0) arrayList4118.get(i10);
                                                                                                long j318 = j9;
                                                                                                if (!p26.a("urn:mpeg:dash:role:2011", vt0Var4.a)) {
                                                                                                    str18 = vt0Var4.b;
                                                                                                    if (str18 == null) {
                                                                                                        i23 = i2;
                                                                                                    } else {
                                                                                                        i23 = 2;
                                                                                                    }
                                                                                                    i11 |= i23;
                                                                                                }
                                                                                                i10 = i411114 + 1;
                                                                                                arrayList28 = arrayList4118;
                                                                                                j9 = j318;
                                                                                            }
                                                                                            long j319 = j9;
                                                                                            arrayList6 = arrayList28;
                                                                                            i12 = i2;
                                                                                            iN = i12;
                                                                                            while (i12 < arrayList6.size()) {
                                                                                                vt0Var3 = (vt0) arrayList6.get(i12);
                                                                                                int i411115 = i12;
                                                                                                if (p26.a("urn:mpeg:dash:role:2011", vt0Var3.a)) {
                                                                                                    iN |= n(vt0Var3.b);
                                                                                                }
                                                                                                i12 = i411115 + 1;
                                                                                            }
                                                                                            int i411116 = iN;
                                                                                            i13 = i2;
                                                                                            i14 = i13;
                                                                                            while (i13 < arrayList27.size()) {
                                                                                                ArrayList arrayList4119 = arrayList27;
                                                                                                int i411117 = i13;
                                                                                                vt0Var2 = (vt0) arrayList4119.get(i13);
                                                                                                i21 = i14;
                                                                                                str16 = vt0Var2.a;
                                                                                                String str61111 = str11;
                                                                                                str17 = vt0Var2.b;
                                                                                                if (p26.a("urn:mpeg:dash:role:2011", str16)) {
                                                                                                    iN2 = n(str17);
                                                                                                } else {
                                                                                                    if (p26.a("urn:tva:metadata:cs:AudioPurposeCS:2007", vt0Var2.a)) {
                                                                                                        i14 = i21;
                                                                                                    } else if (str17 == null) {
                                                                                                        switch (str17.hashCode()) {
                                                                                                            case 49:
                                                                                                                if (str17.equals("1")) {
                                                                                                                    i22 = -1;
                                                                                                                } else {
                                                                                                                    i22 = i2;
                                                                                                                }
                                                                                                                break;
                                                                                                            case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                                                                                                if (str17.equals("2")) {
                                                                                                                    i22 = -1;
                                                                                                                } else {
                                                                                                                    i22 = i3;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 51:
                                                                                                                if (str17.equals("3")) {
                                                                                                                    i22 = -1;
                                                                                                                } else {
                                                                                                                    i22 = 2;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 52:
                                                                                                                if (str17.equals("4")) {
                                                                                                                    i22 = -1;
                                                                                                                } else {
                                                                                                                    i22 = 3;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 53:
                                                                                                            default:
                                                                                                                i22 = -1;
                                                                                                                break;
                                                                                                            case 54:
                                                                                                                if (str17.equals("6")) {
                                                                                                                    i22 = -1;
                                                                                                                } else {
                                                                                                                    i22 = 4;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        switch (i22) {
                                                                                                            case 0:
                                                                                                                iN2 = 512;
                                                                                                                break;
                                                                                                            case 1:
                                                                                                                iN2 = 2048;
                                                                                                                break;
                                                                                                            case 2:
                                                                                                                iN2 = 4;
                                                                                                                break;
                                                                                                            case 3:
                                                                                                                iN2 = 8;
                                                                                                                break;
                                                                                                            case 4:
                                                                                                                iN2 = i3;
                                                                                                                break;
                                                                                                            default:
                                                                                                                iN2 = i2;
                                                                                                                break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        iN2 = i2;
                                                                                                    }
                                                                                                    i13 = i411117 + 1;
                                                                                                    arrayList27 = arrayList4119;
                                                                                                    str11 = str61111;
                                                                                                }
                                                                                                i14 = i21 | iN2;
                                                                                                i13 = i411117 + 1;
                                                                                                arrayList27 = arrayList4119;
                                                                                                str11 = str61111;
                                                                                            }
                                                                                            String str61112 = str11;
                                                                                            arrayList7 = arrayList27;
                                                                                            int iO8 = i411116 | i14 | o(arrayList38) | o(arrayList5);
                                                                                            i15 = i2;
                                                                                            while (true) {
                                                                                                if (i15 < arrayList38.size()) {
                                                                                                    vt0Var = (vt0) arrayList38.get(i15);
                                                                                                    arrayList8 = arrayList38;
                                                                                                    if (p26.a("http://dashif.org/thumbnail_tile", vt0Var.a)) {
                                                                                                        int i411118 = lw4.a;
                                                                                                        strArrSplit = str15.split("x", -1);
                                                                                                        if (strArrSplit.length != 2) {
                                                                                                            continue;
                                                                                                        } else {
                                                                                                            pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                        }
                                                                                                    } else {
                                                                                                        int i411119 = lw4.a;
                                                                                                        strArrSplit = str15.split("x", -1);
                                                                                                        if (strArrSplit.length != 2) {
                                                                                                            continue;
                                                                                                        } else {
                                                                                                            pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                        }
                                                                                                    }
                                                                                                    i15++;
                                                                                                    arrayList38 = arrayList8;
                                                                                                } else {
                                                                                                    arrayList8 = arrayList38;
                                                                                                    pairCreate = null;
                                                                                                }
                                                                                            }
                                                                                            lc1Var = new lc1();
                                                                                            lc1Var.a = attributeValue21;
                                                                                            lc1Var.k = nl2.n(str61112);
                                                                                            lc1Var.l = nl2.n(strD);
                                                                                            lc1Var.i = str12;
                                                                                            lc1Var.h = i6;
                                                                                            lc1Var.e = i11;
                                                                                            lc1Var.f = iO8;
                                                                                            String str61113 = str62;
                                                                                            lc1Var.d = str61113;
                                                                                            if (pairCreate != null) {
                                                                                                iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                            } else {
                                                                                                iIntValue = -1;
                                                                                            }
                                                                                            lc1Var.G = iIntValue;
                                                                                            if (pairCreate != null) {
                                                                                                iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                            } else {
                                                                                                iIntValue2 = -1;
                                                                                            }
                                                                                            lc1Var.H = iIntValue2;
                                                                                            if (nl2.m(strD)) {
                                                                                                lc1Var.r = i7;
                                                                                                lc1Var.s = i8;
                                                                                                lc1Var.t = fJ2;
                                                                                            } else {
                                                                                                i16 = i7;
                                                                                                i17 = i8;
                                                                                                if (nl2.j(strD)) {
                                                                                                    lc1Var.z = i9;
                                                                                                    lc1Var.A = i41;
                                                                                                } else if (nl2.l(strD)) {
                                                                                                    if ("application/cea-608".equals(strD)) {
                                                                                                        i20 = i2;
                                                                                                        while (true) {
                                                                                                            if (i20 < arrayList7.size()) {
                                                                                                                vt0 vt0Var113 = (vt0) arrayList7.get(i20);
                                                                                                                str14 = vt0Var113.a;
                                                                                                                String str714 = vt0Var113.b;
                                                                                                                if (!"urn:scte:dash:cc:cea-608:2015".equals(str14)) {
                                                                                                                }
                                                                                                                i20++;
                                                                                                                i3 = 1;
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                        }
                                                                                                    } else if ("application/cea-708".equals(strD)) {
                                                                                                        i18 = i2;
                                                                                                        while (true) {
                                                                                                            if (i18 < arrayList7.size()) {
                                                                                                                vt0 vt0Var114 = (vt0) arrayList7.get(i18);
                                                                                                                str13 = vt0Var114.a;
                                                                                                                String str715 = vt0Var114.b;
                                                                                                                if (!"urn:scte:dash:cc:cea-708:2015".equals(str13)) {
                                                                                                                }
                                                                                                                i18++;
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        i19 = -1;
                                                                                                    }
                                                                                                    lc1Var.E = i19;
                                                                                                } else if (nl2.k(strD)) {
                                                                                                    lc1Var.r = i16;
                                                                                                    lc1Var.s = i17;
                                                                                                }
                                                                                            }
                                                                                            mc1 mc1Var9 = new mc1(lc1Var);
                                                                                            if (jr3VarR != null) {
                                                                                                ir3Var = jr3VarR;
                                                                                            } else {
                                                                                                ir3Var = new ir3(null, 1L, 0L, 0L, 0L);
                                                                                            }
                                                                                            if (arrayList40.isEmpty()) {
                                                                                                arrayList9 = arrayList40;
                                                                                            } else {
                                                                                                arrayList9 = arrayList35;
                                                                                            }
                                                                                            yl0 yl0Var8 = new yl0(mc1Var9, arrayList9, ir3Var, str10, arrayList4, arrayList37, arrayList8, arrayList5);
                                                                                            iH = nl2.h(mc1Var9.m);
                                                                                            if (i4 != -1) {
                                                                                                if (iH != -1) {
                                                                                                    if (i4 == iH) {
                                                                                                        z2 = 1;
                                                                                                    } else {
                                                                                                        z2 = i2;
                                                                                                    }
                                                                                                    r26.g(z2);
                                                                                                }
                                                                                                iH = i4;
                                                                                            }
                                                                                            ArrayList arrayList41110 = arrayList31;
                                                                                            arrayList41110.add(yl0Var8);
                                                                                            i5 = iH;
                                                                                            arrayList31 = arrayList41110;
                                                                                            str48 = str61113;
                                                                                            arrayList3 = arrayList7;
                                                                                            arrayList28 = arrayList6;
                                                                                            j6 = j319;
                                                                                            arrayList24 = arrayList24;
                                                                                            arrayList26 = arrayList26;
                                                                                            str43 = str9;
                                                                                        } else {
                                                                                            long j41 = j9;
                                                                                            iC2 = i9;
                                                                                            str53 = str53;
                                                                                            arrayList39 = arrayList39;
                                                                                            jD4 = j10;
                                                                                            str55 = str55;
                                                                                            arrayList36 = arrayList4;
                                                                                            str57 = str57;
                                                                                            str54 = str54;
                                                                                            arrayList2 = arrayList2;
                                                                                            str39 = str39;
                                                                                            arrayList30 = arrayList30;
                                                                                            j28 = j28;
                                                                                            str49 = str49;
                                                                                            arrayList32 = arrayList32;
                                                                                            str51 = str51;
                                                                                            str46 = str46;
                                                                                            str63 = str10;
                                                                                            arrayList38 = arrayList38;
                                                                                            arrayList22 = arrayList22;
                                                                                            str26 = str26;
                                                                                            arrayList40 = arrayList40;
                                                                                            arrayList20 = arrayList20;
                                                                                            arrayList25 = arrayList25;
                                                                                            arrayList31 = arrayList31;
                                                                                            str62 = str62;
                                                                                            i6 = i6;
                                                                                            i41 = i41;
                                                                                            str43 = str9;
                                                                                            str42 = str42;
                                                                                            str38 = str38;
                                                                                            str40 = str40;
                                                                                            str45 = str45;
                                                                                            i3 = 1;
                                                                                            str7 = str7;
                                                                                            str47 = str47;
                                                                                            jr3VarP = jr3VarR;
                                                                                            jI7 = j41;
                                                                                            arrayList19 = arrayList19;
                                                                                            str41 = str41;
                                                                                            arrayList26 = arrayList26;
                                                                                            str37 = str37;
                                                                                            arrayList35 = arrayList35;
                                                                                            arrayList16 = arrayList16;
                                                                                            ArrayList arrayList51 = arrayList27;
                                                                                            arrayList23 = arrayList17;
                                                                                            j22 = j22;
                                                                                            j23 = j2;
                                                                                            z = z;
                                                                                            arrayList27 = arrayList51;
                                                                                            j24 = j24;
                                                                                            arrayList24 = arrayList24;
                                                                                            str = str;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    arrayList22 = arrayList22;
                                                                                    String str80 = str48;
                                                                                    arrayList25 = arrayList25;
                                                                                    str26 = str26;
                                                                                    arrayList29 = arrayList29;
                                                                                    arrayList19 = arrayList19;
                                                                                    arrayList20 = arrayList20;
                                                                                    str37 = str37;
                                                                                    str38 = str38;
                                                                                    str40 = str40;
                                                                                    str = str;
                                                                                    ArrayList arrayList52 = arrayList24;
                                                                                    str41 = str41;
                                                                                    ArrayList arrayList53 = arrayList26;
                                                                                    str42 = str42;
                                                                                    String str81 = str43;
                                                                                    f4 = f4;
                                                                                    str47 = str47;
                                                                                    str45 = str45;
                                                                                    arrayList32 = arrayList32;
                                                                                    arrayList30 = arrayList30;
                                                                                    j24 = j24;
                                                                                    long j42 = jI7;
                                                                                    arrayList2 = arrayList2;
                                                                                    str7 = str44;
                                                                                    str39 = str39;
                                                                                    ArrayList arrayList54 = arrayList27;
                                                                                    z = z;
                                                                                    j2 = j23;
                                                                                    j22 = j22;
                                                                                    arrayList17 = arrayList23;
                                                                                    arrayList16 = arrayList16;
                                                                                    if (t72.d(xmlPullParser, str81)) {
                                                                                        jr3VarR3 = p(xmlPullParser, (ir3) jr3VarR3);
                                                                                        str43 = str81;
                                                                                        str48 = str80;
                                                                                        arrayList3 = arrayList54;
                                                                                        i5 = i4;
                                                                                        j6 = j42;
                                                                                        arrayList24 = arrayList52;
                                                                                        arrayList26 = arrayList53;
                                                                                    } else {
                                                                                        str42 = str42;
                                                                                        if (t72.d(xmlPullParser, str42)) {
                                                                                            long jD7 = d(xmlPullParser, j27);
                                                                                            str43 = str81;
                                                                                            str48 = str80;
                                                                                            arrayList3 = arrayList54;
                                                                                            i4 = i4;
                                                                                            jr3VarR3 = q(xmlPullParser, (fr3) jr3VarR3, j24, j42, j8, jD7, j2);
                                                                                            j2 = j2;
                                                                                            j6 = j42;
                                                                                            j27 = jD7;
                                                                                        } else {
                                                                                            str43 = str81;
                                                                                            str48 = str80;
                                                                                            arrayList3 = arrayList54;
                                                                                            i4 = i4;
                                                                                            j6 = j42;
                                                                                            long j43 = j27;
                                                                                            if (t72.d(xmlPullParser, str37)) {
                                                                                                long jD8 = d(xmlPullParser, j43);
                                                                                                jr3VarR3 = r(xmlPullParser, (gr3) jr3VarR3, arrayList30, j24, j6, j8, jD8, j2);
                                                                                                j27 = jD8;
                                                                                            } else {
                                                                                                if (t72.d(xmlPullParser, "InbandEventStream")) {
                                                                                                    arrayList26 = arrayList53;
                                                                                                    arrayList26.add(h(xmlPullParser, "InbandEventStream"));
                                                                                                    j27 = j43;
                                                                                                    str27 = str27;
                                                                                                    arrayList24 = arrayList52;
                                                                                                } else {
                                                                                                    arrayList26 = arrayList53;
                                                                                                    if (t72.d(xmlPullParser, "Label")) {
                                                                                                        str27 = str27;
                                                                                                        String attributeValue28 = xmlPullParser.getAttributeValue(null, str27);
                                                                                                        String text = "";
                                                                                                        while (true) {
                                                                                                            xmlPullParser.next();
                                                                                                            j27 = j43;
                                                                                                            if (xmlPullParser.getEventType() == 4) {
                                                                                                                text = xmlPullParser.getText();
                                                                                                            } else {
                                                                                                                b(xmlPullParser);
                                                                                                            }
                                                                                                            if (t72.c(xmlPullParser, "Label")) {
                                                                                                                arrayList24 = arrayList52;
                                                                                                                arrayList24.add(new s02(attributeValue28, text));
                                                                                                            } else {
                                                                                                                j43 = j27;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        j27 = j43;
                                                                                                        str27 = str27;
                                                                                                        arrayList24 = arrayList52;
                                                                                                        if (xmlPullParser.getEventType() == 2) {
                                                                                                            b(xmlPullParser);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                j27 = j27;
                                                                                                i5 = i4;
                                                                                            }
                                                                                        }
                                                                                        i5 = i4;
                                                                                        str27 = str27;
                                                                                        arrayList24 = arrayList52;
                                                                                        arrayList26 = arrayList53;
                                                                                    }
                                                                                }
                                                                                str42 = str42;
                                                                            }
                                                                        }
                                                                        str20 = str38;
                                                                    }
                                                                }
                                                            }
                                                            str27 = str27;
                                                            arrayList32 = arrayList32;
                                                            arrayList30 = arrayList30;
                                                            j24 = j24;
                                                            arrayList2 = arrayList2;
                                                            z = z;
                                                            str39 = str39;
                                                            j6 = jI7;
                                                            str7 = str44;
                                                            ArrayList arrayList310 = arrayList23;
                                                            arrayList3 = arrayList27;
                                                            j2 = j23;
                                                            j22 = j22;
                                                            arrayList17 = arrayList310;
                                                            arrayList16 = arrayList16;
                                                            j27 = j27;
                                                            i5 = i4;
                                                            str20 = str38;
                                                        }
                                                        if (t72.c(xmlPullParser, str20)) {
                                                            arrayList10 = new ArrayList(arrayList31.size());
                                                            i26 = i2;
                                                            while (i26 < arrayList31.size()) {
                                                                arrayList11 = arrayList31;
                                                                yl0 yl0Var9 = (yl0) arrayList11.get(i26);
                                                                lc1VarA = yl0Var9.a.a();
                                                                str21 = str41;
                                                                if (str21 == null && arrayList24.isEmpty()) {
                                                                    lc1VarA.b = str21;
                                                                } else {
                                                                    lc1VarA.c = st1.m(arrayList24);
                                                                }
                                                                str22 = yl0Var9.d;
                                                                if (str22 == null) {
                                                                    str22 = str50;
                                                                }
                                                                arrayList12 = yl0Var9.e;
                                                                int i50 = i26;
                                                                ArrayList arrayList55 = arrayList25;
                                                                arrayList12.addAll(arrayList55);
                                                                ArrayList arrayList56 = arrayList24;
                                                                if (arrayList12.isEmpty()) {
                                                                    j11 = j6;
                                                                    str23 = str27;
                                                                    arrayList31 = arrayList11;
                                                                } else {
                                                                    i27 = i2;
                                                                    while (true) {
                                                                        if (i27 < arrayList12.size()) {
                                                                            ky0Var4 = (ky0) arrayList12.get(i27);
                                                                            j11 = j6;
                                                                            if (wy.c.equals(ky0Var4.S) || (str24 = ky0Var4.T) == null) {
                                                                                i27++;
                                                                                j6 = j11;
                                                                            } else {
                                                                                arrayList12.remove(i27);
                                                                            }
                                                                        } else {
                                                                            j11 = j6;
                                                                            str24 = null;
                                                                        }
                                                                    }
                                                                    if (str24 != null) {
                                                                        i28 = i2;
                                                                        while (i28 < arrayList12.size()) {
                                                                            ky0Var = (ky0) arrayList12.get(i28);
                                                                            String str82 = str27;
                                                                            if (!wy.b.equals(ky0Var.S) && ky0Var.T == null) {
                                                                                arrayList12.set(i28, new ky0(wy.c, str24, ky0Var.U, ky0Var.V));
                                                                            }
                                                                            i28++;
                                                                            arrayList11 = arrayList11;
                                                                            str27 = str82;
                                                                        }
                                                                    }
                                                                    str23 = str27;
                                                                    arrayList31 = arrayList11;
                                                                    for (size = arrayList12.size() - 1; size >= 0; size--) {
                                                                        ky0Var2 = (ky0) arrayList12.get(size);
                                                                        if (ky0Var2.V != null) {
                                                                            for (i29 = i2; i29 < arrayList12.size(); i29++) {
                                                                                ky0Var3 = (ky0) arrayList12.get(i29);
                                                                                if (ky0Var3.V == null && ky0Var2.V == null && ky0Var3.d(ky0Var2.S)) {
                                                                                    arrayList12.remove(size);
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    lc1VarA.p = new ly0(str22, arrayList12);
                                                                }
                                                                arrayList13 = yl0Var9.f;
                                                                arrayList13.addAll(arrayList26);
                                                                mc1Var = new mc1(lc1VarA);
                                                                st1Var = yl0Var9.b;
                                                                jr3Var = yl0Var9.c;
                                                                arrayList14 = yl0Var9.g;
                                                                arrayList15 = yl0Var9.h;
                                                                if (jr3Var instanceof ir3) {
                                                                    zj3Var = new ak3(mc1Var, st1Var, (ir3) jr3Var, arrayList13, arrayList14, arrayList15);
                                                                } else {
                                                                    if (jr3Var instanceof er3) {
                                                                        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                    }
                                                                    zj3Var = new zj3(mc1Var, st1Var, (er3) jr3Var, arrayList13, arrayList14, arrayList15);
                                                                }
                                                                arrayList10.add(zj3Var);
                                                                i26 = i50 + 1;
                                                                str41 = str21;
                                                                j6 = j11;
                                                                str27 = str23;
                                                                arrayList25 = arrayList55;
                                                                arrayList24 = arrayList56;
                                                            }
                                                            str2 = str27;
                                                            i3 = 1;
                                                            arrayList19.add(new g8(j26, i5, arrayList10, arrayList3, arrayList29, arrayList30));
                                                            j5 = j24;
                                                            arrayList20 = arrayList20;
                                                            str4 = str40;
                                                            str3 = str45;
                                                        } else {
                                                            i3 = 1;
                                                            str38 = str20;
                                                            arrayList26 = arrayList26;
                                                            str43 = str43;
                                                            str37 = str37;
                                                            arrayList16 = arrayList16;
                                                            str44 = str7;
                                                            str47 = str47;
                                                            arrayList30 = arrayList30;
                                                            i39 = i5;
                                                            arrayList32 = arrayList32;
                                                            f4 = f4;
                                                            arrayList29 = arrayList29;
                                                            arrayList22 = arrayList22;
                                                            str26 = str26;
                                                            arrayList19 = arrayList19;
                                                            arrayList20 = arrayList20;
                                                            str41 = str41;
                                                            str40 = str40;
                                                            str45 = str45;
                                                            str27 = str27;
                                                            str42 = str42;
                                                            arrayList2 = arrayList2;
                                                            arrayList28 = arrayList28;
                                                            arrayList25 = arrayList25;
                                                            long j44 = j24;
                                                            arrayList24 = arrayList24;
                                                            jD3 = j8;
                                                            str = str;
                                                            ArrayList arrayList57 = arrayList3;
                                                            arrayList23 = arrayList17;
                                                            j22 = j22;
                                                            j23 = j2;
                                                            z = z;
                                                            arrayList27 = arrayList57;
                                                            j24 = j44;
                                                            long j45 = j6;
                                                            str39 = str39;
                                                            jI7 = j45;
                                                            str48 = str48;
                                                        }
                                                    }
                                                }
                                                str48 = str48;
                                                arrayList32 = arrayList32;
                                                arrayList30 = arrayList30;
                                                j24 = j24;
                                                arrayList2 = arrayList2;
                                                i5 = i39;
                                                z = z;
                                                str20 = str38;
                                                str39 = str39;
                                                j6 = jI7;
                                                str7 = str44;
                                                ArrayList arrayList311 = arrayList23;
                                                arrayList3 = arrayList27;
                                                j2 = j23;
                                                j22 = j22;
                                                arrayList17 = arrayList311;
                                                arrayList16 = arrayList16;
                                                if (t72.c(xmlPullParser, str20)) {
                                                    arrayList10 = new ArrayList(arrayList31.size());
                                                    i26 = i2;
                                                    while (i26 < arrayList31.size()) {
                                                        arrayList11 = arrayList31;
                                                        yl0 yl0Var10 = (yl0) arrayList11.get(i26);
                                                        lc1VarA = yl0Var10.a.a();
                                                        str21 = str41;
                                                        if (str21 == null) {
                                                            lc1VarA.c = st1.m(arrayList24);
                                                        } else {
                                                            lc1VarA.c = st1.m(arrayList24);
                                                        }
                                                        str22 = yl0Var10.d;
                                                        if (str22 == null) {
                                                            str22 = str50;
                                                        }
                                                        arrayList12 = yl0Var10.e;
                                                        int i51 = i26;
                                                        ArrayList arrayList58 = arrayList25;
                                                        arrayList12.addAll(arrayList58);
                                                        ArrayList arrayList59 = arrayList24;
                                                        if (arrayList12.isEmpty()) {
                                                            i27 = i2;
                                                            while (true) {
                                                                if (i27 < arrayList12.size()) {
                                                                    ky0Var4 = (ky0) arrayList12.get(i27);
                                                                    j11 = j6;
                                                                    if (wy.c.equals(ky0Var4.S)) {
                                                                    }
                                                                    i27++;
                                                                    j6 = j11;
                                                                } else {
                                                                    j11 = j6;
                                                                    str24 = null;
                                                                }
                                                            }
                                                            if (str24 != null) {
                                                                i28 = i2;
                                                                while (i28 < arrayList12.size()) {
                                                                    ky0Var = (ky0) arrayList12.get(i28);
                                                                    String str83 = str27;
                                                                    if (!wy.b.equals(ky0Var.S)) {
                                                                    }
                                                                    i28++;
                                                                    arrayList11 = arrayList11;
                                                                    str27 = str83;
                                                                }
                                                            }
                                                            str23 = str27;
                                                            arrayList31 = arrayList11;
                                                            while (size >= 0) {
                                                                ky0Var2 = (ky0) arrayList12.get(size);
                                                                if (ky0Var2.V != null) {
                                                                    while (i29 < arrayList12.size()) {
                                                                        ky0Var3 = (ky0) arrayList12.get(i29);
                                                                        if (ky0Var3.V == null) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            lc1VarA.p = new ly0(str22, arrayList12);
                                                        } else {
                                                            j11 = j6;
                                                            str23 = str27;
                                                            arrayList31 = arrayList11;
                                                        }
                                                        arrayList13 = yl0Var10.f;
                                                        arrayList13.addAll(arrayList26);
                                                        mc1Var = new mc1(lc1VarA);
                                                        st1Var = yl0Var10.b;
                                                        jr3Var = yl0Var10.c;
                                                        arrayList14 = yl0Var10.g;
                                                        arrayList15 = yl0Var10.h;
                                                        if (jr3Var instanceof ir3) {
                                                            zj3Var = new ak3(mc1Var, st1Var, (ir3) jr3Var, arrayList13, arrayList14, arrayList15);
                                                        } else {
                                                            if (jr3Var instanceof er3) {
                                                                throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                            }
                                                            zj3Var = new zj3(mc1Var, st1Var, (er3) jr3Var, arrayList13, arrayList14, arrayList15);
                                                        }
                                                        arrayList10.add(zj3Var);
                                                        i26 = i51 + 1;
                                                        str41 = str21;
                                                        j6 = j11;
                                                        str27 = str23;
                                                        arrayList25 = arrayList58;
                                                        arrayList24 = arrayList59;
                                                    }
                                                    str2 = str27;
                                                    i3 = 1;
                                                    arrayList19.add(new g8(j26, i5, arrayList10, arrayList3, arrayList29, arrayList30));
                                                    j5 = j24;
                                                    arrayList20 = arrayList20;
                                                    str4 = str40;
                                                    str3 = str45;
                                                } else {
                                                    i3 = 1;
                                                    str38 = str20;
                                                    arrayList26 = arrayList26;
                                                    str43 = str43;
                                                    str37 = str37;
                                                    arrayList16 = arrayList16;
                                                    str44 = str7;
                                                    str47 = str47;
                                                    arrayList30 = arrayList30;
                                                    i39 = i5;
                                                    arrayList32 = arrayList32;
                                                    f4 = f4;
                                                    arrayList29 = arrayList29;
                                                    arrayList22 = arrayList22;
                                                    str26 = str26;
                                                    arrayList19 = arrayList19;
                                                    arrayList20 = arrayList20;
                                                    str41 = str41;
                                                    str40 = str40;
                                                    str45 = str45;
                                                    str27 = str27;
                                                    str42 = str42;
                                                    arrayList2 = arrayList2;
                                                    arrayList28 = arrayList28;
                                                    arrayList25 = arrayList25;
                                                    long j46 = j24;
                                                    arrayList24 = arrayList24;
                                                    jD3 = j8;
                                                    str = str;
                                                    ArrayList arrayList510 = arrayList3;
                                                    arrayList23 = arrayList17;
                                                    j22 = j22;
                                                    j23 = j2;
                                                    z = z;
                                                    arrayList27 = arrayList510;
                                                    j24 = j46;
                                                    long j47 = j6;
                                                    str39 = str39;
                                                    jI7 = j47;
                                                    str48 = str48;
                                                }
                                            }
                                        } else {
                                            String str84 = str33;
                                            j13 = j13;
                                            str26 = str26;
                                            String str85 = str34;
                                            str = str35;
                                            str2 = str27;
                                            long j48 = j24;
                                            long j49 = jI7;
                                            arrayList19 = arrayList19;
                                            ArrayList arrayList60 = arrayList20;
                                            arrayList2 = arrayList21;
                                            z = z;
                                            long j50 = j23;
                                            j22 = j22;
                                            arrayList17 = arrayList17;
                                            arrayList16 = arrayList16;
                                            if (t72.d(xmlPullParser, "EventStream")) {
                                                str = str;
                                                String attributeValue29 = xmlPullParser.getAttributeValue(null, str);
                                                String str86 = attributeValue29 == null ? "" : attributeValue29;
                                                str36 = str36;
                                                String attributeValue30 = xmlPullParser.getAttributeValue(null, str36);
                                                String str87 = attributeValue30 == null ? "" : attributeValue30;
                                                String attributeValue31 = xmlPullParser.getAttributeValue(null, "timescale");
                                                long j51 = attributeValue31 == null ? 1L : Long.parseLong(attributeValue31);
                                                String attributeValue32 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                                long j52 = attributeValue32 == null ? 0L : Long.parseLong(attributeValue32);
                                                ArrayList arrayList61 = new ArrayList();
                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(512);
                                                while (true) {
                                                    xmlPullParser.next();
                                                    if (t72.d(xmlPullParser, "Event")) {
                                                        str6 = str84;
                                                        String attributeValue33 = xmlPullParser.getAttributeValue(null, str6);
                                                        long j53 = attributeValue33 == null ? 0L : Long.parseLong(attributeValue33);
                                                        str5 = str85;
                                                        String attributeValue34 = xmlPullParser.getAttributeValue(null, str5);
                                                        long j54 = attributeValue34 == null ? -9223372036854775807L : Long.parseLong(attributeValue34);
                                                        String attributeValue35 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                        long j55 = attributeValue35 == null ? 0L : Long.parseLong(attributeValue35);
                                                        int i52 = lw4.a;
                                                        RoundingMode roundingMode = RoundingMode.FLOOR;
                                                        long jY = lw4.Y(j54, 1000L, j51, roundingMode);
                                                        long jY2 = lw4.Y(j55 - j52, 1000000L, j51, roundingMode);
                                                        String attributeValue36 = xmlPullParser.getAttributeValue(null, "messageData");
                                                        if (attributeValue36 == null) {
                                                            attributeValue36 = null;
                                                        }
                                                        byteArrayOutputStream3.reset();
                                                        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                                                        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream3, v80.c.name());
                                                        xmlPullParser.nextToken();
                                                        while (!t72.c(xmlPullParser, "Event")) {
                                                            switch (xmlPullParser.getEventType()) {
                                                                case 0:
                                                                    j52 = j52;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                                                                    break;
                                                                case 1:
                                                                    j52 = j52;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    xmlSerializerNewSerializer.endDocument();
                                                                    break;
                                                                case 2:
                                                                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    int i53 = i2;
                                                                    while (i53 < xmlPullParser.getAttributeCount()) {
                                                                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i53), xmlPullParser.getAttributeName(i53), xmlPullParser.getAttributeValue(i53));
                                                                        i53++;
                                                                        byteArrayOutputStream3 = byteArrayOutputStream3;
                                                                    }
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 3:
                                                                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 4:
                                                                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 5:
                                                                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 6:
                                                                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 7:
                                                                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 8:
                                                                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 9:
                                                                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 10:
                                                                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                default:
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                            }
                                                            xmlPullParser.nextToken();
                                                            byteArrayOutputStream3 = byteArrayOutputStream2;
                                                            j52 = j52;
                                                        }
                                                        j7 = j52;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        xmlSerializerNewSerializer.flush();
                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                        Long lValueOf = Long.valueOf(jY2);
                                                        if (attributeValue36 != null) {
                                                            byteArray = attributeValue36.getBytes(v80.c);
                                                        }
                                                        arrayList61.add(Pair.create(lValueOf, new n51(str86, str87, jY, j53, byteArray)));
                                                    } else {
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        str5 = str85;
                                                        str6 = str84;
                                                        j7 = j52;
                                                        b(xmlPullParser);
                                                    }
                                                    if (t72.c(xmlPullParser, "EventStream")) {
                                                        long[] jArr = new long[arrayList61.size()];
                                                        n51[] n51VarArr = new n51[arrayList61.size()];
                                                        for (int i54 = i2; i54 < arrayList61.size(); i54++) {
                                                            Pair pair = (Pair) arrayList61.get(i54);
                                                            jArr[i54] = ((Long) pair.first).longValue();
                                                            n51VarArr[i54] = (n51) pair.second;
                                                        }
                                                        arrayList60.add(new q51(str86, str87, jArr, n51VarArr));
                                                        arrayList20 = arrayList60;
                                                        str4 = str5;
                                                        str3 = str6;
                                                        j2 = j50;
                                                        j5 = j48;
                                                        j6 = j49;
                                                    } else {
                                                        str86 = str86;
                                                        str87 = str87;
                                                        str85 = str5;
                                                        str84 = str6;
                                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                                        j50 = j50;
                                                        str36 = str36;
                                                        j52 = j7;
                                                        arrayList19 = arrayList19;
                                                        str = str;
                                                        j51 = j51;
                                                    }
                                                }
                                            } else {
                                                arrayList19 = arrayList19;
                                                str3 = str84;
                                                if (t72.d(xmlPullParser, "SegmentBase")) {
                                                    jr3VarR2 = p(xmlPullParser, null);
                                                    arrayList20 = arrayList60;
                                                    str4 = str85;
                                                    j2 = j50;
                                                    j5 = j48;
                                                    j6 = j49;
                                                    j3 = -9223372036854775807L;
                                                } else if (t72.d(xmlPullParser, "SegmentList")) {
                                                    j3 = -9223372036854775807L;
                                                    long jD9 = d(xmlPullParser, -9223372036854775807L);
                                                    arrayList20 = arrayList60;
                                                    jr3VarR2 = q(xmlPullParser, null, j48, j49, j4, jD9, j50);
                                                    j6 = j49;
                                                    j5 = j48;
                                                    j25 = jD9;
                                                    str4 = str85;
                                                    j2 = j50;
                                                } else {
                                                    arrayList20 = arrayList60;
                                                    j5 = j48;
                                                    j6 = j49;
                                                    j3 = -9223372036854775807L;
                                                    if (t72.d(xmlPullParser, "SegmentTemplate")) {
                                                        long jD10 = d(xmlPullParser, -9223372036854775807L);
                                                        qt1 qt1Var = st1.S;
                                                        str4 = str85;
                                                        j2 = j50;
                                                        jr3VarR2 = r(xmlPullParser, null, dj3.V, j5, j6, j4, jD10, j2);
                                                        j25 = jD10;
                                                    } else {
                                                        str4 = str85;
                                                        j2 = j50;
                                                        if (t72.d(xmlPullParser, "AssetIdentifier")) {
                                                            h(xmlPullParser, "AssetIdentifier");
                                                        } else {
                                                            b(xmlPullParser);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        j3 = -9223372036854775807L;
                                    }
                                    if (t72.c(xmlPullParser, obj)) {
                                        Pair pairCreate2 = Pair.create(new ay2(jI6, attributeValue11, arrayList19, arrayList20), Long.valueOf(j6));
                                        ay2 ay2Var = (ay2) pairCreate2.first;
                                        if (ay2Var.b != j3) {
                                            long jLongValue = ((Long) pairCreate2.second).longValue();
                                            long j56 = jLongValue == j3 ? j3 : jLongValue + ay2Var.b;
                                            arrayList16 = arrayList16;
                                            arrayList16.add(ay2Var);
                                            j13 = j56;
                                        } else {
                                            if (!zEquals) {
                                                throw nx2.b("Unable to determine start of period " + arrayList16.size(), null);
                                            }
                                            i33 = i3;
                                            arrayList16 = arrayList16;
                                        }
                                    } else {
                                        obj = obj;
                                        jI7 = j6;
                                        arrayList16 = arrayList16;
                                        arrayList17 = arrayList17;
                                        j22 = j22;
                                        arrayList21 = arrayList2;
                                        arrayList18 = arrayList;
                                        j13 = j13;
                                        str34 = str4;
                                        str33 = str3;
                                        str27 = str2;
                                        str26 = str26;
                                        arrayList19 = arrayList19;
                                        j23 = j2;
                                        z = z;
                                        str35 = str;
                                        j24 = j5;
                                        jD2 = j4;
                                    }
                                }
                            } else {
                                j13 = j13;
                                z = z;
                                arrayList16 = arrayList16;
                                j2 = j23;
                                j3 = j;
                                j22 = j22;
                                arrayList17 = arrayList17;
                                b(xmlPullParser);
                            }
                            jD = j22;
                        }
                        if (t72.c(xmlPullParser, "MPD")) {
                            if (jI == j3) {
                                if (j13 != j3) {
                                    jI = j13;
                                } else if (!zEquals) {
                                    throw nx2.b("Unable to determine duration of static manifest.", null);
                                }
                            }
                            if (arrayList16.isEmpty()) {
                                throw nx2.b("No periods found.", null);
                            }
                            return new xl0(jT, jI, jI2, zEquals, jI3, j2, jI5, jT2, mc3Var, rt0Var, mc2Var, uriH, arrayList16);
                        }
                        arrayList16 = arrayList16;
                        jI4 = j2;
                        j12 = j3;
                        i30 = i2;
                        i = i3;
                        arrayList17 = arrayList17;
                        z = z;
                        arrayListG = arrayListG;
                        j13 = j13;
                        str25 = null;
                    }
                }
                j3 = j;
            }
            j2 = jI4;
            if (t72.c(xmlPullParser, "MPD")) {
                if (jI == j3) {
                    if (j13 != j3) {
                        jI = j13;
                    } else if (!zEquals) {
                        throw nx2.b("Unable to determine duration of static manifest.", null);
                    }
                }
                if (arrayList16.isEmpty()) {
                    return new xl0(jT, jI, jI2, zEquals, jI3, j2, jI5, jT2, mc3Var, rt0Var, mc2Var, uriH, arrayList16);
                }
                throw nx2.b("No periods found.", null);
            }
            arrayList16 = arrayList16;
            jI4 = j2;
            j12 = j3;
            i30 = i2;
            i = i3;
            arrayList17 = arrayList17;
            z = z;
            arrayListG = arrayListG;
            j13 = j13;
            str25 = null;
        }
    }

    public static sf3 m(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j2 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j2 = (Long.parseLong(strArrSplit[1]) - j) + 1;
            }
        } else {
            j = 0;
        }
        return new sf3(j, j2, attributeValue);
    }

    public static int n(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return 512;
                case "enhanced-audio-intelligibility":
                    return 2048;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    public static int o(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (p26.a("http://dashif.org/guidelines/trickmode", ((vt0) arrayList.get(i2)).a)) {
                i = 16384;
            }
        }
        return i;
    }

    public static ir3 p(XmlPullParser xmlPullParser, ir3 ir3Var) throws XmlPullParserException, IOException {
        long j = ir3Var != null ? ir3Var.b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j = Long.parseLong(attributeValue);
        }
        long j2 = j;
        long j3 = ir3Var != null ? ir3Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j3 = Long.parseLong(attributeValue2);
        }
        long j4 = j3;
        long j5 = ir3Var != null ? ir3Var.d : 0L;
        long j6 = ir3Var != null ? ir3Var.e : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] strArrSplit = attributeValue3.split("-");
            j5 = Long.parseLong(strArrSplit[0]);
            j6 = (Long.parseLong(strArrSplit[1]) - j5) + 1;
        }
        long j7 = j6;
        long j8 = j5;
        sf3 sf3VarM = ir3Var != null ? ir3Var.a : null;
        while (true) {
            xmlPullParser.next();
            if (t72.d(xmlPullParser, "Initialization")) {
                sf3VarM = m(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            sf3 sf3Var = sf3VarM;
            if (t72.c(xmlPullParser, "SegmentBase")) {
                return new ir3(sf3Var, j2, j4, j8, j7);
            }
            sf3VarM = sf3Var;
        }
    }

    public static fr3 q(XmlPullParser xmlPullParser, fr3 fr3Var, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6 = fr3Var != null ? fr3Var.b : 1L;
        List arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j6 = Long.parseLong(attributeValue);
        }
        long j7 = j6;
        long j8 = fr3Var != null ? fr3Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j8 = Long.parseLong(attributeValue2);
        }
        long j9 = j8;
        long j10 = fr3Var != null ? fr3Var.e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j10 = Long.parseLong(attributeValue3);
        }
        long j11 = j10;
        long j12 = fr3Var != null ? fr3Var.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j12 = Long.parseLong(attributeValue4);
        }
        long j13 = j12;
        long j14 = j4 == -9223372036854775807L ? j3 : j4;
        long j15 = j14 == Long.MAX_VALUE ? -9223372036854775807L : j14;
        sf3 sf3VarM = null;
        List listS = null;
        do {
            xmlPullParser.next();
            if (t72.d(xmlPullParser, "Initialization")) {
                sf3VarM = m(xmlPullParser, "sourceURL", "range");
            } else if (t72.d(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j7, j2);
            } else if (t72.d(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(m(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!t72.c(xmlPullParser, "SegmentList"));
        if (fr3Var != null) {
            if (sf3VarM == null) {
                sf3VarM = fr3Var.a;
            }
            if (listS == null) {
                listS = fr3Var.f;
            }
            if (arrayList == null) {
                arrayList = fr3Var.j;
            }
        }
        return new fr3(sf3VarM, j7, j9, j13, j11, listS, j15, arrayList, lw4.Q(j5), lw4.Q(j));
    }

    public static gr3 r(XmlPullParser xmlPullParser, gr3 gr3Var, List list, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6;
        long j7 = gr3Var != null ? gr3Var.b : 1L;
        sf3 sf3VarM = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j7 = Long.parseLong(attributeValue);
        }
        long j8 = j7;
        long j9 = gr3Var != null ? gr3Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j9 = Long.parseLong(attributeValue2);
        }
        long j10 = j9;
        long j11 = gr3Var != null ? gr3Var.e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j11 = Long.parseLong(attributeValue3);
        }
        long j12 = j11;
        long j13 = gr3Var != null ? gr3Var.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j13 = Long.parseLong(attributeValue4);
        }
        long j14 = j13;
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                j6 = -1;
                break;
            }
            vt0 vt0Var = (vt0) list.get(i);
            if (p26.a("http://dashif.org/guidelines/last-segment-number", vt0Var.a)) {
                j6 = Long.parseLong(vt0Var.b);
                break;
            }
            i++;
        }
        long j15 = j6;
        long j16 = j4 == -9223372036854775807L ? j3 : j4;
        long j17 = j16 == Long.MAX_VALUE ? -9223372036854775807L : j16;
        l65 l65VarT = t(xmlPullParser, "media", gr3Var != null ? gr3Var.k : null);
        l65 l65VarT2 = t(xmlPullParser, "initialization", gr3Var != null ? gr3Var.j : null);
        List listS = null;
        do {
            xmlPullParser.next();
            if (t72.d(xmlPullParser, "Initialization")) {
                sf3VarM = m(xmlPullParser, "sourceURL", "range");
            } else if (t72.d(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j8, j2);
            } else {
                b(xmlPullParser);
            }
        } while (!t72.c(xmlPullParser, "SegmentTemplate"));
        if (gr3Var != null) {
            if (sf3VarM == null) {
                sf3VarM = gr3Var.a;
            }
            if (listS == null) {
                listS = gr3Var.f;
            }
        }
        return new gr3(sf3VarM, j8, j10, j14, j15, j12, listS, j17, l65VarT2, l65VarT, lw4.Q(j5), lw4.Q(j));
    }

    public static ArrayList s(XmlPullParser xmlPullParser, long j, long j2) throws XmlPullParserException, IOException {
        long j3;
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        long j4 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (t72.d(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long j5 = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z) {
                    int i2 = i;
                    j3 = j5;
                    jA = a(arrayList, jA, j4, i2, j3);
                } else {
                    j3 = j5;
                }
                if (j3 != -9223372036854775807L) {
                    jA = j3;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                j4 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z = true;
            } else {
                b(xmlPullParser);
            }
        } while (!t72.c(xmlPullParser, "SegmentTimeline"));
        if (z) {
            int i3 = lw4.a;
            a(arrayList, jA, j4, i, lw4.Y(j2, j, 1000L, RoundingMode.FLOOR));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00ff. Please report as an issue. */
    public static l65 t(XmlPullParser xmlPullParser, String str, l65 l65Var) {
        String strSubstring;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return l65Var;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add("");
        int length = 0;
        while (length < attributeValue.length()) {
            int iIndexOf = attributeValue.indexOf("$", length);
            if (iIndexOf == -1) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length));
                length = attributeValue.length();
            } else if (iIndexOf != length) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length, iIndexOf));
                length = iIndexOf;
            } else if (attributeValue.startsWith("$$", length)) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                length += 2;
            } else {
                arrayList3.add("");
                int i = length + 1;
                int iIndexOf2 = attributeValue.indexOf("$", i);
                String strSubstring2 = attributeValue.substring(i, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    arrayList2.add(1);
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring.concat("d");
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    strSubstring2.getClass();
                    switch (strSubstring2) {
                        case "Number":
                            arrayList2.add(2);
                            break;
                        case "Time":
                            arrayList2.add(4);
                            break;
                        case "Bandwidth":
                            arrayList2.add(3);
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: ".concat(attributeValue));
                    }
                    arrayList3.set(arrayList2.size() - 1, strSubstring);
                }
                arrayList.add("");
                length = iIndexOf2 + 1;
            }
        }
        return new l65(arrayList, arrayList2, arrayList3, 29);
    }

    @Override // defpackage.ox2
    public final Object k(Uri uri, gn0 gn0Var) throws nx2 {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.R.newPullParser();
            xmlPullParserNewPullParser.setInput(gn0Var, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return l(xmlPullParserNewPullParser, uri);
            }
            throw nx2.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e) {
            throw nx2.b(null, e);
        }
    }
}
