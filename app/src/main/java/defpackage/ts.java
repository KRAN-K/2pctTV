package defpackage;

import android.util.Size;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ts implements Comparator {
    public final /* synthetic */ int R;

    public /* synthetic */ ts(int i) {
        this.R = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int length;
        int length2;
        switch (this.R) {
            case 0:
                length = ((mc1) obj2).i;
                length2 = ((mc1) obj).i;
                break;
            case 1:
                et etVar = (et) obj;
                et etVar2 = (et) obj2;
                int iCompare = Integer.compare(etVar.c, etVar2.c);
                return iCompare != 0 ? iCompare : etVar.b.compareTo(etVar2.b);
            case 2:
                return Integer.compare(((h70) obj2).b, ((h70) obj).b);
            case 3:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 4:
                return Integer.compare(((ns0) ((List) obj).get(0)).W, ((ns0) ((List) obj2).get(0)).W);
            case 5:
                return ((ms0) Collections.max((List) obj)).compareTo((ms0) Collections.max((List) obj2));
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i = 9;
                return xd0.f(vs0.c((vs0) Collections.max(list, new ts(8)), (vs0) Collections.max(list2, new ts(8)))).a(list.size(), list2.size()).b((vs0) Collections.max(list, new ts(i)), (vs0) Collections.max(list2, new ts(i)), new ts(i)).e();
            case 7:
                return ((ss0) ((List) obj).get(0)).compareTo((ss0) ((List) obj2).get(0));
            case 8:
                return vs0.c((vs0) obj, (vs0) obj2);
            case 9:
                vs0 vs0Var = (vs0) obj;
                vs0 vs0Var2 = (vs0) obj2;
                boolean z = vs0Var.V;
                int i2 = vs0Var.a0;
                ov2 ov2VarA = (z && vs0Var.Y) ? ws0.j : ws0.j.a();
                boolean z2 = vs0Var.W.y;
                zd0 zd0VarB = zd0.a;
                if (z2) {
                    zd0VarB = zd0VarB.b(Integer.valueOf(i2), Integer.valueOf(vs0Var2.a0), ws0.j.a());
                }
                return zd0VarB.b(Integer.valueOf(vs0Var.b0), Integer.valueOf(vs0Var2.b0), ov2VarA).b(Integer.valueOf(i2), Integer.valueOf(vs0Var2.a0), ov2VarA).e();
            case 10:
                length = ((String) obj2).length();
                length2 = ((String) obj).length();
                break;
            case 11:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    byte b = bArr[i3];
                    byte b2 = bArr2[i3];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 12:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            case 13:
                return ((pl) obj).a.compareTo(((pl) obj2).a);
            case 14:
                return ((ww3) obj).a - ((ww3) obj2).a;
            case 15:
                return Float.compare(((ww3) obj).c, ((ww3) obj2).c);
            case 16:
                return Integer.compare(((c45) obj).a.b, ((c45) obj2).a.b);
            default:
                return Long.compare(((b45) obj).b, ((b45) obj2).b);
        }
        return length - length2;
    }
}
