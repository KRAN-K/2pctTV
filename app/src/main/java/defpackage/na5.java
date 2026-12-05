package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class na5 implements Closeable {
    public final StringReader R;
    public long Y;
    public int Z;
    public int[] a0;
    public String[] c0;
    public int[] d0;
    public final char[] S = new char[1024];
    public int T = 0;
    public int U = 0;
    public int V = 0;
    public int W = 0;
    public int X = 0;
    public int b0 = 1;

    public na5(StringReader stringReader) {
        int[] iArr = new int[32];
        this.a0 = iArr;
        iArr[0] = 6;
        this.c0 = new String[32];
        this.d0 = new int[32];
        this.R = stringReader;
    }

    public final boolean E(int i) throws IOException {
        int i2;
        int i3 = this.W;
        int i4 = this.T;
        this.W = i3 - i4;
        int i5 = this.U;
        char[] cArr = this.S;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.U = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.U = 0;
        }
        this.T = 0;
        do {
            int i7 = this.U;
            int i8 = this.R.read(cArr, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.U + i8;
            this.U = i2;
            if (this.V == 0 && this.W == 0 && i2 > 0 && cArr[0] == 65279) {
                this.T++;
                this.W = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final boolean G(char c) throws pa5 {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        q("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0141  */
    /* JADX WARN: Code duplicated, block: B:101:0x0145 A[PHI: r1 r4
  0x0145: PHI (r1v33 int) = (r1v32 int), (r1v47 int) binds: [B:93:0x012e, B:100:0x0141] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r4v7 int) = (r4v6 int), (r4v18 int) binds: [B:93:0x012e, B:100:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0151  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x01d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x01e1 A[DONT_INVERT, PHI: r10
  0x01e1: PHI (r10v15 char) = (r10v5 char), (r10v16 char) binds: [B:143:0x01b8, B:149:0x01c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:161:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:174:0x0204  */
    /* JADX WARN: Code duplicated, block: B:176:0x020a  */
    /* JADX WARN: Code duplicated, block: B:179:0x020f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0220 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:185:0x0221  */
    /* JADX WARN: Code duplicated, block: B:187:0x022b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0231  */
    /* JADX WARN: Code duplicated, block: B:191:0x0235 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:246:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    /* JADX WARN: Code duplicated, block: B:97:0x0137  */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01ce, code lost:
    
        if (r3 == false) goto L157;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a() {
        /*
            Method dump skipped, instruction units count: 683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na5.a():int");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.X = 0;
        this.a0[0] = 8;
        this.b0 = 1;
        this.R.close();
    }

    public final String d() {
        int i = this.V;
        int i2 = this.T;
        int i3 = this.W;
        StringBuilder sb = new StringBuilder(" at line ");
        sb.append(i + 1);
        sb.append(" column ");
        sb.append((i2 - i3) + 1);
        sb.append(" path ");
        StringBuilder sb2 = new StringBuilder("$");
        for (int i4 = 0; i4 < this.b0; i4++) {
            int i5 = this.a0[i4];
            if (i5 == 1 || i5 == 2) {
                int i6 = this.d0[i4];
                sb2.append('[');
                sb2.append(i6);
                sb2.append(']');
            } else if (i5 == 3 || i5 == 4 || i5 == 5) {
                sb2.append('.');
                String str = this.c0[i4];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public final String f() {
        String str;
        int iA = this.X;
        if (iA == 0) {
            iA = a();
        }
        if (iA == 10) {
            str = v();
        } else if (iA == 8) {
            str = r('\'');
        } else if (iA == 9) {
            str = r('\"');
        } else if (iA == 11) {
            str = null;
        } else if (iA == 15) {
            str = Long.toString(this.Y);
        } else {
            if (iA != 16) {
                throw new IllegalStateException("Expected a string but was " + ((Object) ex2.j(k())) + d());
            }
            str = new String(this.S, this.T, this.Z);
            this.T += this.Z;
        }
        this.X = 0;
        int[] iArr = this.d0;
        int i = this.b0 - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public final int k() {
        int iA = this.X;
        if (iA == 0) {
            iA = a();
        }
        switch (iA) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    public final int n(boolean z) throws IOException {
        int i = this.T;
        int i2 = this.U;
        while (true) {
            if (i == i2) {
                this.T = i;
                if (!E(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(d()));
                    }
                    return -1;
                }
                i = this.T;
                i2 = this.U;
            }
            int i3 = i + 1;
            char c = this.S[i];
            if (c == '\n') {
                this.V++;
                this.W = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c != '/') {
                    if (c != '#') {
                        this.T = i3;
                        return c;
                    }
                    this.T = i3;
                    q("Use JsonReader.setLenient(true) to accept malformed JSON");
                    throw null;
                }
                this.T = i3;
                if (i3 == i2) {
                    this.T = i;
                    boolean zE = E(2);
                    this.T++;
                    if (!zE) {
                        return 47;
                    }
                }
                q("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            }
            i = i3;
        }
    }

    public final void q(String str) throws pa5 {
        throw new pa5(str.concat(d()));
    }

    public final String r(char c) {
        int i;
        char[] cArr;
        int i2;
        StringBuilder sb = null;
        do {
            int i3 = this.T;
            int i4 = this.U;
            while (true) {
                int i5 = i4;
                i = i3;
                while (true) {
                    cArr = this.S;
                    if (i3 < i5) {
                        int i6 = i3 + 1;
                        char c2 = cArr[i3];
                        if (c2 == c) {
                            this.T = i6;
                            int i7 = (i6 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i7);
                            }
                            sb.append(cArr, i, i7);
                            return sb.toString();
                        }
                        char c3 = '\n';
                        if (c2 == '\\') {
                            this.T = i6;
                            int i8 = i6 - i;
                            int i9 = i8 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i8 + i8, 16));
                            }
                            sb.append(cArr, i, i9);
                            if (this.T == this.U && !E(1)) {
                                q("Unterminated escape sequence");
                                throw null;
                            }
                            int i10 = this.T;
                            int i11 = i10 + 1;
                            this.T = i11;
                            char c4 = cArr[i10];
                            if (c4 != '\n') {
                                if (c4 != '\"' && c4 != '\'' && c4 != '/' && c4 != '\\') {
                                    if (c4 == 'b') {
                                        c3 = '\b';
                                    } else if (c4 == 'f') {
                                        c3 = '\f';
                                    } else if (c4 == 'n') {
                                        continue;
                                    } else if (c4 == 'r') {
                                        c3 = '\r';
                                    } else if (c4 == 't') {
                                        c3 = '\t';
                                    } else {
                                        if (c4 != 'u') {
                                            q("Invalid escape sequence");
                                            throw null;
                                        }
                                        if (i10 + 5 > this.U && !E(4)) {
                                            q("Unterminated escape sequence");
                                            throw null;
                                        }
                                        int i12 = this.T;
                                        int i13 = i12 + 4;
                                        c3 = 0;
                                        while (i12 < i13) {
                                            char c5 = cArr[i12];
                                            char c6 = (char) (c3 << 4);
                                            if (c5 >= '0' && c5 <= '9') {
                                                i2 = c5 - '0';
                                            } else if (c5 >= 'a' && c5 <= 'f') {
                                                i2 = c5 - 'W';
                                            } else {
                                                if (c5 < 'A' || c5 > 'F') {
                                                    throw new NumberFormatException("\\u".concat(new String(cArr, this.T, 4)));
                                                }
                                                i2 = c5 - '7';
                                            }
                                            c3 = (char) (i2 + c6);
                                            i12++;
                                        }
                                        this.T += 4;
                                    }
                                }
                                sb.append(c3);
                                i3 = this.T;
                                i4 = this.U;
                            } else {
                                this.V++;
                                this.W = i11;
                            }
                            c3 = c4;
                            sb.append(c3);
                            i3 = this.T;
                            i4 = this.U;
                        } else {
                            if (c2 == '\n') {
                                this.V++;
                                this.W = i6;
                            }
                            i3 = i6;
                        }
                    }
                }
            }
            if (sb == null) {
                int i14 = i3 - i;
                sb = new StringBuilder(Math.max(i14 + i14, 16));
            }
            sb.append(cArr, i, i3 - i);
            this.T = i3;
        } while (E(1));
        q("Unterminated string");
        throw null;
    }

    public final String toString() {
        return na5.class.getSimpleName().concat(d());
    }

    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    public final String v() {
        char[] cArr;
        String string;
        int i = 0;
        StringBuilder sb = null;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.T + i2;
                int i4 = this.U;
                cArr = this.S;
                if (i3 < i4) {
                    char c = cArr[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        q("Use JsonReader.setLenient(true) to accept malformed JSON");
                        throw null;
                    }
                    i = i2;
                } else if (i2 >= 1024) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.T, i2);
                    this.T += i2;
                } else if (!E(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(cArr, this.T, i);
                } else {
                    sb.append(cArr, this.T, i);
                    string = sb.toString();
                }
                this.T += i;
                return string;
            }
        } while (E(1));
        if (sb == null) {
            string = new String(cArr, this.T, i);
        } else {
            sb.append(cArr, this.T, i);
            string = sb.toString();
        }
        this.T += i;
        return string;
    }

    public final void z(int i) {
        int i2 = this.b0;
        int[] iArr = this.a0;
        if (i2 == iArr.length) {
            int i3 = i2 + i2;
            this.a0 = Arrays.copyOf(iArr, i3);
            this.d0 = Arrays.copyOf(this.d0, i3);
            this.c0 = (String[]) Arrays.copyOf(this.c0, i3);
        }
        int[] iArr2 = this.a0;
        int i4 = this.b0;
        this.b0 = i4 + 1;
        iArr2[i4] = i;
    }
}
