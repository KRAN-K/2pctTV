package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yd2 extends AsyncTask {
    public final int a;
    public final Context b;
    public final /* synthetic */ zd2 c;

    public yd2(zd2 zd2Var, int i, Context context) {
        this.c = zd2Var;
        this.a = i;
        this.b = context;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        SparseArray sparseArray = zd2.j0;
        int i = this.a;
        if (((Drawable.ConstantState) sparseArray.get(i)) == null) {
            return l26.h(this.b, i);
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        Drawable drawable = (Drawable) obj;
        if (drawable != null) {
            zd2.j0.put(this.a, drawable.getConstantState());
        }
        this.c.a0 = null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Drawable drawableNewDrawable = (Drawable) obj;
        int i = this.a;
        zd2 zd2Var = this.c;
        if (drawableNewDrawable != null) {
            zd2.j0.put(i, drawableNewDrawable.getConstantState());
            zd2Var.a0 = null;
        } else {
            Drawable.ConstantState constantState = (Drawable.ConstantState) zd2.j0.get(i);
            if (constantState != null) {
                drawableNewDrawable = constantState.newDrawable();
            }
            zd2Var.a0 = null;
        }
        zd2Var.setRemoteIndicatorDrawableInternal(drawableNewDrawable);
    }
}
