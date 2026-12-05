package defpackage;

import android.widget.TextView;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k53 extends rj3 {
    public final /* synthetic */ y50 a;
    public final /* synthetic */ PlayerActivity b;

    public k53(y50 y50Var, PlayerActivity playerActivity) {
        this.a = y50Var;
        this.b = playerActivity;
    }

    @Override // defpackage.rj3
    public final void f() {
        String string;
        Object objA;
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        MediaInfo mediaInfo3;
        PlayerActivity playerActivity = this.b;
        try {
            y50 y50Var = this.a;
            y50Var.getClass();
            k26.c();
            sj3 sj3Var = y50Var.j;
            if (sj3Var == null) {
                return;
            }
            c5 c5Var = playerActivity.q0;
            String strN0 = null;
            if (c5Var == null) {
                xv1.q("binding");
                throw null;
            }
            c5Var.o.setImageResource(sj3Var.m() ? R.drawable.ic_pause : R.drawable.ic_play);
            int iF = sj3Var.f();
            if (iF != 1) {
                if (iF == 2) {
                    c5 c5Var2 = playerActivity.q0;
                    if (c5Var2 != null) {
                        c5Var2.u.setText(playerActivity.getString(R.string.cast_status_playing));
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                if (iF == 3) {
                    c5 c5Var3 = playerActivity.q0;
                    if (c5Var3 != null) {
                        c5Var3.u.setText(playerActivity.getString(R.string.cast_status_paused));
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                if (iF != 4) {
                    return;
                }
                c5 c5Var4 = playerActivity.q0;
                if (c5Var4 != null) {
                    c5Var4.u.setText(playerActivity.getString(R.string.cast_status_buffering));
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            }
            int iB = sj3Var.b();
            c5 c5Var5 = playerActivity.q0;
            if (c5Var5 == null) {
                xv1.q("binding");
                throw null;
            }
            TextView textView = c5Var5.u;
            if (iB == 1) {
                playerActivity.runOnUiThread(new vz2(26, playerActivity));
                string = playerActivity.getString(R.string.cast_status_finished);
            } else if (iB == 2) {
                string = playerActivity.getString(R.string.cast_status_stopped);
            } else if (iB != 4) {
                string = playerActivity.getString(R.string.cast_status_idle);
            } else {
                int i = playerActivity.B7;
                if (i == playerActivity.E7) {
                    playerActivity.C7 = i;
                    playerActivity.runOnUiThread(new vz2(24, playerActivity));
                } else if (i != playerActivity.C7) {
                    playerActivity.C7 = i;
                    try {
                        pj2 pj2VarE = sj3Var.e();
                        Integer numValueOf = pj2VarE != null ? Integer.valueOf(pj2VarE.W) : null;
                        Integer numValueOf2 = pj2VarE != null ? Integer.valueOf(pj2VarE.V) : null;
                        Integer numValueOf3 = (pj2VarE == null || (mediaInfo3 = pj2VarE.R) == null) ? null : Integer.valueOf(mediaInfo3.S);
                        String str = (pj2VarE == null || (mediaInfo2 = pj2VarE.R) == null) ? null : mediaInfo2.T;
                        if (pj2VarE != null && (mediaInfo = pj2VarE.R) != null) {
                            String str2 = mediaInfo.R;
                            if (str2 == null) {
                                str2 = "";
                            }
                            strN0 = c24.n0(48, str2);
                        }
                        objA = "idle=" + numValueOf + " playerState=" + numValueOf2 + " streamType=" + numValueOf3 + " contentType=" + str + " contentId=" + strN0;
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    if (objA instanceof dm3) {
                        objA = "(no detail)";
                    }
                    playerActivity.runOnUiThread(new vz2(25, playerActivity));
                }
                string = playerActivity.getString(R.string.cast_status_error_next);
            }
            textView.setText(string);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // defpackage.rj3
    public final void b(MediaError mediaError) {
    }
}
