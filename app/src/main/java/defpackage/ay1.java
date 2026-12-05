package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ay1 implements at2 {
    public final /* synthetic */ int a;

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new o31("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                bt2 bt2Var = (bt2) obj2;
                bt2Var.add(cd3.g, entry.getKey());
                bt2Var.add(cd3.h, entry.getValue());
                return;
            default:
                throw new o31("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
