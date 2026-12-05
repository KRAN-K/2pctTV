package defpackage;

import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class di5 {
    public final /* synthetic */ int a = 3;

    public static Object a(Future future) {
        n26.f("Future was expected to be done, " + future, future.isDone());
        return b(future);
    }

    public static Object b(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static gt1 c(Object obj) {
        return obj == null ? gt1.T : new gt1(obj, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x12 d(bf1 bf1Var) {
        e22[] e22VarArr = e22.R;
        v01 v01Var = v01.m0;
        io3 io3Var = new io3();
        io3Var.R = (u02) bf1Var;
        io3Var.S = v01Var;
        return io3Var;
    }

    public static f74 e(bf1 bf1Var) {
        xv1.f(bf1Var, "initializer");
        return new f74(bf1Var);
    }

    public static s42 f(s42 s42Var) {
        s42Var.getClass();
        return s42Var.isDone() ? s42Var : f56.a(new ig1(s42Var, 1));
    }

    public static void g(boolean z, s42 s42Var, wz wzVar, rv0 rv0Var) {
        s42Var.getClass();
        wzVar.getClass();
        rv0Var.getClass();
        s42Var.a(new lg1(s42Var, new ze1(wzVar, 1), 0), rv0Var);
        if (z) {
            s4 s4Var = new s4(s42Var, 10);
            rv0 rv0VarA = a66.a();
            zk3 zk3Var = wzVar.c;
            if (zk3Var != null) {
                zk3Var.a(s4Var, rv0VarA);
            }
        }
    }

    public static s70 h(s42 s42Var, kh khVar, Executor executor) {
        s70 s70Var = new s70(khVar, s42Var);
        s42Var.a(s70Var, executor);
        return s70Var;
    }

    public static HashMap i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (HashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str.getBytes(), 0))).readObject();
        } catch (IOException | ClassNotFoundException unused) {
            return null;
        }
    }

    public abstract HashMap j();

    public String toString() {
        switch (this.a) {
            case 3:
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(j());
                    objectOutputStream.close();
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                } catch (IOException unused) {
                    return null;
                }
            default:
                return super.toString();
        }
    }
}
