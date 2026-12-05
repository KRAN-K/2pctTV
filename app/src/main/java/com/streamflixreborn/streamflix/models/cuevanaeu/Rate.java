package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.ix0;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Rate {
    public static final Companion Companion = new Companion(null);
    private Double average;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Rate$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Rate() {
        this((Double) null, 1, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Rate copy$default(Rate rate, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = rate.average;
        }
        return rate.copy(d);
    }

    public static final /* synthetic */ void write$Self$app_release(Rate rate, if0 if0Var, es3 es3Var) {
        if (!if0Var.f() && rate.average == null) {
            return;
        }
        ix0 ix0Var = ix0.a;
        Double d = rate.average;
        if0Var.e();
    }

    public final Double component1() {
        return this.average;
    }

    public final Rate copy(Double d) {
        return new Rate(d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Rate) && xv1.a(this.average, ((Rate) obj).average);
    }

    public final Double getAverage() {
        return this.average;
    }

    public int hashCode() {
        Double d = this.average;
        if (d == null) {
            return 0;
        }
        return d.hashCode();
    }

    public final void setAverage(Double d) {
        this.average = d;
    }

    public String toString() {
        return "Rate(average=" + this.average + ")";
    }

    public /* synthetic */ Rate(int i, Double d, is3 is3Var) {
        if ((i & 1) == 0) {
            this.average = null;
        } else {
            this.average = d;
        }
    }

    public Rate(Double d) {
        this.average = d;
    }

    public /* synthetic */ Rate(Double d, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : d);
    }

    public static /* synthetic */ void getAverage$annotations() {
    }
}
