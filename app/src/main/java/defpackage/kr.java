package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kr extends sh0 {
    public int b0;
    public int c0;
    public lr d0;

    public boolean getAllowsGoneWidget() {
        return this.d0.t0;
    }

    public int getMargin() {
        return this.d0.u0;
    }

    public int getType() {
        return this.b0;
    }

    @Override // defpackage.sh0
    public final void h(ii0 ii0Var, boolean z) {
        int i = this.b0;
        this.c0 = i;
        if (z) {
            if (i == 5) {
                this.c0 = 1;
            } else if (i == 6) {
                this.c0 = 0;
            }
        } else if (i == 5) {
            this.c0 = 0;
        } else if (i == 6) {
            this.c0 = 1;
        }
        if (ii0Var instanceof lr) {
            ((lr) ii0Var).s0 = this.c0;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.d0.t0 = z;
    }

    public void setDpMargin(int i) {
        this.d0.u0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.d0.u0 = i;
    }

    public void setType(int i) {
        this.b0 = i;
    }
}
