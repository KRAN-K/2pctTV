package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class rz1 {
    static {
        Pattern.compile("\\\\.");
        Pattern.compile("[\\\\\"/\b\f\n\r\t]");
    }

    public static boolean a(Object obj, Object obj2) {
        int i;
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj != null && obj2 != null) {
            try {
                if ((obj instanceof tw1) && (obj2 instanceof tw1)) {
                    tw1 tw1Var = (tw1) obj;
                    tw1 tw1Var2 = (tw1) obj2;
                    HashMap map = tw1Var2.a;
                    if (tw1Var.a.size() == map.size()) {
                        Iterator itN = tw1Var.n();
                        while (itN.hasNext()) {
                            String str = (String) itN.next();
                            if (map.containsKey(str)) {
                                k26.h(str);
                                if (a(tw1Var.b(str), tw1Var2.b(str))) {
                                }
                            }
                        }
                        return true;
                    }
                } else {
                    if (!(obj instanceof rw1) || !(obj2 instanceof rw1)) {
                        return obj.equals(obj2);
                    }
                    rw1 rw1Var = (rw1) obj;
                    ArrayList arrayList = rw1Var.R;
                    rw1 rw1Var2 = (rw1) obj2;
                    if (arrayList.size() == rw1Var2.R.size()) {
                        for (0; i < arrayList.size(); i + 1) {
                            i = a(rw1Var.get(i), rw1Var2.get(i)) ? i + 1 : 0;
                        }
                        return true;
                    }
                }
            } catch (sw1 unused) {
            }
        }
        return false;
    }
}
