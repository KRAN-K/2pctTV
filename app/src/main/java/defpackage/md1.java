package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class md1 implements vo3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ md1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.vo3
    public final Bundle a() {
        qw2[] qw2VarArr;
        switch (this.a) {
            case 0:
                return ((ud1) this.b).S();
            default:
                qc0 qc0Var = (qc0) this.b;
                for (Map.Entry entry : q82.l((LinkedHashMap) qc0Var.V).entrySet()) {
                    String str = (String) entry.getKey();
                    e04 e04Var = (e04) ((do2) entry.getValue());
                    e04Var.getClass();
                    Object obj = e04.e.get(e04Var);
                    if (obj == kj5.a) {
                        obj = null;
                    }
                    qc0Var.l(obj, str);
                }
                for (Map.Entry entry2 : q82.l((LinkedHashMap) qc0Var.T).entrySet()) {
                    qc0Var.l(((vo3) entry2.getValue()).a(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) qc0Var.S;
                if (linkedHashMap.isEmpty()) {
                    qw2VarArr = new qw2[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new qw2((String) entry3.getKey(), entry3.getValue()));
                    }
                    qw2VarArr = (qw2[]) arrayList.toArray(new qw2[0]);
                }
                return t46.b((qw2[]) Arrays.copyOf(qw2VarArr, qw2VarArr.length));
        }
    }
}
