package defpackage;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class h22 {
    public static final /* synthetic */ int a = 0;

    static {
        int i = wt1.T;
        Object[] objArr = new Object[32];
        objArr[0] = "android.media.metadata.TITLE";
        objArr[1] = "android.media.metadata.ARTIST";
        objArr[2] = "android.media.metadata.DURATION";
        objArr[3] = "android.media.metadata.ALBUM";
        objArr[4] = "android.media.metadata.AUTHOR";
        objArr[5] = "android.media.metadata.WRITER";
        System.arraycopy(new String[]{"android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"}, 0, objArr, 6, 26);
        wt1.l(32, objArr);
    }

    public static long a(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                throw new IllegalArgumentException(cd2.l(i, "Unrecognized FolderType: "));
        }
    }

    public static ed2 b(bd2 bd2Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        b11 b11Var = new b11(14);
        b11Var.H("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = bd2Var.a;
        Bundle bundle = bd2Var.I;
        Integer num = bd2Var.p;
        Uri uri2 = bd2Var.m;
        if (charSequence != null) {
            b11Var.I(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = bd2Var.e;
        if (charSequence2 != null) {
            b11Var.I(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = bd2Var.f;
        if (charSequence3 != null) {
            b11Var.I(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = bd2Var.g;
        if (charSequence4 != null) {
            b11Var.I(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = bd2Var.b;
        if (charSequence5 != null) {
            b11Var.I(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = bd2Var.c;
        if (charSequence6 != null) {
            b11Var.I(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = bd2Var.d;
        if (charSequence7 != null) {
            b11Var.I(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = bd2Var.t;
        if (num2 != null) {
            b11Var.F(num2.intValue(), "android.media.metadata.YEAR");
        }
        if (uri != null) {
            b11Var.H("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            b11Var.H("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            b11Var.H("android.media.metadata.ALBUM_ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            b11Var.E("android.media.metadata.DISPLAY_ICON", bitmap);
            b11Var.E("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            b11Var.F(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = bd2Var.h) != null) {
            j = l.longValue();
        }
        if (j != -9223372036854775807L) {
            b11Var.F(j, "android.media.metadata.DURATION");
        }
        vf3 vf3VarD = d(bd2Var.i);
        if (vf3VarD != null) {
            b11Var.G("android.media.metadata.USER_RATING", vf3VarD);
        }
        vf3 vf3VarD2 = d(bd2Var.j);
        if (vf3VarD2 != null) {
            b11Var.G("android.media.metadata.RATING", vf3VarD2);
        }
        Integer num3 = bd2Var.H;
        if (num3 != null) {
            b11Var.F(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    b11Var.I((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    b11Var.F(((Number) obj).longValue(), str2);
                }
            }
        }
        return new ed2((Bundle) b11Var.S);
    }

    public static tf3 c(vf3 vf3Var) {
        if (vf3Var == null) {
            return null;
        }
        float f = vf3Var.S;
        int i = vf3Var.R;
        switch (i) {
            case 1:
                if (vf3Var.e()) {
                    return new vk1(i == 1 && f == 1.0f);
                }
                return new vk1();
            case 2:
                if (vf3Var.e()) {
                    return new fb4(i == 2 && f == 1.0f);
                }
                return new fb4();
            case 3:
                return vf3Var.e() ? new xz3(vf3Var.d(), 3) : new xz3(3);
            case 4:
                return vf3Var.e() ? new xz3(vf3Var.d(), 4) : new xz3(4);
            case 5:
                return vf3Var.e() ? new xz3(vf3Var.d(), 5) : new xz3(5);
            case 6:
                if (!vf3Var.e()) {
                    return new zx2();
                }
                if (i != 6 || !vf3Var.e()) {
                    f = -1.0f;
                }
                return new zx2(f);
            default:
                return null;
        }
    }

    public static vf3 d(tf3 tf3Var) {
        if (tf3Var != null) {
            int iF = f(tf3Var);
            if (!tf3Var.b()) {
                switch (iF) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new vf3(-1.0f, iF);
                    default:
                        return null;
                }
            }
            switch (iF) {
                case 1:
                    return new vf3(((vk1) tf3Var).c ? 1.0f : 0.0f, 1);
                case 2:
                    return new vf3(((fb4) tf3Var).c ? 1.0f : 0.0f, 2);
                case 3:
                case 4:
                case 5:
                    return vf3.g(((xz3) tf3Var).c, iF);
                case 6:
                    return vf3.f(((zx2) tf3Var).b);
            }
        }
        return null;
    }

    public static int e(ui uiVar) {
        int i = yi.a;
        int i2 = 0;
        qk5 wiVar = Build.VERSION.SDK_INT >= 26 ? new wi(7, (byte) 0) : new qk5(7, (byte) 0);
        AudioAttributes.Builder builder = (AudioAttributes.Builder) wiVar.S;
        builder.setContentType(uiVar.a);
        builder.setFlags(uiVar.b);
        wiVar.D(uiVar.c);
        vi viVarR = wiVar.r();
        AudioAttributes audioAttributes = viVarR.a;
        int i3 = viVarR.b;
        if (i3 == -1) {
            audioAttributes.getClass();
            int flags = audioAttributes.getFlags();
            int usage = audioAttributes.getUsage();
            int i4 = yi.a;
            if ((flags & 1) != 1) {
                if ((flags & 4) != 4) {
                    switch (usage) {
                        case 2:
                            break;
                        case 3:
                            i2 = 8;
                            break;
                        case 4:
                            i2 = 4;
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i2 = 5;
                            break;
                        case 6:
                            i2 = 2;
                            break;
                        case 11:
                            i2 = 10;
                            break;
                        case 12:
                        default:
                            i2 = 3;
                            break;
                        case 13:
                            i2 = 1;
                            break;
                    }
                } else {
                    i2 = 6;
                }
            } else {
                i2 = 7;
            }
        } else {
            i2 = i3;
        }
        if (i2 == Integer.MIN_VALUE) {
            return 3;
        }
        return i2;
    }

    public static int f(tf3 tf3Var) {
        if (tf3Var instanceof vk1) {
            return 1;
        }
        if (tf3Var instanceof fb4) {
            return 2;
        }
        if (!(tf3Var instanceof xz3)) {
            return tf3Var instanceof zx2 ? 6 : 0;
        }
        int i = ((xz3) tf3Var).b;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }
}
