package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class up5 extends AsyncTask {
    public static final a72 c = new a72("FetchBitmapTask", null);
    public final pv5 a;
    public final qc0 b;

    public up5(Context context, int i, int i2, qc0 qc0Var) {
        pv5 pv5VarK0;
        this.b = qc0Var;
        Context applicationContext = context.getApplicationContext();
        gh5 gh5Var = new gh5(this);
        a72 a72Var = jd5.a;
        try {
            ae5 ae5VarB = jd5.b(applicationContext.getApplicationContext());
            ft2 ft2Var = new ft2(applicationContext.getApplicationContext());
            Parcel parcelB0 = ae5VarB.B0(8, ae5VarB.A0());
            int i3 = parcelB0.readInt();
            parcelB0.recycle();
            pv5VarK0 = i3 >= 233700000 ? ae5VarB.K0(ft2Var, new ft2(this), gh5Var, i, i2) : ae5VarB.J0(new ft2(this), gh5Var, i, i2);
        } catch (RemoteException | nm2 unused) {
            jd5.a.b("Unable to call %s on %s.", "newFetchBitmapTaskImpl", ae5.class.getSimpleName());
            pv5VarK0 = null;
        }
        this.a = pv5VarK0;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        pv5 pv5Var;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (pv5Var = this.a) != null) {
            try {
                ds5 ds5Var = (ds5) pv5Var;
                Parcel parcelA0 = ds5Var.A0();
                bj5.c(parcelA0, uri);
                Parcel parcelB0 = ds5Var.B0(1, parcelA0);
                Bitmap bitmap = (Bitmap) bj5.a(parcelB0, Bitmap.CREATOR);
                parcelB0.recycle();
                return bitmap;
            } catch (RemoteException unused) {
                c.b("Unable to call %s on %s.", "doFetch", pv5.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        qc0 qc0Var = this.b;
        if (qc0Var != null) {
            x95 x95Var = (x95) qc0Var.W;
            if (x95Var != null) {
                x95Var.d(bitmap);
            }
            qc0Var.V = null;
        }
    }
}
