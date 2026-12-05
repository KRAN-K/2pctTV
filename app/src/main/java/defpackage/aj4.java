package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class aj4 {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final mc1[] d;
    public int e;

    static {
        int i = lw4.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
    }

    public aj4(String str, mc1... mc1VarArr) {
        r26.c(mc1VarArr.length > 0);
        this.b = str;
        this.d = mc1VarArr;
        this.a = mc1VarArr.length;
        int iH = nl2.h(mc1VarArr[0].m);
        this.c = iH == -1 ? nl2.h(mc1VarArr[0].l) : iH;
        String str2 = mc1VarArr[0].d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i = mc1VarArr[0].f | 16384;
        for (int i2 = 1; i2 < mc1VarArr.length; i2++) {
            String str3 = mc1VarArr[i2].d;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                b(i2, "languages", mc1VarArr[0].d, mc1VarArr[i2].d);
                return;
            } else {
                if (i != (mc1VarArr[i2].f | 16384)) {
                    b(i2, "role flags", Integer.toBinaryString(mc1VarArr[0].f), Integer.toBinaryString(mc1VarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static void b(int i, String str, String str2, String str3) {
        StringBuilder sbT = t00.t("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbT.append(str3);
        sbT.append("' (track ");
        sbT.append(i);
        sbT.append(")");
        qi5.e("TrackGroup", "", new IllegalStateException(sbT.toString()));
    }

    public final int a(mc1 mc1Var) {
        int i = 0;
        while (true) {
            mc1[] mc1VarArr = this.d;
            if (i >= mc1VarArr.length) {
                return -1;
            }
            if (mc1Var == mc1VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        mc1[] mc1VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(mc1VarArr.length);
        for (mc1 mc1Var : mc1VarArr) {
            arrayList.add(mc1Var.c(true));
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && aj4.class == obj.getClass()) {
            aj4 aj4Var = (aj4) obj;
            if (this.b.equals(aj4Var.b) && Arrays.equals(this.d, aj4Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.e == 0) {
            this.e = Arrays.hashCode(this.d) + sc0.c(527, 31, this.b);
        }
        return this.e;
    }
}
