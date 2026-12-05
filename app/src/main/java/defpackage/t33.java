package defpackage;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t33 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerActivity b;

    public /* synthetic */ t33(int i, PlayerActivity playerActivity) {
        this.a = i;
        this.b = playerActivity;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object objA;
        MovieInfo movieInfo;
        int i = this.a;
        String action = null;
        PlayerActivity playerActivity = this.b;
        switch (i) {
            case 0:
                action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1295141085) {
                        if (iHashCode != -1053772375) {
                            if (iHashCode == -1053649055 && action.equals("org.clipbox.player.cast.STOP")) {
                                mi3 mi3Var = PlayerActivity.b9;
                                playerActivity.p5();
                            }
                            break;
                        } else if (action.equals("org.clipbox.player.cast.OPEN")) {
                            try {
                                Object systemService = playerActivity.getSystemService("activity");
                                xv1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                                ((ActivityManager) systemService).moveTaskToFront(playerActivity.getTaskId(), 0);
                                objA = Integer.valueOf(Log.d("PlayerActivity", "cast notification: fronted task " + playerActivity.getTaskId()));
                            } catch (Throwable th) {
                                objA = o56.a(th);
                            }
                            Throwable thA = em3.a(objA);
                            if (thA != null) {
                                thA.toString();
                            }
                            break;
                        }
                    } else {
                        if (action.equals("org.clipbox.player.cast.PLAYPAUSE")) {
                            mi3 mi3Var2 = PlayerActivity.b9;
                            playerActivity.z5();
                        }
                        break;
                    }
                }
                break;
            default:
                if (intent != null) {
                    try {
                        action = intent.getAction();
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                }
                if (xv1.a(action, playerActivity.m7)) {
                    g71 g71Var = playerActivity.t0;
                    if (g71Var != null) {
                        if (g71Var.k0()) {
                            g71Var.pause();
                        } else {
                            g71Var.f();
                        }
                    }
                    playerActivity.N5();
                    playerActivity.M5();
                    break;
                } else if (xv1.a(action, playerActivity.n7)) {
                    MovieInfo movieInfo2 = playerActivity.c3;
                    if (movieInfo2 != null && xv1.a(movieInfo2.getType(), "tv") && movieInfo2.getSeason() != null && movieInfo2.getEpisode() != null && movieInfo2.getEpisode().intValue() > 1) {
                        playerActivity.p0(movieInfo2.getSeason().intValue(), movieInfo2.getEpisode().intValue() - 1);
                        break;
                    }
                } else if (xv1.a(action, playerActivity.o7) && (movieInfo = playerActivity.c3) != null && xv1.a(movieInfo.getType(), "tv") && movieInfo.getSeason() != null && movieInfo.getEpisode() != null) {
                    playerActivity.e2();
                    break;
                }
                break;
        }
    }
}
