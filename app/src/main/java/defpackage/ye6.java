package defpackage;

import android.app.Activity;
import android.content.Intent;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSettingsActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ye6 {
    public static ve6 a;

    public static boolean a(Activity activity) {
        xv1.f(activity, "activity");
        j93 j93Var = j93.a;
        if (!j93.h(activity)) {
            return true;
        }
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            Intent intent = new Intent(activity, (Class<?>) (k24.u(activity.getClass().getName(), "org.clipbox.player.tv.", false) ? TvSettingsActivity.class : SettingsActivity.class));
            j9 j9Var = new j9(activity);
            j9Var.l(R.string.settings_wifi_only);
            j9Var.c(R.string.wifi_only_blocked);
            k9 k9VarM = j9Var.setPositiveButton(R.string.nav_settings, new j60(activity, intent, 17)).setNegativeButton(R.string.dismiss, null).a(true).m();
            int i = gv0.a;
            gv0.g(k9VarM);
            gv0.o(k9VarM);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac A[LOOP:1: B:54:0x00a0->B:57:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 A[EDGE_INSN: B:79:0x00b2->B:58:0x00b2 BREAK  A[LOOP:1: B:54:0x00a0->B:57:0x00ac], SYNTHETIC] */
    public static final InetAddress b(int i, int i2, String str) {
        int i3;
        int i4;
        int iQ;
        byte[] bArr = new byte[16];
        int i5 = i;
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        while (i5 < i2) {
            if (i6 == 16) {
                return null;
            }
            int i9 = i5 + 2;
            if (i9 <= i2 && k24.t(str, i5, "::", false)) {
                if (i7 != -1) {
                    return null;
                }
                i6 += 2;
                i7 = i6;
                if (i9 == i2) {
                    break;
                }
                i8 = i9;
                i3 = 0;
                i5 = i8;
                while (i5 < i2) {
                    iQ = kw4.q(str.charAt(i5));
                    if (iQ != -1) {
                        break;
                        break;
                    }
                    i3 = (i3 << 4) + iQ;
                    i5++;
                }
                i4 = i5 - i8;
                return i4 == 0 ? null : null;
            }
            if (i6 != 0) {
                if (!k24.t(str, i5, ":", false)) {
                    if (!k24.t(str, i5, ".", false)) {
                        return null;
                    }
                    int i10 = i6 - 2;
                    int i11 = i10;
                    while (i8 < i2) {
                        if (i11 == 16) {
                            return null;
                        }
                        if (i11 != i10) {
                            if (str.charAt(i8) != '.') {
                                return null;
                            }
                            i8++;
                        }
                        int i12 = 0;
                        int i13 = i8;
                        while (i13 < i2) {
                            char cCharAt = str.charAt(i13);
                            if (xv1.g(cCharAt, 48) < 0 || xv1.g(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i12 == 0 && i8 != i13) || (i12 = ((i12 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i13++;
                        }
                        if (i13 - i8 == 0) {
                            return null;
                        }
                        bArr[i11] = (byte) i12;
                        i11++;
                        i8 = i13;
                    }
                    if (i11 != i6 + 2) {
                        return null;
                    }
                    i6 += 2;
                    break;
                }
                i5++;
            }
            i8 = i5;
            i3 = 0;
            i5 = i8;
            while (i5 < i2) {
                iQ = kw4.q(str.charAt(i5));
                if (iQ != -1) {
                    break;
                }
                i3 = (i3 << 4) + iQ;
                i5++;
            }
            i4 = i5 - i8;
            if (i4 == 0 && i4 <= 4) {
                int i14 = i6 + 1;
                bArr[i6] = (byte) (255 & (i3 >>> 8));
                i6 += 2;
                bArr[i14] = (byte) (i3 & 255);
            }
        }
        if (i6 != 16) {
            if (i7 == -1) {
                return null;
            }
            int i15 = i6 - i7;
            System.arraycopy(bArr, i7, bArr, 16 - i15, i15);
            Arrays.fill(bArr, i7, (16 - i6) + i7, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static final String c(String str) {
        xv1.f(str, "<this>");
        int i = 0;
        int i2 = -1;
        if (!c24.w(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                xv1.e(ascii, "toASCII(host)");
                Locale locale = Locale.US;
                xv1.e(locale, "US");
                String lowerCase = ascii.toLowerCase(locale);
                xv1.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = lowerCase.charAt(i3);
                    if (xv1.g(cCharAt, 31) <= 0 || xv1.g(cCharAt, 127) >= 0 || c24.G(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressB = (k24.u(str, "[", false) && k24.m(str, "]", false)) ? b(1, str.length() - 1, str) : b(0, str.length(), str);
        if (inetAddressB == null) {
            return null;
        }
        byte[] address = inetAddressB.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressB.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        hx hxVar = new hx();
        while (i < address.length) {
            if (i == i2) {
                hxVar.Y(58);
                i += i5;
                if (i == 16) {
                    hxVar.Y(58);
                }
            } else {
                if (i > 0) {
                    hxVar.Y(58);
                }
                byte b = address[i];
                byte[] bArr = kw4.a;
                hxVar.a0(((b & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return hxVar.L();
    }

    public static synchronized he6 d() {
        he6 he6Var;
        byte b = (byte) (((byte) 1) | 2);
        if (b != 3) {
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" enableFirelog");
            }
            if ((b & 2) == 0) {
                sb.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        ld6 ld6Var = new ld6();
        synchronized (ye6.class) {
            try {
                if (a == null) {
                    a = new ve6();
                }
                he6Var = (he6) a.get(ld6Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return he6Var;
        return he6Var;
    }
}
