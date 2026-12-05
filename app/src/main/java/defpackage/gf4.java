package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gf4 extends hf4 {
    @Override // defpackage.hf4, defpackage.zh
    /* JADX INFO: renamed from: G */
    public final hf4 v() {
        super.v();
        this.W = null;
        return this;
    }

    @Override // defpackage.zh
    public final String toString() {
        String str = this.V ? "/>" : ">";
        qi qiVar = this.W;
        if (qiVar == null || qiVar.R <= 0) {
            StringBuilder sb = new StringBuilder("<");
            String str2 = this.T;
            return sc0.i(sb, str2 != null ? str2 : "[unset]", str);
        }
        StringBuilder sb2 = new StringBuilder("<");
        String str3 = this.T;
        sb2.append(str3 != null ? str3 : "[unset]");
        sb2.append(" ");
        sb2.append(this.W.toString());
        sb2.append(str);
        return sb2.toString();
    }
}
