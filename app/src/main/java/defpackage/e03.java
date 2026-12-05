package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.button.MaterialButton;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e03 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ int T;

    public /* synthetic */ e03(int i, int i2, PlayerActivity playerActivity) {
        this.R = i2;
        this.S = playerActivity;
        this.T = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaterialButton materialButton;
        g71 g71Var;
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                int i = this.T;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                if (playerActivity.o4 == i) {
                    playerActivity.m1();
                    return;
                }
                return;
            case 1:
                PlayerActivity playerActivity2 = this.S;
                int i2 = this.T;
                mi3 mi3Var2 = PlayerActivity.b9;
                if (playerActivity2.H3 || i2 != playerActivity2.G3) {
                    return;
                }
                c5 c5Var = playerActivity2.q0;
                if (c5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var.I.setVisibility(8);
                c5 c5Var2 = playerActivity2.q0;
                if (c5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var2.I.setAlpha(1.0f);
                playerActivity2.K3 = -1;
                playerActivity2.L3 = null;
                playerActivity2.M3 = 0;
                return;
            case 2:
                PlayerActivity playerActivity3 = this.S;
                int i3 = this.T;
                mi3 mi3Var3 = PlayerActivity.b9;
                c5 c5Var3 = playerActivity3.q0;
                if (c5Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                if (c5Var3.N.getVisibility() == 0) {
                    ViewGroup viewGroup = (ViewGroup) playerActivity3.findViewById(R.id.content);
                    if ((viewGroup != null ? viewGroup.findViewById(org.clipbox.player.R.id.tvChooserRoot) : null) == null) {
                        ViewGroup viewGroup2 = (ViewGroup) playerActivity3.findViewById(R.id.content);
                        if ((viewGroup2 != null ? viewGroup2.findViewById(org.clipbox.player.R.id.tvSheetRoot) : null) == null) {
                            View currentFocus = playerActivity3.getCurrentFocus();
                            if (currentFocus != null) {
                                c5 c5Var4 = playerActivity3.q0;
                                if (c5Var4 == null) {
                                    xv1.q("binding");
                                    throw null;
                                }
                                if (currentFocus != c5Var4.L) {
                                    boolean z = xn4.a;
                                    if (xn4.o(currentFocus, c5Var4.N)) {
                                        return;
                                    }
                                }
                            }
                            c5 c5Var5 = playerActivity3.q0;
                            if (c5Var5 == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            if (c5Var5.O.getVisibility() == 0) {
                                c5 c5Var6 = playerActivity3.q0;
                                if (c5Var6 == null) {
                                    xv1.q("binding");
                                    throw null;
                                }
                                materialButton = c5Var6.O;
                            } else {
                                c5 c5Var7 = playerActivity3.q0;
                                if (c5Var7 == null) {
                                    xv1.q("binding");
                                    throw null;
                                }
                                if (c5Var7.e0.getVisibility() != 0) {
                                    return;
                                }
                                c5 c5Var8 = playerActivity3.q0;
                                if (c5Var8 == null) {
                                    xv1.q("binding");
                                    throw null;
                                }
                                materialButton = c5Var8.e0;
                            }
                            materialButton.requestFocus();
                            return;
                        }
                    }
                    if (i3 < 12) {
                        playerActivity3.g3(i3 + 1);
                        return;
                    }
                    return;
                }
                return;
            default:
                int i4 = this.T;
                PlayerActivity playerActivity4 = this.S;
                if (i4 == playerActivity4.p4 && (g71Var = playerActivity4.t0) != null && g71Var.e() == 3 && g71Var.s()) {
                    g71Var.F1();
                    if (g71Var.c1.a != 0 || g71Var.P0() >= 100) {
                        return;
                    }
                    playerActivity4.p2 = false;
                    playerActivity4.q2 = false;
                    playerActivity4.D5("player-state-idle");
                    return;
                }
                return;
        }
    }

    public /* synthetic */ e03(int i, PlayerActivity playerActivity) {
        this.R = 3;
        this.T = i;
        this.S = playerActivity;
    }
}
