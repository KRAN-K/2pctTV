package defpackage;

import android.view.View;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ac6 {
    public static final boolean d(hx hxVar) {
        xv1.f(hxVar, "<this>");
        try {
            hx hxVar2 = new hx();
            long j = hxVar.S;
            long j2 = 64;
            if (j <= 64) {
                j2 = j;
            }
            hxVar.r(hxVar2, 0L, j2);
            for (int i = 0; i < 16 && !hxVar2.v(); i++) {
                int iQ = hxVar2.Q();
                if (Character.isISOControl(iQ) && !Character.isWhitespace(iQ)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
        }
    }

    public abstract View f(int i);

    public abstract boolean g();
}
