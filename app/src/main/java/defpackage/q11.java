package defpackage;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q11 implements m11, im2 {
    public final Context R;

    public q11(Context context, int i) {
        switch (i) {
            case 1:
                this.R = context;
                break;
            default:
                this.R = context.getApplicationContext();
                break;
        }
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new rj2(this.R, 1);
    }

    @Override // defpackage.m11
    public void a(ea6 ea6Var) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new zf0("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new q7(this, ea6Var, threadPoolExecutor, 15));
    }
}
