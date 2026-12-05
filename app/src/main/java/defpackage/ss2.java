package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ss2 extends g2 {
    public static final int[] A0;
    public static final Parcelable.Creator<ss2> CREATOR;
    public static final ur5 z0;
    public final ArrayList R;
    public final int[] S;
    public final long T;
    public final String U;
    public final int V;
    public final int W;
    public final int X;
    public final int Y;
    public final int Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public final int o0;
    public final int p0;
    public final int q0;
    public final int r0;
    public final int s0;
    public final int t0;
    public final int u0;
    public final int v0;
    public final gn5 w0;
    public final boolean x0;
    public final boolean y0;

    static {
        sq5 sq5Var = yq5.U;
        Object[] objArr = {MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_STOP_CASTING};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                throw new NullPointerException(cd2.l(i, "at index "));
            }
        }
        z0 = yq5.j(2, objArr);
        A0 = new int[]{0, 1};
        CREATOR = new w95(3);
    }

    public ss2(List list, int[] iArr, long j, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, IBinder iBinder, boolean z, boolean z2) {
        gn5 gn5Var;
        this.R = new ArrayList(list);
        this.S = Arrays.copyOf(iArr, iArr.length);
        this.T = j;
        this.U = str;
        this.V = i;
        this.W = i2;
        this.X = i3;
        this.Y = i4;
        this.Z = i5;
        this.a0 = i6;
        this.b0 = i7;
        this.c0 = i8;
        this.d0 = i9;
        this.e0 = i10;
        this.f0 = i11;
        this.g0 = i12;
        this.h0 = i13;
        this.i0 = i14;
        this.j0 = i15;
        this.k0 = i16;
        this.l0 = i17;
        this.m0 = i18;
        this.n0 = i19;
        this.o0 = i20;
        this.p0 = i21;
        this.q0 = i22;
        this.r0 = i23;
        this.s0 = i24;
        this.t0 = i25;
        this.u0 = i26;
        this.v0 = i27;
        this.x0 = z;
        this.y0 = z2;
        if (iBinder == null) {
            gn5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            gn5Var = iInterfaceQueryLocalInterface instanceof gn5 ? (gn5) iInterfaceQueryLocalInterface : new gn5(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider", 2);
        }
        this.w0 = gn5Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.m(parcel, 2, this.R);
        int[] iArr = this.S;
        a66.i(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        a66.r(parcel, 4, 8);
        parcel.writeLong(this.T);
        a66.l(parcel, 5, this.U);
        a66.r(parcel, 6, 4);
        parcel.writeInt(this.V);
        a66.r(parcel, 7, 4);
        parcel.writeInt(this.W);
        a66.r(parcel, 8, 4);
        parcel.writeInt(this.X);
        a66.r(parcel, 9, 4);
        parcel.writeInt(this.Y);
        a66.r(parcel, 10, 4);
        parcel.writeInt(this.Z);
        a66.r(parcel, 11, 4);
        parcel.writeInt(this.a0);
        a66.r(parcel, 12, 4);
        parcel.writeInt(this.b0);
        a66.r(parcel, 13, 4);
        parcel.writeInt(this.c0);
        a66.r(parcel, 14, 4);
        parcel.writeInt(this.d0);
        a66.r(parcel, 15, 4);
        parcel.writeInt(this.e0);
        a66.r(parcel, 16, 4);
        parcel.writeInt(this.f0);
        a66.r(parcel, 17, 4);
        parcel.writeInt(this.g0);
        a66.r(parcel, 18, 4);
        parcel.writeInt(this.h0);
        a66.r(parcel, 19, 4);
        parcel.writeInt(this.i0);
        a66.r(parcel, 20, 4);
        parcel.writeInt(this.j0);
        a66.r(parcel, 21, 4);
        parcel.writeInt(this.k0);
        a66.r(parcel, 22, 4);
        parcel.writeInt(this.l0);
        a66.r(parcel, 23, 4);
        parcel.writeInt(this.m0);
        a66.r(parcel, 24, 4);
        parcel.writeInt(this.n0);
        a66.r(parcel, 25, 4);
        parcel.writeInt(this.o0);
        a66.r(parcel, 26, 4);
        parcel.writeInt(this.p0);
        a66.r(parcel, 27, 4);
        parcel.writeInt(this.q0);
        a66.r(parcel, 28, 4);
        parcel.writeInt(this.r0);
        a66.r(parcel, 29, 4);
        parcel.writeInt(this.s0);
        a66.r(parcel, 30, 4);
        parcel.writeInt(this.t0);
        a66.r(parcel, 31, 4);
        parcel.writeInt(this.u0);
        a66.r(parcel, 32, 4);
        parcel.writeInt(this.v0);
        gn5 gn5Var = this.w0;
        a66.h(parcel, 33, gn5Var == null ? null : gn5Var.f);
        a66.r(parcel, 34, 4);
        parcel.writeInt(this.x0 ? 1 : 0);
        a66.r(parcel, 35, 4);
        parcel.writeInt(this.y0 ? 1 : 0);
        a66.q(iP, parcel);
    }
}
