package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nv4 {
    public final Context a;
    public final al2 b;
    public final p51 c;
    public final ah2 d;
    public final Executor e;
    public final a74 f;
    public final xb0 g;
    public final xb0 h;
    public final hb0 i;

    public nv4(Context context, al2 al2Var, p51 p51Var, ah2 ah2Var, Executor executor, a74 a74Var, xb0 xb0Var, xb0 xb0Var2, hb0 hb0Var) {
        this.a = context;
        this.b = al2Var;
        this.c = p51Var;
        this.d = ah2Var;
        this.e = executor;
        this.f = a74Var;
        this.g = xb0Var;
        this.h = xb0Var2;
        this.i = hb0Var;
    }

    public final void a(final wm wmVar, int i) {
        byte[] bArr;
        long j;
        gl glVar;
        String str;
        gl glVar2;
        int i2;
        h30 h30VarG;
        String str2;
        Integer numValueOf;
        qi4 qi4Var;
        final nv4 nv4Var = this;
        final wm wmVar2 = wmVar;
        byte[] bArr2 = wmVar2.b;
        nk4 nk4VarA = nv4Var.b.a(wmVar2.a);
        long jMax = 0;
        while (true) {
            final int i3 = 0;
            z64 z64Var = new z64(nv4Var) { // from class: kv4
                public final /* synthetic */ nv4 S;

                {
                    this.S = nv4Var;
                }

                @Override // defpackage.z64
                public final Object execute() {
                    Boolean bool;
                    switch (i3) {
                        case 0:
                            wm wmVar3 = wmVar2;
                            bo3 bo3Var = (bo3) this.S.c;
                            SQLiteDatabase sQLiteDatabaseA = bo3Var.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lD = bo3.d(sQLiteDatabaseA, wmVar3);
                                if (lD == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = bo3Var.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lD.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseA.endTransaction();
                                throw th2;
                            }
                        default:
                            bo3 bo3Var2 = (bo3) this.S.c;
                            bo3Var2.getClass();
                            return (Iterable) bo3Var2.f(new p00(bo3Var2, wmVar2, 24));
                    }
                }
            };
            bo3 bo3Var = (bo3) nv4Var.f;
            if (!((Boolean) bo3Var.q(z64Var)).booleanValue()) {
                bo3Var.q(new jg1(nv4Var, jMax, wmVar2));
                return;
            }
            final int i4 = 1;
            final Iterable iterable = (Iterable) bo3Var.q(new z64(nv4Var) { // from class: kv4
                public final /* synthetic */ nv4 S;

                {
                    this.S = nv4Var;
                }

                @Override // defpackage.z64
                public final Object execute() {
                    Boolean bool;
                    switch (i4) {
                        case 0:
                            wm wmVar3 = wmVar2;
                            bo3 bo3Var2 = (bo3) this.S.c;
                            SQLiteDatabase sQLiteDatabaseA = bo3Var2.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lD = bo3.d(sQLiteDatabaseA, wmVar3);
                                if (lD == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = bo3Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lD.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseA.endTransaction();
                                throw th2;
                            }
                        default:
                            bo3 bo3Var3 = (bo3) this.S.c;
                            bo3Var3.getClass();
                            return (Iterable) bo3Var3.f(new p00(bo3Var3, wmVar2, 24));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (nk4VarA == null) {
                gj5.a("Uploader", "Unknown backend for %s, deleting event batch for it...", wmVar2);
                glVar2 = new gl(3, -1L);
                bArr = bArr2;
                j = jMax;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((im) it.next()).c);
                }
                if (bArr2 != null) {
                    hb0 hb0Var = nv4Var.i;
                    Objects.requireNonNull(hb0Var);
                    kb0 kb0Var = (kb0) bo3Var.q(new li2(hb0Var, 21));
                    jl2 jl2Var = new jl2();
                    jl2Var.f = new HashMap();
                    jl2Var.d = Long.valueOf(nv4Var.g.e());
                    jl2Var.e = Long.valueOf(nv4Var.h.e());
                    jl2Var.a = "GDT_CLIENT_METRICS";
                    n31 n31Var = new n31("proto");
                    kb0Var.getClass();
                    ah2 ah2Var = zc3.a;
                    ah2Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ah2Var.G(kb0Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    jl2Var.c = new f31(n31Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((d70) nk4VarA).a(jl2Var.e()));
                }
                d70 d70Var = (d70) nk4VarA;
                HashMap map = new HashMap();
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    vl vlVar = (vl) obj;
                    String str3 = vlVar.a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(vlVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(vlVar);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    vl vlVar2 = (vl) ((List) entry.getValue()).get(0);
                    le3 le3Var = le3.R;
                    long jE = d70Var.f.e();
                    long jE2 = d70Var.e.e();
                    ol olVar = new ol(new el(Integer.valueOf(vlVar2.b("sdk-version")), vlVar2.a("model"), vlVar2.a("hardware"), vlVar2.a("device"), vlVar2.a("product"), vlVar2.a("os-uild"), vlVar2.a("manufacturer"), vlVar2.a("fingerprint"), vlVar2.a("locale"), vlVar2.a("country"), vlVar2.a("mcc_mnc"), vlVar2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (vl vlVar3 : (List) entry.getValue()) {
                        byte[] bArr3 = bArr2;
                        f31 f31Var = vlVar3.c;
                        n31 n31Var2 = f31Var.a;
                        byte[] bArr4 = f31Var.b;
                        long j2 = jMax;
                        if (n31Var2.equals(new n31("proto"))) {
                            qi4Var = new qi4();
                            qi4Var.U = bArr4;
                        } else {
                            if (n31Var2.equals(new n31("json"))) {
                                String str4 = new String(bArr4, Charset.forName("UTF-8"));
                                qi4 qi4Var2 = new qi4();
                                qi4Var2.V = str4;
                                qi4Var = qi4Var2;
                            } else if (Log.isLoggable(gj5.c("CctTransportBackend"), 5)) {
                                n31Var2.toString();
                            }
                            bArr2 = bArr3;
                            jMax = j2;
                        }
                        qi4Var.R = Long.valueOf(vlVar3.d);
                        qi4Var.T = Long.valueOf(vlVar3.e);
                        String str5 = (String) vlVar3.f.get("tz-offset");
                        qi4Var.W = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        qi4Var.X = new fm((gq2) gq2.R.get(vlVar3.b("net-type")), (fq2) fq2.R.get(vlVar3.b("mobile-subtype")));
                        Integer num = vlVar3.b;
                        if (num != null) {
                            qi4Var.S = num;
                        }
                        String strP = ((Long) qi4Var.R) == null ? " eventTimeMs" : "";
                        if (((Long) qi4Var.T) == null) {
                            strP = strP.concat(" eventUptimeMs");
                        }
                        if (((Long) qi4Var.W) == null) {
                            strP = t00.p(strP, " timezoneOffsetSeconds");
                        }
                        if (!strP.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strP));
                        }
                        arrayList4.add(new cm(((Long) qi4Var.R).longValue(), (Integer) qi4Var.S, ((Long) qi4Var.T).longValue(), (byte[]) qi4Var.U, (String) qi4Var.V, ((Long) qi4Var.W).longValue(), (fm) qi4Var.X));
                        bArr2 = bArr3;
                        jMax = j2;
                    }
                    arrayList3.add(new dm(jE, jE2, olVar, numValueOf, str2, arrayList4));
                    bArr2 = bArr2;
                }
                bArr = bArr2;
                j = jMax;
                hl hlVar = new hl(arrayList3);
                URL urlB = d70Var.d;
                if (bArr != null) {
                    try {
                        xy xyVarA = xy.a(bArr);
                        str = xyVarA.b;
                        if (str == null) {
                            str = null;
                        }
                        String str6 = xyVarA.a;
                        if (str6 != null) {
                            urlB = d70.b(str6);
                        }
                    } catch (IllegalArgumentException unused3) {
                        glVar = new gl(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    ah2 ah2Var2 = new ah2(urlB, hlVar, str);
                    l7 l7Var = new l7(d70Var, 5);
                    int i6 = 5;
                    do {
                        h30VarG = l7Var.g(ah2Var2);
                        URL url = (URL) h30VarG.c;
                        if (url != null) {
                            gj5.a("CctTransportBackend", "Following redirect to: %s", url);
                            ah2Var2 = new ah2(url, (hl) ah2Var2.S, (String) ah2Var2.T);
                        } else {
                            ah2Var2 = null;
                        }
                        if (ah2Var2 == null) {
                            break;
                        } else {
                            i6--;
                        }
                    } while (i6 >= 1);
                    int i7 = h30VarG.a;
                    if (i7 == 200) {
                        glVar2 = new gl(1, h30VarG.b);
                    } else {
                        if (i7 >= 500 || i7 == 404) {
                            glVar = new gl(2, -1L);
                        } else if (i7 == 400) {
                            try {
                                glVar = new gl(4, -1L);
                            } catch (IOException e) {
                                e = e;
                                gj5.b("CctTransportBackend", "Could not make request to the backend", e);
                                i2 = 2;
                                glVar2 = new gl(2, -1L);
                            }
                        } else {
                            glVar = new gl(3, -1L);
                        }
                        glVar2 = glVar;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            }
            i2 = 2;
            int i8 = glVar2.a;
            if (i8 == i2) {
                final long j3 = j;
                bo3Var.q(new z64() { // from class: lv4
                    @Override // defpackage.z64
                    public final Object execute() {
                        nv4 nv4Var2 = this.R;
                        bo3 bo3Var2 = (bo3) nv4Var2.c;
                        bo3Var2.getClass();
                        Iterable iterable2 = iterable;
                        if (iterable2.iterator().hasNext()) {
                            String str7 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + bo3.r(iterable2);
                            SQLiteDatabase sQLiteDatabaseA = bo3Var2.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                sQLiteDatabaseA.compileStatement(str7).execute();
                                Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        bo3Var2.n(cursorRawQuery.getInt(0), t62.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                cursorRawQuery.close();
                                sQLiteDatabaseA.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                            } catch (Throwable th2) {
                                sQLiteDatabaseA.endTransaction();
                                throw th2;
                            }
                        }
                        bo3Var2.f(new g00(nv4Var2.g.e() + j3, wmVar));
                        return null;
                    }
                });
                this.d.R(wmVar, i + 1, true);
                return;
            }
            nv4Var = this;
            wmVar2 = wmVar;
            jMax = j;
            final int i9 = 0;
            bo3Var.q(new z64(nv4Var) { // from class: mv4
                public final /* synthetic */ nv4 S;

                {
                    this.S = nv4Var;
                }

                @Override // defpackage.z64
                public final Object execute() {
                    switch (i9) {
                        case 0:
                            Iterable iterable2 = (Iterable) iterable;
                            bo3 bo3Var2 = (bo3) this.S.c;
                            bo3Var2.getClass();
                            if (iterable2.iterator().hasNext()) {
                                bo3Var2.a().compileStatement("DELETE FROM events WHERE _id in " + bo3.r(iterable2)).execute();
                                break;
                            }
                            break;
                        default:
                            for (Map.Entry entry2 : ((HashMap) iterable).entrySet()) {
                                ((bo3) this.S.i).n(((Integer) entry2.getValue()).intValue(), t62.INVALID_PAYLOD, (String) entry2.getKey());
                            }
                            break;
                    }
                    return null;
                }
            });
            if (i8 == 1) {
                jMax = Math.max(jMax, glVar2.b);
                if (bArr != null) {
                    bo3Var.q(new li2(nv4Var, 23));
                }
            } else if (i8 == 4) {
                final HashMap map2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str7 = ((im) it2.next()).c.a;
                    if (map2.containsKey(str7)) {
                        map2.put(str7, Integer.valueOf(((Integer) map2.get(str7)).intValue() + 1));
                    } else {
                        map2.put(str7, 1);
                    }
                }
                final int i10 = 1;
                bo3Var.q(new z64(nv4Var) { // from class: mv4
                    public final /* synthetic */ nv4 S;

                    {
                        this.S = nv4Var;
                    }

                    @Override // defpackage.z64
                    public final Object execute() {
                        switch (i10) {
                            case 0:
                                Iterable iterable2 = (Iterable) map2;
                                bo3 bo3Var2 = (bo3) this.S.c;
                                bo3Var2.getClass();
                                if (iterable2.iterator().hasNext()) {
                                    bo3Var2.a().compileStatement("DELETE FROM events WHERE _id in " + bo3.r(iterable2)).execute();
                                    break;
                                }
                                break;
                            default:
                                for (Map.Entry entry2 : ((HashMap) map2).entrySet()) {
                                    ((bo3) this.S.i).n(((Integer) entry2.getValue()).intValue(), t62.INVALID_PAYLOD, (String) entry2.getKey());
                                }
                                break;
                        }
                        return null;
                    }
                });
            }
            bArr2 = bArr;
        }
    }
}
