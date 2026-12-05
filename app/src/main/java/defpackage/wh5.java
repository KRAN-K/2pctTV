package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wh5 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ii5 S;
    public final /* synthetic */ int T;

    public /* synthetic */ wh5(ii5 ii5Var, int i, int i2) {
        this.R = i2;
        this.S = ii5Var;
        this.T = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ii5 ii5Var = this.S;
                mi5 mi5Var = ii5Var.f;
                mi5Var.n = -1;
                mi5Var.o = -1;
                mi5Var.j = null;
                mi5Var.k = null;
                mi5Var.l = 0.0d;
                mi5Var.h();
                mi5Var.m = false;
                mi5Var.p = null;
                mi5 mi5Var2 = ii5Var.f;
                mi5Var2.v = 1;
                int i = this.T;
                synchronized (mi5Var2.u) {
                    try {
                        Iterator it = ii5Var.f.u.iterator();
                        while (it.hasNext()) {
                            me5 me5Var = ((fa5) it.next()).a.e;
                            if (me5Var != null) {
                                try {
                                    yg0 yg0Var = new yg0(i);
                                    ge5 ge5Var = (ge5) me5Var;
                                    Parcel parcelA0 = ge5Var.A0();
                                    bj5.c(parcelA0, yg0Var);
                                    ge5Var.C0(3, parcelA0);
                                } catch (RemoteException unused) {
                                    y50.m.b("Unable to call %s on %s.", "onDisconnected", me5.class.getSimpleName());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                ii5Var.f.e();
                mi5 mi5Var3 = ii5Var.f;
                y42 y42Var = mi5Var3.registerListener(mi5Var3.a, "castDeviceControllerListenerKey").b;
                k26.i(y42Var, "Key must not be null");
                mi5Var3.doUnregisterEventListener(y42Var, 8415);
                return;
            case 1:
                ii5 ii5Var2 = this.S;
                int i2 = this.T;
                if (i2 == 0) {
                    mi5 mi5Var4 = ii5Var2.f;
                    mi5Var4.v = 2;
                    mi5Var4.c = true;
                    mi5Var4.d = true;
                    synchronized (mi5Var4.u) {
                        try {
                            Iterator it2 = ii5Var2.f.u.iterator();
                            while (it2.hasNext()) {
                                ((fa5) it2.next()).a();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                }
                mi5 mi5Var5 = ii5Var2.f;
                mi5Var5.v = 1;
                synchronized (mi5Var5.u) {
                    try {
                        Iterator it3 = ii5Var2.f.u.iterator();
                        while (it3.hasNext()) {
                            me5 me5Var2 = ((fa5) it3.next()).a.e;
                            if (me5Var2 != null) {
                                try {
                                    yg0 yg0Var2 = new yg0(i2);
                                    ge5 ge5Var2 = (ge5) me5Var2;
                                    Parcel parcelA1 = ge5Var2.A0();
                                    bj5.c(parcelA1, yg0Var2);
                                    ge5Var2.C0(3, parcelA1);
                                } catch (RemoteException unused2) {
                                    y50.m.b("Unable to call %s on %s.", "onConnectionFailed", me5.class.getSimpleName());
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                ii5Var2.f.e();
                return;
            case 2:
                this.S.f.t.b(this.T);
                return;
            default:
                ii5 ii5Var3 = this.S;
                mi5 mi5Var6 = ii5Var3.f;
                mi5Var6.v = 3;
                int i3 = this.T;
                synchronized (mi5Var6.u) {
                    try {
                        Iterator it4 = ii5Var3.f.u.iterator();
                        while (it4.hasNext()) {
                            me5 me5Var3 = ((fa5) it4.next()).a.e;
                            if (me5Var3 != null) {
                                try {
                                    ge5 ge5Var3 = (ge5) me5Var3;
                                    Parcel parcelA2 = ge5Var3.A0();
                                    parcelA2.writeInt(i3);
                                    ge5Var3.C0(2, parcelA2);
                                } catch (RemoteException unused3) {
                                    y50.m.b("Unable to call %s on %s.", "onConnectionSuspended", me5.class.getSimpleName());
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
        }
    }
}
