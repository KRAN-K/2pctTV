package defpackage;

import android.net.Uri;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nq0 implements x71 {
    public static final int[] V = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final rt0 W = new rt0(new wo0(22));
    public static final rt0 X = new rt0(new wo0(23));
    public dj3 R;
    public int U;
    public gl0 T = new gl0(3);
    public boolean S = true;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new j2());
                break;
            case 1:
                arrayList.add(new l2());
                break;
            case 2:
                arrayList.add(new v8(0));
                break;
            case 3:
                arrayList.add(new q9());
                break;
            case 4:
                u71 u71VarV = W.v(0);
                if (u71VarV == null) {
                    arrayList.add(new ya1());
                } else {
                    arrayList.add(u71VarV);
                }
                break;
            case 5:
                arrayList.add(new pb1());
                break;
            case 6:
                arrayList.add(new ja2(this.T, this.S ? 0 : 2));
                break;
            case 7:
                arrayList.add(new en2(0));
                break;
            case 8:
                gl0 gl0Var = this.T;
                int i2 = this.S ? 0 : 32;
                qt1 qt1Var = st1.S;
                arrayList.add(new je1(gl0Var, i2, null, dj3.V, null));
                arrayList.add(new gn2(this.T, this.S ? 0 : 16));
                break;
            case 9:
                arrayList.add(new kt2());
                break;
            case 10:
                arrayList.add(new ee3());
                break;
            case 11:
                if (this.R == null) {
                    qt1 qt1Var2 = st1.S;
                    this.R = dj3.V;
                }
                arrayList.add(new al4(1, !this.S ? 1 : 0, this.T, new xb4(0L), new jf4(0, this.R, 4)));
                break;
            case 12:
                arrayList.add(new g35());
                break;
            case 14:
                arrayList.add(new qr0(this.U));
                break;
            case 15:
                u71 u71VarV2 = X.v(new Object[0]);
                if (u71VarV2 != null) {
                    arrayList.add(u71VarV2);
                }
                break;
            case 16:
                arrayList.add(new dn(!this.S ? 1 : 0, this.T));
                break;
            case 17:
                arrayList.add(new ru(1));
                break;
            case 18:
                arrayList.add(new gn(2));
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                arrayList.add(new ru(0));
                break;
            case 20:
                arrayList.add(new gn(1));
                break;
            case 21:
                arrayList.add(new gn(0));
                break;
        }
    }

    @Override // defpackage.x71
    public final synchronized u71[] c() {
        return g(Uri.EMPTY, new HashMap());
    }

    @Override // defpackage.x71
    public final void d(boolean z) {
        synchronized (this) {
            this.S = z;
        }
    }

    @Override // defpackage.x71
    public final synchronized u71[] g(Uri uri, Map map) {
        u71[] u71VarArr;
        try {
            int[] iArr = V;
            ArrayList arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            int iD = wa6.d((list == null || list.isEmpty()) ? null : (String) list.get(0));
            if (iD != -1) {
                a(iD, arrayList);
            }
            int iE = wa6.e(uri);
            if (iE != -1 && iE != iD) {
                a(iE, arrayList);
            }
            for (int i = 0; i < 21; i++) {
                int i2 = iArr[i];
                if (i2 != iD && i2 != iE) {
                    a(i2, arrayList);
                }
            }
            u71VarArr = new u71[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                u71 y34Var = (u71) arrayList.get(i3);
                if (this.S && !(y34Var.b() instanceof je1) && !(y34Var.b() instanceof gn2) && !(y34Var.b() instanceof al4) && !(y34Var.b() instanceof dn) && !(y34Var.b() instanceof ja2)) {
                    y34Var = new y34(y34Var, this.T);
                }
                u71VarArr[i3] = y34Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return u71VarArr;
    }

    @Override // defpackage.x71
    public final void j(gl0 gl0Var) {
        synchronized (this) {
            this.T = gl0Var;
        }
    }
}
