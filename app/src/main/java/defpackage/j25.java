package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class j25 implements yk2 {
    public static final Parcelable.Creator<j25> CREATOR = new jm3(15);
    public final String R;
    public final String S;

    public j25(String str, String str2) {
        this.R = p26.c(str);
        this.S = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.yk2
    public final void b(zc2 zc2Var) {
        String str = this.R;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 62359119:
                if (str.equals("ALBUM")) {
                    b = 0;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b = 1;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b = 2;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b = 3;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b = 4;
                }
                break;
        }
        String str2 = this.S;
        switch (b) {
            case 0:
                zc2Var.c = str2;
                break;
            case 1:
                zc2Var.a = str2;
                break;
            case 2:
                zc2Var.g = str2;
                break;
            case 3:
                zc2Var.d = str2;
                break;
            case 4:
                zc2Var.b = str2;
                break;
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
        if (obj != null && getClass() == obj.getClass()) {
            j25 j25Var = (j25) obj;
            if (this.R.equals(j25Var.R) && this.S.equals(j25Var.S)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.S.hashCode() + sc0.c(527, 31, this.R);
    }

    public final String toString() {
        return "VC: " + this.R + "=" + this.S;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeString(this.S);
    }

    public j25(Parcel parcel) {
        String string = parcel.readString();
        int i = lw4.a;
        this.R = string;
        this.S = parcel.readString();
    }
}
