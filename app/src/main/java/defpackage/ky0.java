package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ky0 implements Parcelable {
    public static final Parcelable.Creator<ky0> CREATOR = new i4(16);
    public int R;
    public final UUID S;
    public final String T;
    public final String U;
    public final byte[] V;

    public ky0(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.S = uuid;
        this.T = str;
        str2.getClass();
        this.U = nl2.n(str2);
        this.V = bArr;
    }

    public final boolean d(UUID uuid) {
        UUID uuid2 = wy.a;
        UUID uuid3 = this.S;
        return uuid2.equals(uuid3) || uuid.equals(uuid3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ky0)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ky0 ky0Var = (ky0) obj;
        return lw4.a(this.T, ky0Var.T) && lw4.a(this.U, ky0Var.U) && lw4.a(this.S, ky0Var.S) && Arrays.equals(this.V, ky0Var.V);
    }

    public final int hashCode() {
        if (this.R == 0) {
            int iHashCode = this.S.hashCode() * 31;
            String str = this.T;
            this.R = Arrays.hashCode(this.V) + sc0.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.U);
        }
        return this.R;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        UUID uuid = this.S;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        parcel.writeByteArray(this.V);
    }

    public ky0(Parcel parcel) {
        this.S = new UUID(parcel.readLong(), parcel.readLong());
        this.T = parcel.readString();
        String string = parcel.readString();
        int i = lw4.a;
        this.U = string;
        this.V = parcel.createByteArray();
    }
}
