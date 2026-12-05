package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w40 implements kh, z64, xz, th2, jh, q54, zn3 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ w40(hs0 hs0Var, e01 e01Var) {
        this.R = 2;
        Map map = Collections.EMPTY_MAP;
        this.S = hs0Var;
        this.T = e01Var;
        this.U = map;
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        switch (this.R) {
            case 2:
                hs0 hs0Var = (hs0) this.S;
                e01 e01Var = (e01) this.T;
                Map map = Collections.EMPTY_MAP;
                hs0Var.b(new p7(hs0Var, e01Var, wzVar), new z8(1));
                return "Init GlRenderer";
            case 3:
                zz zzVar = (zz) this.S;
                ds3 ds3Var = (ds3) this.T;
                ArrayList arrayList = (ArrayList) this.U;
                dp0 dp0Var = new dp0(zzVar, 6);
                zk3 zk3Var = wzVar.c;
                if (zk3Var != null) {
                    zk3Var.a(dp0Var, ds3Var);
                }
                zzVar.a(new lg1(zzVar, new hn3(wzVar, 27), 0), ds3Var);
                return "surfaceList[" + arrayList + "]";
            default:
                oz0 oz0Var = (oz0) this.S;
                e01 e01Var2 = (e01) this.T;
                Map map2 = Collections.EMPTY_MAP;
                oz0Var.b(new p7(oz0Var, e01Var2, wzVar), new z8(1));
                return "Init GlRenderer";
        }
    }

    @Override // defpackage.th2
    public void a(gg2 gg2Var) {
        uh2 uh2Var = (uh2) this.S;
        Bundle bundle = (Bundle) this.T;
        ResultReceiver resultReceiver = (ResultReceiver) this.U;
        ih2 ih2Var = uh2Var.h;
        if (bundle == null) {
            Bundle bundle2 = Bundle.EMPTY;
        }
        ht1 ht1VarL = ih2Var.l(gg2Var);
        if (resultReceiver != null) {
            ht1VarL.a(new mz0(ht1VarL, resultReceiver, 13), qv0.R);
        }
    }

    @Override // defpackage.zn3
    public Object apply(Object obj) throws Throwable {
        long jInsert;
        Cursor cursor;
        t62 t62Var;
        int i = this.R;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        t62 t62Var2 = t62.CACHE_FULL;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.U;
        Object obj3 = this.T;
        int i7 = 0;
        bo3 bo3Var = (bo3) this.S;
        switch (i) {
            case 10:
                vl vlVar = (vl) obj3;
                f31 f31Var = vlVar.c;
                String str = vlVar.a;
                wm wmVar = (wm) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = bo3Var.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * bo3Var.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                wl wlVar = bo3Var.U;
                if (jSimpleQueryForLong >= wlVar.a) {
                    bo3Var.n(1L, t62Var2, str);
                    return -1L;
                }
                Long lD = bo3.d(sQLiteDatabase, wmVar);
                if (lD != null) {
                    jInsert = lD.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", wmVar.a);
                    contentValues.put("priority", Integer.valueOf(ua3.a(wmVar.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = wmVar.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = wlVar.e;
                byte[] bArr2 = f31Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(vlVar.d));
                contentValues2.put("uptime_ms", Long.valueOf(vlVar.e));
                contentValues2.put("payload_encoding", f31Var.a.a);
                contentValues2.put("code", vlVar.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i8));
                    for (int i9 = 1; i9 <= iCeil; i9++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i9 - 1) * i8, Math.min(i9 * i8, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i9));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(vlVar.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 11:
                ArrayList arrayList = (ArrayList) obj3;
                wm wmVar2 = (wm) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    jl2 jl2Var = new jl2();
                    jl2Var.f = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    jl2Var.a = string;
                    jl2Var.d = Long.valueOf(cursor2.getLong(i5));
                    jl2Var.e = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        jl2Var.c = new f31(string2 == null ? bo3.W : new n31(string2), cursor2.getBlob(5));
                    } else {
                        String string3 = cursor2.getString(4);
                        n31 n31Var = string3 == null ? bo3.W : new n31(string3);
                        Cursor cursorQuery = bo3Var.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr3 = new byte[length];
                            int i11 = 0;
                            int length2 = 0;
                            while (i11 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i11);
                                cursor = cursorQuery;
                                try {
                                    ArrayList arrayList3 = arrayList2;
                                    System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                                    length2 += bArr4.length;
                                    i11++;
                                    cursorQuery = cursor;
                                    arrayList2 = arrayList3;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            cursorQuery.close();
                            jl2Var.c = new f31(n31Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        jl2Var.b = Integer.valueOf(cursor2.getInt(6));
                    }
                    arrayList.add(new im(j, wmVar2, jl2Var.e()));
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                HashMap map = (HashMap) obj3;
                r74 r74Var = (r74) obj2;
                ArrayList arrayList4 = (ArrayList) r74Var.T;
                Cursor cursor3 = (Cursor) obj;
                bo3Var.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i12 = cursor3.getInt(1);
                    t62 t62Var3 = t62.REASON_UNKNOWN;
                    if (i12 != 0) {
                        if (i12 == 1) {
                            t62Var3 = t62.MESSAGE_TOO_OLD;
                        } else if (i12 == 2) {
                            t62Var = t62Var2;
                        } else if (i12 == i4) {
                            t62Var3 = t62.PAYLOAD_TOO_BIG;
                        } else if (i12 == i3) {
                            t62Var3 = t62.MAX_RETRIES_REACHED;
                        } else if (i12 == i2) {
                            t62Var3 = t62.INVALID_PAYLOD;
                        } else if (i12 == 6) {
                            t62Var3 = t62.SERVER_ERROR;
                        } else {
                            gj5.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i12));
                        }
                        t62Var = t62Var3;
                    } else {
                        t62Var = t62Var3;
                    }
                    long j2 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new u62(j2, t62Var));
                    i7 = 0;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i13 = w62.c;
                    new ArrayList();
                    arrayList4.add(new w62((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jE = bo3Var.S.e();
                SQLiteDatabase sQLiteDatabaseA = bo3Var.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        lb4 lb4Var = new lb4(cursorRawQuery.getLong(0), jE);
                        cursorRawQuery.close();
                        sQLiteDatabaseA.setTransactionSuccessful();
                        sQLiteDatabaseA.endTransaction();
                        r74Var.S = lb4Var;
                        r74Var.U = new xh1(new o04(bo3Var.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * bo3Var.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), wl.f.a));
                        r74Var.V = (String) bo3Var.V.get();
                        return new kb0((lb4) r74Var.S, Collections.unmodifiableList(arrayList4), (xh1) r74Var.U, (String) r74Var.V);
                    } catch (Throwable th3) {
                        cursorRawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    sQLiteDatabaseA.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // defpackage.q54
    public void b(tm tmVar) {
        ia3 ia3Var;
        qd1 qd1Var = (qd1) this.S;
        x20 x20Var = (x20) this.T;
        r54 r54Var = (r54) this.U;
        ha3 ha3Var = (ha3) qd1Var.S;
        Objects.toString(tmVar);
        ej5.a("PreviewView");
        boolean z = x20Var.n().e() == 0;
        ca3 ca3Var = ha3Var.U;
        Size size = r54Var.b;
        ca3Var.getClass();
        Objects.toString(tmVar);
        Objects.toString(size);
        ej5.a("PreviewTransform");
        ca3Var.b = tmVar.a;
        ca3Var.c = tmVar.b;
        int i = tmVar.c;
        ca3Var.e = i;
        ca3Var.a = size;
        ca3Var.f = z;
        ca3Var.g = tmVar.d;
        ca3Var.d = tmVar.e;
        if (i == -1 || ((ia3Var = ha3Var.S) != null && (ia3Var instanceof u54))) {
            ha3Var.V = true;
        } else {
            ha3Var.V = false;
        }
        ha3Var.a();
    }

    public void c() {
        qd1 qd1Var = (qd1) this.S;
        pf0 pf0Var = (pf0) this.T;
        x20 x20Var = (x20) this.U;
        AtomicReference atomicReference = ((ha3) qd1Var.S).a0;
        do {
            if (atomicReference.compareAndSet(pf0Var, null)) {
                pf0Var.b(ga3.R);
                break;
            }
        } while (atomicReference.get() == pf0Var);
        gg1 gg1Var = (gg1) pf0Var.W;
        if (gg1Var != null) {
            gg1Var.cancel(false);
            pf0Var.W = null;
        }
        x20Var.e().d(pf0Var);
    }

    @Override // defpackage.z64
    public Object execute() {
        zr0 zr0Var = (zr0) this.S;
        wm wmVar = (wm) this.T;
        vl vlVar = (vl) this.U;
        bo3 bo3Var = (bo3) zr0Var.d;
        bo3Var.getClass();
        ra3 ra3Var = wmVar.c;
        if (Log.isLoggable(gj5.c("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(ra3Var);
        }
        ((Long) bo3Var.f(new w40(bo3Var, vlVar, wmVar, 10))).getClass();
        zr0Var.a.R(wmVar, 1, false);
        return null;
    }

    public /* synthetic */ w40(oz0 oz0Var, e01 e01Var) {
        this.R = 4;
        Map map = Collections.EMPTY_MAP;
        this.S = oz0Var;
        this.T = e01Var;
        this.U = map;
    }

    public /* synthetic */ w40(uh2 uh2Var, bt3 bt3Var, Bundle bundle, ResultReceiver resultReceiver) {
        this.R = 5;
        this.S = uh2Var;
        this.T = bundle;
        this.U = resultReceiver;
    }

    public /* synthetic */ w40(Object obj, Object obj2, Object obj3, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x01b6 A[Catch: all -> 0x00b2, TryCatch #0 {all -> 0x00b2, blocks: (B:10:0x008a, B:16:0x009b, B:17:0x00af, B:21:0x00b5, B:22:0x00bb, B:24:0x00c1, B:25:0x00d7, B:26:0x0136, B:28:0x013c, B:29:0x0151, B:31:0x0161, B:33:0x0165, B:34:0x0171, B:36:0x018e, B:38:0x01a0, B:40:0x01a8, B:44:0x01b6, B:46:0x01c8, B:49:0x01e0, B:50:0x01ed, B:52:0x0200, B:55:0x0215, B:56:0x0222, B:58:0x023a, B:60:0x023e, B:61:0x0247, B:62:0x026a, B:64:0x0270, B:65:0x0280, B:67:0x0298, B:68:0x029d, B:69:0x02a5, B:72:0x02a8, B:73:0x02ae, B:75:0x02b0, B:76:0x02c5), top: B:80:0x008a, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x01c8 A[Catch: all -> 0x00b2, TryCatch #0 {all -> 0x00b2, blocks: (B:10:0x008a, B:16:0x009b, B:17:0x00af, B:21:0x00b5, B:22:0x00bb, B:24:0x00c1, B:25:0x00d7, B:26:0x0136, B:28:0x013c, B:29:0x0151, B:31:0x0161, B:33:0x0165, B:34:0x0171, B:36:0x018e, B:38:0x01a0, B:40:0x01a8, B:44:0x01b6, B:46:0x01c8, B:49:0x01e0, B:50:0x01ed, B:52:0x0200, B:55:0x0215, B:56:0x0222, B:58:0x023a, B:60:0x023e, B:61:0x0247, B:62:0x026a, B:64:0x0270, B:65:0x0280, B:67:0x0298, B:68:0x029d, B:69:0x02a5, B:72:0x02a8, B:73:0x02ae, B:75:0x02b0, B:76:0x02c5), top: B:80:0x008a, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x02b0 A[Catch: all -> 0x00b2, TryCatch #0 {all -> 0x00b2, blocks: (B:10:0x008a, B:16:0x009b, B:17:0x00af, B:21:0x00b5, B:22:0x00bb, B:24:0x00c1, B:25:0x00d7, B:26:0x0136, B:28:0x013c, B:29:0x0151, B:31:0x0161, B:33:0x0165, B:34:0x0171, B:36:0x018e, B:38:0x01a0, B:40:0x01a8, B:44:0x01b6, B:46:0x01c8, B:49:0x01e0, B:50:0x01ed, B:52:0x0200, B:55:0x0215, B:56:0x0222, B:58:0x023a, B:60:0x023e, B:61:0x0247, B:62:0x026a, B:64:0x0270, B:65:0x0280, B:67:0x0298, B:68:0x029d, B:69:0x02a5, B:72:0x02a8, B:73:0x02ae, B:75:0x02b0, B:76:0x02c5), top: B:80:0x008a, inners: #1 }] */
    @Override // defpackage.kh
    /* JADX INFO: renamed from: apply */
    public s42 mo0apply(Object obj) {
        s42 gt1Var;
        InputConfiguration inputConfiguration;
        int i;
        tv2 tv2VarE;
        String str;
        int i2 = 10;
        switch (this.R) {
            case 0:
                y40 y40Var = (y40) this.S;
                it3 it3Var = (it3) this.T;
                CameraDevice cameraDevice = (CameraDevice) this.U;
                List list = (List) obj;
                synchronized (y40Var.a) {
                    try {
                        int iB = t00.B(y40Var.i);
                        if (iB == 0 || iB == 1) {
                            gt1Var = new gt1(new IllegalStateException("openCaptureSession() should not be possible in state: ".concat(t00.D(y40Var.i))), 1);
                        } else if (iB == 2) {
                            y40Var.g.clear();
                            for (int i3 = 0; i3 < list.size(); i3++) {
                                y40Var.g.put((zs0) y40Var.h.get(i3), (Surface) list.get(i3));
                            }
                            y40Var.i = 4;
                            ej5.a("CaptureSession");
                            x40 x40Var = new x40(Arrays.asList(y40Var.c, new x40(it3Var.d, 1)), 2);
                            n40 n40Var = it3Var.g;
                            h10 h10Var = new h10(n40Var.b, 15);
                            HashSet hashSet = new HashSet();
                            co2.j();
                            ArrayList arrayList = new ArrayList();
                            fo2.a();
                            hashSet.addAll(n40Var.a);
                            co2 co2VarK = co2.k(n40Var.b);
                            int i4 = n40Var.c;
                            arrayList.addAll(n40Var.d);
                            boolean z = n40Var.e;
                            x84 x84Var = n40Var.f;
                            ArrayMap arrayMap = new ArrayMap();
                            for (String str2 : x84Var.a.keySet()) {
                                arrayMap.put(str2, x84Var.a.get(str2));
                            }
                            fo2 fo2Var = new fo2(arrayMap);
                            HashMap map = new HashMap();
                            if (y40Var.r && Build.VERSION.SDK_INT >= 35) {
                                map = y40.c(y40.f(it3Var.a), y40Var.g);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            String str3 = (String) ((gg0) h10Var.S).b(h10.Z, null);
                            ArrayList arrayList3 = it3Var.a;
                            int size = arrayList3.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj2 = arrayList3.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                lm lmVar = (lm) obj2;
                                if (y40Var.r) {
                                    i = i4;
                                    tv2VarE = Build.VERSION.SDK_INT >= 35 ? (tv2) map.get(lmVar) : null;
                                    if (tv2VarE == null) {
                                        tv2VarE = y40Var.e(lmVar, y40Var.g, str3);
                                        str = str3;
                                        if (y40Var.l.containsKey(lmVar.a)) {
                                            tv2VarE.a.j(((Long) y40Var.l.get(lmVar.a)).longValue());
                                        }
                                        arrayList2.add(tv2VarE);
                                        map = map;
                                        i5 = i6;
                                        size = i7;
                                        i4 = i;
                                        str3 = str;
                                    } else {
                                        str = str3;
                                    }
                                    arrayList2.add(tv2VarE);
                                    map = map;
                                    i5 = i6;
                                    size = i7;
                                    i4 = i;
                                    str3 = str;
                                } else {
                                    i = i4;
                                }
                                if (tv2VarE == null) {
                                    tv2VarE = y40Var.e(lmVar, y40Var.g, str3);
                                    str = str3;
                                    if (y40Var.l.containsKey(lmVar.a)) {
                                        tv2VarE.a.j(((Long) y40Var.l.get(lmVar.a)).longValue());
                                    }
                                    arrayList2.add(tv2VarE);
                                    map = map;
                                    i5 = i6;
                                    size = i7;
                                    i4 = i;
                                    str3 = str;
                                } else {
                                    str = str3;
                                }
                                arrayList2.add(tv2VarE);
                                map = map;
                                i5 = i6;
                                size = i7;
                                i4 = i;
                                str3 = str;
                            }
                            int i8 = i4;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i9 = 0;
                            while (i9 < size2) {
                                Object obj3 = arrayList2.get(i9);
                                i9++;
                                tv2 tv2Var = (tv2) obj3;
                                if (!arrayList4.contains(tv2Var.a.e())) {
                                    arrayList4.add(tv2Var.a.e());
                                    arrayList5.add(tv2Var);
                                }
                            }
                            e74 e74Var = y40Var.d;
                            e74Var.f = x40Var;
                            mt3 mt3Var = new mt3(arrayList5, e74Var.d, new b20(e74Var, 1));
                            if (it3Var.g.c == 5 && (inputConfiguration = it3Var.h) != null) {
                                mt3Var.a.h(ru1.a(inputConfiguration));
                            }
                            try {
                                ArrayList arrayList6 = new ArrayList(hashSet);
                                mv2 mv2VarD = mv2.d(co2VarK);
                                ArrayList arrayList7 = new ArrayList(arrayList);
                                x84 x84Var2 = x84.b;
                                ArrayMap arrayMap2 = new ArrayMap();
                                for (String str4 : fo2Var.a.keySet()) {
                                    arrayMap2.put(str4, fo2Var.a.get(str4));
                                }
                                CaptureRequest captureRequestD = h56.d(new n40(arrayList6, mv2VarD, i8, arrayList7, z, new x84(arrayMap2), null), cameraDevice, y40Var.q);
                                if (captureRequestD != null) {
                                    mt3Var.a.g(captureRequestD);
                                }
                                gt1Var = y40Var.d.n(cameraDevice, mt3Var, y40Var.h);
                            } catch (CameraAccessException e) {
                                gt1Var = new gt1(e, 1);
                            }
                            break;
                        } else if (iB != 4) {
                            gt1Var = new gt1(new CancellationException("openCaptureSession() not execute in state: ".concat(t00.D(y40Var.i))), 1);
                        } else {
                            gt1Var = new gt1(new IllegalStateException("openCaptureSession() should not be possible in state: ".concat(t00.D(y40Var.i))), 1);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return gt1Var;
            case 6:
                ih2 ih2Var = (ih2) this.S;
                gg2 gg2Var = (gg2) this.T;
                Handler handler = ih2Var.l;
                mz0 mz0Var = new mz0(ih2Var, gg2Var, new q7(ih2Var, (ki2) this.U, (hg2) obj, 20));
                tt3 tt3Var = new tt3(0);
                int i10 = lw4.a;
                du3 du3Var = new du3();
                lw4.U(handler, new rk3(du3Var, mz0Var, tt3Var, i2));
                return du3Var;
            default:
                ih2 ih2Var2 = (ih2) this.S;
                gg2 gg2Var2 = (gg2) this.T;
                Handler handler2 = ih2Var2.l;
                mz0 mz0Var2 = new mz0(ih2Var2, gg2Var2, new p7(ih2Var2, (wi2) this.U, gg2Var2, (List) obj, 10));
                tt3 tt3Var2 = new tt3(0);
                int i11 = lw4.a;
                du3 du3Var2 = new du3();
                lw4.U(handler2, new rk3(du3Var2, mz0Var2, tt3Var2, i2));
                return du3Var2;
        }
    }
}
