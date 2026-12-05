package defpackage;

import android.os.Handler;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class co0 implements fk {
    public final /* synthetic */ FfmpegAudioRenderer R;

    public co0(FfmpegAudioRenderer ffmpegAudioRenderer) {
        this.R = ffmpegAudioRenderer;
    }

    @Override // defpackage.fk
    public final void C() {
        this.R.z0 = true;
    }

    @Override // defpackage.fk
    public final void F(jv5 jv5Var) {
        t65 t65Var = this.R.i0;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, jv5Var, 1));
        }
    }

    @Override // defpackage.fk
    public final void f(long j) {
        t65 t65Var = this.R.i0;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, j));
        }
    }

    @Override // defpackage.fk
    public final void k() {
        this.R.F0 = true;
    }

    @Override // defpackage.fk
    public final void onSkipSilenceEnabledChanged(boolean z) {
        t65 t65Var = this.R.i0;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new bk(0, t65Var, z));
        }
    }

    @Override // defpackage.fk
    public final void r(int i, long j, long j2) {
        t65 t65Var = this.R.i0;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new ak(t65Var, i, j, j2, 0));
        }
    }

    @Override // defpackage.fk
    public final void s(jv5 jv5Var) {
        t65 t65Var = this.R.i0;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, jv5Var, 2));
        }
    }

    @Override // defpackage.fk
    public final void z(Exception exc) {
        qi5.e("DecoderAudioRenderer", "Audio sink error", exc);
        t65 t65Var = this.R.i0;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new yj(t65Var, exc, 1));
        }
    }
}
