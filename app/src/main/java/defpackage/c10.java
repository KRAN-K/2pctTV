package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class c10 {
    public static final c10 a = new c10();

    public void a(xv4 xv4Var, m40 m40Var) {
        n40 n40Var = (n40) xv4Var.b(xv4.G, null);
        mv2 mv2Var = mv2.T;
        pl plVar = n40.h;
        HashSet hashSet = new HashSet();
        co2 co2VarJ = co2.j();
        ArrayList arrayList = new ArrayList();
        fo2 fo2VarA = fo2.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        mv2 mv2VarD = mv2.d(co2VarJ);
        ArrayList arrayList3 = new ArrayList(arrayList);
        x84 x84Var = x84.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = fo2VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        int i = -1;
        new n40(arrayList2, mv2VarD, -1, arrayList3, false, new x84(arrayMap), null);
        if (n40Var != null) {
            i = n40Var.c;
            m40Var.a(n40Var.d);
            mv2Var = n40Var.b;
        }
        m40Var.U = co2.k(mv2Var);
        m40Var.R = ((Integer) xv4Var.b(h10.U, Integer.valueOf(i))).intValue();
        m40Var.b(new l40((CameraCaptureSession.CaptureCallback) xv4Var.b(h10.Y, new b10())));
        m40Var.c(hn3.s(xv4Var).m());
    }
}
