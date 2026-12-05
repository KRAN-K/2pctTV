package defpackage;

import android.database.Cursor;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e86 {
    public static final nj0 a(kk0 kk0Var) {
        if (kk0Var.K(df6.Y) == null) {
            kk0Var = kk0Var.J(new gx1());
        }
        return new nj0(kk0Var);
    }

    public static final Object b(rf1 rf1Var, qj0 qj0Var) {
        qp3 qp3Var = new qp3(qj0Var, qj0Var.getContext());
        Object objB = mb6.b(qp3Var, qp3Var, rf1Var);
        tk0 tk0Var = tk0.R;
        return objB;
    }

    public static final boolean c(sk0 sk0Var) {
        dx1 dx1Var = (dx1) sk0Var.g().K(df6.Y);
        if (dx1Var != null) {
            return dx1Var.a();
        }
        return true;
    }

    public static final List d(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(TranslateLanguage.INDONESIAN);
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        a42 a42VarD = v66.d();
        while (cursor.moveToNext()) {
            int i = cursor.getInt(columnIndex);
            int i2 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            xv1.e(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            xv1.e(string2, "cursor.getString(toColumnIndex)");
            a42VarD.add(new r84(i, i2, string, string2));
        }
        return ic0.n0(v66.a(a42VarD));
    }

    public static final s84 e(qe1 qe1Var, String str, boolean z) throws IOException {
        Cursor cursorE = qe1Var.E("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorE.getColumnIndex("seqno");
            int columnIndex2 = cursorE.getColumnIndex("cid");
            int columnIndex3 = cursorE.getColumnIndex("name");
            int columnIndex4 = cursorE.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorE.moveToNext()) {
                    if (cursorE.getInt(columnIndex2) >= 0) {
                        int i = cursorE.getInt(columnIndex);
                        String string = cursorE.getString(columnIndex3);
                        String str2 = cursorE.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i);
                        xv1.e(string, "columnName");
                        treeMap.put(numValueOf, string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                xv1.e(collectionValues, "columnsMap.values");
                List listW0 = ic0.w0(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                xv1.e(collectionValues2, "ordersMap.values");
                s84 s84Var = new s84(str, z, listW0, ic0.w0(collectionValues2));
                cursorE.close();
                return s84Var;
            }
            cursorE.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(cursorE, th);
                throw th2;
            }
        }
    }
}
