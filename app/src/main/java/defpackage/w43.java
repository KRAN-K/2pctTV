package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w43 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ th3 U;

    public /* synthetic */ w43(int i, PlayerActivity playerActivity, th3 th3Var, int i2) {
        this.R = i2;
        this.S = i;
        this.T = playerActivity;
        this.U = th3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                int i = this.S;
                PlayerActivity playerActivity = this.T;
                th3 th3Var = this.U;
                if (i == playerActivity.o4 && !th3Var.R && !playerActivity.p2) {
                    playerActivity.m1();
                    playerActivity.D5("vidnest-render-gone");
                    break;
                }
                break;
            case 1:
                int i2 = this.S;
                PlayerActivity playerActivity2 = this.T;
                th3 th3Var2 = this.U;
                if (i2 == playerActivity2.o4 && !th3Var2.R && !playerActivity2.p2) {
                    playerActivity2.m1();
                    playerActivity2.D5("vidnest-error");
                    break;
                }
                break;
            case 2:
                int i3 = this.S;
                PlayerActivity playerActivity3 = this.T;
                th3 th3Var3 = this.U;
                if (i3 == playerActivity3.o4 && !th3Var3.R && !playerActivity3.p2) {
                    playerActivity3.m1();
                    playerActivity3.D5("vidcore-error");
                    break;
                }
                break;
            case 3:
                int i4 = this.S;
                PlayerActivity playerActivity4 = this.T;
                th3 th3Var4 = this.U;
                if (i4 == playerActivity4.o4 && !th3Var4.R && !playerActivity4.p2) {
                    playerActivity4.m1();
                    playerActivity4.D5("vidcore-render-gone");
                    break;
                }
                break;
            case 4:
                int i5 = this.S;
                PlayerActivity playerActivity5 = this.T;
                th3 th3Var5 = this.U;
                if (i5 == playerActivity5.o4 && !th3Var5.R && !playerActivity5.p2) {
                    playerActivity5.m1();
                    playerActivity5.D5("vidlink-render-gone");
                    break;
                }
                break;
            case 5:
                int i6 = this.S;
                PlayerActivity playerActivity6 = this.T;
                th3 th3Var6 = this.U;
                if (i6 == playerActivity6.o4 && !th3Var6.R && !playerActivity6.p2) {
                    playerActivity6.m1();
                    playerActivity6.D5("vidlink-error");
                    break;
                }
                break;
            case 6:
                int i7 = this.S;
                PlayerActivity playerActivity7 = this.T;
                th3 th3Var7 = this.U;
                if (i7 == playerActivity7.o4 && !th3Var7.R && !playerActivity7.p2) {
                    playerActivity7.m1();
                    playerActivity7.D5("generic-render-gone");
                    break;
                }
                break;
            case 7:
                int i8 = this.S;
                PlayerActivity playerActivity8 = this.T;
                th3 th3Var8 = this.U;
                if (i8 == playerActivity8.o4 && !th3Var8.R && !playerActivity8.p2) {
                    playerActivity8.m1();
                    playerActivity8.D5("generic-error");
                    break;
                }
                break;
            case 8:
                int i9 = this.S;
                PlayerActivity playerActivity9 = this.T;
                th3 th3Var9 = this.U;
                if (i9 == playerActivity9.o4 && !th3Var9.R && !playerActivity9.p2) {
                    playerActivity9.m1();
                    playerActivity9.D5("videasy-render-gone");
                    break;
                }
                break;
            default:
                int i10 = this.S;
                PlayerActivity playerActivity10 = this.T;
                th3 th3Var10 = this.U;
                if (i10 == playerActivity10.o4 && !th3Var10.R && !playerActivity10.p2) {
                    playerActivity10.m1();
                    playerActivity10.D5("videasy-error");
                    break;
                }
                break;
        }
    }
}
