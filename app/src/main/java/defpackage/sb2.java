package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class sb2 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final yg2 e;

    public sb2(Context context, yg2 yg2Var) {
        rq1 rq1Var;
        this.e = yg2Var;
        Object obj = yg2Var.S;
        obj.getClass();
        MediaController mediaController = new MediaController(context, (MediaSession.Token) obj);
        this.a = mediaController;
        synchronized (yg2Var.R) {
            rq1Var = yg2Var.T;
        }
        if (rq1Var == null) {
            pb2 pb2Var = new pb2(null);
            pb2Var.R = new WeakReference(this);
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, pb2Var);
        }
    }

    public final void a() {
        rq1 rq1Var;
        ArrayList arrayList = this.c;
        yg2 yg2Var = this.e;
        synchronized (yg2Var.R) {
            rq1Var = yg2Var.T;
        }
        if (rq1Var == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            arrayList.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            this.d.put(null, new qb2());
            throw null;
        }
    }
}
