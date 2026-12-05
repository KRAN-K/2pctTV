package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bc6 {
    public static View a(int i, View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewFindViewById = viewGroup.getChildAt(i2).findViewById(i);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static qe1 b(b11 b11Var, SQLiteDatabase sQLiteDatabase) {
        xv1.f(b11Var, "refHolder");
        qe1 qe1Var = (qe1) b11Var.S;
        if (qe1Var != null && qe1Var.R.equals(sQLiteDatabase)) {
            return qe1Var;
        }
        qe1 qe1Var2 = new qe1(sQLiteDatabase);
        b11Var.S = qe1Var2;
        return qe1Var2;
    }
}
