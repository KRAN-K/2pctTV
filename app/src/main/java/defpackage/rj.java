package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rj {
    public boolean a;
    public boolean b;
    public boolean c;

    public sj a() {
        if (this.a || !(this.b || this.c)) {
            return new sj(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }

    public boolean b() {
        return (this.c || this.b) && this.a;
    }

    public void c(ArrayList arrayList) {
        if ((this.a || this.b || this.c) && arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((zs0) obj).a();
            }
            ej5.a("ForceCloseDeferrableSurface");
        }
    }
}
