package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a73 implements Handler.Callback {
    public final p9 R;
    public final gm0 S;
    public xl0 W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final TreeMap V = new TreeMap();
    public final Handler U = lw4.l(this);
    public final tf T = new tf(1);

    public a73(xl0 xl0Var, gm0 gm0Var, p9 p9Var) {
        this.W = xl0Var;
        this.S = gm0Var;
        this.R = p9Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.Z) {
            if (message.what != 1) {
                return false;
            }
            y63 y63Var = (y63) message.obj;
            long j = y63Var.a;
            long j2 = y63Var.b;
            Long lValueOf = Long.valueOf(j2);
            TreeMap treeMap = this.V;
            Long l = (Long) treeMap.get(lValueOf);
            if (l == null) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                return true;
            }
            if (l.longValue() > j) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
            }
        }
        return true;
    }
}
