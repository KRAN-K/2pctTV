package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class s55 {
    public static final int[] d = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] e = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public final /* synthetic */ int a = 0;
    public Window b;
    public final Object c;

    public s55(Window window, b11 b11Var) {
        this.b = window;
        this.c = b11Var;
    }

    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static void b(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static int c(j70 j70Var) throws nx2 {
        int i = j70Var.i(4);
        if (i == 15) {
            if (j70Var.b() >= 24) {
                return j70Var.i(24);
            }
            throw nx2.a(null, "AAC header insufficient data");
        }
        if (i < 13) {
            return d[i];
        }
        throw nx2.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static f d(j70 j70Var, boolean z) throws nx2 {
        int i = j70Var.i(5);
        if (i == 31) {
            i = j70Var.i(6) + 32;
        }
        int iC = c(j70Var);
        int i2 = j70Var.i(4);
        String strL = cd2.l(i, "mp4a.40.");
        if (i == 5 || i == 29) {
            iC = c(j70Var);
            int i3 = j70Var.i(5);
            if (i3 == 31) {
                i3 = j70Var.i(6) + 32;
            }
            i = i3;
            if (i == 22) {
                i2 = j70Var.i(4);
            }
        }
        if (z) {
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 6 && i != 7 && i != 17) {
                switch (i) {
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw nx2.c("Unsupported audio object type: " + i);
                }
            }
            if (j70Var.h()) {
                qi5.g("Unexpected frameLengthFlag = 1");
            }
            if (j70Var.h()) {
                j70Var.t(14);
            }
            boolean zH = j70Var.h();
            if (i2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (i == 6 || i == 20) {
                j70Var.t(3);
            }
            if (zH) {
                if (i == 22) {
                    j70Var.t(16);
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    j70Var.t(3);
                }
                j70Var.t(1);
            }
            switch (i) {
                case 17:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i4 = j70Var.i(2);
                    if (i4 == 2 || i4 == 3) {
                        throw nx2.c("Unsupported epConfig: " + i4);
                    }
                    break;
            }
        }
        int i5 = e[i2];
        if (i5 != -1) {
            return new f(iC, i5, strL);
        }
        throw nx2.a(null, null);
    }

    public static f e(byte[] bArr) {
        return d(new j70(bArr, bArr.length), false);
    }

    public void f(boolean z) {
        switch (this.a) {
            case 1:
                Window window = this.b;
                if (!z) {
                    if (window != null) {
                        View decorView = window.getDecorView();
                        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
                    }
                    ((WindowInsetsController) this.c).setSystemBarsAppearance(0, 16);
                } else {
                    if (window != null) {
                        View decorView2 = window.getDecorView();
                        decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
                    }
                    ((WindowInsetsController) this.c).setSystemBarsAppearance(16, 16);
                }
                break;
        }
    }

    public final void h(boolean z) {
        switch (this.a) {
            case 0:
                Window window = this.b;
                if (!z) {
                    j(8192);
                } else {
                    window.clearFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
                    window.addFlags(Integer.MIN_VALUE);
                    i(8192);
                }
                break;
            default:
                Window window2 = this.b;
                if (!z) {
                    if (window2 != null) {
                        View decorView = window2.getDecorView();
                        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
                    }
                    ((WindowInsetsController) this.c).setSystemBarsAppearance(0, 8);
                } else {
                    if (window2 != null) {
                        View decorView2 = window2.getDecorView();
                        decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
                    }
                    ((WindowInsetsController) this.c).setSystemBarsAppearance(8, 8);
                }
                break;
        }
    }

    public void i(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public void j(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public s55(WindowInsetsController windowInsetsController, b11 b11Var) {
        this.c = windowInsetsController;
    }

    public final void g(boolean z) {
    }
}
