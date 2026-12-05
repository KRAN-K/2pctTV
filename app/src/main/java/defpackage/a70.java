package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a70 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ List c;

    public /* synthetic */ a70(ArrayList arrayList, Object obj, int i) {
        this.a = i;
        this.c = arrayList;
        this.b = obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static kc4 c(String str) {
        xv1.f(str, "javaName");
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return kc4.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return kc4.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return kc4.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return kc4.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return kc4.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                return xv1.a(((ArrayList) this.c).get(i), ((List) this.b).get(i2));
            case 1:
                return xv1.a(((List) this.b).get(i), this.c.get(i2));
            default:
                return xv1.a(((ArrayList) this.c).get(i), ((lo4) this.b).A0.get(i2));
        }
    }

    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.c;
                int id = ((TmdbMovie) arrayList.get(i)).getId();
                List list = (List) this.b;
                return id == ((TmdbMovie) list.get(i2)).getId() && xv1.a(((TmdbMovie) arrayList.get(i)).getMediaType(), ((TmdbMovie) list.get(i2)).getMediaType());
            case 1:
                List list2 = (List) this.b;
                int i3 = ((rs3) list2.get(i)).e;
                List list3 = this.c;
                return i3 == ((rs3) list3.get(i2)).e && ((rs3) list2.get(i)).f == ((rs3) list3.get(i2)).f && ((rs3) list2.get(i)).h == ((rs3) list3.get(i2)).h && ((rs3) list2.get(i)).i == ((rs3) list3.get(i2)).i;
            default:
                lo4 lo4Var = (lo4) this.b;
                Object obj = ((ArrayList) this.c).get(i);
                xv1.e(obj, "get(...)");
                return xv1.a(lo4.c0((TmdbMovie) obj), lo4.c0((TmdbMovie) lo4Var.A0.get(i2)));
        }
    }

    public final int d() {
        switch (this.a) {
            case 0:
                return ((List) this.b).size();
            case 1:
                return this.c.size();
            default:
                return ((lo4) this.b).A0.size();
        }
    }

    public final int e() {
        switch (this.a) {
            case 0:
                return ((ArrayList) this.c).size();
            case 1:
                return ((List) this.b).size();
            default:
                return ((ArrayList) this.c).size();
        }
    }

    public a70(List list, List list2) {
        this.a = 1;
        this.b = list;
        this.c = list2;
    }
}
