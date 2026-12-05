package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v30 implements Runnable {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ w30 S;
    public final /* synthetic */ Executor T;
    public final /* synthetic */ long U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ wz X;

    public /* synthetic */ v30(w30 w30Var, Context context, Executor executor, int i, wz wzVar, long j) {
        this.S = w30Var;
        this.W = context;
        this.T = executor;
        this.V = i;
        this.X = wzVar;
        this.U = j;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0105 A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:7:0x003b, B:9:0x0043, B:11:0x006b, B:13:0x0084, B:15:0x008f, B:24:0x00a1, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c2, B:37:0x00cc, B:38:0x00cd, B:39:0x00d9, B:40:0x00da, B:41:0x00e6, B:42:0x00e7, B:43:0x00f3, B:44:0x00f4, B:46:0x0105, B:47:0x010c, B:51:0x0115, B:53:0x012f, B:54:0x0133, B:55:0x013d, B:56:0x013f, B:60:0x0144, B:62:0x0148, B:63:0x014a, B:66:0x014e, B:70:0x0155, B:71:0x0156, B:73:0x015a, B:74:0x017f, B:76:0x0183, B:77:0x0188, B:82:0x0195, B:64:0x014b, B:65:0x014d, B:58:0x0141, B:59:0x0143), top: B:89:0x003b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x013d A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:7:0x003b, B:9:0x0043, B:11:0x006b, B:13:0x0084, B:15:0x008f, B:24:0x00a1, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c2, B:37:0x00cc, B:38:0x00cd, B:39:0x00d9, B:40:0x00da, B:41:0x00e6, B:42:0x00e7, B:43:0x00f3, B:44:0x00f4, B:46:0x0105, B:47:0x010c, B:51:0x0115, B:53:0x012f, B:54:0x0133, B:55:0x013d, B:56:0x013f, B:60:0x0144, B:62:0x0148, B:63:0x014a, B:66:0x014e, B:70:0x0155, B:71:0x0156, B:73:0x015a, B:74:0x017f, B:76:0x0183, B:77:0x0188, B:82:0x0195, B:64:0x014b, B:65:0x014d, B:58:0x0141, B:59:0x0143), top: B:89:0x003b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0140  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148 A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:7:0x003b, B:9:0x0043, B:11:0x006b, B:13:0x0084, B:15:0x008f, B:24:0x00a1, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c2, B:37:0x00cc, B:38:0x00cd, B:39:0x00d9, B:40:0x00da, B:41:0x00e6, B:42:0x00e7, B:43:0x00f3, B:44:0x00f4, B:46:0x0105, B:47:0x010c, B:51:0x0115, B:53:0x012f, B:54:0x0133, B:55:0x013d, B:56:0x013f, B:60:0x0144, B:62:0x0148, B:63:0x014a, B:66:0x014e, B:70:0x0155, B:71:0x0156, B:73:0x015a, B:74:0x017f, B:76:0x0183, B:77:0x0188, B:82:0x0195, B:64:0x014b, B:65:0x014d, B:58:0x0141, B:59:0x0143), top: B:89:0x003b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0156 A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:7:0x003b, B:9:0x0043, B:11:0x006b, B:13:0x0084, B:15:0x008f, B:24:0x00a1, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c2, B:37:0x00cc, B:38:0x00cd, B:39:0x00d9, B:40:0x00da, B:41:0x00e6, B:42:0x00e7, B:43:0x00f3, B:44:0x00f4, B:46:0x0105, B:47:0x010c, B:51:0x0115, B:53:0x012f, B:54:0x0133, B:55:0x013d, B:56:0x013f, B:60:0x0144, B:62:0x0148, B:63:0x014a, B:66:0x014e, B:70:0x0155, B:71:0x0156, B:73:0x015a, B:74:0x017f, B:76:0x0183, B:77:0x0188, B:82:0x0195, B:64:0x014b, B:65:0x014d, B:58:0x0141, B:59:0x0143), top: B:89:0x003b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x015a A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:7:0x003b, B:9:0x0043, B:11:0x006b, B:13:0x0084, B:15:0x008f, B:24:0x00a1, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c2, B:37:0x00cc, B:38:0x00cd, B:39:0x00d9, B:40:0x00da, B:41:0x00e6, B:42:0x00e7, B:43:0x00f3, B:44:0x00f4, B:46:0x0105, B:47:0x010c, B:51:0x0115, B:53:0x012f, B:54:0x0133, B:55:0x013d, B:56:0x013f, B:60:0x0144, B:62:0x0148, B:63:0x014a, B:66:0x014e, B:70:0x0155, B:71:0x0156, B:73:0x015a, B:74:0x017f, B:76:0x0183, B:77:0x0188, B:82:0x0195, B:64:0x014b, B:65:0x014d, B:58:0x0141, B:59:0x0143), top: B:89:0x003b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x017f A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:7:0x003b, B:9:0x0043, B:11:0x006b, B:13:0x0084, B:15:0x008f, B:24:0x00a1, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c2, B:37:0x00cc, B:38:0x00cd, B:39:0x00d9, B:40:0x00da, B:41:0x00e6, B:42:0x00e7, B:43:0x00f3, B:44:0x00f4, B:46:0x0105, B:47:0x010c, B:51:0x0115, B:53:0x012f, B:54:0x0133, B:55:0x013d, B:56:0x013f, B:60:0x0144, B:62:0x0148, B:63:0x014a, B:66:0x014e, B:70:0x0155, B:71:0x0156, B:73:0x015a, B:74:0x017f, B:76:0x0183, B:77:0x0188, B:82:0x0195, B:64:0x014b, B:65:0x014d, B:58:0x0141, B:59:0x0143), top: B:89:0x003b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0183 A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:7:0x003b, B:9:0x0043, B:11:0x006b, B:13:0x0084, B:15:0x008f, B:24:0x00a1, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c2, B:37:0x00cc, B:38:0x00cd, B:39:0x00d9, B:40:0x00da, B:41:0x00e6, B:42:0x00e7, B:43:0x00f3, B:44:0x00f4, B:46:0x0105, B:47:0x010c, B:51:0x0115, B:53:0x012f, B:54:0x0133, B:55:0x013d, B:56:0x013f, B:60:0x0144, B:62:0x0148, B:63:0x014a, B:66:0x014e, B:70:0x0155, B:71:0x0156, B:73:0x015a, B:74:0x017f, B:76:0x0183, B:77:0x0188, B:82:0x0195, B:64:0x014b, B:65:0x014d, B:58:0x0141, B:59:0x0143), top: B:89:0x003b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0188 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #4 {all -> 0x0098, blocks: (B:7:0x003b, B:9:0x0043, B:11:0x006b, B:13:0x0084, B:15:0x008f, B:24:0x00a1, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c2, B:37:0x00cc, B:38:0x00cd, B:39:0x00d9, B:40:0x00da, B:41:0x00e6, B:42:0x00e7, B:43:0x00f3, B:44:0x00f4, B:46:0x0105, B:47:0x010c, B:51:0x0115, B:53:0x012f, B:54:0x0133, B:55:0x013d, B:56:0x013f, B:60:0x0144, B:62:0x0148, B:63:0x014a, B:66:0x014e, B:70:0x0155, B:71:0x0156, B:73:0x015a, B:74:0x017f, B:76:0x0183, B:77:0x0188, B:82:0x0195, B:64:0x014b, B:65:0x014d, B:58:0x0141, B:59:0x0143), top: B:89:0x003b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x015a, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        h30 h30Var;
        om3 om3VarB;
        switch (this.R) {
            case 0:
                w30 w30Var = this.S;
                Context context = this.W;
                Executor executor = this.T;
                int i = this.V;
                wz wzVar = this.X;
                long j = this.U;
                Trace.beginSection(j96.d("CX:initAndRetryRecursively"));
                Context contextA = m76.a(context);
                try {
                    try {
                        if (w30Var.c.j() == null) {
                            throw new lu1(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                        }
                        ll llVar = new ll(w30Var.d, w30Var.e);
                        k30 k30VarD = w30Var.c.d();
                        w30Var.f = new l00(contextA, llVar, k30VarD, w30Var.c.k());
                        if (w30Var.c.l() == null) {
                            throw new lu1(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                        }
                        l00 l00Var = w30Var.f;
                        w30Var.g = e10.a(contextA, l00Var.e, new LinkedHashSet(l00Var.f));
                        if (w30Var.c.m() == null) {
                            throw new lu1(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                        }
                        w30Var.h = new j10(contextA);
                        if (executor instanceof u20) {
                            ((u20) executor).a(w30Var.f);
                        }
                        w30Var.a.x(w30Var.f);
                        u30.a(contextA, w30Var.a, k30VarD);
                        if (i > 1 && j96.a()) {
                            j96.b(-1, "CX:CameraProvider-RetryStatus");
                        }
                        synchronized (w30Var.b) {
                            w30Var.k = 4;
                            break;
                        }
                        wzVar.a(null);
                        Trace.endSection();
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (RuntimeException e) {
                    e = e;
                    h30Var = new h30(j, e);
                    om3VarB = w30Var.i.b(h30Var);
                    if (j96.a()) {
                        j96.b(h30Var.a, "CX:CameraProvider-RetryStatus");
                    }
                    if (om3VarB.b || i >= Integer.MAX_VALUE) {
                        synchronized (w30Var.b) {
                            w30Var.k = 3;
                            break;
                        }
                        if (om3VarB.c) {
                            synchronized (w30Var.b) {
                                w30Var.k = 4;
                                break;
                            }
                            wzVar.a(null);
                        } else if (e instanceof t30) {
                            String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((t30) e).R;
                            ej5.c("CameraX", str, e);
                            wzVar.b(new lu1(new n30(str)));
                        } else if (e instanceof lu1) {
                            wzVar.b(e);
                        } else {
                            wzVar.b(new lu1(e));
                        }
                    } else {
                        SystemClock.elapsedRealtime();
                        ej5.i("CameraX");
                        Handler handler = w30Var.e;
                        v30 v30Var = new v30(w30Var, executor, j, i, contextA, wzVar);
                        long j2 = om3VarB.a;
                        if (Build.VERSION.SDK_INT >= 28) {
                            is0.c(handler, v30Var, j2);
                        } else {
                            Message messageObtain = Message.obtain(handler, v30Var);
                            messageObtain.obj = "retry_token";
                            handler.sendMessageDelayed(messageObtain, j2);
                        }
                    }
                } catch (lu1 e2) {
                    e = e2;
                    h30Var = new h30(j, e);
                    om3VarB = w30Var.i.b(h30Var);
                    if (j96.a()) {
                        j96.b(h30Var.a, "CX:CameraProvider-RetryStatus");
                    }
                    if (om3VarB.b) {
                        synchronized (w30Var.b) {
                            w30Var.k = 3;
                            if (om3VarB.c) {
                                synchronized (w30Var.b) {
                                    w30Var.k = 4;
                                    wzVar.a(null);
                                }
                            } else if (e instanceof t30) {
                                String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((t30) e).R;
                                ej5.c("CameraX", str2, e);
                                wzVar.b(new lu1(new n30(str2)));
                            } else if (e instanceof lu1) {
                                wzVar.b(e);
                            } else {
                                wzVar.b(new lu1(e));
                            }
                        }
                    } else {
                        synchronized (w30Var.b) {
                            w30Var.k = 3;
                            if (om3VarB.c) {
                                synchronized (w30Var.b) {
                                    w30Var.k = 4;
                                    wzVar.a(null);
                                }
                            } else if (e instanceof t30) {
                                String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((t30) e).R;
                                ej5.c("CameraX", str3, e);
                                wzVar.b(new lu1(new n30(str3)));
                            } else if (e instanceof lu1) {
                                wzVar.b(e);
                            } else {
                                wzVar.b(new lu1(e));
                            }
                        }
                    }
                } catch (t30 e3) {
                    e = e3;
                    h30Var = new h30(j, e);
                    om3VarB = w30Var.i.b(h30Var);
                    if (j96.a()) {
                        j96.b(h30Var.a, "CX:CameraProvider-RetryStatus");
                    }
                    if (om3VarB.b) {
                        synchronized (w30Var.b) {
                            w30Var.k = 3;
                            if (om3VarB.c) {
                                synchronized (w30Var.b) {
                                    w30Var.k = 4;
                                    wzVar.a(null);
                                }
                            } else if (e instanceof t30) {
                                String str4 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((t30) e).R;
                                ej5.c("CameraX", str4, e);
                                wzVar.b(new lu1(new n30(str4)));
                            } else if (e instanceof lu1) {
                                wzVar.b(e);
                            } else {
                                wzVar.b(new lu1(e));
                            }
                        }
                    } else {
                        synchronized (w30Var.b) {
                            w30Var.k = 3;
                            if (om3VarB.c) {
                                synchronized (w30Var.b) {
                                    w30Var.k = 4;
                                    wzVar.a(null);
                                }
                            } else if (e instanceof t30) {
                                String str5 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((t30) e).R;
                                ej5.c("CameraX", str5, e);
                                wzVar.b(new lu1(new n30(str5)));
                            } else if (e instanceof lu1) {
                                wzVar.b(e);
                            } else {
                                wzVar.b(new lu1(e));
                            }
                        }
                    }
                }
                break;
            default:
                w30 w30Var2 = this.S;
                Executor executor2 = this.T;
                executor2.execute(new v30(w30Var2, this.W, executor2, this.V + 1, this.X, this.U));
                return;
        }
    }

    public /* synthetic */ v30(w30 w30Var, Executor executor, long j, int i, Context context, wz wzVar) {
        this.S = w30Var;
        this.T = executor;
        this.U = j;
        this.V = i;
        this.W = context;
        this.X = wzVar;
    }
}
