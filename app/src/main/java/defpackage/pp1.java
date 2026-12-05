package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class pp1 extends fn0 {
    public final in0 T;
    public final int U;

    public pp1(in0 in0Var, int i) {
        super(i == 2000 ? 2001 : i);
        this.T = in0Var;
        this.U = 1;
    }

    public static pp1 a(IOException iOException, in0 in0Var, int i) {
        int i2;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = 1004;
        } else {
            i2 = (message == null || !p26.b(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i2 == 2007 ? new op1("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, in0Var, 2007) : new pp1(iOException, in0Var, i2, i);
    }

    public pp1(String str, in0 in0Var, int i) {
        super(str, i == 2000 ? 2001 : i);
        this.T = in0Var;
        this.U = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public pp1(IOException iOException, in0 in0Var, int i, int i2) {
        if (i == 2000 && i2 == 1) {
            i = 2001;
        }
        super(i, iOException);
        this.T = in0Var;
        this.U = i2;
    }

    public pp1(String str, IOException iOException, in0 in0Var, int i) {
        super(str, iOException, i == 2000 ? 2001 : i);
        this.T = in0Var;
        this.U = 1;
    }
}
