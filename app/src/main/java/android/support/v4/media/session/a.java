package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.view.KeyEvent;
import defpackage.oq1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {
    void A(boolean z);

    int B();

    void C(int i);

    void D();

    void E();

    void F();

    void G(long j);

    ParcelableVolumeInfo H();

    void I(int i);

    String J();

    void L(RatingCompat ratingCompat);

    void M(MediaDescriptionCompat mediaDescriptionCompat);

    void O(MediaDescriptionCompat mediaDescriptionCompat);

    void a();

    void c(long j);

    void d(float f);

    PlaybackStateCompat e();

    void f();

    void f0(RatingCompat ratingCompat, Bundle bundle);

    void g(int i);

    Bundle getExtras();

    String getTag();

    long h();

    void h0(MediaDescriptionCompat mediaDescriptionCompat, int i);

    int i();

    void j(String str, Bundle bundle);

    void k(Uri uri, Bundle bundle);

    boolean l();

    PendingIntent m();

    void n();

    void n0(oq1 oq1Var);

    void next();

    void o(String str, Bundle bundle);

    void p(int i, int i2);

    void p0(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper);

    void pause();

    void previous();

    CharSequence q();

    void q0(oq1 oq1Var);

    MediaMetadataCompat r();

    void s(String str, Bundle bundle);

    void stop();

    Bundle t();

    void u(String str, Bundle bundle);

    void v(String str, Bundle bundle);

    void w(int i, int i2);

    void x();

    void y(Uri uri, Bundle bundle);

    boolean z(KeyEvent keyEvent);
}
