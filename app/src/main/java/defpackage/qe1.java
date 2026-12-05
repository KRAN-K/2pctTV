package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qe1 implements Closeable {
    public static final String[] S = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] T = new String[0];
    public final SQLiteDatabase R;

    public qe1(SQLiteDatabase sQLiteDatabase) {
        this.R = sQLiteDatabase;
    }

    public final Cursor E(String str) {
        xv1.f(str, "query");
        return z(new ka6(str));
    }

    public final void G() {
        this.R.setTransactionSuccessful();
    }

    public final void a() {
        this.R.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.R.close();
    }

    public final void d() {
        this.R.beginTransactionNonExclusive();
    }

    public final we1 f(String str) {
        SQLiteStatement sQLiteStatementCompileStatement = this.R.compileStatement(str);
        xv1.e(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new we1(sQLiteStatementCompileStatement);
    }

    public final void k() {
        this.R.endTransaction();
    }

    public final void n(String str) {
        xv1.f(str, "sql");
        this.R.execSQL(str);
    }

    public final void q(Object[] objArr) {
        xv1.f(objArr, "bindArgs");
        this.R.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final boolean r() {
        return this.R.inTransaction();
    }

    public final boolean v() {
        SQLiteDatabase sQLiteDatabase = this.R;
        xv1.f(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    public final Cursor z(a54 a54Var) {
        final pe1 pe1Var = new pe1(a54Var);
        Cursor cursorRawQueryWithFactory = this.R.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: oe1
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) pe1Var.b(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, a54Var.a(), T, null);
        xv1.e(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }
}
