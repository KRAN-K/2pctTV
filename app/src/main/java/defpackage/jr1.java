package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jr1 implements yk2 {
    public static final Parcelable.Creator<jr1> CREATOR = new i4(25);
    public final int R;
    public final String S;
    public final String T;
    public final String U;
    public final boolean V;
    public final int W;

    public jr1(int i, int i2, String str, String str2, String str3, boolean z) {
        r26.c(i2 == -1 || i2 > 0);
        this.R = i;
        this.S = str;
        this.T = str2;
        this.U = str3;
        this.V = z;
        this.W = i2;
    }

    public static jr1 d(Map map) {
        boolean z;
        int i;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i2;
        List list = (List) map.get("icy-br");
        boolean z2 = true;
        int i3 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i2 = Integer.parseInt(str4) * 1000;
                if (i2 > 0) {
                    z = true;
                } else {
                    try {
                        qi5.g("Invalid bitrate: " + str4);
                        z = false;
                        i2 = -1;
                    } catch (NumberFormatException unused) {
                        sc0.q("Invalid bitrate header: ", str4);
                        z = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i2 = -1;
            }
            i = i2;
        } else {
            z = false;
            i = -1;
        }
        List list2 = (List) map.get("icy-genre");
        if (list2 != null) {
            str = (String) list2.get(0);
            z = true;
        } else {
            str = null;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str2 = (String) list3.get(0);
            z = true;
        } else {
            str2 = null;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str3 = (String) list4.get(0);
            z = true;
        } else {
            str3 = null;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i4 = Integer.parseInt(str5);
                if (i4 > 0) {
                    i3 = i4;
                } else {
                    try {
                        qi5.g("Invalid metadata interval: " + str5);
                        z2 = z;
                    } catch (NumberFormatException unused3) {
                        i3 = i4;
                        sc0.q("Invalid metadata interval: ", str5);
                    }
                }
                z = z2;
            } catch (NumberFormatException unused4) {
            }
        }
        int i5 = i3;
        if (z) {
            return new jr1(i, i5, str, str2, str3, zEquals);
        }
        return null;
    }

    @Override // defpackage.yk2
    public final void b(zc2 zc2Var) {
        String str = this.T;
        if (str != null) {
            zc2Var.F = str;
        }
        String str2 = this.S;
        if (str2 != null) {
            zc2Var.D = str2;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jr1.class == obj.getClass()) {
            jr1 jr1Var = (jr1) obj;
            if (this.R == jr1Var.R && lw4.a(this.S, jr1Var.S) && lw4.a(this.T, jr1Var.T) && lw4.a(this.U, jr1Var.U) && this.V == jr1Var.V && this.W == jr1Var.W) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (527 + this.R) * 31;
        String str = this.S;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.T;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.U;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.V ? 1 : 0)) * 31) + this.W;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.T + "\", genre=\"" + this.S + "\", bitrate=" + this.R + ", metadataInterval=" + this.W;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeString(this.S);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        int i2 = lw4.a;
        parcel.writeInt(this.V ? 1 : 0);
        parcel.writeInt(this.W);
    }

    public jr1(Parcel parcel) {
        this.R = parcel.readInt();
        this.S = parcel.readString();
        this.T = parcel.readString();
        this.U = parcel.readString();
        int i = lw4.a;
        this.V = parcel.readInt() != 0;
        this.W = parcel.readInt();
    }
}
