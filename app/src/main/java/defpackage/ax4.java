package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ax4 extends bx4 {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public ax4() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }

    @Override // defpackage.bx4
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((bx4) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.bx4
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return zB;
            }
            zB |= ((bx4) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public ax4(ax4 ax4Var, tg tgVar) {
        cx4 yw4Var;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = ax4Var.c;
        this.d = ax4Var.d;
        this.e = ax4Var.e;
        this.f = ax4Var.f;
        this.g = ax4Var.g;
        this.h = ax4Var.h;
        this.i = ax4Var.i;
        String str = ax4Var.k;
        this.k = str;
        if (str != null) {
            tgVar.put(str, this);
        }
        matrix.set(ax4Var.j);
        ArrayList arrayList = ax4Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ax4) {
                this.b.add(new ax4((ax4) obj, tgVar));
            } else {
                if (obj instanceof zw4) {
                    zw4 zw4Var = (zw4) obj;
                    zw4 zw4Var2 = new zw4(zw4Var);
                    zw4Var2.e = 0.0f;
                    zw4Var2.g = 1.0f;
                    zw4Var2.h = 1.0f;
                    zw4Var2.i = 0.0f;
                    zw4Var2.j = 1.0f;
                    zw4Var2.k = 0.0f;
                    zw4Var2.l = Paint.Cap.BUTT;
                    zw4Var2.m = Paint.Join.MITER;
                    zw4Var2.n = 4.0f;
                    zw4Var2.d = zw4Var.d;
                    zw4Var2.e = zw4Var.e;
                    zw4Var2.g = zw4Var.g;
                    zw4Var2.f = zw4Var.f;
                    zw4Var2.c = zw4Var.c;
                    zw4Var2.h = zw4Var.h;
                    zw4Var2.i = zw4Var.i;
                    zw4Var2.j = zw4Var.j;
                    zw4Var2.k = zw4Var.k;
                    zw4Var2.l = zw4Var.l;
                    zw4Var2.m = zw4Var.m;
                    zw4Var2.n = zw4Var.n;
                    yw4Var = zw4Var2;
                } else if (obj instanceof yw4) {
                    yw4Var = new yw4((yw4) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.b.add(yw4Var);
                Object obj2 = yw4Var.b;
                if (obj2 != null) {
                    tgVar.put(obj2, yw4Var);
                }
            }
        }
    }
}
