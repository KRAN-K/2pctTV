package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sy3 extends py3 {
    public static final Parcelable.Creator<sy3> CREATOR = new jm3(4);
    public final long R;
    public final boolean S;
    public final boolean T;
    public final boolean U;
    public final boolean V;
    public final long W;
    public final long X;
    public final List Y;
    public final boolean Z;
    public final long a0;
    public final int b0;
    public final int c0;
    public final int d0;

    public sy3(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List list, boolean z5, long j4, int i, int i2, int i3) {
        this.R = j;
        this.S = z;
        this.T = z2;
        this.U = z3;
        this.V = z4;
        this.W = j2;
        this.X = j3;
        this.Y = Collections.unmodifiableList(list);
        this.Z = z5;
        this.a0 = j4;
        this.b0 = i;
        this.c0 = i2;
        this.d0 = i3;
    }

    @Override // defpackage.py3
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.W);
        sb.append(", programSplicePlaybackPositionUs= ");
        return cd2.t(sb, this.X, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.R);
        parcel.writeByte(this.S ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.T ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.U ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.V ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.W);
        parcel.writeLong(this.X);
        List list = this.Y;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            ry3 ry3Var = (ry3) list.get(i2);
            parcel.writeInt(ry3Var.a);
            parcel.writeLong(ry3Var.b);
            parcel.writeLong(ry3Var.c);
        }
        parcel.writeByte(this.Z ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.a0);
        parcel.writeInt(this.b0);
        parcel.writeInt(this.c0);
        parcel.writeInt(this.d0);
    }

    public sy3(Parcel parcel) {
        this.R = parcel.readLong();
        this.S = parcel.readByte() == 1;
        this.T = parcel.readByte() == 1;
        this.U = parcel.readByte() == 1;
        this.V = parcel.readByte() == 1;
        this.W = parcel.readLong();
        this.X = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new ry3(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.Y = Collections.unmodifiableList(arrayList);
        this.Z = parcel.readByte() == 1;
        this.a0 = parcel.readLong();
        this.b0 = parcel.readInt();
        this.c0 = parcel.readInt();
        this.d0 = parcel.readInt();
    }
}
