package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.mx4;
import defpackage.nx4;
import defpackage.ox4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(mx4 mx4Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        ox4 ox4VarH = remoteActionCompat.a;
        boolean z = true;
        if (mx4Var.e(1)) {
            ox4VarH = mx4Var.h();
        }
        remoteActionCompat.a = (IconCompat) ox4VarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (mx4Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((nx4) mx4Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (mx4Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((nx4) mx4Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) mx4Var.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (mx4Var.e(5)) {
            z2 = ((nx4) mx4Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!mx4Var.e(6)) {
            z = z3;
        } else if (((nx4) mx4Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, mx4 mx4Var) {
        mx4Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        mx4Var.i(1);
        mx4Var.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        mx4Var.i(2);
        Parcel parcel = ((nx4) mx4Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        mx4Var.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        mx4Var.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        mx4Var.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        mx4Var.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
