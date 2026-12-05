package defpackage;

import android.os.SystemClock;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bk1 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ u02 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bk1(bf1 bf1Var, int i) {
        super(0);
        this.R = i;
        switch (i) {
            case 1:
                this.S = (u02) bf1Var;
                super(0);
                break;
            case 2:
                this.S = (u02) bf1Var;
                super(0);
                break;
            case 3:
                this.S = (u02) bf1Var;
                super(0);
                break;
            case 4:
                this.S = (u02) bf1Var;
                super(0);
                break;
            case 5:
                this.S = (u02) bf1Var;
                super(0);
                break;
            default:
                this.S = (u02) bf1Var;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r0v13, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r0v17, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r0v2, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r0v21, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r0v7, types: [bf1, u02] */
    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                try {
                    return (List) this.S.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return j21.R;
                }
            case 1:
                s26.a = SystemClock.elapsedRealtime() + 60000;
                this.S.invoke();
                return pu4.a;
            case 2:
                s26.a = SystemClock.elapsedRealtime() + 60000;
                this.S.invoke();
                return pu4.a;
            case 3:
                this.S.invoke();
                return pu4.a;
            case 4:
                s26.a = SystemClock.elapsedRealtime() + 60000;
                this.S.invoke();
                return pu4.a;
            default:
                s26.a = SystemClock.elapsedRealtime() + 60000;
                this.S.invoke();
                return pu4.a;
        }
    }
}
