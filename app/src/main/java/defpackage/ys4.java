package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ys4 {
    public final Object fromJson(Reader reader) throws IOException {
        return read(new jz1(reader));
    }

    public final Object fromJsonTree(ky1 ky1Var) {
        try {
            return read(new oz1(ky1Var));
        } catch (IOException e) {
            throw new ry1(e);
        }
    }

    public final ys4 nullSafe() {
        return new bz3(this, 3);
    }

    public abstract Object read(jz1 jz1Var);

    public final void toJson(Writer writer, Object obj) throws IOException {
        write(new tz1(writer), obj);
    }

    public final ky1 toJsonTree(Object obj) {
        try {
            qz1 qz1Var = new qz1();
            write(qz1Var, obj);
            ArrayList arrayList = qz1Var.c0;
            if (arrayList.isEmpty()) {
                return qz1Var.e0;
            }
            throw new IllegalStateException("Expected one JSON element but was " + arrayList);
        } catch (IOException e) {
            throw new ry1(e);
        }
    }

    public abstract void write(tz1 tz1Var, Object obj);

    public final Object fromJson(String str) throws IOException {
        return fromJson(new StringReader(str));
    }

    public final String toJson(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, obj);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new ry1(e);
        }
    }
}
