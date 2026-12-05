package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vd6 extends mg2 {
    public final /* synthetic */ nh6 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd6(nh6 nh6Var) {
        super(1);
        this.g = nh6Var;
    }

    @Override // defpackage.mg2
    public final void G() {
        nh6.v.a("onSkipToNext", new Object[0]);
        sj3 sj3Var = this.g.n;
        if (sj3Var != null) {
            k26.c();
            if (sj3Var.y()) {
                sj3.z(new wa5(sj3Var, 2));
            } else {
                sj3.v();
            }
        }
    }

    @Override // defpackage.mg2
    public final void J() {
        nh6.v.a("onSkipToPrevious", new Object[0]);
        sj3 sj3Var = this.g.n;
        if (sj3Var != null) {
            k26.c();
            if (sj3Var.y()) {
                sj3.z(new wa5(sj3Var, 1));
            } else {
                sj3.v();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.mg2
    public final void f(String str) {
        nh6.v.a("onCustomAction with action = %s", str);
        int iHashCode = str.hashCode();
        nh6 nh6Var = this.g;
        switch (iHashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    long j = -nh6Var.e.T;
                    sj3 sj3Var = nh6Var.n;
                    if (sj3Var == null) {
                        return;
                    }
                    long jMin = Math.min(sj3Var.g(), Math.max(0L, sj3Var.a() + j));
                    sj3 sj3Var2 = nh6Var.n;
                    if (sj3Var2 == null) {
                        return;
                    }
                    sj3Var2.s(new cg2(jMin));
                    return;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    ot3 ot3Var = nh6Var.d;
                    if (ot3Var != null) {
                        ot3Var.b(true);
                        return;
                    }
                    return;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    ot3 ot3Var2 = nh6Var.d;
                    if (ot3Var2 != null) {
                        ot3Var2.b(false);
                        return;
                    }
                    return;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    long j2 = nh6Var.e.T;
                    sj3 sj3Var3 = nh6Var.n;
                    if (sj3Var3 == null) {
                        return;
                    }
                    long jMin2 = Math.min(sj3Var3.g(), Math.max(0L, sj3Var3.a() + j2));
                    sj3 sj3Var4 = nh6Var.n;
                    if (sj3Var4 == null) {
                        return;
                    }
                    sj3Var4.s(new cg2(jMin2));
                    return;
                }
                break;
        }
        Intent intent = new Intent(str);
        intent.setComponent(nh6Var.g);
        nh6Var.a.sendBroadcast(intent);
    }

    @Override // defpackage.mg2
    public final boolean i(Intent intent) {
        sj3 sj3Var;
        nh6.v.a("onMediaButtonEvent", new Object[0]);
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (keyEvent == null) {
            return true;
        }
        if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (sj3Var = this.g.n) == null) {
            return true;
        }
        sj3Var.t();
        return true;
    }

    @Override // defpackage.mg2
    public final void j() {
        nh6.v.a("onPause", new Object[0]);
        sj3 sj3Var = this.g.n;
        if (sj3Var != null) {
            sj3Var.t();
        }
    }

    @Override // defpackage.mg2
    public final void m() {
        nh6.v.a("onPlay", new Object[0]);
        sj3 sj3Var = this.g.n;
        if (sj3Var != null) {
            sj3Var.t();
        }
    }

    @Override // defpackage.mg2
    public final void y(long j) {
        nh6.v.a("onSeekTo %d", Long.valueOf(j));
        sj3 sj3Var = this.g.n;
        if (sj3Var == null) {
            return;
        }
        sj3Var.s(new cg2(j));
    }
}
