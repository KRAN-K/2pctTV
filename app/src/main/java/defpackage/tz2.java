package defpackage;

import java.util.ArrayList;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tz2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ StreamSource U;
    public final /* synthetic */ StreamSource V;

    public /* synthetic */ tz2(int i, PlayerActivity playerActivity, StreamSource streamSource, StreamSource streamSource2, int i2) {
        this.R = i2;
        this.S = i;
        this.T = playerActivity;
        this.U = streamSource;
        this.V = streamSource2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.R) {
            case 0:
                int i2 = this.S;
                PlayerActivity playerActivity = this.T;
                StreamSource streamSource = this.U;
                StreamSource streamSource2 = this.V;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                xv1.f(streamSource2, "$src");
                if (i2 == playerActivity.o4 && !playerActivity.isFinishing()) {
                    if (streamSource == null) {
                        streamSource = streamSource2;
                    }
                    playerActivity.q3(streamSource, i2);
                    break;
                }
                break;
            case 1:
                int i3 = this.S;
                PlayerActivity playerActivity2 = this.T;
                StreamSource streamSource3 = this.U;
                StreamSource streamSource4 = this.V;
                mi3 mi3Var2 = PlayerActivity.b9;
                if (i3 == playerActivity2.o4) {
                    ArrayList arrayList = playerActivity2.C0;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            StreamSource streamSource5 = (StreamSource) obj;
                            if (!xv1.a(streamSource5.getProvider(), streamSource4.getProvider()) || !xv1.a(streamSource5.getUrl(), streamSource4.getUrl())) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i != -1) {
                        playerActivity2.C0.set(i, streamSource3);
                        if (playerActivity2.D1 == i) {
                            playerActivity2.D1 = i;
                        }
                    } else {
                        playerActivity2.C0.add(streamSource3);
                    }
                    playerActivity2.q3(streamSource3, i3);
                    break;
                }
                break;
            default:
                int i5 = this.S;
                PlayerActivity playerActivity3 = this.T;
                StreamSource streamSource6 = this.U;
                StreamSource streamSource7 = this.V;
                mi3 mi3Var3 = PlayerActivity.b9;
                if (i5 == playerActivity3.o4) {
                    ArrayList arrayList2 = playerActivity3.C0;
                    int size2 = arrayList2.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            Object obj2 = arrayList2.get(i6);
                            i6++;
                            StreamSource streamSource8 = (StreamSource) obj2;
                            if (!xv1.a(streamSource8.getProvider(), streamSource7.getProvider()) || !xv1.a(streamSource8.getUrl(), streamSource7.getUrl())) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i != -1) {
                        playerActivity3.C0.set(i, streamSource6);
                        if (playerActivity3.D1 == i) {
                            playerActivity3.D1 = i;
                        }
                    } else {
                        playerActivity3.C0.add(streamSource6);
                    }
                    playerActivity3.q3(streamSource6, i5);
                    break;
                }
                break;
        }
    }
}
