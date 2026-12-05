package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.a72;
import defpackage.ae5;
import defpackage.af5;
import defpackage.bj5;
import defpackage.ef5;
import defpackage.ft2;
import defpackage.jd5;
import defpackage.k26;
import defpackage.l50;
import defpackage.nm2;
import defpackage.ot3;
import defpackage.tf5;
import defpackage.ue5;
import defpackage.za5;
import defpackage.zq1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final a72 S = new a72("ReconnectionService", null);
    public ef5 R;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ef5 ef5Var = this.R;
        if (ef5Var != null) {
            try {
                af5 af5Var = (af5) ef5Var;
                Parcel parcelA0 = af5Var.A0();
                bj5.c(parcelA0, intent);
                Parcel parcelB0 = af5Var.B0(3, parcelA0);
                IBinder strongBinder = parcelB0.readStrongBinder();
                parcelB0.recycle();
                return strongBinder;
            } catch (RemoteException unused) {
                S.b("Unable to call %s on %s.", "onBind", ef5.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        zq1 zq1VarB0;
        zq1 zq1VarB1;
        l50 l50VarA = l50.a(this);
        l50VarA.getClass();
        k26.c();
        ot3 ot3Var = l50VarA.c;
        ot3Var.getClass();
        ef5 ef5VarH0 = null;
        try {
            tf5 tf5Var = ot3Var.a;
            Parcel parcelB0 = tf5Var.B0(7, tf5Var.A0());
            zq1VarB0 = ft2.B0(parcelB0.readStrongBinder());
            parcelB0.recycle();
        } catch (RemoteException unused) {
            ot3.c.b("Unable to call %s on %s.", "getWrappedThis", tf5.class.getSimpleName());
            zq1VarB0 = null;
        }
        k26.c();
        za5 za5Var = l50VarA.d;
        za5Var.getClass();
        try {
            ue5 ue5Var = za5Var.a;
            Parcel parcelB1 = ue5Var.B0(5, ue5Var.A0());
            zq1VarB1 = ft2.B0(parcelB1.readStrongBinder());
            parcelB1.recycle();
        } catch (RemoteException unused2) {
            za5.b.b("Unable to call %s on %s.", "getWrappedThis", ue5.class.getSimpleName());
            zq1VarB1 = null;
        }
        a72 a72Var = jd5.a;
        if (zq1VarB0 != null && zq1VarB1 != null) {
            try {
                ef5VarH0 = jd5.b(getApplicationContext()).H0(new ft2(this), zq1VarB0, zq1VarB1);
            } catch (RemoteException | nm2 unused3) {
                jd5.a.b("Unable to call %s on %s.", "newReconnectionServiceImpl", ae5.class.getSimpleName());
            }
        }
        this.R = ef5VarH0;
        if (ef5VarH0 != null) {
            try {
                af5 af5Var = (af5) ef5VarH0;
                af5Var.C0(1, af5Var.A0());
            } catch (RemoteException unused4) {
                S.b("Unable to call %s on %s.", "onCreate", ef5.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ef5 ef5Var = this.R;
        if (ef5Var != null) {
            try {
                af5 af5Var = (af5) ef5Var;
                af5Var.C0(4, af5Var.A0());
            } catch (RemoteException unused) {
                S.b("Unable to call %s on %s.", "onDestroy", ef5.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ef5 ef5Var = this.R;
        if (ef5Var != null) {
            try {
                af5 af5Var = (af5) ef5Var;
                Parcel parcelA0 = af5Var.A0();
                bj5.c(parcelA0, intent);
                parcelA0.writeInt(i);
                parcelA0.writeInt(i2);
                Parcel parcelB0 = af5Var.B0(2, parcelA0);
                int i3 = parcelB0.readInt();
                parcelB0.recycle();
                return i3;
            } catch (RemoteException unused) {
                S.b("Unable to call %s on %s.", "onStartCommand", ef5.class.getSimpleName());
            }
        }
        return 2;
    }
}
