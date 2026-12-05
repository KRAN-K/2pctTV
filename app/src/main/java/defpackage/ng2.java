package defpackage;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ng2 extends Binder implements rq1 {
    public static final /* synthetic */ int f = 0;
    public final AtomicReference e;

    public ng2(og2 og2Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.e = new AtomicReference(og2Var);
    }

    @Override // defpackage.rq1
    public final void A(boolean z) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final int B() {
        og2 og2Var = (og2) this.e.get();
        if (og2Var != null) {
            return og2Var.k;
        }
        return -1;
    }

    @Override // defpackage.rq1
    public final void C(int i) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void D() {
    }

    @Override // defpackage.rq1
    public final List E() {
        return null;
    }

    @Override // defpackage.rq1
    public final void F() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void G(long j) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final gx2 H() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void I(int i) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final String J() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void N(vf3 vf3Var, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void Q(vf3 vf3Var) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void a() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void c(long j) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void d(float f2) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final nz2 e() {
        long j;
        og2 og2Var = (og2) this.e.get();
        if (og2Var == null) {
            return null;
        }
        nz2 nz2Var = og2Var.g;
        ed2 ed2Var = og2Var.i;
        if (nz2Var == null) {
            return nz2Var;
        }
        float f2 = nz2Var.U;
        long j2 = nz2Var.Y;
        int i = nz2Var.R;
        long j3 = nz2Var.S;
        long j4 = -1;
        if (j3 == -1) {
            return nz2Var;
        }
        if ((i != 3 && i != 4 && i != 5) || j2 <= 0) {
            return nz2Var;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j5 = ((long) (f2 * (jElapsedRealtime - j2))) + j3;
        if (ed2Var != null) {
            Bundle bundle = ed2Var.R;
            if (bundle.containsKey("android.media.metadata.DURATION")) {
                j4 = bundle.getLong("android.media.metadata.DURATION", 0L);
            }
        }
        if (j4 < 0 || j5 <= j4) {
            j = j5 < 0 ? 0L : j5;
        } else {
            j = j4;
        }
        ArrayList arrayList = new ArrayList();
        long j6 = nz2Var.T;
        long j7 = nz2Var.V;
        int i2 = nz2Var.W;
        CharSequence charSequence = nz2Var.X;
        AbstractCollection abstractCollection = nz2Var.Z;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new nz2(nz2Var.R, j, j6, nz2Var.U, j7, i2, charSequence, jElapsedRealtime, arrayList, nz2Var.a0, nz2Var.b0);
    }

    @Override // defpackage.rq1
    public final void e0(nq1 nq1Var) {
        og2 og2Var = (og2) this.e.get();
        if (og2Var == null || nq1Var == null) {
            return;
        }
        og2Var.f.unregister(nq1Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (og2Var.d) {
        }
    }

    @Override // defpackage.rq1
    public final void f() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void g(int i) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final Bundle getExtras() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final String getTag() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final long h() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final int i() {
        og2 og2Var = (og2) this.e.get();
        if (og2Var != null) {
            return og2Var.j;
        }
        return -1;
    }

    @Override // defpackage.rq1
    public final void j(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void k(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final boolean l() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void l0(String str, Bundle bundle, xg2 xg2Var) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final PendingIntent m() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final int n() {
        return 0;
    }

    @Override // defpackage.rq1
    public final void next() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void o(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1598968902) {
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        nq1 nq1Var = null;
        nq1 nq1Var2 = null;
        switch (i) {
            case 1:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                l0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? xg2.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                boolean z = z(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(z ? 1 : 0);
                return true;
            case 3:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof nq1)) {
                        lq1 lq1Var = new lq1();
                        lq1Var.e = strongBinder;
                        nq1Var2 = lq1Var;
                    } else {
                        nq1Var2 = (nq1) iInterfaceQueryLocalInterface;
                    }
                }
                t0(nq1Var2);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof nq1)) {
                        lq1 lq1Var2 = new lq1();
                        lq1Var2.e = strongBinder2;
                        nq1Var = lq1Var2;
                    } else {
                        nq1Var = (nq1) iInterfaceQueryLocalInterface2;
                    }
                }
                e0(nq1Var);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                boolean zL = l();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(zL ? 1 : 0);
                return true;
            case 6:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                String strJ = J();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case 7:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                String tag = getTag();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeString(tag);
                return true;
            case 8:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                PendingIntent pendingIntentM = m();
                parcel2.getClass();
                parcel2.writeNoException();
                if (pendingIntentM == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                pendingIntentM.writeToParcel(parcel2, 1);
                return true;
            case 9:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                long jH = h();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeLong(jH);
                return true;
            case 10:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                gx2 gx2VarH = H();
                parcel2.getClass();
                parcel2.writeNoException();
                if (gx2VarH == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                gx2VarH.writeToParcel(parcel2, 1);
                return true;
            case 11:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                parcel.readString();
                p(i3, i4);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 12:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                parcel.readString();
                w(i5, i6);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 13:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                f();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 14:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                u(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 15:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                v(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 16:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                y(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 17:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                G(parcel.readLong());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 18:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                pause();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                stop();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 20:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                next();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 21:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                previous();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 22:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                x();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 23:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                F();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                c(parcel.readLong());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 25:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                Q(parcel.readInt() != 0 ? vf3.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                j(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 27:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                ed2 ed2VarR = r();
                parcel2.getClass();
                parcel2.writeNoException();
                if (ed2VarR == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                parcel2.writeBundle(ed2VarR.R);
                return true;
            case 28:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                nz2 nz2VarE = e();
                parcel2.getClass();
                parcel2.writeNoException();
                if (nz2VarE == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                nz2VarE.writeToParcel(parcel2, 1);
                return true;
            case 29:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                List listE = E();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeTypedList(listE);
                return true;
            case 30:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                CharSequence charSequenceQ = q();
                parcel2.getClass();
                parcel2.writeNoException();
                if (charSequenceQ == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                TextUtils.writeToParcel(charSequenceQ, parcel2, 1);
                return true;
            case 31:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                Bundle extras = getExtras();
                parcel2.getClass();
                parcel2.writeNoException();
                if (extras == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                extras.writeToParcel(parcel2, 1);
                return true;
            case 32:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int iN = n();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(iN);
                return true;
            case 33:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                a();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 34:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                s(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 35:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                o(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 36:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                k(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 37:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int i7 = i();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(i7);
                return true;
            case 38:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                g(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 40:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 41:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                x0(parcel.readInt() != 0 ? dc2.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 42:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                v0(parcel.readInt() != 0 ? dc2.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 43:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                r0(parcel.readInt() != 0 ? dc2.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 44:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                C(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 45:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                D();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                A(parcel.readInt() != 0);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 47:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int iB = B();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(iB);
                return true;
            case 48:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                I(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 49:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                d(parcel.readFloat());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                Bundle bundleT = t();
                parcel2.getClass();
                parcel2.writeNoException();
                if (bundleT == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundleT.writeToParcel(parcel2, 1);
                return true;
            case 51:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                N(parcel.readInt() != 0 ? vf3.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // defpackage.rq1
    public final void p(int i, int i2) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void pause() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void previous() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final CharSequence q() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final ed2 r() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void r0(dc2 dc2Var) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void s(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void stop() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final Bundle t() {
        Bundle bundle;
        og2 og2Var = (og2) this.e.get();
        if (og2Var == null || (bundle = og2Var.e) == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    @Override // defpackage.rq1
    public final void t0(nq1 nq1Var) {
        og2 og2Var = (og2) this.e.get();
        if (og2Var == null || nq1Var == null) {
            return;
        }
        og2Var.f.register(nq1Var, new ai2("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (og2Var.d) {
        }
    }

    @Override // defpackage.rq1
    public final void u(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void v(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void v0(dc2 dc2Var, int i) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void w(int i, int i2) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void x() {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void x0(dc2 dc2Var) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final void y(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.rq1
    public final boolean z(KeyEvent keyEvent) {
        throw new AssertionError();
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
