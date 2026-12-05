package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mn implements Parcelable {
    public static final Parcelable.Creator<mn> CREATOR = new i4(5);
    public final int[] R;
    public final ArrayList S;
    public final int[] T;
    public final int[] U;
    public final int V;
    public final String W;
    public final int X;
    public final int Y;
    public final CharSequence Z;
    public final int a0;
    public final CharSequence b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final boolean e0;

    public mn(ln lnVar) {
        int size = lnVar.c.size();
        this.R = new int[size * 6];
        if (!lnVar.i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.S = new ArrayList(size);
        this.T = new int[size];
        this.U = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            fe1 fe1Var = (fe1) lnVar.c.get(i2);
            int i3 = i + 1;
            this.R[i] = fe1Var.a;
            ArrayList arrayList = this.S;
            ed1 ed1Var = fe1Var.b;
            arrayList.add(ed1Var != null ? ed1Var.V : null);
            int[] iArr = this.R;
            iArr[i3] = fe1Var.c ? 1 : 0;
            iArr[i + 2] = fe1Var.d;
            iArr[i + 3] = fe1Var.e;
            int i4 = i + 5;
            iArr[i + 4] = fe1Var.f;
            i += 6;
            iArr[i4] = fe1Var.g;
            this.T[i2] = fe1Var.h.ordinal();
            this.U[i2] = fe1Var.i.ordinal();
        }
        this.V = lnVar.h;
        this.W = lnVar.j;
        this.X = lnVar.t;
        this.Y = lnVar.k;
        this.Z = lnVar.l;
        this.a0 = lnVar.m;
        this.b0 = lnVar.n;
        this.c0 = lnVar.o;
        this.d0 = lnVar.p;
        this.e0 = lnVar.q;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.R);
        parcel.writeStringList(this.S);
        parcel.writeIntArray(this.T);
        parcel.writeIntArray(this.U);
        parcel.writeInt(this.V);
        parcel.writeString(this.W);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y);
        TextUtils.writeToParcel(this.Z, parcel, 0);
        parcel.writeInt(this.a0);
        TextUtils.writeToParcel(this.b0, parcel, 0);
        parcel.writeStringList(this.c0);
        parcel.writeStringList(this.d0);
        parcel.writeInt(this.e0 ? 1 : 0);
    }

    public mn(Parcel parcel) {
        this.R = parcel.createIntArray();
        this.S = parcel.createStringArrayList();
        this.T = parcel.createIntArray();
        this.U = parcel.createIntArray();
        this.V = parcel.readInt();
        this.W = parcel.readString();
        this.X = parcel.readInt();
        this.Y = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.Z = (CharSequence) creator.createFromParcel(parcel);
        this.a0 = parcel.readInt();
        this.b0 = (CharSequence) creator.createFromParcel(parcel);
        this.c0 = parcel.createStringArrayList();
        this.d0 = parcel.createStringArrayList();
        this.e0 = parcel.readInt() != 0;
    }
}
