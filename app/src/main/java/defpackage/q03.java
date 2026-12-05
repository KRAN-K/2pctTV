package defpackage;

import java.util.ArrayList;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q03 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ StreamSource T;
    public final /* synthetic */ int U;
    public final /* synthetic */ th3 V;
    public final /* synthetic */ StreamSource W;

    public /* synthetic */ q03(int i, PlayerActivity playerActivity, th3 th3Var, StreamSource streamSource, StreamSource streamSource2, int i2) {
        this.R = i2;
        this.U = i;
        this.S = playerActivity;
        this.V = th3Var;
        this.T = streamSource;
        this.W = streamSource2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.R) {
            case 0:
                int i2 = this.U;
                PlayerActivity playerActivity = this.S;
                th3 th3Var = this.V;
                StreamSource streamSource = this.T;
                StreamSource streamSource2 = this.W;
                mi3 mi3Var = PlayerActivity.b9;
                if (i2 == playerActivity.o4 && !th3Var.R) {
                    th3Var.R = true;
                    ArrayList arrayList = playerActivity.C0;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            StreamSource streamSource3 = (StreamSource) obj;
                            if (!xv1.a(streamSource3.getProvider(), streamSource2.getProvider()) || !xv1.a(streamSource3.getUrl(), streamSource2.getUrl())) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i != -1) {
                        playerActivity.C0.set(i, streamSource);
                        if (playerActivity.D1 == i) {
                            playerActivity.D1 = i;
                        }
                    } else {
                        playerActivity.C0.add(streamSource);
                    }
                    playerActivity.q3(streamSource, i2);
                    break;
                }
                break;
            case 1:
                PlayerActivity playerActivity2 = this.S;
                StreamSource streamSource4 = this.T;
                int i4 = this.U;
                th3 th3Var2 = this.V;
                StreamSource streamSource5 = this.W;
                mi3 mi3Var2 = PlayerActivity.b9;
                StreamSource streamSourceA1 = playerActivity2.a1(streamSource4);
                playerActivity2.runOnUiThread(new q03(i4, playerActivity2, th3Var2, streamSourceA1 == null ? streamSource4 : streamSourceA1, streamSource5, 2));
                break;
            case 2:
                int i5 = this.U;
                PlayerActivity playerActivity3 = this.S;
                th3 th3Var3 = this.V;
                StreamSource streamSource6 = this.T;
                StreamSource streamSource7 = this.W;
                if (i5 == playerActivity3.o4 && !th3Var3.R) {
                    th3Var3.R = true;
                    ArrayList arrayList2 = playerActivity3.C0;
                    int size2 = arrayList2.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            Object obj2 = arrayList2.get(i6);
                            i6++;
                            if (!xv1.a(((StreamSource) obj2).getUrl(), streamSource7.getUrl())) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i != -1) {
                        playerActivity3.C0.set(i, streamSource6);
                        playerActivity3.D1 = i;
                    } else {
                        playerActivity3.C0.add(streamSource6);
                        playerActivity3.D1 = jc0.u(playerActivity3.C0);
                    }
                    playerActivity3.q3(streamSource6, i5);
                    break;
                }
                break;
            case 3:
                int i7 = this.U;
                PlayerActivity playerActivity4 = this.S;
                th3 th3Var4 = this.V;
                StreamSource streamSource8 = this.T;
                StreamSource streamSource9 = this.W;
                if (i7 == playerActivity4.o4 && !th3Var4.R) {
                    th3Var4.R = true;
                    ArrayList arrayList3 = playerActivity4.C0;
                    int size3 = arrayList3.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size3) {
                            Object obj3 = arrayList3.get(i8);
                            i8++;
                            if (!xv1.a(((StreamSource) obj3).getUrl(), streamSource9.getUrl())) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i != -1) {
                        playerActivity4.C0.set(i, streamSource8);
                        playerActivity4.D1 = i;
                    } else {
                        playerActivity4.C0.add(streamSource8);
                        playerActivity4.D1 = jc0.u(playerActivity4.C0);
                    }
                    playerActivity4.q3(streamSource8, i7);
                    break;
                }
                break;
            default:
                int i9 = this.U;
                PlayerActivity playerActivity5 = this.S;
                th3 th3Var5 = this.V;
                StreamSource streamSource10 = this.T;
                StreamSource streamSource11 = this.W;
                if (i9 == playerActivity5.o4 && !th3Var5.R) {
                    th3Var5.R = true;
                    ArrayList arrayList4 = playerActivity5.C0;
                    int size4 = arrayList4.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size4) {
                            Object obj4 = arrayList4.get(i10);
                            i10++;
                            if (!xv1.a(((StreamSource) obj4).getUrl(), streamSource11.getUrl())) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i != -1) {
                        playerActivity5.C0.set(i, streamSource10);
                        playerActivity5.D1 = i;
                    } else {
                        playerActivity5.C0.add(streamSource10);
                        playerActivity5.D1 = jc0.u(playerActivity5.C0);
                    }
                    playerActivity5.q3(streamSource10, i9);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q03(PlayerActivity playerActivity, StreamSource streamSource, int i, th3 th3Var, StreamSource streamSource2) {
        this.R = 1;
        this.S = playerActivity;
        this.T = streamSource;
        this.U = i;
        this.V = th3Var;
        this.W = streamSource2;
    }
}
