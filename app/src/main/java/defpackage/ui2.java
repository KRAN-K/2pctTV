package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ui2 implements fg2 {
    public final kq1 R;

    public ui2(kq1 kq1Var) {
        this.R = kq1Var;
    }

    @Override // defpackage.fg2
    public final void a(int i) {
        jq1 jq1Var = (jq1) this.R;
        jq1Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            jq1Var.e.transact(3011, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // defpackage.fg2
    public final void c(int i, e73 e73Var, oz2 oz2Var, boolean z, boolean z2, int i2) {
        r26.g(i2 != 0);
        ?? r2 = (z || !oz2Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !oz2Var.a(30);
        kq1 kq1Var = this.R;
        if (i2 < 2) {
            Bundle bundleF = e73Var.e(oz2Var, z, true).f(i2);
            jq1 jq1Var = (jq1) kq1Var;
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                parcelObtain.writeInt(i);
                parcelObtain.writeInt(1);
                bundleF.writeToParcel(parcelObtain, 0);
                parcelObtain.writeInt(r2);
                jq1Var.e.transact(3007, parcelObtain, null, 1);
                return;
            } finally {
                parcelObtain.recycle();
            }
        }
        Bundle bundleF2 = e73Var.e(oz2Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(d73.a, r2);
        bundle.putBoolean(d73.b, z3);
        jq1 jq1Var2 = (jq1) kq1Var;
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain2.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain2.writeInt(i);
            parcelObtain2.writeInt(1);
            bundleF2.writeToParcel(parcelObtain2, 0);
            parcelObtain2.writeInt(1);
            bundle.writeToParcel(parcelObtain2, 0);
            jq1Var2.e.transact(3013, parcelObtain2, null, 1);
        } finally {
            parcelObtain2.recycle();
        }
    }

    @Override // defpackage.fg2
    public final void d(int i, m22 m22Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(m22.d, m22Var.a);
        bundle.putLong(m22.e, m22Var.b);
        bundle.putBundle(m22.g, m22Var.c.a());
        bundle.putInt(m22.f, 4);
        jq1 jq1Var = (jq1) this.R;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            jq1Var.e.transact(3003, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.fg2
    public final void e() {
        ((jq1) this.R).z0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != ui2.class) {
            return false;
        }
        return lw4.a(((jq1) this.R).asBinder(), ((jq1) ((ui2) obj).R).asBinder());
    }

    @Override // defpackage.fg2
    public final void f(int i, oz2 oz2Var) {
        Bundle bundleB = oz2Var.b();
        jq1 jq1Var = (jq1) this.R;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(1);
            bundleB.writeToParcel(parcelObtain, 0);
            jq1Var.e.transact(3009, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.fg2
    public final void g(int i, tt3 tt3Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(tt3.e, tt3Var.a);
        bundle.putBundle(tt3.f, tt3Var.b);
        bundle.putLong(tt3.g, tt3Var.c);
        nt3 nt3Var = tt3Var.d;
        if (nt3Var != null) {
            bundle.putBundle(tt3.h, nt3Var.a());
        }
        jq1 jq1Var = (jq1) this.R;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            jq1Var.e.transact(3002, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.fg2
    public final void h(int i, qt3 qt3Var, boolean z, boolean z2, int i2) {
        Bundle bundleB = qt3Var.a(z, z2).b(i2);
        jq1 jq1Var = (jq1) this.R;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(1);
            bundleB.writeToParcel(parcelObtain, 0);
            jq1Var.e.transact(3008, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(((jq1) this.R).asBinder());
    }
}
