package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z85 extends q85 implements hi1, ii1 {
    public static final c85 m = c95.a;
    public final Context f;
    public final Handler g;
    public final c85 h;
    public final Set i;
    public final mb0 j;
    public rv3 k;
    public pf0 l;

    public z85(Context context, Handler handler, mb0 mb0Var) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.f = context;
        this.g = handler;
        this.j = mb0Var;
        this.i = mb0Var.a;
        this.h = m;
    }

    @Override // defpackage.sg0
    public final void m0() {
        GoogleSignInAccount googleSignInAccountD;
        rv3 rv3Var = this.k;
        rv3Var.getClass();
        try {
            rv3Var.S.getClass();
            Account account = new Account(tr.DEFAULT_ACCOUNT, "com.google");
            if (tr.DEFAULT_ACCOUNT.equals(account.name)) {
                Context context = rv3Var.getContext();
                ReentrantLock reentrantLock = n04.c;
                k26.h(context);
                ReentrantLock reentrantLock2 = n04.c;
                reentrantLock2.lock();
                try {
                    if (n04.d == null) {
                        n04.d = new n04(context.getApplicationContext());
                    }
                    n04 n04Var = n04.d;
                    reentrantLock2.unlock();
                    String strA = n04Var.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strA)) {
                        String strA2 = n04Var.a("googleSignInAccount:" + strA);
                        if (strA2 != null) {
                            try {
                                googleSignInAccountD = GoogleSignInAccount.d(strA2);
                            } catch (sw1 unused) {
                                googleSignInAccountD = null;
                            }
                        }
                    }
                    googleSignInAccountD = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountD = null;
            }
            Integer num = rv3Var.U;
            k26.h(num);
            r95 r95Var = new r95(2, account, num.intValue(), googleSignInAccountD);
            g95 g95Var = (g95) rv3Var.getService();
            l95 l95Var = new l95(1, r95Var);
            g95Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(g95Var.g);
            p85.c(parcelObtain, l95Var);
            parcelObtain.writeStrongBinder(this);
            g95Var.m0(12, parcelObtain);
        } catch (RemoteException e) {
            try {
                this.g.post(new lg1(15, this, new m95(1, new yg0(8, null), null), false));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // defpackage.nu2
    public final void onConnectionFailed(yg0 yg0Var) {
        this.l.c(yg0Var);
    }

    @Override // defpackage.sg0
    public final void onConnectionSuspended(int i) {
        pf0 pf0Var = this.l;
        k85 k85Var = (k85) ((ki1) pf0Var.W).a0.get((sc) pf0Var.T);
        if (k85Var != null) {
            if (k85Var.m) {
                k85Var.o(new yg0(17));
            } else {
                k85Var.onConnectionSuspended(i);
            }
        }
    }
}
