package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import defpackage.ah2;
import defpackage.bi2;
import defpackage.mq1;
import defpackage.oq1;
import defpackage.pg2;
import defpackage.xx;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e extends Binder implements a {
    public static final /* synthetic */ int f = 0;
    public final AtomicReference e;

    public e(pg2 pg2Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.e = new AtomicReference(pg2Var);
    }

    @Override // android.support.v4.media.session.a
    public final void A(boolean z) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final int B() {
        return ((pg2) this.e.get()) != null ? 0 : -1;
    }

    @Override // android.support.v4.media.session.a
    public final void C(int i) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void D() {
    }

    @Override // android.support.v4.media.session.a
    public final void F() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void G(long j) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final ParcelableVolumeInfo H() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void I(int i) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final String J() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void L(RatingCompat ratingCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void M(MediaDescriptionCompat mediaDescriptionCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void O(MediaDescriptionCompat mediaDescriptionCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void a() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void c(long j) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void d(float f2) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final PlaybackStateCompat e() {
        pg2 pg2Var = (pg2) this.e.get();
        if (pg2Var != null) {
            return ah2.L(pg2Var.f, pg2Var.g);
        }
        return null;
    }

    @Override // android.support.v4.media.session.a
    public final void f() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void f0(RatingCompat ratingCompat, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void g(int i) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final Bundle getExtras() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final String getTag() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final long h() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void h0(MediaDescriptionCompat mediaDescriptionCompat, int i) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final int i() {
        return ((pg2) this.e.get()) != null ? 0 : -1;
    }

    @Override // android.support.v4.media.session.a
    public final void j(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void k(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final boolean l() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final PendingIntent m() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void n() {
    }

    @Override // android.support.v4.media.session.a
    public final void n0(oq1 oq1Var) {
        pg2 pg2Var = (pg2) this.e.get();
        if (pg2Var == null) {
            return;
        }
        pg2Var.e.unregister(oq1Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (pg2Var.d) {
        }
    }

    @Override // android.support.v4.media.session.a
    public final void next() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void o(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        oq1 oq1Var = null;
        oq1 oq1Var2 = null;
        switch (i) {
            case 1:
                p0(parcel.readString(), (Bundle) xx.a(parcel, Bundle.CREATOR), (MediaSessionCompat$ResultReceiverWrapper) xx.a(parcel, MediaSessionCompat$ResultReceiverWrapper.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                boolean z = z((KeyEvent) xx.a(parcel, KeyEvent.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(z ? 1 : 0);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof oq1)) {
                        mq1 mq1Var = new mq1();
                        mq1Var.e = strongBinder;
                        oq1Var = mq1Var;
                    } else {
                        oq1Var = (oq1) iInterfaceQueryLocalInterface;
                    }
                }
                q0(oq1Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof oq1)) {
                        mq1 mq1Var2 = new mq1();
                        mq1Var2.e = strongBinder2;
                        oq1Var2 = mq1Var2;
                    } else {
                        oq1Var2 = (oq1) iInterfaceQueryLocalInterface2;
                    }
                }
                n0(oq1Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                boolean zL = l();
                parcel2.writeNoException();
                parcel2.writeInt(zL ? 1 : 0);
                return true;
            case 6:
                String strJ = J();
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case 7:
                String tag = getTag();
                parcel2.writeNoException();
                parcel2.writeString(tag);
                return true;
            case 8:
                PendingIntent pendingIntentM = m();
                parcel2.writeNoException();
                xx.f(parcel2, pendingIntentM);
                return true;
            case 9:
                long jH = h();
                parcel2.writeNoException();
                parcel2.writeLong(jH);
                return true;
            case 10:
                ParcelableVolumeInfo parcelableVolumeInfoH = H();
                parcel2.writeNoException();
                xx.f(parcel2, parcelableVolumeInfoH);
                return true;
            case 11:
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                parcel.readString();
                p(i3, i4);
                parcel2.writeNoException();
                return true;
            case 12:
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                parcel.readString();
                w(i5, i6);
                parcel2.writeNoException();
                return true;
            case 13:
                f();
                parcel2.writeNoException();
                return true;
            case 14:
                u(parcel.readString(), (Bundle) xx.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 15:
                v(parcel.readString(), (Bundle) xx.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 16:
                y((Uri) xx.a(parcel, Uri.CREATOR), (Bundle) xx.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 17:
                G(parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 18:
                pause();
                parcel2.writeNoException();
                return true;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                stop();
                parcel2.writeNoException();
                return true;
            case 20:
                next();
                parcel2.writeNoException();
                return true;
            case 21:
                previous();
                parcel2.writeNoException();
                return true;
            case 22:
                x();
                parcel2.writeNoException();
                return true;
            case 23:
                F();
                parcel2.writeNoException();
                return true;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                c(parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 25:
                L((RatingCompat) xx.a(parcel, RatingCompat.CREATOR));
                parcel2.writeNoException();
                return true;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                j(parcel.readString(), (Bundle) xx.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 27:
                MediaMetadataCompat mediaMetadataCompatR = r();
                parcel2.writeNoException();
                xx.f(parcel2, mediaMetadataCompatR);
                return true;
            case 28:
                PlaybackStateCompat playbackStateCompatE = e();
                parcel2.writeNoException();
                xx.f(parcel2, playbackStateCompatE);
                return true;
            case 29:
                parcel2.writeNoException();
                parcel2.writeInt(-1);
                return true;
            case 30:
                CharSequence charSequenceQ = q();
                parcel2.writeNoException();
                if (charSequenceQ == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                TextUtils.writeToParcel(charSequenceQ, parcel2, 1);
                return true;
            case 31:
                Bundle extras = getExtras();
                parcel2.writeNoException();
                xx.f(parcel2, extras);
                return true;
            case 32:
                n();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                a();
                parcel2.writeNoException();
                return true;
            case 34:
                s(parcel.readString(), (Bundle) xx.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 35:
                o(parcel.readString(), (Bundle) xx.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 36:
                k((Uri) xx.a(parcel, Uri.CREATOR), (Bundle) xx.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 37:
                int i7 = i();
                parcel2.writeNoException();
                parcel2.writeInt(i7);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                g(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                O((MediaDescriptionCompat) xx.a(parcel, MediaDescriptionCompat.CREATOR));
                parcel2.writeNoException();
                return true;
            case 42:
                h0((MediaDescriptionCompat) xx.a(parcel, MediaDescriptionCompat.CREATOR), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 43:
                M((MediaDescriptionCompat) xx.a(parcel, MediaDescriptionCompat.CREATOR));
                parcel2.writeNoException();
                return true;
            case 44:
                C(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 45:
                D();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                A(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 47:
                int iB = B();
                parcel2.writeNoException();
                parcel2.writeInt(iB);
                return true;
            case 48:
                I(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 49:
                d(parcel.readFloat());
                parcel2.writeNoException();
                return true;
            case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                Bundle bundleT = t();
                parcel2.writeNoException();
                xx.f(parcel2, bundleT);
                return true;
            case 51:
                f0((RatingCompat) xx.a(parcel, RatingCompat.CREATOR), (Bundle) xx.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.support.v4.media.session.a
    public final void p(int i, int i2) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void p0(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void pause() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void previous() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final CharSequence q() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void q0(oq1 oq1Var) {
        pg2 pg2Var = (pg2) this.e.get();
        if (pg2Var == null) {
            return;
        }
        pg2Var.e.register(oq1Var, new bi2("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (pg2Var.d) {
        }
    }

    @Override // android.support.v4.media.session.a
    public final MediaMetadataCompat r() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void s(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void stop() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final Bundle t() {
        ((pg2) this.e.get()).getClass();
        return null;
    }

    @Override // android.support.v4.media.session.a
    public final void u(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void v(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void w(int i, int i2) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void x() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void y(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final boolean z(KeyEvent keyEvent) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.a
    public final void E() {
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
