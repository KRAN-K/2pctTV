package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.b;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.mediarouter.app.d;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ie2 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ d S;

    public /* synthetic */ ie2(d dVar, int i) {
        this.R = i;
        this.S = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        switch (this.R) {
            case 0:
                d dVar = this.S;
                Context context = dVar.a0;
                AccessibilityManager accessibilityManager = dVar.e1;
                int id = view.getId();
                if (id == 16908313 || id == 16908314) {
                    if (dVar.Z.g()) {
                        vf2 vf2Var = dVar.X;
                        i = id == 16908313 ? 2 : 1;
                        vf2Var.getClass();
                        vf2.k(i);
                    }
                    dVar.dismiss();
                    break;
                } else if (id != R.id.mr_control_playback_ctrl) {
                    if (id == R.id.mr_close) {
                        dVar.dismiss();
                    }
                    break;
                } else {
                    sp5 sp5Var = dVar.J0;
                    if (sp5Var != null && (playbackStateCompat = dVar.L0) != null) {
                        int i2 = 0;
                        i = playbackStateCompat.R != 3 ? 0 : 1;
                        if (i != 0 && (playbackStateCompat.V & 514) != 0) {
                            sp5Var.f().a.pause();
                            i2 = R.string.mr_controller_pause;
                        } else if (i != 0 && (playbackStateCompat.V & 1) != 0) {
                            sp5Var.f().a.stop();
                            i2 = R.string.mr_controller_stop;
                        } else if (i == 0 && (playbackStateCompat.V & 516) != 0) {
                            sp5Var.f().a.play();
                            i2 = R.string.mr_controller_play;
                        }
                        if (accessibilityManager != null && accessibilityManager.isEnabled() && i2 != 0) {
                            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                            accessibilityEventObtain.setPackageName(context.getPackageName());
                            accessibilityEventObtain.setClassName(ie2.class.getName());
                            accessibilityEventObtain.getText().add(context.getString(i2));
                            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                            break;
                        }
                    }
                }
                break;
            case 1:
                this.S.dismiss();
                break;
            case 2:
                d dVar2 = this.S;
                sp5 sp5Var2 = dVar2.J0;
                if (sp5Var2 != null && (sessionActivity = ((b) sp5Var2.R).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        dVar2.dismiss();
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                    break;
                }
                break;
            default:
                d dVar3 = this.S;
                boolean z = dVar3.V0;
                dVar3.V0 = !z;
                if (!z) {
                    dVar3.v0.setVisibility(0);
                }
                dVar3.b1 = dVar3.V0 ? dVar3.c1 : dVar3.d1;
                dVar3.u(true);
                break;
        }
    }
}
