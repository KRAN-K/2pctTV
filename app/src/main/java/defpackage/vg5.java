package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vg5 implements lj3 {
    public final /* synthetic */ int R;
    public final /* synthetic */ mi5 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    public /* synthetic */ vg5(mi5 mi5Var, String str, String str2, int i) {
        this.R = i;
        this.S = mi5Var;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.lj3
    public final void accept(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                mi5 mi5Var = this.S;
                String str = this.T;
                String str2 = this.U;
                i94 i94Var = (i94) obj2;
                mi5Var.d();
                md5 md5Var = (md5) ((nj6) obj).getService();
                Parcel parcelA0 = md5Var.A0();
                parcelA0.writeString(str);
                parcelA0.writeString(str2);
                int i = bj5.a;
                parcelA0.writeInt(0);
                md5Var.D0(14, parcelA0);
                synchronized (mi5Var.h) {
                    try {
                        if (mi5Var.e != null) {
                            mi5Var.f(2477);
                        }
                        mi5Var.e = i94Var;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                mi5 mi5Var2 = this.S;
                String str3 = this.T;
                String str4 = this.U;
                nj6 nj6Var = (nj6) obj;
                i94 i94Var2 = (i94) obj2;
                HashMap map = mi5Var2.r;
                long jIncrementAndGet = mi5Var2.g.incrementAndGet();
                mi5Var2.d();
                try {
                    map.put(Long.valueOf(jIncrementAndGet), i94Var2);
                    md5 md5Var2 = (md5) nj6Var.getService();
                    Parcel parcelA1 = md5Var2.A0();
                    parcelA1.writeString(str3);
                    parcelA1.writeString(str4);
                    parcelA1.writeLong(jIncrementAndGet);
                    md5Var2.D0(9, parcelA1);
                    return;
                } catch (RemoteException e) {
                    map.remove(Long.valueOf(jIncrementAndGet));
                    i94Var2.a(e);
                    return;
                }
        }
    }
}
