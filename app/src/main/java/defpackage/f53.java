package defpackage;

import android.view.WindowManager;
import android.widget.SeekBar;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import androidx.media3.ui.SubtitleView;
import androidx.mediarouter.app.e;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f53 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f53(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        g71 g71Var;
        switch (this.a) {
            case 0:
                PlayerActivity playerActivity = (PlayerActivity) this.b;
                xv1.f(seekBar, "sb");
                if (!z || (g71Var = playerActivity.t0) == null) {
                    return;
                }
                long duration = g71Var.getDuration();
                Long lValueOf = Long.valueOf(duration);
                if (duration <= 0) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    long jLongValue = (lValueOf.longValue() * ((long) i)) / ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS;
                    c5 c5Var = playerActivity.q0;
                    if (c5Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var.D.setText(PlayerActivity.a2(jLongValue));
                    c5 c5Var2 = playerActivity.q0;
                    if (c5Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    SubtitleView subtitleView = c5Var2.b0.getSubtitleView();
                    if (subtitleView != null) {
                        subtitleView.setCues(null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                PlayerActivity playerActivity2 = (PlayerActivity) this.b;
                if (z) {
                    float fC = q46.c(i / 100.0f, 0.05f, 1.0f);
                    WindowManager.LayoutParams attributes = playerActivity2.getWindow().getAttributes();
                    attributes.screenBrightness = fC;
                    playerActivity2.getWindow().setAttributes(attributes);
                    playerActivity2.q3 = fC;
                    playerActivity2.P3(fC);
                    return;
                }
                return;
            default:
                if (z) {
                    tf2 tf2Var = (tf2) seekBar.getTag();
                    e eVar = (e) ((df2) this.b).m0.get(tf2Var.c);
                    if (eVar != null) {
                        eVar.b(i == 0);
                    }
                    tf2Var.j(i);
                    return;
                }
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.a) {
            case 0:
                xv1.f(seekBar, "sb");
                ((PlayerActivity) this.b).d2 = true;
                break;
            case 1:
                break;
            default:
                df2 df2Var = (df2) this.b;
                if (df2Var.n0 != null) {
                    df2Var.i0.removeMessages(2);
                }
                df2Var.n0 = (tf2) seekBar.getTag();
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        switch (this.a) {
            case 0:
                xv1.f(seekBar, "sb");
                PlayerActivity playerActivity = (PlayerActivity) this.b;
                playerActivity.d2 = false;
                g71 g71Var = playerActivity.t0;
                if (g71Var != null) {
                    long duration = g71Var.getDuration();
                    Long lValueOf = Long.valueOf(duration);
                    if (duration <= 0) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        playerActivity.g2((lValueOf.longValue() * ((long) seekBar.getProgress())) / ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS);
                        playerActivity.V3(3500L);
                    }
                }
                break;
            case 1:
                break;
            default:
                ((df2) this.b).i0.sendEmptyMessageDelayed(2, 500L);
                break;
        }
    }

    private final void a(SeekBar seekBar) {
    }

    private final void b(SeekBar seekBar) {
    }
}
