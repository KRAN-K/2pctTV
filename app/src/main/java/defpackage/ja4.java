package defpackage;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ja4 extends g2 {
    public static final Parcelable.Creator<ja4> CREATOR = new nm5(1);
    public float R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public String Z;
    public int a0;
    public int b0;
    public String c0;
    public tw1 d0;

    public ja4(float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, String str, int i8, int i9, String str2) {
        this.R = f;
        this.S = i;
        this.T = i2;
        this.U = i3;
        this.V = i4;
        this.W = i5;
        this.X = i6;
        this.Y = i7;
        this.Z = str;
        this.a0 = i8;
        this.b0 = i9;
        this.c0 = str2;
        if (str2 == null) {
            this.d0 = null;
            return;
        }
        try {
            this.d0 = new tw1(this.c0);
        } catch (sw1 unused) {
            this.d0 = null;
            this.c0 = null;
        }
    }

    public static final int e(String str) {
        if (str != null && str.length() == 9 && str.charAt(0) == '#') {
            try {
                return Color.argb(Integer.parseInt(str.substring(7, 9), 16), Integer.parseInt(str.substring(1, 3), 16), Integer.parseInt(str.substring(3, 5), 16), Integer.parseInt(str.substring(5, 7), 16));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public static final String f(int i) {
        return String.format("#%02X%02X%02X%02X", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Integer.valueOf(Color.alpha(i)));
    }

    public final tw1 d() {
        tw1 tw1Var = new tw1();
        try {
            tw1Var.y(Double.valueOf(this.R), "fontScale");
            int i = this.S;
            if (i != 0) {
                tw1Var.y(f(i), "foregroundColor");
            }
            int i2 = this.T;
            if (i2 != 0) {
                tw1Var.y(f(i2), "backgroundColor");
            }
            int i3 = this.U;
            if (i3 == 0) {
                tw1Var.y("NONE", "edgeType");
            } else if (i3 == 1) {
                tw1Var.y("OUTLINE", "edgeType");
            } else if (i3 == 2) {
                tw1Var.y("DROP_SHADOW", "edgeType");
            } else if (i3 == 3) {
                tw1Var.y("RAISED", "edgeType");
            } else if (i3 == 4) {
                tw1Var.y("DEPRESSED", "edgeType");
            }
            int i4 = this.V;
            if (i4 != 0) {
                tw1Var.y(f(i4), "edgeColor");
            }
            int i5 = this.W;
            if (i5 == 0) {
                tw1Var.y("NONE", "windowType");
            } else if (i5 == 1) {
                tw1Var.y("NORMAL", "windowType");
            } else if (i5 == 2) {
                tw1Var.y("ROUNDED_CORNERS", "windowType");
            }
            int i6 = this.X;
            if (i6 != 0) {
                tw1Var.y(f(i6), "windowColor");
            }
            if (this.W == 2) {
                tw1Var.y(Integer.valueOf(this.Y), "windowRoundedCornerRadius");
            }
            String str = this.Z;
            if (str != null) {
                tw1Var.y(str, "fontFamily");
            }
            switch (this.a0) {
                case 0:
                    tw1Var.y("SANS_SERIF", "fontGenericFamily");
                    break;
                case 1:
                    tw1Var.y("MONOSPACED_SANS_SERIF", "fontGenericFamily");
                    break;
                case 2:
                    tw1Var.y("SERIF", "fontGenericFamily");
                    break;
                case 3:
                    tw1Var.y("MONOSPACED_SERIF", "fontGenericFamily");
                    break;
                case 4:
                    tw1Var.y("CASUAL", "fontGenericFamily");
                    break;
                case 5:
                    tw1Var.y("CURSIVE", "fontGenericFamily");
                    break;
                case 6:
                    tw1Var.y("SMALL_CAPITALS", "fontGenericFamily");
                    break;
            }
            int i7 = this.b0;
            if (i7 == 0) {
                tw1Var.y("NORMAL", "fontStyle");
            } else if (i7 == 1) {
                tw1Var.y("BOLD", "fontStyle");
            } else if (i7 == 2) {
                tw1Var.y("ITALIC", "fontStyle");
            } else if (i7 == 3) {
                tw1Var.y("BOLD_ITALIC", "fontStyle");
            }
            tw1 tw1Var2 = this.d0;
            if (tw1Var2 != null) {
                tw1Var.y(tw1Var2, "customData");
            }
        } catch (sw1 unused) {
        }
        return tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ja4)) {
            return false;
        }
        ja4 ja4Var = (ja4) obj;
        tw1 tw1Var = this.d0;
        boolean z = tw1Var == null;
        tw1 tw1Var2 = ja4Var.d0;
        if (z != (tw1Var2 == null)) {
            return false;
        }
        return (tw1Var == null || tw1Var2 == null || rz1.a(tw1Var, tw1Var2)) && this.R == ja4Var.R && this.S == ja4Var.S && this.T == ja4Var.T && this.U == ja4Var.U && this.V == ja4Var.V && this.W == ja4Var.W && this.X == ja4Var.X && this.Y == ja4Var.Y && z50.d(this.Z, ja4Var.Z) && this.a0 == ja4Var.a0 && this.b0 == ja4Var.b0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.R), Integer.valueOf(this.S), Integer.valueOf(this.T), Integer.valueOf(this.U), Integer.valueOf(this.V), Integer.valueOf(this.W), Integer.valueOf(this.X), Integer.valueOf(this.Y), this.Z, Integer.valueOf(this.a0), Integer.valueOf(this.b0), String.valueOf(this.d0)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        tw1 tw1Var = this.d0;
        this.c0 = tw1Var == null ? null : tw1Var.toString();
        int iP = a66.p(20293, parcel);
        float f = this.R;
        a66.r(parcel, 2, 4);
        parcel.writeFloat(f);
        int i2 = this.S;
        a66.r(parcel, 3, 4);
        parcel.writeInt(i2);
        int i3 = this.T;
        a66.r(parcel, 4, 4);
        parcel.writeInt(i3);
        int i4 = this.U;
        a66.r(parcel, 5, 4);
        parcel.writeInt(i4);
        int i5 = this.V;
        a66.r(parcel, 6, 4);
        parcel.writeInt(i5);
        int i6 = this.W;
        a66.r(parcel, 7, 4);
        parcel.writeInt(i6);
        int i7 = this.X;
        a66.r(parcel, 8, 4);
        parcel.writeInt(i7);
        int i8 = this.Y;
        a66.r(parcel, 9, 4);
        parcel.writeInt(i8);
        a66.l(parcel, 10, this.Z);
        int i9 = this.a0;
        a66.r(parcel, 11, 4);
        parcel.writeInt(i9);
        int i10 = this.b0;
        a66.r(parcel, 12, 4);
        parcel.writeInt(i10);
        a66.l(parcel, 13, this.c0);
        a66.q(iP, parcel);
    }

    public ja4() {
        this(1.0f, 0, 0, -1, 0, -1, 0, 0, null, -1, -1, null);
    }
}
