package defpackage;

import android.animation.ObjectAnimator;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q01 implements DialogInterface.OnShowListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ k9 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q01(k9 k9Var, zc zcVar, th3 th3Var) {
        this.b = k9Var;
        this.c = zcVar;
        this.d = th3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        k9 k9Var = this.b;
        switch (i) {
            case 0:
                MediaPlayer mediaPlayer = (MediaPlayer) obj2;
                TextView textView = (TextView) obj;
                mediaPlayer.start();
                ViewPropertyAnimator viewPropertyAnimatorScaleY = textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f);
                xv1.e(viewPropertyAnimatorScaleY, "scaleY(...)");
                e26.a(viewPropertyAnimatorScaleY, 480L).setInterpolator(new OvershootInterpolator(1.6f)).start();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.25f);
                objectAnimatorOfFloat.setDuration(pa.b(900L));
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setStartDelay(520L);
                objectAnimatorOfFloat.start();
                k9Var.setOnDismissListener(new r01(objectAnimatorOfFloat, mediaPlayer, 0));
                break;
            default:
                k9Var.g(-1).setOnClickListener(new f3((zc) obj2, (th3) obj, k9Var, 6));
                break;
        }
    }

    public /* synthetic */ q01(MediaPlayer mediaPlayer, TextView textView, k9 k9Var) {
        this.c = mediaPlayer;
        this.d = textView;
        this.b = k9Var;
    }
}
