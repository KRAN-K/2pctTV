package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pe1 extends u02 implements uf1 {
    public final /* synthetic */ a54 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe1(a54 a54Var) {
        super(4);
        this.R = a54Var;
    }

    @Override // defpackage.uf1
    public final Object b(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        xv1.c(sQLiteQuery);
        this.R.d(new ve1(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
