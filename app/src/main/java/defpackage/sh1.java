package defpackage;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sh1 extends Exception {
    public static final StackTraceElement[] W = new StackTraceElement[0];
    public final List R;
    public h02 S;
    public int T;
    public Class U;
    public final String V;

    public sh1(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    public static void a(Throwable th, ArrayList arrayList) {
        if (!(th instanceof sh1)) {
            arrayList.add(th);
            return;
        }
        Iterator it = ((sh1) th).R.iterator();
        while (it.hasNext()) {
            a((Throwable) it.next(), arrayList);
        }
    }

    public static void b(List list, rh1 rh1Var) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            rh1Var.append("Cause (");
            int i2 = i + 1;
            rh1Var.append(String.valueOf(i2));
            rh1Var.append(" of ");
            rh1Var.append(String.valueOf(size));
            rh1Var.append("): ");
            Throwable th = (Throwable) list.get(i);
            if (th instanceof sh1) {
                ((sh1) th).d(rh1Var);
            } else {
                c(th, rh1Var);
            }
            i = i2;
        }
    }

    public static void c(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void d(Appendable appendable) {
        c(this, appendable);
        try {
            b(this.R, new rh1(appendable));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        String strConcat;
        String str2;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.V);
        String str3 = "";
        if (this.U != null) {
            str = ", " + this.U;
        } else {
            str = "";
        }
        sb.append(str);
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                str2 = "LOCAL";
            } else if (i == 2) {
                str2 = "REMOTE";
            } else if (i == 3) {
                str2 = "DATA_DISK_CACHE";
            } else if (i != 4) {
                str2 = i != 5 ? "null" : "MEMORY_CACHE";
            } else {
                str2 = "RESOURCE_DISK_CACHE";
            }
            strConcat = ", ".concat(str2);
        } else {
            strConcat = "";
        }
        sb.append(strConcat);
        if (this.S != null) {
            str3 = ", " + this.S;
        }
        sb.append(str3);
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" causes:");
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Throwable th = (Throwable) obj;
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        d(System.err);
    }

    public sh1(String str, List list) {
        this.V = str;
        setStackTrace(W);
        this.R = list;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        d(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        d(printWriter);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
