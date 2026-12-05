package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zk2 implements Parcelable {
    public static final Parcelable.Creator<zk2> CREATOR = new v92(12);
    public final yk2[] R;
    public final long S;

    public zk2(yk2... yk2VarArr) {
        this(-9223372036854775807L, yk2VarArr);
    }

    public final zk2 d(yk2... yk2VarArr) {
        if (yk2VarArr.length == 0) {
            return this;
        }
        int i = lw4.a;
        yk2[] yk2VarArr2 = this.R;
        Object[] objArrCopyOf = Arrays.copyOf(yk2VarArr2, yk2VarArr2.length + yk2VarArr.length);
        System.arraycopy(yk2VarArr, 0, objArrCopyOf, yk2VarArr2.length, yk2VarArr.length);
        return new zk2(this.S, (yk2[]) objArrCopyOf);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final zk2 e(zk2 zk2Var) {
        return zk2Var == null ? this : d(zk2Var.R);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zk2.class == obj.getClass()) {
            zk2 zk2Var = (zk2) obj;
            if (Arrays.equals(this.R, zk2Var.R) && this.S == zk2Var.S) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kj5.a(this.S) + (Arrays.hashCode(this.R) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.R));
        long j = this.S;
        if (j == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        yk2[] yk2VarArr = this.R;
        parcel.writeInt(yk2VarArr.length);
        for (yk2 yk2Var : yk2VarArr) {
            parcel.writeParcelable(yk2Var, 0);
        }
        parcel.writeLong(this.S);
    }

    public zk2(long j, yk2... yk2VarArr) {
        this.S = j;
        this.R = yk2VarArr;
    }

    public zk2(List list) {
        this((yk2[]) list.toArray(new yk2[0]));
    }

    public zk2(Parcel parcel) {
        this.R = new yk2[parcel.readInt()];
        int i = 0;
        while (true) {
            yk2[] yk2VarArr = this.R;
            if (i < yk2VarArr.length) {
                yk2VarArr[i] = (yk2) parcel.readParcelable(yk2.class.getClassLoader());
                i++;
            } else {
                this.S = parcel.readLong();
                return;
            }
        }
    }
}
