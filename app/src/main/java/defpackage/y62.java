package defpackage;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y62 extends Writer {
    public final /* synthetic */ int R;
    public final StringBuilder S;

    public y62(int i) {
        this.R = 1;
        StringBuilder sb = new StringBuilder(i);
        this.S = sb;
        ((Writer) this).lock = sb;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        switch (this.R) {
            case 1:
                write(String.valueOf(charSequence));
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.R) {
            case 0:
                f();
                break;
        }
    }

    public void f() {
        StringBuilder sb = this.S;
        if (sb.length() > 0) {
            sb.toString();
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        switch (this.R) {
            case 0:
                f();
                break;
        }
    }

    public String toString() {
        switch (this.R) {
            case 1:
                return this.S.toString();
            default:
                return super.toString();
        }
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        switch (this.R) {
            case 1:
                this.S.append((char) i);
                break;
            default:
                super.write(i);
                break;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence) throws IOException {
        switch (this.R) {
            case 1:
                write(String.valueOf(charSequence));
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        int i3;
        switch (this.R) {
            case 0:
                for (int i4 = 0; i4 < i2; i4++) {
                    char c = cArr[i + i4];
                    if (c == '\n') {
                        f();
                    } else {
                        this.S.append(c);
                    }
                }
                return;
            default:
                if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                if (i2 == 0) {
                    return;
                }
                this.S.append(cArr, i, i2);
                return;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) throws IOException {
        switch (this.R) {
            case 1:
                if (charSequence == null) {
                    charSequence = "null";
                }
                write(String.valueOf(charSequence.subSequence(i, i2)));
                return this;
            default:
                return super.append(charSequence, i, i2);
        }
    }

    public y62() {
        this.R = 0;
        this.S = new StringBuilder(128);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
        switch (this.R) {
            case 1:
                if (charSequence == null) {
                    charSequence = "null";
                }
                write(String.valueOf(charSequence.subSequence(i, i2)));
                return this;
            default:
                return super.append(charSequence, i, i2);
        }
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        switch (this.R) {
            case 1:
                this.S.append(str);
                break;
            default:
                super.write(str);
                break;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) throws IOException {
        switch (this.R) {
            case 1:
                write(c);
                return this;
            default:
                return super.append(c);
        }
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        switch (this.R) {
            case 1:
                this.S.append((CharSequence) str, i, i2 + i);
                break;
            default:
                super.write(str, i, i2);
                break;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(char c) throws IOException {
        switch (this.R) {
            case 1:
                write(c);
                return this;
            default:
                return super.append(c);
        }
    }

    private final void a() {
    }

    private final void d() {
    }
}
