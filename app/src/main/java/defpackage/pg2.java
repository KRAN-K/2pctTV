package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.e;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class pg2 {
    public final MediaSession a;
    public final e b;
    public final MediaSessionCompat$Token c;
    public final Object d = new Object();
    public final RemoteCallbackList e = new RemoteCallbackList();
    public PlaybackStateCompat f;
    public MediaMetadataCompat g;
    public mg2 h;
    public bi2 i;

    public pg2(Context context) {
        MediaSession mediaSessionA = a(context);
        this.a = mediaSessionA;
        e eVar = new e(this);
        this.b = eVar;
        this.c = new MediaSessionCompat$Token(mediaSessionA.getSessionToken(), eVar);
        mediaSessionA.setFlags(3);
    }

    public MediaSession a(Context context) {
        return new MediaSession(context, "CastMediaSession");
    }

    public final mg2 b() {
        mg2 mg2Var;
        synchronized (this.d) {
            mg2Var = this.h;
        }
        return mg2Var;
    }

    public bi2 c() {
        bi2 bi2Var;
        synchronized (this.d) {
            bi2Var = this.i;
        }
        return bi2Var;
    }

    public final PlaybackStateCompat d() {
        return this.f;
    }

    public final void e(mg2 mg2Var, Handler handler) {
        synchronized (this.d) {
            try {
                this.h = mg2Var;
                this.a.setCallback(mg2Var == null ? null : (lg2) mg2Var.e, handler);
                if (mg2Var != null) {
                    mg2Var.P(this, handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(bi2 bi2Var) {
        synchronized (this.d) {
            this.i = bi2Var;
        }
    }
}
