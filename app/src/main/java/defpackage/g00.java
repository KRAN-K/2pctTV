package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g00 implements xz, xi2, zn3 {
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;

    public /* synthetic */ g00(long j, wm wmVar) {
        this.R = j;
        this.S = wmVar;
    }

    @Override // defpackage.xz
    public Object D(final wz wzVar) {
        k00 k00Var = (k00) this.S;
        final long j = this.R;
        k00Var.i(new j00() { // from class: f00
            /* JADX WARN: Code duplicated, block: B:13:0x002e  */
            @Override // defpackage.j00
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                boolean z;
                Long l;
                if (totalCaptureResult.getRequest() == null) {
                    z = false;
                } else {
                    Object tag = totalCaptureResult.getRequest().getTag();
                    if (!(tag instanceof x84) || (l = (Long) ((x84) tag).a.get("CameraControlSessionUpdateId")) == null || l.longValue() < j) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (!z) {
                    return false;
                }
                wzVar.a(null);
                return true;
            }
        });
        return "waitForSessionUpdateId:" + j;
    }

    @Override // defpackage.zn3
    public Object apply(Object obj) {
        wm wmVar = (wm) this.S;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.R));
        String str = wmVar.a;
        ra3 ra3Var = wmVar.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(ua3.a(ra3Var))}) < 1) {
            contentValues.put("backend_name", wmVar.a);
            contentValues.put("priority", Integer.valueOf(ua3.a(ra3Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        return ih2Var.o(gg2Var, st1.q((tc2) this.S), 0, this.R);
    }

    public /* synthetic */ g00(Object obj, long j) {
        this.S = obj;
        this.R = j;
    }
}
