package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ta0 extends ls {
    public int getIndicatorDirection() {
        return this.R.j;
    }

    public int getIndicatorInset() {
        return this.R.i;
    }

    public int getIndicatorSize() {
        return this.R.h;
    }

    public void setIndicatorDirection(int i) {
        this.R.j = i;
        invalidate();
    }

    public void setIndicatorInset(int i) {
        ua0 ua0Var = this.R;
        if (ua0Var.i != i) {
            ua0Var.i = i;
            invalidate();
        }
    }

    public void setIndicatorSize(int i) {
        int iMax = Math.max(i, getTrackThickness() * 2);
        ua0 ua0Var = this.R;
        if (ua0Var.h != iMax) {
            ua0Var.h = iMax;
            ua0Var.a();
            requestLayout();
            invalidate();
        }
    }

    @Override // defpackage.ls
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        this.R.a();
    }
}
