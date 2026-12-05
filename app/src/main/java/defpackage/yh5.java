package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class yh5 {
    public static final ts a = new ts(11);

    public static final Object a(mz mzVar, qj0 qj0Var) {
        f40 f40Var = new f40(1, bv2.d(qj0Var));
        f40Var.u();
        f40Var.w(new n02(mzVar, 0));
        mzVar.d(new o02(f40Var));
        Object objT = f40Var.t();
        tk0 tk0Var = tk0.R;
        return objT;
    }

    public static final Object b(mz mzVar, qj0 qj0Var) {
        f40 f40Var = new f40(1, bv2.d(qj0Var));
        f40Var.u();
        f40Var.w(new n02(mzVar, 1));
        mzVar.d(new b11(f40Var, 10));
        Object objT = f40Var.t();
        tk0 tk0Var = tk0.R;
        return objT;
    }

    public static jf4 c(Context context, qc0 qc0Var) {
        Cursor cursorQuery;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) qc0Var.S;
        String str2 = (String) qc0Var.T;
        int i = 0;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(t00.z("No package found for authority: ", str));
        }
        if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
            throw new PackageManager.NameNotFoundException(sc0.g("Found content provider ", str, ", but package was not ", str2));
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        ts tsVar = a;
        Collections.sort(arrayList, tsVar);
        List listC = (List) qc0Var.V;
        if (listC == null) {
            listC = ub6.c(resources, 0);
        }
        int i2 = 0;
        loop1: while (true) {
            cursorQuery = null;
            if (i2 >= listC.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) listC.get(i2));
            Collections.sort(arrayList2, tsVar);
            if (arrayList.size() == arrayList2.size()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break loop1;
                    }
                    if (!Arrays.equals((byte[]) arrayList.get(i3), (byte[]) arrayList2.get(i3))) {
                        break;
                    }
                    i3++;
                }
            }
            i2++;
        }
        int i4 = 1;
        if (providerInfoResolveContentProvider == null) {
            return new jf4(i4, cursorQuery, 5);
        }
        String str3 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str3).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str3).appendPath("file").build();
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
        try {
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            String[] strArr2 = {(String) qc0Var.U};
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                } catch (RemoteException unused) {
                }
            }
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    arrayList3.add(new cc1(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0));
                }
            }
            return new jf4(i, (cc1[]) arrayList3.toArray(new cc1[0]), 5);
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void d(Throwable th, qj0 qj0Var) {
        q02 q02Var;
        if (qj0Var instanceof q02) {
            q02Var = (q02) qj0Var;
            int i = q02Var.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                q02Var.S = i - Integer.MIN_VALUE;
            } else {
                q02Var = new q02(qj0Var);
            }
        } else {
            q02Var = new q02(qj0Var);
        }
        Object obj = q02Var.R;
        tk0 tk0Var = tk0.R;
        int i2 = q02Var.S;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            throw new ke0();
        }
        o56.d(obj);
        q02Var.S = 1;
        jw0.a.T(q02Var.getContext(), new kg1(q02Var, th, 7));
    }

    public static void e(Object obj) {
        Object[] objArr = new Object[0];
        if (obj == null) {
            throw new uf5(uh5.c("expected a non-null reference", objArr));
        }
    }
}
