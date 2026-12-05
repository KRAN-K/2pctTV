package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class if4 extends hf4 {
    public boolean e0;

    @Override // defpackage.hf4
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ hf4 v() {
        v();
        return this;
    }

    @Override // defpackage.hf4, defpackage.zh
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final void v() {
        super.v();
        this.e0 = true;
    }

    @Override // defpackage.zh
    public final String toString() {
        boolean z = this.e0;
        String str = z ? "<!" : "<?";
        String str2 = z ? ">" : "?>";
        qi qiVar = this.W;
        if (qiVar == null || qiVar.R <= 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String str3 = this.T;
            return sc0.i(sb, str3 != null ? str3 : "[unset]", str2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String str4 = this.T;
        sb2.append(str4 != null ? str4 : "[unset]");
        sb2.append(" ");
        sb2.append(this.W.toString());
        sb2.append(str2);
        return sb2.toString();
    }
}
