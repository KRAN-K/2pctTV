package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class mb5 extends h85 {
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mb5(String str, int i) {
        super(str, 1);
        this.f = i;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        int i2 = 0;
        switch (this.f) {
            case 0:
                if (i == 1) {
                    ft2 ft2Var = new ft2((sc5) this);
                    parcel2.writeNoException();
                    bj5.d(parcel2, ft2Var);
                    return true;
                }
                if (i == 2) {
                    sc5 sc5Var = (sc5) this;
                    sc5.i.d("onAppEnteredForeground", new Object[0]);
                    sc5Var.h = 1;
                    Iterator it = sc5Var.g.iterator();
                    while (it.hasNext()) {
                        ((vf5) it.next()).a.m();
                    }
                    parcel2.writeNoException();
                    return true;
                }
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                sc5 sc5Var2 = (sc5) this;
                sc5.i.d("onAppEnteredBackground", new Object[0]);
                sc5Var2.h = 2;
                Iterator it2 = sc5Var2.g.iterator();
                while (it2.hasNext()) {
                    yf5 yf5Var = ((vf5) it2.next()).a;
                    yf5.f.a("Stopping RouteDiscovery.", new Object[0]);
                    yf5Var.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        sp5 sp5Var = yf5Var.e;
                        if (((vf2) sp5Var.R) == null) {
                            sp5Var.R = vf2.d((Context) sp5Var.S);
                        }
                        vf2 vf2Var = (vf2) sp5Var.R;
                        if (vf2Var != null) {
                            vf2Var.i(yf5Var);
                        }
                    } else {
                        new ui3(Looper.getMainLooper(), 4).post(new kf5(yf5Var, i2));
                    }
                }
                parcel2.writeNoException();
                return true;
            default:
                ne5 ne5Var = null;
                Bundle bundle = null;
                switch (i) {
                    case 1:
                        Bundle bundle2 = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        IBinder strongBinder = parcel.readStrongBinder();
                        if (strongBinder != null) {
                            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                            ne5Var = iInterfaceQueryLocalInterface instanceof ne5 ? (ne5) iInterfaceQueryLocalInterface : new ne5(strongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", 2);
                        }
                        bj5.b(parcel);
                        zg5 zg5Var = (zg5) this;
                        jf2 jf2VarB = jf2.b(bundle2);
                        if (jf2VarB != null) {
                            HashMap map = zg5Var.i;
                            if (!map.containsKey(jf2VarB)) {
                                map.put(jf2VarB, new HashSet());
                            }
                            ((Set) map.get(jf2VarB)).add(new ff5(ne5Var));
                        }
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        Bundle bundle3 = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        int i3 = parcel.readInt();
                        bj5.b(parcel);
                        zg5 zg5Var2 = (zg5) this;
                        jf2 jf2VarB2 = jf2.b(bundle3);
                        if (jf2VarB2 != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                zg5Var2.C0(jf2VarB2, i3);
                            } else {
                                new ui3(Looper.getMainLooper(), 4).post(new af(zg5Var2, jf2VarB2, i3, 5));
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        Bundle bundle4 = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        bj5.b(parcel);
                        zg5 zg5Var3 = (zg5) this;
                        jf2 jf2VarB3 = jf2.b(bundle4);
                        if (jf2VarB3 != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                zg5Var3.D0(jf2VarB3);
                            } else {
                                new ui3(Looper.getMainLooper(), 4).post(new kg1(zg5Var3, jf2VarB3, 14));
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        Bundle bundle5 = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        int i4 = parcel.readInt();
                        bj5.b(parcel);
                        zg5 zg5Var4 = (zg5) this;
                        jf2 jf2VarB4 = jf2.b(bundle5);
                        if (jf2VarB4 != null) {
                            zg5Var4.g.getClass();
                            vf2.b();
                            qf2 qf2VarC = vf2.c();
                            ArrayList arrayList = qf2VarC.h;
                            if (!jf2VarB4.d()) {
                                if ((i4 & 2) == 0 && qf2VarC.o) {
                                    i2 = 1;
                                } else {
                                    bg2 bg2Var = qf2VarC.q;
                                    Object[] objArr = bg2Var != null && bg2Var.b && qf2VarC.f();
                                    int size = arrayList.size();
                                    for (int i5 = 0; i5 < size; i5++) {
                                        tf2 tf2Var = (tf2) arrayList.get(i5);
                                        if (((i4 & 1) == 0 || !tf2Var.d()) && ((!objArr == true || tf2Var.d() || tf2Var.c() == qf2VarC.f) && tf2Var.h(jf2VarB4))) {
                                            i2 = 1;
                                        }
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(i2);
                        return true;
                    case 5:
                        String string = parcel.readString();
                        bj5.b(parcel);
                        a72 a72Var = zg5.l;
                        a72Var.a("select route with routeId = %s", string);
                        ((zg5) this).g.getClass();
                        for (tf2 tf2Var2 : vf2.f()) {
                            if (tf2Var2.c.equals(string)) {
                                a72Var.a("media route is found and selected", new Object[0]);
                                vf2.j(tf2Var2);
                                parcel2.writeNoException();
                                return true;
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        ((zg5) this).g.getClass();
                        vf2.b();
                        tf2 tf2Var3 = vf2.c().r;
                        if (tf2Var3 == null) {
                            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                        }
                        vf2.j(tf2Var3);
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        ((zg5) this).g.getClass();
                        vf2.b();
                        tf2 tf2Var4 = vf2.c().r;
                        if (tf2Var4 == null) {
                            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                        }
                        boolean zEquals = vf2.g().c.equals(tf2Var4.c);
                        parcel2.writeNoException();
                        int i6 = bj5.a;
                        parcel2.writeInt(zEquals ? 1 : 0);
                        return true;
                    case 8:
                        String string2 = parcel.readString();
                        bj5.b(parcel);
                        ((zg5) this).g.getClass();
                        for (tf2 tf2Var5 : vf2.f()) {
                            if (tf2Var5.c.equals(string2)) {
                                bundle = tf2Var5.r;
                                parcel2.writeNoException();
                                if (bundle == null) {
                                    parcel2.writeInt(0);
                                    return true;
                                }
                                parcel2.writeInt(1);
                                bundle.writeToParcel(parcel2, 1);
                                return true;
                            }
                        }
                        parcel2.writeNoException();
                        if (bundle == null) {
                            parcel2.writeInt(0);
                            return true;
                        }
                        parcel2.writeInt(1);
                        bundle.writeToParcel(parcel2, 1);
                        return true;
                    case 9:
                        ((zg5) this).g.getClass();
                        String str = vf2.g().c;
                        parcel2.writeNoException();
                        parcel2.writeString(str);
                        return true;
                    case 10:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 11:
                        zg5 zg5Var5 = (zg5) this;
                        HashMap map2 = zg5Var5.i;
                        Iterator it3 = map2.values().iterator();
                        while (it3.hasNext()) {
                            Iterator it4 = ((Set) it3.next()).iterator();
                            while (it4.hasNext()) {
                                zg5Var5.g.i((kf2) it4.next());
                            }
                        }
                        map2.clear();
                        parcel2.writeNoException();
                        return true;
                    case 12:
                        ((zg5) this).g.getClass();
                        vf2.b();
                        qf2 qf2VarC2 = vf2.c();
                        tf2 tf2Var6 = qf2VarC2 != null ? qf2VarC2.s : null;
                        if (tf2Var6 != null && vf2.g().c.equals(tf2Var6.c)) {
                            i2 = 1;
                        }
                        parcel2.writeNoException();
                        int i7 = bj5.a;
                        parcel2.writeInt(i2);
                        return true;
                    case 13:
                        int i8 = parcel.readInt();
                        bj5.b(parcel);
                        ((zg5) this).g.getClass();
                        vf2.k(i8);
                        parcel2.writeNoException();
                        return true;
                    default:
                        return false;
                }
        }
    }
}
