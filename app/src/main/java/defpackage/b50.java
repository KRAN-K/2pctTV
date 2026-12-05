package defpackage;

import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b50 extends zh {
    public final /* synthetic */ int T;
    public final /* synthetic */ CarouselLayoutManager U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b50(CarouselLayoutManager carouselLayoutManager, int i) {
        super(1, 2);
        this.T = i;
        switch (i) {
            case 1:
                this.U = carouselLayoutManager;
                super(0, 2);
                break;
            default:
                this.U = carouselLayoutManager;
                break;
        }
    }

    @Override // defpackage.zh
    public final int e() {
        switch (this.T) {
            case 0:
                return this.U.o;
            default:
                CarouselLayoutManager carouselLayoutManager = this.U;
                return carouselLayoutManager.o - carouselLayoutManager.J();
        }
    }

    @Override // defpackage.zh
    public final int g() {
        switch (this.T) {
            case 0:
                return this.U.K();
            default:
                return 0;
        }
    }

    @Override // defpackage.zh
    public final int h() {
        switch (this.T) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.U;
                return carouselLayoutManager.n - carouselLayoutManager.L();
            default:
                return this.U.n;
        }
    }

    @Override // defpackage.zh
    public final int i() {
        switch (this.T) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.U;
                if (carouselLayoutManager.T0()) {
                    return carouselLayoutManager.n;
                }
                return 0;
        }
    }

    @Override // defpackage.zh
    public final int l() {
        switch (this.T) {
            case 0:
                return 0;
            default:
                return this.U.M();
        }
    }
}
