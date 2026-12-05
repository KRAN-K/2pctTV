package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a44 {
    public final ArrayList a;
    public final ArrayList b;

    public a44(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }

    public final String a(ArrayList arrayList) {
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int length = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            length += ((String) obj).length();
        }
        int size2 = arrayList.size();
        int length2 = 0;
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            length2 += ((String) obj2).length();
        }
        StringBuilder sb = new StringBuilder(length + length2 + 64);
        int size3 = arrayList2.size();
        for (int i3 = 0; i3 < size3; i3++) {
            sb.append((String) arrayList2.get(i3));
            if (i3 < arrayList.size()) {
                sb.append((String) arrayList.get(i3));
                sb.append('\n');
            }
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return c24.p0(string).toString();
    }
}
