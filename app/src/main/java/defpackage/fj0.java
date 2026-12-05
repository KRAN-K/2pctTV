package defpackage;

import java.io.File;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fj0 implements aq5 {
    public final /* synthetic */ int R;
    public Object S;
    public volatile Object T;

    public fj0(Class cls) {
        this.R = 2;
        this.S = cls.getName();
    }

    public Logger a() {
        Logger logger = (Logger) this.T;
        if (logger != null) {
            return logger;
        }
        synchronized (this) {
            try {
                Logger logger2 = (Logger) this.T;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger((String) this.S);
                this.T = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public tv0 b() {
        if (((tv0) this.T) == null) {
            synchronized (this) {
                try {
                    if (((tv0) this.T) == null) {
                        File cacheDir = ((n8) ((ze1) this.S).S).R.getCacheDir();
                        fw0 fw0Var = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.mkdirs() || (file.exists() && file.isDirectory()))) {
                            fw0Var = new fw0();
                            fw0Var.U = new k65(7, (byte) 0);
                            fw0Var.T = file;
                            fw0Var.R = 262144000L;
                            fw0Var.S = new k65(14, (byte) 0);
                        }
                        this.T = fw0Var;
                    }
                    if (((tv0) this.T) == null) {
                        this.T = new im0(3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (tv0) this.T;
    }

    public String toString() {
        switch (this.R) {
            case 3:
                Object objP = (aq5) this.T;
                if (objP == df6.l0) {
                    objP = cd2.p("<supplier that returned ", String.valueOf(this.S), ">");
                }
                return cd2.p("Suppliers.memoize(", String.valueOf(objP), ")");
            default:
                return super.toString();
        }
    }

    @Override // defpackage.aq5
    public Object zza() {
        aq5 aq5Var = (aq5) this.T;
        df6 df6Var = df6.l0;
        if (aq5Var != df6Var) {
            synchronized (this) {
                try {
                    if (((aq5) this.T) != df6Var) {
                        Object objZza = ((aq5) this.T).zza();
                        this.S = objZza;
                        this.T = df6Var;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.S;
    }

    public fj0(int i) {
        this.R = i;
        switch (i) {
            case 3:
                break;
            default:
                this.S = new CopyOnWriteArraySet();
                break;
        }
    }

    public fj0(ze1 ze1Var) {
        this.R = 1;
        this.S = ze1Var;
    }
}
