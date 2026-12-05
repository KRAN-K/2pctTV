package defpackage;

import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nr3 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nr3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((f11) this.b).add((c11) obj);
                break;
            default:
                ((w84) obj).T = (String) ((Map.Entry) this.b).getKey();
                break;
        }
    }
}
