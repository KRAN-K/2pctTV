package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ch1 extends g2 {
    public static final Parcelable.Creator<ch1> CREATOR = new nm5(12);
    public static final Scope[] f0 = new Scope[0];
    public static final g91[] g0 = new g91[0];
    public final int R;
    public final int S;
    public final int T;
    public String U;
    public IBinder V;
    public Scope[] W;
    public Bundle X;
    public Account Y;
    public g91[] Z;
    public g91[] a0;
    public final boolean b0;
    public final int c0;
    public boolean d0;
    public final String e0;

    public ch1(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, g91[] g91VarArr, g91[] g91VarArr2, boolean z, int i4, boolean z2, String str2) {
        Scope[] scopeArr2 = scopeArr == null ? f0 : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        g91[] g91VarArr3 = g0;
        g91[] g91VarArr4 = g91VarArr == null ? g91VarArr3 : g91VarArr;
        g91VarArr3 = g91VarArr2 != null ? g91VarArr2 : g91VarArr3;
        this.R = i;
        this.S = i2;
        this.T = i3;
        if ("com.google.android.gms".equals(str)) {
            this.U = "com.google.android.gms";
        } else {
            this.U = str;
        }
        if (i < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i5 = v2.f;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface oi6Var = iInterfaceQueryLocalInterface instanceof gq1 ? (gq1) iInterfaceQueryLocalInterface : new oi6(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    oi6 oi6Var2 = (oi6) oi6Var;
                    Parcel parcelZ0 = oi6Var2.z0(2, oi6Var2.A0());
                    Account account3 = (Account) cj5.a(parcelZ0, Account.CREATOR);
                    parcelZ0.recycle();
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    account2 = account3;
                } catch (RemoteException unused) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
            this.Y = account2;
        } else {
            this.V = iBinder;
            this.Y = account;
        }
        this.W = scopeArr2;
        this.X = bundle2;
        this.Z = g91VarArr4;
        this.a0 = g91VarArr3;
        this.b0 = z;
        this.c0 = i4;
        this.d0 = z2;
        this.e0 = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        nm5.a(this, parcel, i);
    }
}
