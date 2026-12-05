package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ij extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ jj c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij(jj jjVar, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = jjVar;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        jj jjVar = this.c;
        jjVar.h(fj.b((Context) jjVar.c, (ui) jjVar.k, (kj) jjVar.j));
    }
}
