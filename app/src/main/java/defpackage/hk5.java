package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hk5 extends gk5 {
    public static final /* synthetic */ int C = 0;

    @Override // defpackage.gk5
    public final ArrayList h(sm5 sm5Var, Context context, sb6 sb6Var, ov5 ov5Var) {
        long j;
        sm5Var.getClass();
        int iA = sm5Var.a();
        ArrayList arrayList = new ArrayList();
        if (!sm5Var.p) {
            sb6Var.i(16384L);
            return arrayList;
        }
        bo5 bo5Var = new bo5(sm5Var, sb6Var, iA, context, ov5Var);
        int i = iA;
        arrayList.add(bo5Var);
        sb6 sb6Var2 = sb6Var;
        arrayList.add(new jo5(sm5Var, sb6Var, gk5.z, i));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 2));
        fp5 fp5Var = new fp5(sm5Var, "tPxcLkiesd8JzrYIyuRbLGxWAQfsX+C1jrJaS2rsRu6lU/ve1b9hEzSSzo6VwqXx", "0RWQk7vrKrAXtxwBYq7T9nI/JnUnK0yiZtx30+mk7/g=", sb6Var2, i, 31);
        fp5Var.i = null;
        arrayList.add(fp5Var);
        arrayList.add(new go5(sm5Var, "5BhEc19mhLCb3gixLpO/usqpdcrz8iDHUvKRNr8tUAX9rUzF0wog6vEOJrftvcpW", "yZHUQ89G8fTgEsMNs0hBrXwZIrb4VL1iE12C/t/Y3UE=", sb6Var2, i, 33, 3));
        arrayList.add(new zn5(sm5Var, sb6Var2, i, context));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 6));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 8));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 9));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 0));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 1));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 12));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 5));
        arrayList.add(new go5(sm5Var, sb6Var2, i, 11));
        arrayList.add(new ip5(sm5Var, sb6Var2, i));
        sr5 sr5Var = at5.s;
        ws5 ws5Var = pr5.d.c;
        if (((Boolean) ws5Var.a(sr5Var)).booleanValue()) {
            tn5 tn5Var = gk5.B;
            long j2 = -1;
            if (tn5Var != null) {
                long j3 = tn5Var.d ? tn5Var.b - tn5Var.a : -1L;
                long j4 = tn5Var.c;
                tn5Var.c = -1L;
                j2 = j3;
                j = j4;
            } else {
                j = -1;
            }
            uo5 uo5Var = new uo5(sm5Var, sb6Var2, i, gk5.A, j2, j);
            sb6Var2 = sb6Var2;
            i = i;
            arrayList.add(uo5Var);
        }
        if (((Boolean) ws5Var.a(at5.r)).booleanValue()) {
            arrayList.add(new go5(sm5Var, "WepZYnT/MXyJE28LKN26NT6D3mAA2J2spDFApE1ixrQxTNXRg7wshW7BC/EU90LT", "sjYkfzJTuYKxh1jvZaP9n5dx9JGmzJotOUC/vdvgi4M=", sb6Var2, i, 73, 10));
        }
        arrayList.add(new go5(sm5Var, "AZwRbSS9Tjg/vY6NNyDfd3mU35mZBbQduzRpliDRt3qUNjlKylmreq0JkiCiO6dF", "lsjUo68NMWNsPUz4dBIEYtWAZHRXaEljQLBgt48XQs4=", sb6Var2, i, 76, 7));
        if (((Boolean) ws5Var.a(at5.v)).booleanValue()) {
            arrayList.add(new go5(sm5Var, sb6Var2, i, 4));
        }
        return arrayList;
    }
}
