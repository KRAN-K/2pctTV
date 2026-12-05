package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tg5 implements at2 {
    public final /* synthetic */ int a;

    public /* synthetic */ tg5(int i) {
        this.a = i;
    }

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                bt2 bt2Var = (bt2) obj2;
                bt2Var.add(xg5.g, entry.getKey());
                bt2Var.add(xg5.h, entry.getValue());
                return;
            default:
                throw new o31("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
