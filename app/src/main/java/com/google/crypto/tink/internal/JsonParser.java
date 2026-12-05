package com.google.crypto.tink.internal;

import defpackage.bz1;
import defpackage.hz1;
import defpackage.jz1;
import defpackage.ky1;
import defpackage.kz1;
import defpackage.t00;
import defpackage.tz1;
import defpackage.ux1;
import defpackage.xy1;
import defpackage.ys4;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class JsonParser {
    private static final JsonElementTypeAdapter JSON_ELEMENT = new JsonElementTypeAdapter(null);

    /* JADX INFO: renamed from: com.google.crypto.tink.internal.JsonParser$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[kz1.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[5] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[6] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[7] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[8] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class JsonElementTypeAdapter extends ys4 {
        private static final int RECURSION_LIMIT = 100;

        private JsonElementTypeAdapter() {
        }

        private ky1 readTerminal(jz1 jz1Var, kz1 kz1Var) throws IOException {
            int iOrdinal = kz1Var.ordinal();
            if (iOrdinal == 5) {
                String strZ = jz1Var.Z();
                if (JsonParser.isValidString(strZ)) {
                    return new hz1(strZ);
                }
                throw new IOException("illegal characters in string");
            }
            if (iOrdinal == 6) {
                return new hz1(new LazilyParsedNumber(jz1Var.Z()));
            }
            if (iOrdinal == 7) {
                return new hz1(Boolean.valueOf(jz1Var.L()));
            }
            if (iOrdinal == 8) {
                jz1Var.X();
                return xy1.R;
            }
            throw new IllegalStateException("Unexpected token: " + kz1Var);
        }

        @Nullable
        private ky1 tryBeginNesting(jz1 jz1Var, kz1 kz1Var) throws IOException {
            int iOrdinal = kz1Var.ordinal();
            if (iOrdinal == 0) {
                jz1Var.a();
                return new ux1();
            }
            if (iOrdinal != 2) {
                return null;
            }
            jz1Var.d();
            return new bz1();
        }

        public /* synthetic */ JsonElementTypeAdapter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // defpackage.ys4
        public ky1 read(jz1 jz1Var) throws IOException {
            String strV;
            kz1 kz1VarB0 = jz1Var.b0();
            ky1 ky1VarTryBeginNesting = tryBeginNesting(jz1Var, kz1VarB0);
            if (ky1VarTryBeginNesting == null) {
                return readTerminal(jz1Var, kz1VarB0);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (jz1Var.G()) {
                    if (ky1VarTryBeginNesting instanceof bz1) {
                        strV = jz1Var.V();
                        if (!JsonParser.isValidString(strV)) {
                            throw new IOException("illegal characters in string");
                        }
                    } else {
                        strV = null;
                    }
                    kz1 kz1VarB1 = jz1Var.b0();
                    ky1 ky1VarTryBeginNesting2 = tryBeginNesting(jz1Var, kz1VarB1);
                    boolean z = ky1VarTryBeginNesting2 != null;
                    if (ky1VarTryBeginNesting2 == null) {
                        ky1VarTryBeginNesting2 = readTerminal(jz1Var, kz1VarB1);
                    }
                    if (ky1VarTryBeginNesting instanceof ux1) {
                        ((ux1) ky1VarTryBeginNesting).m(ky1VarTryBeginNesting2);
                    } else {
                        bz1 bz1Var = (bz1) ky1VarTryBeginNesting;
                        if (bz1Var.R.containsKey(strV)) {
                            throw new IOException(t00.z("duplicate key: ", strV));
                        }
                        bz1Var.m(strV, ky1VarTryBeginNesting2);
                    }
                    if (z) {
                        arrayDeque.addLast(ky1VarTryBeginNesting);
                        if (arrayDeque.size() > 100) {
                            throw new IOException("too many recursions");
                        }
                        ky1VarTryBeginNesting = ky1VarTryBeginNesting2;
                    } else {
                        continue;
                    }
                } else {
                    if (ky1VarTryBeginNesting instanceof ux1) {
                        jz1Var.n();
                    } else {
                        jz1Var.q();
                    }
                    if (arrayDeque.isEmpty()) {
                        return ky1VarTryBeginNesting;
                    }
                    ky1VarTryBeginNesting = (ky1) arrayDeque.removeLast();
                }
            }
        }

        @Override // defpackage.ys4
        public void write(tz1 tz1Var, ky1 ky1Var) {
            throw new UnsupportedOperationException("write is not supported");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class LazilyParsedNumber extends Number {
        private final String value;

        public LazilyParsedNumber(String str) {
            this.value = str;
        }

        private void readObject(ObjectInputStream objectInputStream) throws NotSerializableException {
            throw new NotSerializableException("serialization is not supported");
        }

        private Object writeReplace() throws NotSerializableException {
            throw new NotSerializableException("serialization is not supported");
        }

        @Override // java.lang.Number
        public double doubleValue() {
            return Double.parseDouble(this.value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LazilyParsedNumber) {
                return this.value.equals(((LazilyParsedNumber) obj).value);
            }
            return false;
        }

        @Override // java.lang.Number
        public float floatValue() {
            return Float.parseFloat(this.value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @Override // java.lang.Number
        public int intValue() {
            try {
                try {
                    return Integer.parseInt(this.value);
                } catch (NumberFormatException unused) {
                    return (int) Long.parseLong(this.value);
                }
            } catch (NumberFormatException unused2) {
                return new BigDecimal(this.value).intValue();
            }
        }

        @Override // java.lang.Number
        public long longValue() {
            try {
                return Long.parseLong(this.value);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.value).longValue();
            }
        }

        public String toString() {
            return this.value;
        }
    }

    private JsonParser() {
    }

    public static long getParsedNumberAsLongOrThrow(ky1 ky1Var) {
        if (ky1Var.k() instanceof LazilyParsedNumber) {
            return Long.parseLong(ky1Var.k().toString());
        }
        throw new IllegalArgumentException("does not contain a parsed number.");
    }

    public static boolean isValidString(String str) {
        int length = str.length();
        int i = 0;
        while (i != length) {
            char cCharAt = str.charAt(i);
            int i2 = i + 1;
            if (!Character.isSurrogate(cCharAt)) {
                i = i2;
            } else {
                if (Character.isLowSurrogate(cCharAt) || i2 == length || !Character.isLowSurrogate(str.charAt(i2))) {
                    return false;
                }
                i += 2;
            }
        }
        return true;
    }

    public static ky1 parse(String str) throws IOException {
        try {
            jz1 jz1Var = new jz1(new StringReader(str));
            jz1Var.S = false;
            return JSON_ELEMENT.read(jz1Var);
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }
}
