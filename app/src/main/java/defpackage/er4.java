package defpackage;

import com.streamflixreborn.streamflix.utils.WebViewResolver;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class er4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ bf1 S;

    public /* synthetic */ er4(bf1 bf1Var, int i) {
        this.R = i;
        this.S = bf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                bf1 bf1Var = this.S;
                if (bf1Var != null) {
                    bf1Var.invoke();
                }
                break;
            case 1:
                bf1 bf1Var2 = this.S;
                if (bf1Var2 != null) {
                    bf1Var2.invoke();
                }
                break;
            default:
                WebViewResolver.cleanup$lambda$23(this.S);
                break;
        }
    }
}
