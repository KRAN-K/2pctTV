package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l00 {
    public final Context a;
    public final kj4 b;
    public final ll c;
    public final m30 d;
    public final a30 e;
    public final ArrayList f;
    public final mw0 g;
    public final long h;
    public final HashMap i = new HashMap();

    public l00(Context context, ll llVar, k30 k30Var, long j) throws lu1 {
        String strJ;
        this.a = context;
        this.c = llVar;
        a30 a30VarA = a30.a(context, llVar.b);
        this.e = a30VarA;
        this.g = mw0.b(context);
        try {
            ArrayList arrayList = new ArrayList();
            v06 v06Var = a30VarA.a;
            v06Var.getClass();
            try {
                List<String> listAsList = Arrays.asList(((CameraManager) v06Var.S).getCameraIdList());
                int i = 0;
                if (k30Var == null) {
                    Iterator it = listAsList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                } else {
                    try {
                        strJ = y56.j(a30VarA, k30Var.b(), listAsList);
                    } catch (IllegalStateException unused) {
                        strJ = null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : listAsList) {
                        if (!str.equals(strJ)) {
                            arrayList2.add(b(str));
                        }
                    }
                    ArrayList arrayListA = k30Var.a(arrayList2);
                    int size = arrayListA.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayListA.get(i2);
                        i2++;
                        arrayList.add(((v20) obj).b());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    String str2 = (String) obj2;
                    if (str2.equals("0") || str2.equals("1")) {
                        arrayList3.add(str2);
                    } else if (l56.b(this.e, str2)) {
                        arrayList3.add(str2);
                    } else {
                        ej5.a("Camera2CameraFactory");
                    }
                }
                this.f = arrayList3;
                kj4 kj4Var = new kj4(this.e);
                this.b = kj4Var;
                m30 m30Var = new m30(kj4Var);
                this.d = m30Var;
                ((ArrayList) kj4Var.T).add(m30Var);
                this.h = j;
            } catch (CameraAccessException e) {
                throw new l10(e);
            }
        } catch (l10 e2) {
            throw new lu1(new n30(e2));
        } catch (n30 e3) {
            throw new lu1(e3);
        }
    }

    public final x00 a(String str) throws n30 {
        if (!this.f.contains(str)) {
            throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
        }
        z00 z00VarB = b(str);
        ll llVar = this.c;
        return new x00(this.a, this.e, str, z00VarB, this.b, this.d, llVar.a, llVar.b, this.g, this.h);
    }

    public final z00 b(String str) throws n30 {
        HashMap map = this.i;
        try {
            z00 z00Var = (z00) map.get(str);
            if (z00Var != null) {
                return z00Var;
            }
            z00 z00Var2 = new z00(this.e, str);
            map.put(str, z00Var2);
            return z00Var2;
        } catch (l10 e) {
            throw new n30(e);
        }
    }
}
