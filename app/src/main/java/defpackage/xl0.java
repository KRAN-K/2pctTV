package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xl0 implements la1 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final rt0 i;
    public final mc2 j;
    public final Uri k;
    public final mc3 l;
    public final List m;

    public xl0(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, mc3 mc3Var, rt0 rt0Var, mc2 mc2Var, Uri uri, ArrayList arrayList) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.l = mc3Var;
        this.i = rt0Var;
        this.k = uri;
        this.j = mc2Var;
        this.m = arrayList;
    }

    @Override // defpackage.la1
    public final Object a(List list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new x04(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            if (i >= this.m.size()) {
                break;
            }
            if (((x04) linkedList.peek()).R != i) {
                long jC = c(i);
                if (jC != -9223372036854775807L) {
                    j2 += jC;
                }
            } else {
                ay2 ay2VarB = b(i);
                List list2 = ay2VarB.c;
                x04 x04Var = (x04) linkedList.poll();
                int i2 = x04Var.R;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i3 = x04Var.S;
                    g8 g8Var = (g8) list2.get(i3);
                    List list3 = g8Var.c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((bk3) list3.get(x04Var.T));
                        x04Var = (x04) linkedList.poll();
                        if (x04Var.R != i2) {
                            break;
                        }
                    } while (x04Var.S == i3);
                    j = j2;
                    arrayList2.add(new g8(g8Var.a, g8Var.b, arrayList3, g8Var.d, g8Var.e, g8Var.f));
                    if (x04Var.R != i2) {
                        break;
                    }
                    j2 = j;
                }
                linkedList.addFirst(x04Var);
                arrayList.add(new ay2(ay2VarB.b - j, ay2VarB.a, arrayList2, ay2VarB.d));
                j2 = j;
            }
            i++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new xl0(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.l, this.i, this.j, this.k, arrayList);
    }

    public final ay2 b(int i) {
        return (ay2) this.m.get(i);
    }

    public final long c(int i) {
        long j;
        long j2;
        List list = this.m;
        if (i == list.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = ((ay2) list.get(i)).b;
        } else {
            j = ((ay2) list.get(i + 1)).b;
            j2 = ((ay2) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return lw4.Q(c(i));
    }
}
