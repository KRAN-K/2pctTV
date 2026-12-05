package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ut {
    public static final String b;
    public static final String c;
    public static final ut d;
    public static final ut e;
    public final boolean a;

    static {
        ka kaVar = w94.c;
        b = Character.toString((char) 8206);
        c = Character.toString((char) 8207);
        d = new ut(false);
        e = new ut(true);
    }

    public ut(boolean z) {
        ka kaVar = w94.a;
        this.a = z;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        tt ttVar = new tt(charSequence);
        ttVar.c = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = ttVar.c;
            if (i4 < ttVar.b && i == 0) {
                CharSequence charSequence2 = ttVar.a;
                char cCharAt = charSequence2.charAt(i4);
                ttVar.d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, ttVar.c);
                    ttVar.c = Character.charCount(iCodePointAt) + ttVar.c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    ttVar.c++;
                    char c2 = ttVar.d;
                    directionality = c2 < 1792 ? tt.e[c2] : Character.getDirectionality(c2);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
        }
        if (i != 0) {
            if (i2 == 0) {
                while (ttVar.c > 0) {
                    switch (ttVar.a()) {
                        case 14:
                        case 15:
                            if (i == i3) {
                                return -1;
                            }
                            i3--;
                            break;
                        case 16:
                        case 17:
                            if (i == i3) {
                                return 1;
                            }
                            i3--;
                            break;
                        case 18:
                            i3++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i2;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        tt ttVar = new tt(charSequence);
        ttVar.c = ttVar.b;
        int i = 0;
        while (true) {
            int i2 = i;
            while (ttVar.c > 0) {
                byte bA = ttVar.a();
                if (bA == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public static ut c() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? e : d;
    }

    public final SpannableStringBuilder d(CharSequence charSequence) {
        String str;
        ka kaVar = w94.c;
        if (charSequence == null) {
            return null;
        }
        boolean zH = kaVar.h(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zH2 = (zH ? w94.b : w94.a).h(charSequence, charSequence.length());
        String str2 = "";
        String str3 = c;
        String str4 = b;
        boolean z = this.a;
        if (z || !(zH2 || a(charSequence) == 1)) {
            str = (!z || (zH2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zH != z) {
            spannableStringBuilder.append(zH ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zH3 = (zH ? w94.b : w94.a).h(charSequence, charSequence.length());
        if (!z && (zH3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z && (!zH3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
