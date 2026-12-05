package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;
import defpackage.sc0;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzzu {
    private static final TimeZone zza = TimeZone.getTimeZone("UTC");

    /* JADX WARN: Code duplicated, block: B:101:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8 A[Catch: IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, TryCatch #2 {IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:21:0x005c, B:23:0x006c, B:24:0x006e, B:26:0x007a, B:27:0x007d, B:29:0x0083, B:33:0x008d, B:38:0x009d, B:40:0x00a5, B:41:0x00a9, B:43:0x00af, B:48:0x00bc, B:51:0x00c7, B:62:0x00f2, B:64:0x00f8, B:66:0x00fe, B:90:0x01ad, B:71:0x010a, B:72:0x0125, B:73:0x0126, B:75:0x0131, B:76:0x0142, B:78:0x014f, B:81:0x0158, B:83:0x0177, B:86:0x0186, B:87:0x01a8, B:89:0x01ab, B:92:0x01df, B:93:0x01e6, B:55:0x00d7, B:56:0x00da, B:50:0x00c3), top: B:104:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe A[Catch: IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, TryCatch #2 {IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:21:0x005c, B:23:0x006c, B:24:0x006e, B:26:0x007a, B:27:0x007d, B:29:0x0083, B:33:0x008d, B:38:0x009d, B:40:0x00a5, B:41:0x00a9, B:43:0x00af, B:48:0x00bc, B:51:0x00c7, B:62:0x00f2, B:64:0x00f8, B:66:0x00fe, B:90:0x01ad, B:71:0x010a, B:72:0x0125, B:73:0x0126, B:75:0x0131, B:76:0x0142, B:78:0x014f, B:81:0x0158, B:83:0x0177, B:86:0x0186, B:87:0x01a8, B:89:0x01ab, B:92:0x01df, B:93:0x01e6, B:55:0x00d7, B:56:0x00da, B:50:0x00c3), top: B:104:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:75:0x0131 A[Catch: IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, TryCatch #2 {IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:21:0x005c, B:23:0x006c, B:24:0x006e, B:26:0x007a, B:27:0x007d, B:29:0x0083, B:33:0x008d, B:38:0x009d, B:40:0x00a5, B:41:0x00a9, B:43:0x00af, B:48:0x00bc, B:51:0x00c7, B:62:0x00f2, B:64:0x00f8, B:66:0x00fe, B:90:0x01ad, B:71:0x010a, B:72:0x0125, B:73:0x0126, B:75:0x0131, B:76:0x0142, B:78:0x014f, B:81:0x0158, B:83:0x0177, B:86:0x0186, B:87:0x01a8, B:89:0x01ab, B:92:0x01df, B:93:0x01e6, B:55:0x00d7, B:56:0x00da, B:50:0x00c3), top: B:104:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ab A[Catch: IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, TryCatch #2 {IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:21:0x005c, B:23:0x006c, B:24:0x006e, B:26:0x007a, B:27:0x007d, B:29:0x0083, B:33:0x008d, B:38:0x009d, B:40:0x00a5, B:41:0x00a9, B:43:0x00af, B:48:0x00bc, B:51:0x00c7, B:62:0x00f2, B:64:0x00f8, B:66:0x00fe, B:90:0x01ad, B:71:0x010a, B:72:0x0125, B:73:0x0126, B:75:0x0131, B:76:0x0142, B:78:0x014f, B:81:0x0158, B:83:0x0177, B:86:0x0186, B:87:0x01a8, B:89:0x01ab, B:92:0x01df, B:93:0x01e6, B:55:0x00d7, B:56:0x00da, B:50:0x00c3), top: B:104:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01df A[Catch: IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, TryCatch #2 {IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:21:0x005c, B:23:0x006c, B:24:0x006e, B:26:0x007a, B:27:0x007d, B:29:0x0083, B:33:0x008d, B:38:0x009d, B:40:0x00a5, B:41:0x00a9, B:43:0x00af, B:48:0x00bc, B:51:0x00c7, B:62:0x00f2, B:64:0x00f8, B:66:0x00fe, B:90:0x01ad, B:71:0x010a, B:72:0x0125, B:73:0x0126, B:75:0x0131, B:76:0x0142, B:78:0x014f, B:81:0x0158, B:83:0x0177, B:86:0x0186, B:87:0x01a8, B:89:0x01ab, B:92:0x01df, B:93:0x01e6, B:55:0x00d7, B:56:0x00da, B:50:0x00c3), top: B:104:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:96:0x01eb  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0131, please report this as an issue */
    public static Date zza(String str, ParsePosition parsePosition) throws ParseException {
        String strP;
        String message;
        int i;
        int i2;
        int iZzb;
        int iZzb2;
        char cCharAt;
        String strSubstring;
        int length;
        TimeZone timeZone;
        char cCharAt2;
        int length2;
        try {
            int index = parsePosition.getIndex();
            int i3 = index + 4;
            int iZzb3 = zzb(str, index, i3);
            if (zzc(str, i3, '-')) {
                i3 = index + 5;
            }
            int i4 = i3 + 2;
            int iZzb4 = zzb(str, i3, i4);
            if (zzc(str, i4, '-')) {
                i4 = i3 + 3;
            }
            int i5 = i4 + 2;
            int iZzb5 = zzb(str, i4, i5);
            boolean zZzc = zzc(str, i5, 'T');
            if (!zZzc && str.length() <= i5) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iZzb3, iZzb4 - 1, iZzb5);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(i5);
                return gregorianCalendar.getTime();
            }
            if (zZzc) {
                int i6 = i4 + 5;
                int iZzb6 = zzb(str, i4 + 3, i6);
                if (zzc(str, i6, ':')) {
                    i6 = i4 + 6;
                }
                int i7 = i6 + 2;
                int iZzb7 = zzb(str, i6, i7);
                if (zzc(str, i7, ':')) {
                    i7 = i6 + 3;
                }
                if (str.length() <= i7 || (cCharAt2 = str.charAt(i7)) == 'Z' || cCharAt2 == '+' || cCharAt2 == '-') {
                    i5 = i7;
                    i = iZzb6;
                    i2 = iZzb7;
                } else {
                    int i8 = i7 + 2;
                    iZzb2 = zzb(str, i7, i8);
                    if (iZzb2 > 59 && iZzb2 < 63) {
                        iZzb2 = 59;
                    }
                    if (zzc(str, i8, '.')) {
                        int i9 = i7 + 3;
                        int i10 = i7 + 4;
                        while (true) {
                            if (i10 >= str.length()) {
                                length2 = str.length();
                                break;
                            }
                            char cCharAt3 = str.charAt(i10);
                            if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                                i10++;
                            }
                            length2 = i10;
                            break;
                        }
                        int iMin = Math.min(length2, i7 + 6);
                        iZzb = zzb(str, i9, iMin);
                        int i11 = iMin - i9;
                        if (i11 == 1) {
                            iZzb *= 100;
                        } else if (i11 == 2) {
                            iZzb *= 10;
                        }
                        i = iZzb6;
                        i5 = length2;
                        i2 = iZzb7;
                    } else {
                        i = iZzb6;
                        i5 = i8;
                        i2 = iZzb7;
                        iZzb = 0;
                    }
                }
                if (str.length() > i5) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                cCharAt = str.charAt(i5);
                if (cCharAt == 'Z') {
                    timeZone = zza;
                    length = i5 + 1;
                } else {
                    if (cCharAt != '+' && cCharAt != '-') {
                        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                    }
                    strSubstring = str.substring(i5);
                    if (strSubstring.length() < 5) {
                        strSubstring = strSubstring + "00";
                    }
                    length = i5 + strSubstring.length();
                    if (!strSubstring.equals("+0000") || strSubstring.equals("+00:00")) {
                        timeZone = zza;
                    } else {
                        String str2 = "GMT" + strSubstring;
                        TimeZone timeZone2 = TimeZone.getTimeZone(str2);
                        String id = timeZone2.getID();
                        if (!id.equals(str2) && !id.replace(":", "").equals(str2)) {
                            throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone2.getID());
                        }
                        timeZone = timeZone2;
                    }
                }
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                gregorianCalendar2.setLenient(false);
                gregorianCalendar2.set(1, iZzb3);
                gregorianCalendar2.set(2, iZzb4 - 1);
                gregorianCalendar2.set(5, iZzb5);
                gregorianCalendar2.set(11, i);
                gregorianCalendar2.set(12, i2);
                gregorianCalendar2.set(13, iZzb2);
                gregorianCalendar2.set(14, iZzb);
                parsePosition.setIndex(length);
                return gregorianCalendar2.getTime();
            }
            i = 0;
            i2 = 0;
            iZzb = 0;
            iZzb2 = 0;
            if (str.length() > i5) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            cCharAt = str.charAt(i5);
            if (cCharAt == 'Z') {
                timeZone = zza;
                length = i5 + 1;
            } else {
                if (cCharAt != '+') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                }
                strSubstring = str.substring(i5);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length = i5 + strSubstring.length();
                if (strSubstring.equals("+0000")) {
                    timeZone = zza;
                } else {
                    timeZone = zza;
                }
            }
            GregorianCalendar gregorianCalendar3 = new GregorianCalendar(timeZone);
            gregorianCalendar3.setLenient(false);
            gregorianCalendar3.set(1, iZzb3);
            gregorianCalendar3.set(2, iZzb4 - 1);
            gregorianCalendar3.set(5, iZzb5);
            gregorianCalendar3.set(11, i);
            gregorianCalendar3.set(12, i2);
            gregorianCalendar3.set(13, iZzb2);
            gregorianCalendar3.set(14, iZzb);
            parsePosition.setIndex(length);
            return gregorianCalendar3.getTime();
        } catch (IllegalArgumentException e) {
            e = e;
            if (str == null) {
                strP = null;
            } else {
                strP = cd2.p("\"", str, "\"");
            }
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = cd2.p("(", e.getClass().getName(), ")");
            }
            ParseException parseException = new ParseException(sc0.g("Failed to parse date [", strP, "]: ", message), parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
            if (str == null) {
                strP = null;
            } else {
                strP = cd2.p("\"", str, "\"");
            }
            message = e.getMessage();
            if (message != null) {
                message = cd2.p("(", e.getClass().getName(), ")");
            } else {
                message = cd2.p("(", e.getClass().getName(), ")");
            }
            ParseException parseException2 = new ParseException(sc0.g("Failed to parse date [", strP, "]: ", message), parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        }
    }

    private static int zzb(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: ".concat(String.valueOf(str.substring(i, i2))));
            }
            i3 = -iDigit;
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int i5 = i4 + 1;
            int iDigit2 = Character.digit(str.charAt(i4), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: ".concat(String.valueOf(str.substring(i, i2))));
            }
            i3 = (i3 * 10) - iDigit2;
            i4 = i5;
        }
        return -i3;
    }

    private static boolean zzc(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }
}
