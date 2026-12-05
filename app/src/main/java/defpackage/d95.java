package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d95 extends ui3 {
    public final Context a;
    public final /* synthetic */ fi1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d95(fi1 fi1Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 1);
        this.b = fi1Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = gi1.a;
        fi1 fi1Var = this.b;
        Context context = this.a;
        int iC = fi1Var.c(context, i);
        int i2 = ni1.c;
        if (iC == 1 || iC == 2 || iC == 3 || iC == 9) {
            Intent intentB = fi1Var.b(context, iC, "n");
            fi1Var.g(context, iC, intentB == null ? null : PendingIntent.getActivity(context, 0, intentB, 201326592));
        }
    }
}
