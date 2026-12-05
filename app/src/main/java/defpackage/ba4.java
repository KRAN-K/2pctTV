package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ba4 extends or1 {
    public static final Parcelable.Creator<ba4> CREATOR = new jm3(11);
    public final String S;
    public final st1 T;

    public ba4(String str, String str2, dj3 dj3Var) {
        super(str);
        r26.c(!dj3Var.isEmpty());
        this.S = str2;
        st1 st1VarM = st1.m(dj3Var);
        this.T = st1VarM;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01b6  */
    @Override // defpackage.yk2
    public final void b(zc2 zc2Var) {
        byte b;
        byte b2;
        Long lValueOf;
        byte b3;
        String str = this.R;
        str.getClass();
        byte b4 = 10;
        switch (str) {
            case "TAL":
                b = 0;
                break;
            case "TCM":
                b = 1;
                break;
            case "TDA":
                b = 2;
                break;
            case "TP1":
                b = 3;
                break;
            case "TP2":
                b = 4;
                break;
            case "TP3":
                b = 5;
                break;
            case "TRK":
                b = 6;
                break;
            case "TT2":
                b = 7;
                break;
            case "TXT":
                b = 8;
                break;
            case "TYE":
                b = 9;
                break;
            case "TALB":
                b = 10;
                break;
            case "TCOM":
                b = 11;
                break;
            case "TCON":
                b = 12;
                break;
            case "TDAT":
                b = 13;
                break;
            case "TDRC":
                b = 14;
                break;
            case "TDRL":
                b = 15;
                break;
            case "TEXT":
                b = 16;
                break;
            case "TIT2":
                b = 17;
                break;
            case "TPE1":
                b = 18;
                break;
            case "TPE2":
                b = 19;
                break;
            case "TPE3":
                b = 20;
                break;
            case "TRCK":
                b = 21;
                break;
            case "TYER":
                b = 22;
                break;
            default:
                b = -1;
                break;
        }
        st1 st1Var = this.T;
        try {
            switch (b) {
                case 0:
                case 10:
                    zc2Var.c = (CharSequence) st1Var.get(0);
                    break;
                case 1:
                case 11:
                    zc2Var.z = (CharSequence) st1Var.get(0);
                    break;
                case 2:
                case 13:
                    String str2 = (String) st1Var.get(0);
                    int i = Integer.parseInt(str2.substring(2, 4));
                    int i2 = Integer.parseInt(str2.substring(0, 2));
                    zc2Var.t = Integer.valueOf(i);
                    zc2Var.u = Integer.valueOf(i2);
                    break;
                case 3:
                case 18:
                    zc2Var.b = (CharSequence) st1Var.get(0);
                    break;
                case 4:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    zc2Var.d = (CharSequence) st1Var.get(0);
                    break;
                case 5:
                case 20:
                    zc2Var.A = (CharSequence) st1Var.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = (String) st1Var.get(0);
                    int i3 = lw4.a;
                    String[] strArrSplit = str3.split("/", -1);
                    int i4 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    zc2Var.n = Integer.valueOf(i4);
                    zc2Var.o = numValueOf;
                    break;
                case 7:
                case 17:
                    zc2Var.a = (CharSequence) st1Var.get(0);
                    break;
                case 8:
                case 16:
                    zc2Var.y = (CharSequence) st1Var.get(0);
                    break;
                case 9:
                case 22:
                    zc2Var.s = Integer.valueOf(Integer.parseInt((String) st1Var.get(0)));
                    break;
                case 12:
                    String str4 = (String) st1Var.get(0);
                    str4.getClass();
                    if (str4.isEmpty()) {
                        lValueOf = null;
                    } else {
                        int i5 = str4.charAt(0) != '-' ? 0 : 1;
                        if (i5 == str4.length()) {
                            lValueOf = null;
                        } else {
                            int i6 = i5 + 1;
                            char cCharAt = str4.charAt(i5);
                            if (cCharAt < 128) {
                                b2 = i72.a[cCharAt];
                            } else {
                                byte[] bArr = i72.a;
                                b2 = -1;
                            }
                            if (b2 < 0 || b2 >= 10) {
                                lValueOf = null;
                            } else {
                                long j = -b2;
                                long j2 = 10;
                                long j3 = Long.MIN_VALUE / j2;
                                while (true) {
                                    if (i6 < str4.length()) {
                                        int i7 = i6 + 1;
                                        char cCharAt2 = str4.charAt(i6);
                                        if (cCharAt2 < 128) {
                                            b3 = i72.a[cCharAt2];
                                        } else {
                                            byte[] bArr2 = i72.a;
                                            b3 = -1;
                                        }
                                        if (b3 >= 0 && b3 < b4 && j >= j3) {
                                            long j4 = j * j2;
                                            long j5 = b3;
                                            if (j4 >= j5 - Long.MIN_VALUE) {
                                                j = j4 - j5;
                                                i6 = i7;
                                                b4 = 10;
                                            }
                                        }
                                    } else if (i5 != 0) {
                                        lValueOf = Long.valueOf(j);
                                    } else if (j != Long.MIN_VALUE) {
                                        lValueOf = Long.valueOf(-j);
                                    }
                                    lValueOf = null;
                                }
                            }
                        }
                    }
                    Integer numValueOf2 = (lValueOf == null || lValueOf.longValue() != ((long) lValueOf.intValue())) ? null : Integer.valueOf(lValueOf.intValue());
                    if (numValueOf2 != null) {
                        String strA = pr1.a(numValueOf2.intValue());
                        if (strA != null) {
                            zc2Var.D = strA;
                        }
                    } else {
                        zc2Var.D = (CharSequence) st1Var.get(0);
                    }
                    break;
                case 14:
                    ArrayList arrayListD = d((String) st1Var.get(0));
                    int size = arrayListD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                zc2Var.u = (Integer) arrayListD.get(2);
                            }
                        }
                        zc2Var.t = (Integer) arrayListD.get(1);
                    }
                    zc2Var.s = (Integer) arrayListD.get(0);
                    break;
                case 15:
                    ArrayList arrayListD2 = d((String) st1Var.get(0));
                    int size2 = arrayListD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                zc2Var.x = (Integer) arrayListD2.get(2);
                            }
                        }
                        zc2Var.w = (Integer) arrayListD2.get(1);
                    }
                    zc2Var.v = (Integer) arrayListD2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ba4.class == obj.getClass()) {
            ba4 ba4Var = (ba4) obj;
            if (lw4.a(this.R, ba4Var.R) && lw4.a(this.S, ba4Var.S) && this.T.equals(ba4Var.T)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = sc0.c(527, 31, this.R);
        String str = this.S;
        return this.T.hashCode() + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.or1
    public final String toString() {
        return this.R + ": description=" + this.S + ": values=" + this.T;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        parcel.writeStringArray((String[]) this.T.toArray(new String[0]));
    }
}
