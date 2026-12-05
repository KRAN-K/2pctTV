package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q32 implements Iterator, a02 {
    public String R;
    public boolean S;
    public final /* synthetic */ zg T;

    public q32(zg zgVar) {
        this.T = zgVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.R == null && !this.S) {
            String line = ((BufferedReader) this.T.b).readLine();
            this.R = line;
            if (line == null) {
                this.S = true;
            }
        }
        return this.R != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.R;
        this.R = null;
        xv1.c(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
