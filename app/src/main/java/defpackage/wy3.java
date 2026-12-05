package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wy3 extends py3 {
    public static final Parcelable.Creator<wy3> CREATOR = new jm3(6);
    public final List R;

    public wy3(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new vy3(parcel));
        }
        this.R = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.R;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            vy3 vy3Var = (vy3) list.get(i2);
            parcel.writeLong(vy3Var.a);
            parcel.writeByte(vy3Var.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(vy3Var.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(vy3Var.d ? (byte) 1 : (byte) 0);
            List list2 = vy3Var.f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                uy3 uy3Var = (uy3) list2.get(i3);
                parcel.writeInt(uy3Var.a);
                parcel.writeLong(uy3Var.b);
            }
            parcel.writeLong(vy3Var.e);
            parcel.writeByte(vy3Var.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(vy3Var.h);
            parcel.writeInt(vy3Var.i);
            parcel.writeInt(vy3Var.j);
            parcel.writeInt(vy3Var.k);
        }
    }

    public wy3(ArrayList arrayList) {
        this.R = Collections.unmodifiableList(arrayList);
    }
}
