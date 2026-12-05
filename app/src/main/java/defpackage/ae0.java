package defpackage;

import android.media.MediaCodec;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ae0 implements Comparator {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ ae0(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                for (df1 df1Var : (df1[]) this.S) {
                    int iB = d76.b((Comparable) df1Var.invoke(obj), (Comparable) df1Var.invoke(obj2));
                    if (iB != 0) {
                        return iB;
                    }
                }
                return 0;
            case 1:
                ib2 ib2Var = (ib2) this.S;
                return ib2Var.a(obj2) - ib2Var.a(obj);
            default:
                lm lmVar = (lm) obj2;
                ((st3) this.S).getClass();
                Class cls = ((lm) obj).a.j;
                int i = 1;
                int i2 = cls == MediaCodec.class ? 2 : cls == y93.class ? 0 : 1;
                Class cls2 = lmVar.a.j;
                if (cls2 == MediaCodec.class) {
                    i = 2;
                } else if (cls2 == y93.class) {
                    i = 0;
                }
                return i2 - i;
        }
    }
}
