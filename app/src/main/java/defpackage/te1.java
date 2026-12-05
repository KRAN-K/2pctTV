package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class te1 extends SQLiteOpenHelper {
    public static final /* synthetic */ int Y = 0;
    public final Context R;
    public final b11 S;
    public final ne1 T;
    public final boolean U;
    public boolean V;
    public final bb3 W;
    public boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te1(Context context, String str, final b11 b11Var, final ne1 ne1Var, boolean z) {
        String string;
        super(context, str, null, ne1Var.S, new DatabaseErrorHandler() { // from class: re1
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                xv1.f(ne1Var, "$callback");
                int i = te1.Y;
                xv1.e(sQLiteDatabase, "dbObj");
                qe1 qe1VarB = bc6.b(b11Var, sQLiteDatabase);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + qe1VarB + ".path");
                SQLiteDatabase sQLiteDatabase2 = qe1VarB.R;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        ne1.m(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        qe1VarB.close();
                    } catch (IOException unused2) {
                    }
                    if (attachedDbs != null) {
                        return;
                    }
                } finally {
                    if (attachedDbs != null) {
                        Iterator<T> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            xv1.e(obj, "p.second");
                            ne1.m((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            ne1.m(path2);
                        }
                    }
                }
            }
        });
        xv1.f(ne1Var, "callback");
        this.R = context;
        this.S = b11Var;
        this.T = ne1Var;
        this.U = z;
        if (str == null) {
            string = UUID.randomUUID().toString();
            xv1.e(string, "randomUUID().toString()");
        } else {
            string = str;
        }
        this.W = new bb3(string, context.getCacheDir(), false);
    }

    public final qe1 a(boolean z) {
        bb3 bb3Var = this.W;
        try {
            bb3Var.a((this.X || getDatabaseName() == null) ? false : true);
            this.V = false;
            SQLiteDatabase sQLiteDatabaseF = f(z);
            if (!this.V) {
                return bc6.b(this.S, sQLiteDatabaseF);
            }
            close();
            return a(z);
        } finally {
            bb3Var.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        bb3 bb3Var = this.W;
        try {
            bb3Var.a(bb3Var.a);
            super.close();
            this.S.S = null;
            this.X = false;
        } finally {
            bb3Var.b();
        }
    }

    public final SQLiteDatabase d(boolean z) {
        if (z) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            xv1.e(writableDatabase, "{\n                super.…eDatabase()\n            }");
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        xv1.e(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    public final SQLiteDatabase f(boolean z) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.X;
        Context context = this.R;
        if (databaseName != null && !z2 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                parentFile.toString();
            }
        }
        try {
            return d(z);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return d(z);
            } catch (Throwable th) {
                super.close();
                if (th instanceof se1) {
                    se1 se1Var = th;
                    int iB = t00.B(se1Var.R);
                    Throwable th2 = se1Var.S;
                    if (iB == 0 || iB == 1 || iB == 2 || iB == 3 || !(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else if (!(th instanceof SQLiteException) || databaseName == null || !this.U) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    return d(z);
                } catch (se1 e) {
                    throw e.S;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        xv1.f(sQLiteDatabase, "db");
        boolean z = this.V;
        ne1 ne1Var = this.T;
        if (!z && ne1Var.S != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            bc6.b(this.S, sQLiteDatabase);
            ne1Var.getClass();
        } catch (Throwable th) {
            throw new se1(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        xv1.f(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.T.A(bc6.b(this.S, sQLiteDatabase));
        } catch (Throwable th) {
            throw new se1(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        xv1.f(sQLiteDatabase, "db");
        this.V = true;
        try {
            this.T.C(bc6.b(this.S, sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new se1(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        xv1.f(sQLiteDatabase, "db");
        if (!this.V) {
            try {
                this.T.B(bc6.b(this.S, sQLiteDatabase));
            } catch (Throwable th) {
                throw new se1(5, th);
            }
        }
        this.X = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        xv1.f(sQLiteDatabase, "sqLiteDatabase");
        this.V = true;
        try {
            this.T.C(bc6.b(this.S, sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new se1(3, th);
        }
    }
}
