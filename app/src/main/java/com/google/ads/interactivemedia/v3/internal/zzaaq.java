package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;
import defpackage.sc0;
import defpackage.t00;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zzaaq implements Closeable {
    private final Reader zzb;
    private long zzi;
    private int zzj;
    private String zzk;
    private int[] zzl;
    private String[] zzn;
    private int[] zzo;
    private zzuq zzc = zzuq.LEGACY_STRICT;
    private final char[] zzd = new char[1024];
    private int zze = 0;
    private int zzf = 0;
    private int zzg = 0;
    private int zzh = 0;
    int zza = 0;
    private int zzm = 1;

    static {
        zzwa.zza = new zzaap();
    }

    public zzaaq(Reader reader) {
        int[] iArr = new int[32];
        this.zzl = iArr;
        iArr[0] = 6;
        this.zzn = new String[32];
        this.zzo = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.zzb = reader;
    }

    private String zzA(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.zzm;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.zzl[i];
            switch (i3) {
                case 1:
                case 2:
                    int i4 = this.zzo[i];
                    if (z && i4 > 0 && i == i2 - 1) {
                        i4--;
                    }
                    sb.append('[');
                    sb.append(i4);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.zzn[i];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(cd2.l(i3, "Unknown scope value: "));
            }
            i++;
        }
    }

    private final String zzB(char c) throws IOException {
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i = this.zze;
            int i2 = this.zzf;
            int i3 = i;
            while (true) {
                cArr = this.zzd;
                if (i < i2) {
                    int i4 = i + 1;
                    char c2 = cArr[i];
                    if (this.zzc == zzuq.STRICT && c2 < ' ') {
                        throw zzy("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                    }
                    if (c2 == c) {
                        int i5 = (i4 - i3) - 1;
                        this.zze = i4;
                        if (sb == null) {
                            return new String(cArr, i3, i5);
                        }
                        sb.append(cArr, i3, i5);
                        return sb.toString();
                    }
                    if (c2 == '\\') {
                        int i6 = i4 - i3;
                        int i7 = i6 - 1;
                        this.zze = i4;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max(i6 + i6, 16));
                        }
                        sb.append(cArr, i3, i7);
                        sb.append(zzd());
                        i3 = this.zze;
                        i2 = this.zzf;
                        i = i3;
                    } else {
                        if (c2 == '\n') {
                            this.zzg++;
                            this.zzh = i4;
                        }
                        i = i4;
                    }
                }
            }
            int i8 = i - i3;
            if (sb == null) {
                sb = new StringBuilder(Math.max(i8 + i8, 16));
            }
            sb.append(cArr, i3, i8);
            this.zze = i;
        } while (zzI(1));
        throw zzy("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    private final String zzC() throws IOException {
        String string;
        int i = 0;
        StringBuilder sb = null;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.zze + i2;
                if (i3 < this.zzf) {
                    char c = this.zzd[i3];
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
                        zzD();
                    }
                    i = i2;
                } else if (i2 >= 1024) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.zzd, this.zze, i2);
                    this.zze += i2;
                    if (!zzI(1)) {
                    }
                } else if (!zzI(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(this.zzd, this.zze, i);
                } else {
                    sb.append(this.zzd, this.zze, i);
                    string = sb.toString();
                }
                this.zze += i;
                return string;
            }
        }
    }

    private final void zzD() throws zzaat {
        if (this.zzc != zzuq.LENIENT) {
            throw zzy("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    private final void zzE(int i) {
        int i2 = this.zzm;
        int[] iArr = this.zzl;
        if (i2 == iArr.length) {
            int i3 = i2 + i2;
            this.zzl = Arrays.copyOf(iArr, i3);
            this.zzo = Arrays.copyOf(this.zzo, i3);
            this.zzn = (String[]) Arrays.copyOf(this.zzn, i3);
        }
        int[] iArr2 = this.zzl;
        int i4 = this.zzm;
        this.zzm = i4 + 1;
        iArr2[i4] = i;
    }

    private final void zzF(char c) throws IOException {
        do {
            int i = this.zze;
            int i2 = this.zzf;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.zzd[i];
                if (c2 == c) {
                    this.zze = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.zze = i3;
                    zzd();
                    i = this.zze;
                    i2 = this.zzf;
                } else {
                    if (c2 == '\n') {
                        this.zzg++;
                        this.zzh = i3;
                    }
                    i = i3;
                }
            }
            this.zze = i;
        } while (zzI(1));
        throw zzy("Unterminated string");
    }

    private final void zzG() throws IOException {
        char c;
        do {
            if (this.zze >= this.zzf && !zzI(1)) {
                return;
            }
            char[] cArr = this.zzd;
            int i = this.zze;
            int i2 = i + 1;
            this.zze = i2;
            c = cArr[i];
            if (c == '\n') {
                this.zzg++;
                this.zzh = i2;
                return;
            }
        } while (c != '\r');
    }

    private final void zzH() throws IOException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.zze + i;
                if (i2 < this.zzf) {
                    char c = this.zzd[i2];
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
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        zzD();
                    }
                    this.zze += i;
                    return;
                }
                this.zze = i2;
            }
        } while (zzI(1));
    }

    private final boolean zzI(int i) throws IOException {
        int i2;
        int i3 = this.zzh;
        int i4 = this.zze;
        this.zzh = i3 - i4;
        char[] cArr = this.zzd;
        int i5 = this.zzf;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.zzf = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.zzf = 0;
        }
        this.zze = 0;
        do {
            Reader reader = this.zzb;
            int i7 = this.zzf;
            int i8 = reader.read(cArr, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.zzf + i8;
            this.zzf = i2;
            if (this.zzg == 0 && this.zzh == 0 && i2 > 0 && cArr[0] == 65279) {
                this.zze++;
                this.zzh = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private final boolean zzJ(char c) throws IOException {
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
        zzD();
        return false;
    }

    private final char zzd() throws IOException {
        int i;
        if (this.zze == this.zzf && !zzI(1)) {
            throw zzy("Unterminated escape sequence");
        }
        char[] cArr = this.zzd;
        int i2 = this.zze;
        int i3 = i2 + 1;
        this.zze = i3;
        char c = cArr[i2];
        if (c != '\n') {
            if (c != '\"') {
                if (c != '\'') {
                    if (c != '/' && c != '\\') {
                        if (c == 'b') {
                            return '\b';
                        }
                        if (c == 'f') {
                            return '\f';
                        }
                        if (c == 'n') {
                            return '\n';
                        }
                        if (c == 'r') {
                            return '\r';
                        }
                        if (c == 't') {
                            return '\t';
                        }
                        if (c != 'u') {
                            throw zzy("Invalid escape sequence");
                        }
                        if (i2 + 5 > this.zzf && !zzI(4)) {
                            throw zzy("Unterminated escape sequence");
                        }
                        int i4 = this.zze;
                        int i5 = i4 + 4;
                        int i6 = 0;
                        while (i4 < i5) {
                            char[] cArr2 = this.zzd;
                            int i7 = i6 << 4;
                            char c2 = cArr2[i4];
                            if (c2 >= '0' && c2 <= '9') {
                                i = c2 - '0';
                            } else if (c2 >= 'a' && c2 <= 'f') {
                                i = c2 - 'W';
                            } else {
                                if (c2 < 'A' || c2 > 'F') {
                                    throw zzy("Malformed Unicode escape \\u".concat(new String(cArr2, this.zze, 4)));
                                }
                                i = c2 - '7';
                            }
                            i6 = i + i7;
                            i4++;
                        }
                        this.zze += 4;
                        return (char) i6;
                    }
                }
            }
            return c;
        }
        if (this.zzc == zzuq.STRICT) {
            throw zzy("Cannot escape a newline character in strict mode");
        }
        this.zzg++;
        this.zzh = i3;
        if (this.zzc == zzuq.STRICT) {
            throw zzy("Invalid escaped character \"'\" in strict mode");
        }
        return c;
    }

    private final int zzn(boolean z) throws IOException {
        int i = this.zze;
        int i2 = this.zzf;
        while (true) {
            if (i == i2) {
                this.zze = i;
                if (!zzI(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(zzv()));
                    }
                    return -1;
                }
                i = this.zze;
                i2 = this.zzf;
            }
            char[] cArr = this.zzd;
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.zzg++;
                this.zzh = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.zze = i3;
                    if (i3 == i2) {
                        this.zze = i;
                        boolean zZzI = zzI(2);
                        this.zze++;
                        if (!zZzI) {
                            return 47;
                        }
                    }
                    zzD();
                    int i4 = this.zze;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.zze = i4 + 1;
                        while (true) {
                            if (this.zze + 2 > this.zzf && !zzI(2)) {
                                throw zzy("Unterminated comment");
                            }
                            char[] cArr2 = this.zzd;
                            int i5 = this.zze;
                            if (cArr2[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= 2) {
                                        i = this.zze + 2;
                                        i2 = this.zzf;
                                        break;
                                    }
                                    if (this.zzd[this.zze + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.zzg++;
                                this.zzh = i5 + 1;
                            }
                            this.zze++;
                        }
                    } else {
                        if (c2 != '/') {
                            return 47;
                        }
                        this.zze = i4 + 1;
                        zzG();
                        i = this.zze;
                        i2 = this.zzf;
                    }
                } else {
                    if (c != '#') {
                        this.zze = i3;
                        return c;
                    }
                    this.zze = i3;
                    zzD();
                    zzG();
                    i = this.zze;
                    i2 = this.zzf;
                }
            }
            i = i3;
        }
    }

    private final zzaat zzy(String str) throws zzaat {
        throw new zzaat(sc0.f(str, zzv(), "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IllegalStateException zzz(String str) throws IOException {
        int iZzr = zzr();
        StringBuilder sbT = t00.t("Expected ", str, " but was ", zzaar.zza(zzr()), zzv());
        sbT.append("\nSee ");
        sbT.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iZzr == 9 ? "adapter-not-null-safe" : "unexpected-json-structure"));
        return new IllegalStateException(sbT.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.zza = 0;
        this.zzl[0] = 8;
        this.zzm = 1;
        this.zzb.close();
    }

    public String toString() {
        return getClass().getSimpleName().concat(zzv());
    }

    public double zza() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs == 15) {
            this.zza = 0;
            int[] iArr = this.zzo;
            int i = this.zzm - 1;
            iArr[i] = iArr[i] + 1;
            return this.zzi;
        }
        if (iZzs == 16) {
            char[] cArr = this.zzd;
            int i2 = this.zze;
            int i3 = this.zzj;
            this.zzk = new String(cArr, i2, i3);
            this.zze = i2 + i3;
        } else if (iZzs == 8 || iZzs == 9) {
            this.zzk = zzB(iZzs == 8 ? '\'' : '\"');
        } else if (iZzs == 10) {
            this.zzk = zzC();
        } else if (iZzs != 11) {
            throw zzz("a double");
        }
        this.zza = 11;
        double d = Double.parseDouble(this.zzk);
        if (this.zzc != zzuq.LENIENT && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw zzy("JSON forbids NaN and infinities: " + d);
        }
        this.zzk = null;
        this.zza = 0;
        int[] iArr2 = this.zzo;
        int i4 = this.zzm - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return d;
    }

    public int zzb() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs == 15) {
            long j = this.zzi;
            int i = (int) j;
            if (j == i) {
                this.zza = 0;
                int[] iArr = this.zzo;
                int i2 = this.zzm - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + j + zzv());
        }
        if (iZzs == 16) {
            char[] cArr = this.zzd;
            int i3 = this.zze;
            int i4 = this.zzj;
            this.zzk = new String(cArr, i3, i4);
            this.zze = i3 + i4;
        } else {
            if (iZzs != 8 && iZzs != 9 && iZzs != 10) {
                throw zzz("an int");
            }
            if (iZzs == 10) {
                this.zzk = zzC();
            } else {
                this.zzk = zzB(iZzs == 8 ? '\'' : '\"');
            }
            try {
                int i5 = Integer.parseInt(this.zzk);
                this.zza = 0;
                int[] iArr2 = this.zzo;
                int i6 = this.zzm - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return i5;
            } catch (NumberFormatException unused) {
            }
        }
        this.zza = 11;
        double d = Double.parseDouble(this.zzk);
        int i7 = (int) d;
        if (i7 != d) {
            throw new NumberFormatException(cd2.p("Expected an int but was ", this.zzk, zzv()));
        }
        this.zzk = null;
        this.zza = 0;
        int[] iArr3 = this.zzo;
        int i8 = this.zzm - 1;
        iArr3[i8] = iArr3[i8] + 1;
        return i7;
    }

    public long zzc() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs == 15) {
            this.zza = 0;
            int[] iArr = this.zzo;
            int i = this.zzm - 1;
            iArr[i] = iArr[i] + 1;
            return this.zzi;
        }
        if (iZzs == 16) {
            char[] cArr = this.zzd;
            int i2 = this.zze;
            int i3 = this.zzj;
            this.zzk = new String(cArr, i2, i3);
            this.zze = i2 + i3;
        } else {
            if (iZzs != 8 && iZzs != 9 && iZzs != 10) {
                throw zzz("a long");
            }
            if (iZzs == 10) {
                this.zzk = zzC();
            } else {
                this.zzk = zzB(iZzs == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.zzk);
                this.zza = 0;
                int[] iArr2 = this.zzo;
                int i4 = this.zzm - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.zza = 11;
        double d = Double.parseDouble(this.zzk);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException(cd2.p("Expected a long but was ", this.zzk, zzv()));
        }
        this.zzk = null;
        this.zza = 0;
        int[] iArr3 = this.zzo;
        int i5 = this.zzm - 1;
        iArr3[i5] = iArr3[i5] + 1;
        return j2;
    }

    public String zze() {
        return zzA(false);
    }

    public String zzf() {
        return zzA(true);
    }

    public String zzg() throws IOException {
        String strZzB;
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs == 14) {
            strZzB = zzC();
        } else if (iZzs == 12) {
            strZzB = zzB('\'');
        } else {
            if (iZzs != 13) {
                throw zzz("a name");
            }
            strZzB = zzB('\"');
        }
        this.zza = 0;
        this.zzn[this.zzm - 1] = strZzB;
        return strZzB;
    }

    public String zzh() throws IOException {
        String string;
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs == 10) {
            string = zzC();
        } else if (iZzs == 8) {
            string = zzB('\'');
        } else if (iZzs == 9) {
            string = zzB('\"');
        } else if (iZzs == 11) {
            string = this.zzk;
            this.zzk = null;
        } else if (iZzs == 15) {
            string = Long.toString(this.zzi);
        } else {
            if (iZzs != 16) {
                throw zzz("a string");
            }
            String str = new String(this.zzd, this.zze, this.zzj);
            this.zze += this.zzj;
            string = str;
        }
        this.zza = 0;
        int[] iArr = this.zzo;
        int i = this.zzm - 1;
        iArr[i] = iArr[i] + 1;
        return string;
    }

    public void zzi() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs != 3) {
            throw zzz("BEGIN_ARRAY");
        }
        zzE(1);
        this.zzo[this.zzm - 1] = 0;
        this.zza = 0;
    }

    public void zzj() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs != 1) {
            throw zzz("BEGIN_OBJECT");
        }
        zzE(3);
        this.zza = 0;
    }

    public void zzk() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs != 4) {
            throw zzz("END_ARRAY");
        }
        int i = this.zzm;
        this.zzm = i - 1;
        int[] iArr = this.zzo;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.zza = 0;
    }

    public void zzl() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs != 2) {
            throw zzz("END_OBJECT");
        }
        int i = this.zzm;
        int i2 = i - 1;
        this.zzm = i2;
        this.zzn[i2] = null;
        int[] iArr = this.zzo;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.zza = 0;
    }

    public void zzm() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs != 7) {
            throw zzz("null");
        }
        this.zza = 0;
        int[] iArr = this.zzo;
        int i = this.zzm - 1;
        iArr[i] = iArr[i] + 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void zzo() throws IOException {
        int i = 0;
        do {
            int iZzs = this.zza;
            if (iZzs == 0) {
                iZzs = zzs();
            }
            switch (iZzs) {
                case 1:
                    zzE(3);
                    i++;
                    this.zza = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.zzn[this.zzm - 1] = null;
                        i = 0;
                    }
                    this.zzm--;
                    i--;
                    this.zza = 0;
                    break;
                case 3:
                    zzE(1);
                    i++;
                    this.zza = 0;
                    break;
                case 4:
                    this.zzm--;
                    i--;
                    this.zza = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.zza = 0;
                    break;
                case 8:
                    zzF('\'');
                    this.zza = 0;
                    break;
                case 9:
                    zzF('\"');
                    this.zza = 0;
                    break;
                case 10:
                    zzH();
                    this.zza = 0;
                    break;
                case 12:
                    zzF('\'');
                    if (i == 0) {
                        this.zzn[this.zzm - 1] = "<skipped>";
                        i = 0;
                    }
                    this.zza = 0;
                    break;
                case 13:
                    zzF('\"');
                    if (i == 0) {
                        this.zzn[this.zzm - 1] = "<skipped>";
                        i = 0;
                    }
                    this.zza = 0;
                    break;
                case 14:
                    zzH();
                    if (i == 0) {
                        this.zzn[this.zzm - 1] = "<skipped>";
                        i = 0;
                    }
                    this.zza = 0;
                    break;
                case 16:
                    this.zze += this.zzj;
                    this.zza = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.zzo;
        int i2 = this.zzm - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public boolean zzp() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        return (iZzs == 2 || iZzs == 4 || iZzs == 17) ? false : true;
    }

    public boolean zzq() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        if (iZzs == 5) {
            this.zza = 0;
            int[] iArr = this.zzo;
            int i = this.zzm - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iZzs != 6) {
            throw zzz("a boolean");
        }
        this.zza = 0;
        int[] iArr2 = this.zzo;
        int i2 = this.zzm - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public int zzr() throws IOException {
        int iZzs = this.zza;
        if (iZzs == 0) {
            iZzs = zzs();
        }
        switch (iZzs) {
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

    /* JADX WARN: Code duplicated, block: B:112:0x0192  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01be A[PHI: r4 r6
  0x01be: PHI (r4v11 int) = (r4v10 int), (r4v14 int) binds: [B:114:0x01a2, B:122:0x01b8] A[DONT_GENERATE, DONT_INLINE]
  0x01be: PHI (r6v14 int) = (r6v13 int), (r6v15 int) binds: [B:114:0x01a2, B:122:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:125:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:165:0x0232  */
    /* JADX WARN: Code duplicated, block: B:166:0x0234  */
    /* JADX WARN: Code duplicated, block: B:168:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x023c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0241  */
    /* JADX WARN: Code duplicated, block: B:174:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x024a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x025a A[DONT_INVERT, PHI: r8 r15
  0x025a: PHI (r8v18 int) = (r8v17 int), (r8v19 int) binds: [B:164:0x0230, B:170:0x023e] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r15v12 int) = (r15v3 int), (r15v13 int) binds: [B:164:0x0230, B:170:0x023e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x025c  */
    /* JADX WARN: Code duplicated, block: B:194:0x027c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0282  */
    /* JADX WARN: Code duplicated, block: B:199:0x0287  */
    /* JADX WARN: Code duplicated, block: B:204:0x0296 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:205:0x0297  */
    /* JADX WARN: Code duplicated, block: B:207:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:209:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:211:0x02b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:216:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:225:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:227:0x02de  */
    /* JADX WARN: Code duplicated, block: B:243:0x0310 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x0312  */
    /* JADX WARN: Code duplicated, block: B:246:0x0316  */
    /* JADX WARN: Code duplicated, block: B:248:0x0328  */
    /* JADX WARN: Code duplicated, block: B:249:0x032b  */
    /* JADX WARN: Code duplicated, block: B:251:0x0330 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x0333  */
    /* JADX WARN: Code duplicated, block: B:255:0x0338  */
    /* JADX WARN: Code duplicated, block: B:257:0x0340  */
    /* JADX WARN: Code duplicated, block: B:266:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0247, code lost:
    
        if (r3 == 0) goto L178;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzs() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 837
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.zzaaq.zzs():int");
    }

    public final zzuq zzt() {
        return this.zzc;
    }

    public String zzv() {
        int i = this.zzg + 1;
        int i2 = this.zze - this.zzh;
        String strZze = zze();
        StringBuilder sbL = sc0.l(i, " at line ", " column ");
        sbL.append(i2 + 1);
        sbL.append(" path ");
        sbL.append(strZze);
        return sbL.toString();
    }

    public final void zzw(zzuq zzuqVar) {
        Objects.requireNonNull(zzuqVar);
        this.zzc = zzuqVar;
    }

    public final boolean zzx() {
        return this.zzc == zzuq.LENIENT;
    }
}
