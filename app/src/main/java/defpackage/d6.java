package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d6 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ q6 S;

    public /* synthetic */ d6(q6 q6Var, int i) {
        this.R = i;
        this.S = q6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                q6 q6Var = this.S;
                xv1.f(q6Var, "this$0");
                q6Var.h();
                break;
            default:
                q6 q6Var2 = this.S;
                if (!q6Var2.l && !q6Var2.g) {
                    q6Var2.e.evaluateJavascript("(function(){var a=document.querySelector('.slot a[href^=\"http\"]')||document.querySelector('a[href^=\"http\"]');return a?a.href:null})()", new h6(q6Var2, 0));
                    break;
                }
                break;
        }
    }
}
