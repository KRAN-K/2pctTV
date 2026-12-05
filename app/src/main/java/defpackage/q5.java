package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ve0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ j5 d;

    public /* synthetic */ q5(ve0 ve0Var, String str, j5 j5Var, int i) {
        this.a = i;
        this.b = ve0Var;
        this.c = str;
        this.d = j5Var;
    }

    public final void a(Object obj) throws Exception {
        switch (this.a) {
            case 0:
                ve0 ve0Var = this.b;
                LinkedHashMap linkedHashMap = ve0Var.b;
                ArrayList arrayList = ve0Var.d;
                String str = this.c;
                Object obj2 = linkedHashMap.get(str);
                j5 j5Var = this.d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + j5Var + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    ve0Var.b(iIntValue, j5Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ve0 ve0Var2 = this.b;
                ArrayList arrayList2 = ve0Var2.d;
                LinkedHashMap linkedHashMap2 = ve0Var2.b;
                String str2 = this.c;
                Object obj3 = linkedHashMap2.get(str2);
                j5 j5Var2 = this.d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + j5Var2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str2);
                try {
                    ve0Var2.b(iIntValue2, j5Var2, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str2);
                    throw e2;
                }
        }
    }

    public final void b() {
        switch (this.a) {
            case 0:
                this.b.e(this.c);
                break;
            default:
                this.b.e(this.c);
                break;
        }
    }
}
