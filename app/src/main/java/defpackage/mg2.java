package defpackage;

import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class mg2 {
    public final /* synthetic */ int a;
    public final Object b;
    public boolean c;
    public WeakReference d;
    public final MediaSession.Callback e;
    public Handler f;

    public mg2(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new Object();
                this.e = new lg2(this, 1);
                this.d = new WeakReference(null);
                break;
            default:
                this.b = new Object();
                this.e = new lg2(this, 0);
                this.d = new WeakReference(null);
                break;
        }
    }

    public void G() {
        int i = this.a;
    }

    public void J() {
        int i = this.a;
    }

    public void O(og2 og2Var, Handler handler) {
        synchronized (this.b) {
            try {
                this.d = new WeakReference(og2Var);
                sh shVar = (sh) this.f;
                sh shVar2 = null;
                if (shVar != null) {
                    shVar.removeCallbacksAndMessages(null);
                }
                if (og2Var != null && handler != null) {
                    shVar2 = new sh(this, handler.getLooper(), 8);
                }
                this.f = shVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void P(pg2 pg2Var, Handler handler) {
        synchronized (this.b) {
            try {
                this.d = new WeakReference(pg2Var);
                sh shVar = (sh) this.f;
                sh shVar2 = null;
                if (shVar != null) {
                    shVar.removeCallbacksAndMessages(null);
                }
                if (pg2Var != null && handler != null) {
                    shVar2 = new sh(this, handler.getLooper(), 9);
                }
                this.f = shVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(og2 og2Var, Handler handler) {
        if (this.c) {
            this.c = false;
            handler.removeMessages(1);
            nz2 nz2VarD = og2Var.d();
            long j = nz2VarD == null ? 0L : nz2VarD.V;
            boolean z = nz2VarD != null && nz2VarD.R == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z && z3) {
                j();
            } else {
                if (z || !z2) {
                    return;
                }
                m();
            }
        }
    }

    public void b(pg2 pg2Var, Handler handler) {
        if (this.c) {
            this.c = false;
            handler.removeMessages(1);
            PlaybackStateCompat playbackStateCompatD = pg2Var.d();
            long j = playbackStateCompatD == null ? 0L : playbackStateCompatD.V;
            boolean z = playbackStateCompatD != null && playbackStateCompatD.R == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z && z3) {
                j();
            } else {
                if (z || !z2) {
                    return;
                }
                m();
            }
        }
    }

    public boolean i(Intent intent) {
        og2 og2Var;
        sh shVar;
        KeyEvent keyEvent;
        pg2 pg2Var;
        sh shVar2;
        KeyEvent keyEvent2;
        switch (this.a) {
            case 0:
                if (Build.VERSION.SDK_INT >= 27) {
                    return false;
                }
                synchronized (this.b) {
                    og2Var = (og2) this.d.get();
                    shVar = (sh) this.f;
                    break;
                }
                if (og2Var == null || shVar == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                    return false;
                }
                ai2 ai2VarC = og2Var.c();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    a(og2Var, shVar);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    a(og2Var, shVar);
                } else if (this.c) {
                    shVar.removeMessages(1);
                    this.c = false;
                    nz2 nz2VarD = og2Var.d();
                    if (((nz2VarD == null ? 0L : nz2VarD.V) & 32) != 0) {
                        G();
                    }
                } else {
                    this.c = true;
                    shVar.sendMessageDelayed(shVar.obtainMessage(1, ai2VarC), ViewConfiguration.getDoubleTapTimeout());
                }
                return true;
            default:
                if (Build.VERSION.SDK_INT >= 27) {
                    return false;
                }
                synchronized (this.b) {
                    pg2Var = (pg2) this.d.get();
                    shVar2 = (sh) this.f;
                    break;
                }
                if (pg2Var == null || shVar2 == null || (keyEvent2 = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent2.getAction() != 0) {
                    return false;
                }
                bi2 bi2VarC = pg2Var.c();
                int keyCode2 = keyEvent2.getKeyCode();
                if (keyCode2 != 79 && keyCode2 != 85) {
                    b(pg2Var, shVar2);
                    return false;
                }
                if (keyEvent2.getRepeatCount() != 0) {
                    b(pg2Var, shVar2);
                } else if (this.c) {
                    shVar2.removeMessages(1);
                    this.c = false;
                    PlaybackStateCompat playbackStateCompatD = pg2Var.d();
                    if (((playbackStateCompatD == null ? 0L : playbackStateCompatD.V) & 32) != 0) {
                        G();
                    }
                } else {
                    this.c = true;
                    shVar2.sendMessageDelayed(shVar2.obtainMessage(1, bi2VarC), ViewConfiguration.getDoubleTapTimeout());
                }
                return true;
        }
    }

    public void j() {
        int i = this.a;
    }

    public void m() {
        int i = this.a;
    }

    public void y(long j) {
        int i = this.a;
    }

    private void H() {
    }

    private void I() {
    }

    private void K() {
    }

    private void L() {
    }

    private void k() {
    }

    private void l() {
    }

    private void n() {
    }

    private void o() {
    }

    public void N() {
    }

    public void h() {
    }

    public void s() {
    }

    public void x() {
    }

    private void A(long j) {
    }

    private void z(long j) {
    }

    public void B(float f) {
    }

    public void C(vf3 vf3Var) {
    }

    public void D(vf3 vf3Var) {
    }

    public void E(int i) {
    }

    public void F(int i) {
    }

    public void M(long j) {
    }

    public void c(dc2 dc2Var) {
    }

    public void f(String str) {
    }

    public void w(dc2 dc2Var) {
    }

    public void d(dc2 dc2Var, int i) {
    }

    public void g(String str, Bundle bundle) {
    }

    public void p(String str, Bundle bundle) {
    }

    public void q(String str, Bundle bundle) {
    }

    public void r(Uri uri, Bundle bundle) {
    }

    public void t(String str, Bundle bundle) {
    }

    public void u(String str, Bundle bundle) {
    }

    public void v(Uri uri, Bundle bundle) {
    }

    public void e(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}
