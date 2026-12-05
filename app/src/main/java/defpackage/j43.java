package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j43 implements Comparator {
    public final /* synthetic */ int R;
    public final /* synthetic */ xh3 S;
    public final /* synthetic */ HashMap T;
    public final /* synthetic */ double U;
    public final /* synthetic */ PlayerActivity V;
    public final /* synthetic */ LinkedHashMap W;
    public final /* synthetic */ HashMap X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ HashMap Z;
    public final /* synthetic */ List a0;

    public /* synthetic */ j43(xh3 xh3Var, HashMap map, double d, PlayerActivity playerActivity, sk0 sk0Var, LinkedHashMap linkedHashMap, HashMap map2, List list, HashMap map3, ArrayList arrayList, int i) {
        this.R = i;
        this.S = xh3Var;
        this.T = map;
        this.U = d;
        this.V = playerActivity;
        this.W = linkedHashMap;
        this.X = map2;
        this.Y = list;
        this.Z = map3;
        this.a0 = arrayList;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                List list = this.a0;
                xh3 xh3Var = this.S;
                HashMap map = this.T;
                double d = this.U;
                PlayerActivity playerActivity = this.V;
                LinkedHashMap linkedHashMap = this.W;
                HashMap map2 = this.X;
                List list2 = this.Y;
                HashMap map3 = this.Z;
                Double dValueOf = Double.valueOf(m43.k(xh3Var, map, d, playerActivity, linkedHashMap, map2, list2, map3, list, (g43) obj));
                List list3 = this.Y;
                List list4 = this.a0;
                return d76.b(dValueOf, Double.valueOf(m43.k(xh3Var, map, this.U, playerActivity, linkedHashMap, map2, list3, map3, list4, (g43) obj2)));
            case 1:
                List list5 = this.a0;
                xh3 xh3Var2 = this.S;
                HashMap map4 = this.T;
                double d2 = this.U;
                PlayerActivity playerActivity2 = this.V;
                LinkedHashMap linkedHashMap2 = this.W;
                HashMap map5 = this.X;
                List list6 = this.Y;
                HashMap map6 = this.Z;
                Double dValueOf2 = Double.valueOf(m43.k(xh3Var2, map4, d2, playerActivity2, linkedHashMap2, map5, list6, map6, list5, (g43) obj));
                List list7 = this.Y;
                List list8 = this.a0;
                return d76.b(dValueOf2, Double.valueOf(m43.k(xh3Var2, map4, this.U, playerActivity2, linkedHashMap2, map5, list7, map6, list8, (g43) obj2)));
            default:
                List list9 = this.a0;
                xh3 xh3Var3 = this.S;
                HashMap map7 = this.T;
                double d3 = this.U;
                PlayerActivity playerActivity3 = this.V;
                LinkedHashMap linkedHashMap3 = this.W;
                HashMap map8 = this.X;
                List list10 = this.Y;
                HashMap map9 = this.Z;
                Double dValueOf3 = Double.valueOf(m43.k(xh3Var3, map7, d3, playerActivity3, linkedHashMap3, map8, list10, map9, list9, (g43) obj));
                List list11 = this.Y;
                List list12 = this.a0;
                return d76.b(dValueOf3, Double.valueOf(m43.k(xh3Var3, map7, this.U, playerActivity3, linkedHashMap3, map8, list11, map9, list12, (g43) obj2)));
        }
    }
}
