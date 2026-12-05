package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class be1 implements Parcelable {
    public static final Parcelable.Creator<be1> CREATOR = new i4(20);
    public final String R;
    public final String S;
    public final boolean T;
    public final int U;
    public final int V;
    public final String W;
    public final boolean X;
    public final boolean Y;
    public final boolean Z;
    public final Bundle a0;
    public final boolean b0;
    public final int c0;
    public Bundle d0;

    public be1(ed1 ed1Var) {
        this.R = ed1Var.getClass().getName();
        this.S = ed1Var.V;
        this.T = ed1Var.d0;
        this.U = ed1Var.m0;
        this.V = ed1Var.n0;
        this.W = ed1Var.o0;
        this.X = ed1Var.r0;
        this.Y = ed1Var.c0;
        this.Z = ed1Var.q0;
        this.a0 = ed1Var.W;
        this.b0 = ed1Var.p0;
        this.c0 = ed1Var.C0.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.R);
        sb.append(" (");
        sb.append(this.S);
        sb.append(")}:");
        if (this.T) {
            sb.append(" fromLayout");
        }
        int i = this.V;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.W;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.X) {
            sb.append(" retainInstance");
        }
        if (this.Y) {
            sb.append(" removing");
        }
        if (this.Z) {
            sb.append(" detached");
        }
        if (this.b0) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        parcel.writeInt(this.T ? 1 : 0);
        parcel.writeInt(this.U);
        parcel.writeInt(this.V);
        parcel.writeString(this.W);
        parcel.writeInt(this.X ? 1 : 0);
        parcel.writeInt(this.Y ? 1 : 0);
        parcel.writeInt(this.Z ? 1 : 0);
        parcel.writeBundle(this.a0);
        parcel.writeInt(this.b0 ? 1 : 0);
        parcel.writeBundle(this.d0);
        parcel.writeInt(this.c0);
    }

    public be1(Parcel parcel) {
        this.R = parcel.readString();
        this.S = parcel.readString();
        this.T = parcel.readInt() != 0;
        this.U = parcel.readInt();
        this.V = parcel.readInt();
        this.W = parcel.readString();
        this.X = parcel.readInt() != 0;
        this.Y = parcel.readInt() != 0;
        this.Z = parcel.readInt() != 0;
        this.a0 = parcel.readBundle();
        this.b0 = parcel.readInt() != 0;
        this.d0 = parcel.readBundle();
        this.c0 = parcel.readInt();
    }
}
