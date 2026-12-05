package defpackage;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yj5 {
    public static final ConditionVariable c = new ConditionVariable();
    public static volatile ka d = null;
    public static volatile Random e = null;
    public final sm5 a;
    public volatile Boolean b;

    public yj5(sm5 sm5Var) {
        this.a = sm5Var;
        sm5Var.b.execute(new ii4(this, 10));
    }

    public final void a(int i, int i2, long j, String str, Exception exc) {
        try {
            c.block();
            if (!this.b.booleanValue() || d == null) {
                return;
            }
            dg5 dg5VarM = tp5.m();
            String packageName = this.a.a.getPackageName();
            if (dg5VarM.T) {
                dg5VarM.h();
                dg5VarM.T = false;
            }
            tp5.r((tp5) dg5VarM.S, packageName);
            if (dg5VarM.T) {
                dg5VarM.h();
                dg5VarM.T = false;
            }
            tp5.n((tp5) dg5VarM.S, j);
            if (str != null) {
                if (dg5VarM.T) {
                    dg5VarM.h();
                    dg5VarM.T = false;
                }
                tp5.q((tp5) dg5VarM.S, str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                String string = stringWriter.toString();
                if (dg5VarM.T) {
                    dg5VarM.h();
                    dg5VarM.T = false;
                }
                tp5.o((tp5) dg5VarM.S, string);
                String name = exc.getClass().getName();
                if (dg5VarM.T) {
                    dg5VarM.h();
                    dg5VarM.T = false;
                }
                tp5.p((tp5) dg5VarM.S, name);
            }
            ka kaVar = d;
            byte[] bArrB = ((tp5) dg5VarM.e()).b();
            kaVar.getClass();
            di diVar = new di();
            diVar.d = kaVar;
            diVar.c = bArrB;
            diVar.b = i;
            if (i2 != -1) {
                diVar.a = i2;
            }
            diVar.i();
        } catch (Exception unused) {
        }
    }
}
