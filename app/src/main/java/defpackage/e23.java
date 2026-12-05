package defpackage;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e23 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    public /* synthetic */ e23(int i, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        int i = this.R;
        PlayerActivity playerActivity = this.S;
        switch (i) {
            case 0:
                xv1.f(motionEvent, "e");
                float x = motionEvent.getX();
                c5 c5Var = playerActivity.q0;
                if (c5Var != null) {
                    return PlayerActivity.y(playerActivity, x, c5Var.i.getWidth());
                }
                xv1.q("binding");
                throw null;
            default:
                xv1.f(motionEvent, "e");
                j93 j93Var = j93.a;
                if (j93.v(playerActivity).getBoolean("double_tap_seek", true)) {
                    vz2 vz2Var = playerActivity.k3;
                    if (vz2Var != null) {
                        playerActivity.l3.removeCallbacks(vz2Var);
                        playerActivity.k3 = null;
                    }
                    boolean z = playerActivity.X1;
                    boolean z2 = playerActivity.j3;
                    if (z != z2) {
                        if (z2) {
                            playerActivity.G4();
                        } else {
                            playerActivity.k2();
                        }
                    }
                    c5 c5Var2 = playerActivity.q0;
                    if (c5Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    int width = c5Var2.b0.getWidth();
                    if (playerActivity.q2()) {
                        return PlayerActivity.y(playerActivity, motionEvent.getX(), width);
                    }
                    g71 g71Var = playerActivity.t0;
                    if (g71Var != null) {
                        float f = width;
                        if (motionEvent.getX() < f / 3.0f) {
                            long jP0 = playerActivity.B2;
                            if (jP0 < 0) {
                                jP0 = g71Var.P0();
                            }
                            long j = jP0 - ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS;
                            long j2 = j >= 0 ? j : 0L;
                            playerActivity.B2 = j2;
                            g71Var.X0(5, j2);
                            c5 c5Var3 = playerActivity.q0;
                            if (c5Var3 == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            c5Var3.o0.a(motionEvent.getX(), motionEvent.getY(), true);
                            playerActivity.V1(true);
                        } else if (motionEvent.getX() > (f * 2.0f) / 3.0f) {
                            long duration = g71Var.getDuration();
                            Long lValueOf = Long.valueOf(duration);
                            if (duration <= 0) {
                                lValueOf = null;
                            }
                            long jLongValue = lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE;
                            long jP1 = playerActivity.B2;
                            if (jP1 < 0) {
                                jP1 = g71Var.P0();
                            }
                            long j3 = jP1 + ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS;
                            if (j3 <= jLongValue) {
                                jLongValue = j3;
                            }
                            playerActivity.B2 = jLongValue;
                            g71Var.X0(5, jLongValue);
                            c5 c5Var4 = playerActivity.q0;
                            if (c5Var4 == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            c5Var4.o0.a(motionEvent.getX(), motionEvent.getY(), false);
                            playerActivity.V1(false);
                        } else {
                            if (g71Var.k0()) {
                                g71Var.pause();
                            } else {
                                g71Var.f();
                            }
                            playerActivity.N5();
                        }
                        playerActivity.l4(1500L);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.R) {
            case 0:
                xv1.f(motionEvent, "e");
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        switch (this.R) {
            case 1:
                xv1.f(motionEvent, "e");
                PlayerActivity playerActivity = this.S;
                playerActivity.j3 = playerActivity.X1;
                boolean z = playerActivity.m2;
                if (!z || playerActivity.a2) {
                    return true;
                }
                if (!z) {
                    if (!playerActivity.p2) {
                        return true;
                    }
                    c5 c5Var = playerActivity.q0;
                    if (c5Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    if (c5Var.N.getVisibility() == 0) {
                        return true;
                    }
                }
                if (!playerActivity.m2) {
                    if (playerActivity.X1) {
                        playerActivity.k2();
                        return true;
                    }
                    playerActivity.G4();
                    return true;
                }
                c5 c5Var2 = playerActivity.q0;
                if (c5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                if (c5Var2.i.getAlpha() > 0.5f) {
                    c5 c5Var3 = playerActivity.q0;
                    if (c5Var3 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    if (c5Var3.i.getVisibility() == 0) {
                        c5 c5Var4 = playerActivity.q0;
                        if (c5Var4 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAlpha = c5Var4.i.animate().alpha(0.0f);
                        xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
                        e26.a(viewPropertyAnimatorAlpha, 200L).withEndAction(new vz2(1, playerActivity)).start();
                        return true;
                    }
                }
                c5 c5Var5 = playerActivity.q0;
                if (c5Var5 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var5.i.animate().cancel();
                c5 c5Var6 = playerActivity.q0;
                if (c5Var6 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var6.i.setAlpha(1.0f);
                c5 c5Var7 = playerActivity.q0;
                if (c5Var7 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var7.i.setVisibility(0);
                c5 c5Var8 = playerActivity.q0;
                if (c5Var8 != null) {
                    c5Var8.i.bringToFront();
                    return true;
                }
                xv1.q("binding");
                throw null;
            default:
                return super.onSingleTapConfirmed(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        switch (this.R) {
            case 1:
                xv1.f(motionEvent, "e");
                PlayerActivity playerActivity = this.S;
                Handler handler = playerActivity.l3;
                if (playerActivity.a2 || playerActivity.m2) {
                    return false;
                }
                playerActivity.j3 = playerActivity.X1;
                vz2 vz2Var = playerActivity.k3;
                if (vz2Var != null) {
                    handler.removeCallbacks(vz2Var);
                    playerActivity.k3 = null;
                }
                vz2 vz2Var2 = new vz2(23, playerActivity);
                playerActivity.k3 = vz2Var2;
                handler.postDelayed(vz2Var2, playerActivity.m3);
                return false;
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
