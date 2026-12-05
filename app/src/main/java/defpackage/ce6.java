package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ce6 implements td6 {
    public final ArrayList a;

    public ce6(Context context, ld6 ld6Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ld6Var.getClass();
        arrayList.add(new te6(context, ld6Var));
    }

    @Override // defpackage.td6
    public final void a(v06 v06Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((td6) obj).a(v06Var);
        }
    }
}
