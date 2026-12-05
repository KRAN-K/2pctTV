package defpackage;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oz2 {
    public static final oz2 b;
    public static final String c;
    public final db1 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        r26.g(!false);
        b = new oz2(new db1(sparseBooleanArray));
        int i = lw4.a;
        c = Integer.toString(0, 36);
    }

    public oz2(db1 db1Var) {
        this.a = db1Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            db1 db1Var = this.a;
            if (i >= db1Var.a.size()) {
                bundle.putIntegerArrayList(c, arrayList);
                return bundle;
            }
            arrayList.add(Integer.valueOf(db1Var.b(i)));
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oz2) {
            return this.a.equals(((oz2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
