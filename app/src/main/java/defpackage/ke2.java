package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.mediarouter.app.d;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ke2 implements IBinder.DeathRecipient {
    public final ob2 a = new ob2(this);
    public aq0 b;
    public rb2 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ zd e;

    public ke2(zd zdVar, int i) {
        this.d = i;
        this.e = zdVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        switch (this.d) {
            case 0:
                d dVar = (d) this.e;
                dVar.M0 = mediaMetadataCompat == null ? null : mediaMetadataCompat.d();
                dVar.s();
                dVar.r(false);
                break;
            default:
                df2 df2Var = (df2) this.e;
                df2Var.C0 = mediaMetadataCompat == null ? null : mediaMetadataCompat.d();
                df2Var.h();
                df2Var.l();
                break;
        }
    }

    public void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                d dVar = (d) this.e;
                dVar.L0 = playbackStateCompat;
                dVar.r(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        switch (this.d) {
            case 0:
                d dVar = (d) this.e;
                sp5 sp5Var = dVar.J0;
                if (sp5Var != null) {
                    sp5Var.o(dVar.K0);
                    dVar.J0 = null;
                }
                break;
            default:
                df2 df2Var = (df2) this.e;
                sp5 sp5Var2 = df2Var.A0;
                if (sp5Var2 != null) {
                    sp5Var2.o(df2Var.B0);
                    df2Var.A0 = null;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        aq0 aq0Var = this.b;
        if (aq0Var != null) {
            Message messageObtainMessage = aq0Var.obtainMessage(i, obj);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            aq0 aq0Var = new aq0(this, handler.getLooper());
            this.b = aq0Var;
            aq0Var.b = true;
        } else {
            aq0 aq0Var2 = this.b;
            if (aq0Var2 != null) {
                aq0Var2.b = false;
                aq0Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
