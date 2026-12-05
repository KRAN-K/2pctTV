package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zu0 {
    public static final /* synthetic */ int a = 0;

    static {
        xv1.e(z62.e("DiagnosticsWrkr"), "tagWithPrefix(\"DiagnosticsWrkr\")");
    }

    public static final void a(k65 k65Var, t65 t65Var, r74 r74Var, ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q65 q65Var = (q65) obj;
            d65 d65VarA = wv1.a(q65Var);
            String str2 = q65Var.a;
            p74 p74VarW = r74Var.W(d65VarA);
            Integer numValueOf = p74VarW != null ? Integer.valueOf(p74VarW.c) : null;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) k65Var.S;
            gn3 gn3VarF = gn3.f(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str2 == null) {
                gn3VarF.H(1);
            } else {
                gn3VarF.h(1, str2);
            }
            workDatabase_Impl.b();
            Cursor cursorM = workDatabase_Impl.m(gn3VarF);
            try {
                ArrayList arrayList2 = new ArrayList(cursorM.getCount());
                while (cursorM.moveToNext()) {
                    arrayList2.add(cursorM.isNull(0) ? null : cursorM.getString(0));
                }
                cursorM.close();
                gn3VarF.k();
                String strA0 = ic0.a0(arrayList2, ",", null, null, null, 62);
                String strA1 = ic0.a0(t65Var.m(str2), ",", null, null, null, 62);
                StringBuilder sbS = t00.s("\n", str2, "\t ");
                sbS.append(q65Var.c);
                sbS.append("\t ");
                sbS.append(numValueOf);
                sbS.append("\t ");
                switch (q65Var.b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                sbS.append(str);
                sbS.append("\t ");
                sbS.append(strA0);
                sbS.append("\t ");
                sbS.append(strA1);
                sbS.append('\t');
                sb.append(sbS.toString());
            } catch (Throwable th) {
                cursorM.close();
                gn3VarF.k();
                throw th;
            }
        }
        xv1.e(sb.toString(), "StringBuilder().apply(builderAction).toString()");
    }
}
