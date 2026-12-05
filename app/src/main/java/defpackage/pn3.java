package defpackage;

import android.widget.HorizontalScrollView;
import java.util.ArrayList;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pn3 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;
    public final v54 f;
    public final ArrayList g;
    public boolean h;
    public tz3 i;
    public HorizontalScrollView j;
    public sn3 k;
    public gw l;

    /* JADX WARN: Multi-variable type inference failed */
    public pn3(String str, String str2, int i, int i2, String str3, rf1 rf1Var) {
        xv1.f(str, "title");
        xv1.f(str2, "kind");
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = str3;
        this.f = (v54) rf1Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(6);
        for (int i3 = 0; i3 < 6; i3++) {
            arrayList2.add(new TmdbMovie(-1, "Loading...", null, null, "", "", 0.0d, "", null, 0, false, null, null, 7936, null));
        }
        arrayList.addAll(arrayList2);
        this.g = arrayList;
    }

    public /* synthetic */ pn3(String str, String str2, int i, rf1 rf1Var, int i2) {
        this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i, 1, null, rf1Var);
    }
}
