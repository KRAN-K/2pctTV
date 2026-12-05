package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x40 extends b74 {
    public final /* synthetic */ int a;
    public final Object b;

    public x40(List list, int i) {
        this.a = i;
        switch (i) {
            case 2:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.addAll(list);
                break;
            default:
                this.b = list.isEmpty() ? new c20() : list.size() == 1 ? (CameraCaptureSession.StateCallback) list.get(0) : new b20(list);
                break;
        }
    }

    @Override // defpackage.b74
    public void a(e74 e74Var) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onActive((CameraCaptureSession) ((sp5) e74Var.r().S).R);
                break;
            case 2:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b74) obj).a(e74Var);
                }
                break;
        }
    }

    @Override // defpackage.b74
    public void b(e74 e74Var) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onCaptureQueueEmpty((CameraCaptureSession) ((sp5) e74Var.r().S).R);
                break;
            case 2:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b74) obj).b(e74Var);
                }
                break;
        }
    }

    @Override // defpackage.b74
    public void c(e74 e74Var) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onClosed((CameraCaptureSession) ((sp5) e74Var.r().S).R);
                break;
            case 2:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b74) obj).c(e74Var);
                }
                break;
        }
    }

    @Override // defpackage.b74
    public final void d(e74 e74Var) {
        switch (this.a) {
            case 0:
                synchronized (((y40) this.b).a) {
                    try {
                        switch (t00.B(((y40) this.b).i)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: ".concat(t00.D(((y40) this.b).i)));
                            case 3:
                            case 5:
                            case 6:
                                ((y40) this.b).d();
                                break;
                            case 7:
                                ej5.a("CaptureSession");
                                break;
                        }
                        ej5.b("CaptureSession", "CameraCaptureSession.onConfigureFailed() ".concat(t00.D(((y40) this.b).i)));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigureFailed((CameraCaptureSession) ((sp5) e74Var.r().S).R);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b74) obj).d(e74Var);
                }
                return;
        }
    }

    @Override // defpackage.b74
    public final void e(e74 e74Var) {
        switch (this.a) {
            case 0:
                synchronized (((y40) this.b).a) {
                    try {
                        switch (t00.B(((y40) this.b).i)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                                throw new IllegalStateException("onConfigured() should not be possible in state: ".concat(t00.D(((y40) this.b).i)));
                            case 3:
                                y40 y40Var = (y40) this.b;
                                y40Var.i = 5;
                                y40Var.e = e74Var;
                                ej5.a("CaptureSession");
                                y40 y40Var2 = (y40) this.b;
                                y40Var2.j(y40Var2.f);
                                y40 y40Var3 = (y40) this.b;
                                y40Var3.o.c().a(new d3(y40Var3, 17), a66.a());
                                break;
                            case 5:
                                ((y40) this.b).e = e74Var;
                                break;
                            case 6:
                                e74Var.j();
                                break;
                        }
                        ej5.a("CaptureSession");
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigured((CameraCaptureSession) ((sp5) e74Var.r().S).R);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b74) obj).e(e74Var);
                }
                return;
        }
    }

    @Override // defpackage.b74
    public final void f(e74 e74Var) {
        switch (this.a) {
            case 0:
                synchronized (((y40) this.b).a) {
                    try {
                        if (t00.B(((y40) this.b).i) == 0) {
                            throw new IllegalStateException("onReady() should not be possible in state: ".concat(t00.D(((y40) this.b).i)));
                        }
                        ej5.a("CaptureSession");
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onReady((CameraCaptureSession) ((sp5) e74Var.r().S).R);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b74) obj).f(e74Var);
                }
                return;
        }
    }

    @Override // defpackage.b74
    public final void g(e74 e74Var) {
        switch (this.a) {
            case 0:
                synchronized (((y40) this.b).a) {
                    try {
                        if (((y40) this.b).i == 1) {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: ".concat(t00.D(((y40) this.b).i)));
                        }
                        ej5.a("CaptureSession");
                        ((y40) this.b).d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b74) obj).g(e74Var);
                }
                return;
        }
    }

    @Override // defpackage.b74
    public void h(e74 e74Var, Surface surface) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onSurfacePrepared((CameraCaptureSession) ((sp5) e74Var.r().S).R, surface);
                break;
            case 2:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b74) obj).h(e74Var, surface);
                }
                break;
        }
    }

    public x40(y40 y40Var) {
        this.a = 0;
        this.b = y40Var;
    }

    private final void i(e74 e74Var) {
    }
}
