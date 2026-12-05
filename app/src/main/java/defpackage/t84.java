package defpackage;

import android.database.Cursor;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.IOException;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t84 {
    public final String a;
    public final Object b;
    public final Set c;
    public final Set d;

    public t84(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        xv1.f(abstractSet, "foreignKeys");
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public static final t84 a(qe1 qe1Var, String str) throws IOException {
        Map mapB;
        Cursor cursorE = qe1Var.E("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorE.getColumnCount() <= 0) {
                mapB = k21.R;
                cursorE.close();
            } else {
                int columnIndex = cursorE.getColumnIndex("name");
                int columnIndex2 = cursorE.getColumnIndex("type");
                int columnIndex3 = cursorE.getColumnIndex("notnull");
                int columnIndex4 = cursorE.getColumnIndex("pk");
                int columnIndex5 = cursorE.getColumnIndex("dflt_value");
                y72 y72Var = new y72();
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(columnIndex);
                    String string2 = cursorE.getString(columnIndex2);
                    boolean z = cursorE.getInt(columnIndex3) != 0;
                    int i = cursorE.getInt(columnIndex4);
                    String string3 = cursorE.getString(columnIndex5);
                    xv1.e(string, "name");
                    xv1.e(string2, "type");
                    y72Var.put(string, new p84(i, 2, string, string2, string3, z));
                }
                mapB = y72Var.b();
                cursorE.close();
            }
            Cursor cursorE2 = qe1Var.E("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorE2.getColumnIndex(TranslateLanguage.INDONESIAN);
                int columnIndex7 = cursorE2.getColumnIndex("seq");
                int columnIndex8 = cursorE2.getColumnIndex("table");
                int columnIndex9 = cursorE2.getColumnIndex("on_delete");
                int columnIndex10 = cursorE2.getColumnIndex("on_update");
                List listD = e86.d(cursorE2);
                cursorE2.moveToPosition(-1);
                xt3 xt3Var = new xt3();
                while (cursorE2.moveToNext()) {
                    if (cursorE2.getInt(columnIndex7) == 0) {
                        int i2 = cursorE2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i3 = columnIndex6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listD) {
                            int i4 = columnIndex7;
                            List list = listD;
                            if (((r84) obj).R == i2) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i4;
                            listD = list;
                        }
                        int i5 = columnIndex7;
                        List list2 = listD;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList3.get(i6);
                            i6++;
                            r84 r84Var = (r84) obj2;
                            arrayList.add(r84Var.T);
                            arrayList2.add(r84Var.U);
                            arrayList3 = arrayList3;
                        }
                        String string4 = cursorE2.getString(columnIndex8);
                        xv1.e(string4, "cursor.getString(tableColumnIndex)");
                        String string5 = cursorE2.getString(columnIndex9);
                        xv1.e(string5, "cursor.getString(onDeleteColumnIndex)");
                        String string6 = cursorE2.getString(columnIndex10);
                        xv1.e(string6, "cursor.getString(onUpdateColumnIndex)");
                        xt3Var.add(new q84(string4, string5, arrayList, arrayList2, string6));
                        columnIndex6 = i3;
                        columnIndex7 = i5;
                        listD = list2;
                    }
                }
                xt3 xt3VarA = cu3.a(xt3Var);
                cursorE2.close();
                Cursor cursorE3 = qe1Var.E("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = cursorE3.getColumnIndex("name");
                    int columnIndex12 = cursorE3.getColumnIndex("origin");
                    int columnIndex13 = cursorE3.getColumnIndex("unique");
                    xt3 xt3VarA2 = null;
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        cursorE3.close();
                    } else {
                        xt3 xt3Var2 = new xt3();
                        while (cursorE3.moveToNext()) {
                            if ("c".equals(cursorE3.getString(columnIndex12))) {
                                String string7 = cursorE3.getString(columnIndex11);
                                boolean z2 = cursorE3.getInt(columnIndex13) == 1;
                                xv1.e(string7, "name");
                                s84 s84VarE = e86.e(qe1Var, string7, z2);
                                if (s84VarE == null) {
                                    cursorE3.close();
                                } else {
                                    xt3Var2.add(s84VarE);
                                }
                            }
                        }
                        xt3VarA2 = cu3.a(xt3Var2);
                        cursorE3.close();
                    }
                    return new t84(str, mapB, xt3VarA, xt3VarA2);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(cursorE3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    s66.a(cursorE2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                s66.a(cursorE, th5);
                throw th6;
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t84)) {
            return false;
        }
        t84 t84Var = (t84) obj;
        if (!this.a.equals(t84Var.a) || !this.b.equals(t84Var.b) || !xv1.a(this.c, t84Var.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = t84Var.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
