package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class r85 {
    public final int a;

    public r85(int i) {
        this.a = i;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract boolean a(k85 k85Var);

    public abstract g91[] b(k85 k85Var);

    public abstract void c(Status status);

    public abstract void d(Exception exc);

    public abstract void e(k85 k85Var);

    public abstract void f(sp5 sp5Var, boolean z);
}
