package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pe0 implements vo3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zc b;

    public /* synthetic */ pe0(zc zcVar, int i) {
        this.a = i;
        this.b = zcVar;
    }

    @Override // defpackage.vo3
    public final Bundle a() {
        vd1 vd1VarN;
        int i = this.a;
        zc zcVar = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ve0 ve0Var = zcVar.Z;
                ve0Var.getClass();
                LinkedHashMap linkedHashMap = ve0Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(ve0Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(ve0Var.g));
                return bundle;
        }
        do {
            vd1VarN = zcVar.n();
            r22 r22Var = r22.R;
        } while (zc.o(vd1VarN));
        zcVar.l0.d(q22.ON_STOP);
        return new Bundle();
    }
}
