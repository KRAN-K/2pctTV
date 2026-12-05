package defpackage;

import android.os.Bundle;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qe0 implements pu2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zc b;

    public /* synthetic */ qe0(zc zcVar, int i) {
        this.a = i;
        this.b = zcVar;
    }

    @Override // defpackage.pu2
    public final void a(ye0 ye0Var) {
        switch (this.a) {
            case 0:
                xv1.f(ye0Var, TranslateLanguage.ITALIAN);
                zc zcVar = this.b;
                Bundle bundleG = ((t65) zcVar.U.S).g("android:support:activity-result");
                if (bundleG != null) {
                    ve0 ve0Var = zcVar.Z;
                    LinkedHashMap linkedHashMap = ve0Var.b;
                    LinkedHashMap linkedHashMap2 = ve0Var.a;
                    Bundle bundle = ve0Var.g;
                    ArrayList<Integer> integerArrayList = bundleG.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleG.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleG.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            ve0Var.d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = bundleG.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i = 0; i < size; i++) {
                            String str = stringArrayList.get(i);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    ft4.a(linkedHashMap2);
                                    linkedHashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            xv1.e(num2, "rcs[i]");
                            int iIntValue = num2.intValue();
                            String str2 = stringArrayList.get(i);
                            xv1.e(str2, "keys[i]");
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                            ve0Var.b.put(str3, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                gd1 gd1Var = (gd1) this.b.k0.S;
                gd1Var.U.b(gd1Var, gd1Var, null);
                break;
        }
    }
}
