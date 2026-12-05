package defpackage;

import android.os.Bundle;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sg3 implements z22 {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ sg3(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.z22
    public final void d(d32 d32Var, q22 q22Var) {
        View view;
        switch (this.R) {
            case 0:
                wo3 wo3Var = (wo3) this.S;
                if (q22Var != q22.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                d32Var.e().f(this);
                Bundle bundleG = wo3Var.c().g("androidx.savedstate.Restarter");
                if (bundleG == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleG.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                int size = stringArrayList.size();
                int i = 0;
                while (i < size) {
                    String str = stringArrayList.get(i);
                    i++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, sg3.class.getClassLoader()).asSubclass(uo3.class);
                        xv1.c(clsAsSubclass);
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                xv1.c(objNewInstance);
                                if (!(wo3Var instanceof o05)) {
                                    throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + wo3Var).toString());
                                }
                                n05 n05VarB = ((o05) wo3Var).b();
                                t65 t65VarC = wo3Var.c();
                                n05VarB.getClass();
                                LinkedHashMap linkedHashMap = n05VarB.a;
                                for (String str3 : new HashSet(linkedHashMap.keySet())) {
                                    xv1.f(str3, "key");
                                    j05 j05Var = (j05) linkedHashMap.get(str3);
                                    if (j05Var != null) {
                                        hi5.a(j05Var, t65VarC, wo3Var.e());
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    t65VarC.v();
                                }
                            } catch (Exception e) {
                                throw new RuntimeException(t00.z("Failed to instantiate ", str2), e);
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        throw new RuntimeException(cd2.p("Class ", str2, " wasn't found"), e3);
                    }
                }
                return;
            case 1:
                zc zcVar = (zc) this.S;
                if (zcVar.V == null) {
                    te0 te0Var = (te0) zcVar.getLastNonConfigurationInstance();
                    if (te0Var != null) {
                        zcVar.V = te0Var.a;
                    }
                    if (zcVar.V == null) {
                        zcVar.V = new n05();
                    }
                }
                zcVar.R.f(this);
                return;
            case 2:
                new HashMap();
                vg1[] vg1VarArr = (vg1[]) this.S;
                if (vg1VarArr.length > 0) {
                    vg1 vg1Var = vg1VarArr[0];
                    throw null;
                }
                if (vg1VarArr.length <= 0) {
                    return;
                }
                vg1 vg1Var2 = vg1VarArr[0];
                throw null;
            case 3:
                if (q22Var != q22.ON_STOP || (view = ((ed1) this.S).v0) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            default:
                if (q22Var != q22.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + q22Var).toString());
                }
                d32Var.e().f(this);
                ((so3) this.S).b();
                return;
        }
    }
}
