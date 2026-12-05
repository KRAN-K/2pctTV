package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ax0 implements Cloneable {
    public f41 R;
    public Charset S;
    public boolean T;
    public int U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ax0 clone() {
        try {
            ax0 ax0Var = (ax0) super.clone();
            String strName = this.S.name();
            ax0Var.getClass();
            ax0Var.S = Charset.forName(strName);
            ax0Var.R = f41.valueOf(this.R.name());
            return ax0Var;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
