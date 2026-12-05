package defpackage;

import android.animation.ObjectAnimator;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.view.View;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r01 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ r01(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.R;
        Object obj = this.T;
        Object obj2 = this.S;
        switch (i) {
            case 0:
                MediaPlayer mediaPlayer = (MediaPlayer) obj;
                xv1.f(mediaPlayer, "$mp");
                ((ObjectAnimator) obj2).cancel();
                try {
                    mediaPlayer.stop();
                    mediaPlayer.release();
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                th3 th3Var = (th3) obj2;
                bf1 bf1Var = (bf1) obj;
                xv1.f(th3Var, "$accepted");
                if (!th3Var.R) {
                    bf1Var.invoke();
                }
                break;
            case 2:
                th3 th3Var2 = (th3) obj2;
                tz3 tz3Var = (tz3) obj;
                mi3 mi3Var = PlayerActivity.b9;
                if (!th3Var2.R) {
                    tz3Var.d(null);
                }
                th3Var2.R = true;
                break;
            default:
                PlayerActivity playerActivity = (PlayerActivity) obj2;
                View view = (View) obj;
                mi3 mi3Var2 = PlayerActivity.b9;
                playerActivity.Q8 = false;
                playerActivity.X3 = null;
                if (view != null) {
                    view.post(new w5(9, view));
                }
                break;
        }
    }
}
