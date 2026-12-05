package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lp0 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ mp0 a;

    public lp0(mp0 mp0Var) {
        this.a = mp0Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        np0 np0Var;
        fk fkVar;
        if (audioTrack.equals(this.a.c.w) && (fkVar = (np0Var = this.a.c).s) != null && np0Var.Y) {
            fkVar.O();
        }
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        if (audioTrack.equals(this.a.c.w)) {
            this.a.c.X = true;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        np0 np0Var;
        fk fkVar;
        if (audioTrack.equals(this.a.c.w) && (fkVar = (np0Var = this.a.c).s) != null && np0Var.Y) {
            fkVar.O();
        }
    }
}
