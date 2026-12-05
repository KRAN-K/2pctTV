package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dd3 implements tw4 {
    public final /* synthetic */ int a;
    public boolean b = false;
    public boolean c = false;
    public j91 d;
    public final bt2 e;

    public /* synthetic */ dd3(bt2 bt2Var, int i) {
        this.a = i;
        this.e = bt2Var;
    }

    @Override // defpackage.tw4
    public final tw4 add(String str) {
        switch (this.a) {
            case 0:
                if (this.b) {
                    throw new o31("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cd3) this.e).b(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new o31("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xg5) this.e).a(this.d, str, this.c);
                return this;
        }
    }

    @Override // defpackage.tw4
    public final tw4 add(boolean z) {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    this.b = true;
                    ((cd3) this.e).a(this.d, z ? 1 : 0, this.c);
                    return this;
                }
                throw new o31("Cannot encode a second value in the ValueEncoderContext");
            default:
                if (!this.b) {
                    this.b = true;
                    ((xg5) this.e).b(this.d, z ? 1 : 0, this.c);
                    return this;
                }
                throw new o31("Cannot encode a second value in the ValueEncoderContext");
        }
    }
}
