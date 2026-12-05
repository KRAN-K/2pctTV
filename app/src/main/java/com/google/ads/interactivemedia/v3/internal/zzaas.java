package com.google.ads.interactivemedia.v3.internal;

import defpackage.sc0;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zzaas implements Closeable, Flushable {
    private static final Pattern zza = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] zzb = new String[128];
    private static final String[] zzc;
    private final Writer zzd;
    private int[] zze = new int[32];
    private int zzf = 0;
    private zztr zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private zzuq zzk;
    private boolean zzl;
    private String zzm;
    private boolean zzn;

    static {
        for (int i = 0; i <= 31; i++) {
            zzb[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = zzb;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        zzc = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public zzaas(Writer writer) {
        zzz(6);
        this.zzk = zzuq.LEGACY_STRICT;
        this.zzn = true;
        Objects.requireNonNull(writer, "out == null");
        this.zzd = writer;
        zzo(zztr.zza);
    }

    private final void zzA(int i) {
        this.zze[this.zzf - 1] = i;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final void zzB(String str) throws IOException {
        String str2;
        String[] strArr = this.zzl ? zzc : zzb;
        this.zzd.write(34);
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i2 < i) {
                        this.zzd.write(str, i2, i - i2);
                    }
                    this.zzd.write(str2);
                    i2 = i3;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i) {
                    this.zzd.write(str, i2, i - i2);
                }
                this.zzd.write(str2);
                i2 = i3;
            }
            i = i3;
        }
        if (i2 < length) {
            this.zzd.write(str, i2, length - i2);
        }
        this.zzd.write(34);
    }

    private final void zzC() throws IOException {
        if (this.zzm != null) {
            int iZza = zza();
            if (iZza == 5) {
                this.zzd.write(this.zzi);
            } else if (iZza != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            zzy();
            zzA(4);
            zzB(this.zzm);
            this.zzm = null;
        }
    }

    private final int zza() {
        int i = this.zzf;
        if (i != 0) {
            return this.zze[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private final zzaas zzv(int i, int i2, char c) throws IOException {
        int iZza = zza();
        if (iZza != i2 && iZza != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.zzm;
        if (str != null) {
            throw new IllegalStateException("Dangling name: ".concat(str));
        }
        this.zzf--;
        if (iZza == i2) {
            zzy();
        }
        this.zzd.write(c);
        return this;
    }

    private final zzaas zzw(int i, char c) throws IOException {
        zzx();
        zzz(i);
        this.zzd.write(c);
        return this;
    }

    private final void zzx() throws IOException {
        int iZza = zza();
        if (iZza == 1) {
            zzA(2);
            zzy();
            return;
        }
        if (iZza == 2) {
            this.zzd.append((CharSequence) this.zzi);
            zzy();
        } else {
            if (iZza == 4) {
                this.zzd.append((CharSequence) this.zzh);
                zzA(5);
                return;
            }
            if (iZza != 6) {
                if (iZza != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.zzk != zzuq.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            zzA(7);
        }
    }

    private final void zzy() throws IOException {
        if (this.zzj) {
            return;
        }
        this.zzd.write(this.zzg.zzb());
        int i = this.zzf;
        for (int i2 = 1; i2 < i; i2++) {
            this.zzd.write(this.zzg.zza());
        }
    }

    private final void zzz(int i) {
        int i2 = this.zzf;
        int[] iArr = this.zze;
        if (i2 == iArr.length) {
            this.zze = Arrays.copyOf(iArr, i2 + i2);
        }
        int[] iArr2 = this.zze;
        int i3 = this.zzf;
        this.zzf = i3 + 1;
        iArr2[i3] = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.zzd.close();
        int i = this.zzf;
        if (i > 1 || (i == 1 && this.zze[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.zzf = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.zzf == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.zzd.flush();
    }

    public zzaas zzb() throws IOException {
        zzC();
        zzw(1, '[');
        return this;
    }

    public zzaas zzc() throws IOException {
        zzC();
        zzw(3, '{');
        return this;
    }

    public zzaas zzd() throws IOException {
        zzv(1, 2, ']');
        return this;
    }

    public zzaas zze() throws IOException {
        zzv(3, 5, '}');
        return this;
    }

    public zzaas zzf(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.zzm != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iZza = zza();
        if (iZza != 3 && iZza != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.zzm = str;
        return this;
    }

    public zzaas zzg() throws IOException {
        if (this.zzm != null) {
            if (!this.zzn) {
                this.zzm = null;
                return this;
            }
            zzC();
        }
        zzx();
        this.zzd.write("null");
        return this;
    }

    public zzaas zzh(double d) throws IOException {
        zzC();
        if (this.zzk == zzuq.LENIENT || !(Double.isNaN(d) || Double.isInfinite(d))) {
            zzx();
            this.zzd.append((CharSequence) Double.toString(d));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
    }

    public zzaas zzi(long j) throws IOException {
        zzC();
        zzx();
        this.zzd.write(Long.toString(j));
        return this;
    }

    public zzaas zzj(Boolean bool) throws IOException {
        if (bool == null) {
            zzg();
            return this;
        }
        zzC();
        zzx();
        this.zzd.write(true != bool.booleanValue() ? "false" : "true");
        return this;
    }

    public zzaas zzk(Number number) throws IOException {
        if (number == null) {
            zzg();
            return this;
        }
        zzC();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !zza.matcher(string).matches()) {
                throw new IllegalArgumentException(sc0.g("String created by ", String.valueOf(cls), " is not a valid JSON number: ", string));
            }
        } else if (this.zzk != zzuq.LENIENT) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
        }
        zzx();
        this.zzd.append((CharSequence) string);
        return this;
    }

    public zzaas zzl(String str) throws IOException {
        if (str == null) {
            zzg();
            return this;
        }
        zzC();
        zzx();
        zzB(str);
        return this;
    }

    public zzaas zzm(boolean z) throws IOException {
        zzC();
        zzx();
        this.zzd.write(true != z ? "false" : "true");
        return this;
    }

    public final zzuq zzn() {
        return this.zzk;
    }

    public final void zzo(zztr zztrVar) {
        Objects.requireNonNull(zztrVar);
        this.zzg = zztrVar;
        this.zzi = ",";
        if (zztrVar.zzc()) {
            this.zzh = ": ";
            if (this.zzg.zzb().isEmpty()) {
                this.zzi = ", ";
            }
        } else {
            this.zzh = ":";
        }
        boolean z = false;
        if (this.zzg.zzb().isEmpty() && this.zzg.zza().isEmpty()) {
            z = true;
        }
        this.zzj = z;
    }

    public final void zzp(boolean z) {
        this.zzl = z;
    }

    public final void zzq(boolean z) {
        this.zzn = z;
    }

    public final void zzr(zzuq zzuqVar) {
        Objects.requireNonNull(zzuqVar);
        this.zzk = zzuqVar;
    }

    public final boolean zzs() {
        return this.zzn;
    }

    public final boolean zzt() {
        return this.zzl;
    }

    public final boolean zzu() {
        return this.zzk == zzuq.LENIENT;
    }
}
