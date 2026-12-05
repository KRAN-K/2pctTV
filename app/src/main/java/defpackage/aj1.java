package defpackage;

import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class aj1 extends ys4 {
    public final /* synthetic */ int a;

    public /* synthetic */ aj1(int i) {
        this.a = i;
    }

    public static ky1 a(jz1 jz1Var, kz1 kz1Var) {
        int iOrdinal = kz1Var.ordinal();
        if (iOrdinal == 5) {
            return new hz1(jz1Var.Z());
        }
        if (iOrdinal == 6) {
            return new hz1(new w12(jz1Var.Z()));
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

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        ky1 ux1Var;
        ky1 ux1Var2;
        boolean zL;
        switch (this.a) {
            case 0:
                if (jz1Var.b0() != kz1.Z) {
                    return Double.valueOf(jz1Var.Q());
                }
                jz1Var.X();
                return null;
            case 1:
                if (jz1Var.b0() != kz1.Z) {
                    return Float.valueOf((float) jz1Var.Q());
                }
                jz1Var.X();
                return null;
            case 2:
                if (jz1Var.b0() != kz1.Z) {
                    return Long.valueOf(jz1Var.U());
                }
                jz1Var.X();
                return null;
            case 3:
                ArrayList arrayList = new ArrayList();
                jz1Var.a();
                while (jz1Var.G()) {
                    try {
                        arrayList.add(Integer.valueOf(jz1Var.T()));
                    } catch (NumberFormatException e) {
                        throw new ry1(e);
                    }
                }
                jz1Var.n();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            case 4:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                try {
                    return Long.valueOf(jz1Var.U());
                } catch (NumberFormatException e2) {
                    throw new ry1(e2);
                }
            case 5:
                if (jz1Var.b0() != kz1.Z) {
                    return Float.valueOf((float) jz1Var.Q());
                }
                jz1Var.X();
                return null;
            case 6:
                if (jz1Var.b0() != kz1.Z) {
                    return Double.valueOf(jz1Var.Q());
                }
                jz1Var.X();
                return null;
            case 7:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ = jz1Var.Z();
                if (strZ.length() == 1) {
                    return Character.valueOf(strZ.charAt(0));
                }
                StringBuilder sbS = t00.s("Expecting character, got: ", strZ, "; at ");
                sbS.append(jz1Var.E());
                throw new ry1(sbS.toString());
            case 8:
                kz1 kz1VarB0 = jz1Var.b0();
                if (kz1VarB0 != kz1.Z) {
                    return kz1VarB0 == kz1.Y ? Boolean.toString(jz1Var.L()) : jz1Var.Z();
                }
                jz1Var.X();
                return null;
            case 9:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ2 = jz1Var.Z();
                try {
                    return new BigDecimal(strZ2);
                } catch (NumberFormatException e3) {
                    StringBuilder sbS2 = t00.s("Failed parsing '", strZ2, "' as BigDecimal; at path ");
                    sbS2.append(jz1Var.E());
                    throw new ry1(sbS2.toString(), e3);
                }
            case 10:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ3 = jz1Var.Z();
                try {
                    return new BigInteger(strZ3);
                } catch (NumberFormatException e4) {
                    StringBuilder sbS3 = t00.s("Failed parsing '", strZ3, "' as BigInteger; at path ");
                    sbS3.append(jz1Var.E());
                    throw new ry1(sbS3.toString(), e4);
                }
            case 11:
                if (jz1Var.b0() != kz1.Z) {
                    return new w12(jz1Var.Z());
                }
                jz1Var.X();
                return null;
            case 12:
                if (jz1Var.b0() != kz1.Z) {
                    return new StringBuilder(jz1Var.Z());
                }
                jz1Var.X();
                return null;
            case 13:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 14:
                if (jz1Var.b0() != kz1.Z) {
                    return new StringBuffer(jz1Var.Z());
                }
                jz1Var.X();
                return null;
            case 15:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ4 = jz1Var.Z();
                if ("null".equals(strZ4)) {
                    return null;
                }
                return new URL(strZ4);
            case 16:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                try {
                    String strZ5 = jz1Var.Z();
                    if ("null".equals(strZ5)) {
                        return null;
                    }
                    return new URI(strZ5);
                } catch (URISyntaxException e5) {
                    throw new ry1(e5);
                }
            case 17:
                if (jz1Var.b0() != kz1.Z) {
                    return InetAddress.getByName(jz1Var.Z());
                }
                jz1Var.X();
                return null;
            case 18:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ6 = jz1Var.Z();
                try {
                    return UUID.fromString(strZ6);
                } catch (IllegalArgumentException e6) {
                    StringBuilder sbS4 = t00.s("Failed parsing '", strZ6, "' as UUID; at path ");
                    sbS4.append(jz1Var.E());
                    throw new ry1(sbS4.toString(), e6);
                }
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String strZ7 = jz1Var.Z();
                try {
                    return Currency.getInstance(strZ7);
                } catch (IllegalArgumentException e7) {
                    StringBuilder sbS5 = t00.s("Failed parsing '", strZ7, "' as Currency; at path ");
                    sbS5.append(jz1Var.E());
                    throw new ry1(sbS5.toString(), e7);
                }
            case 20:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                jz1Var.d();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (jz1Var.b0() != kz1.U) {
                    String strV = jz1Var.V();
                    int iT = jz1Var.T();
                    if (TMDb3.Params.Key.YEAR.equals(strV)) {
                        i2 = iT;
                    } else if ("month".equals(strV)) {
                        i3 = iT;
                    } else if ("dayOfMonth".equals(strV)) {
                        i4 = iT;
                    } else if ("hourOfDay".equals(strV)) {
                        i5 = iT;
                    } else if ("minute".equals(strV)) {
                        i6 = iT;
                    } else if ("second".equals(strV)) {
                        i7 = iT;
                    }
                }
                jz1Var.q();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            case 21:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(jz1Var.Z(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            case 22:
                if (jz1Var instanceof oz1) {
                    oz1 oz1Var = (oz1) jz1Var;
                    kz1 kz1VarB1 = oz1Var.b0();
                    if (kz1VarB1 != kz1.V && kz1VarB1 != kz1.S && kz1VarB1 != kz1.U && kz1VarB1 != kz1.a0) {
                        ky1 ky1Var = (ky1) oz1Var.n0();
                        oz1Var.h0();
                        return ky1Var;
                    }
                    throw new IllegalStateException("Unexpected " + kz1VarB1 + " when reading a JsonElement.");
                }
                kz1 kz1VarB2 = jz1Var.b0();
                int iOrdinal = kz1VarB2.ordinal();
                if (iOrdinal == 0) {
                    jz1Var.a();
                    ux1Var = new ux1();
                } else if (iOrdinal != 2) {
                    ux1Var = null;
                } else {
                    jz1Var.d();
                    ux1Var = new bz1();
                }
                if (ux1Var == null) {
                    return a(jz1Var, kz1VarB2);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (jz1Var.G()) {
                        String strV2 = ux1Var instanceof bz1 ? jz1Var.V() : null;
                        kz1 kz1VarB3 = jz1Var.b0();
                        int iOrdinal2 = kz1VarB3.ordinal();
                        if (iOrdinal2 == 0) {
                            jz1Var.a();
                            ux1Var2 = new ux1();
                        } else if (iOrdinal2 != 2) {
                            ux1Var2 = null;
                        } else {
                            jz1Var.d();
                            ux1Var2 = new bz1();
                        }
                        boolean z = ux1Var2 != null;
                        if (ux1Var2 == null) {
                            ux1Var2 = a(jz1Var, kz1VarB3);
                        }
                        if (ux1Var instanceof ux1) {
                            ((ux1) ux1Var).m(ux1Var2);
                        } else {
                            ((bz1) ux1Var).m(strV2, ux1Var2);
                        }
                        if (z) {
                            arrayDeque.addLast(ux1Var);
                            ux1Var = ux1Var2;
                        }
                    } else {
                        if (ux1Var instanceof ux1) {
                            jz1Var.n();
                        } else {
                            jz1Var.q();
                        }
                        if (arrayDeque.isEmpty()) {
                            return ux1Var;
                        }
                        ux1Var = (ky1) arrayDeque.removeLast();
                    }
                }
                break;
            case 23:
                BitSet bitSet = new BitSet();
                jz1Var.a();
                kz1 kz1VarB4 = jz1Var.b0();
                int i8 = 0;
                while (kz1VarB4 != kz1.S) {
                    int iOrdinal3 = kz1VarB4.ordinal();
                    if (iOrdinal3 == 5 || iOrdinal3 == 6) {
                        int iT2 = jz1Var.T();
                        if (iT2 == 0) {
                            zL = false;
                        } else {
                            if (iT2 != 1) {
                                StringBuilder sbL = sc0.l(iT2, "Invalid bitset value ", ", expected 0 or 1; at path ");
                                sbL.append(jz1Var.E());
                                throw new ry1(sbL.toString());
                            }
                            zL = true;
                        }
                    } else {
                        if (iOrdinal3 != 7) {
                            throw new ry1("Invalid bitset value type: " + kz1VarB4 + "; at path " + jz1Var.v());
                        }
                        zL = jz1Var.L();
                    }
                    if (zL) {
                        bitSet.set(i8);
                    }
                    i8++;
                    kz1VarB4 = jz1Var.b0();
                }
                jz1Var.n();
                return bitSet;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                kz1 kz1VarB5 = jz1Var.b0();
                if (kz1VarB5 != kz1.Z) {
                    return kz1VarB5 == kz1.W ? Boolean.valueOf(Boolean.parseBoolean(jz1Var.Z())) : Boolean.valueOf(jz1Var.L());
                }
                jz1Var.X();
                return null;
            case 25:
                if (jz1Var.b0() != kz1.Z) {
                    return Boolean.valueOf(jz1Var.Z());
                }
                jz1Var.X();
                return null;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                try {
                    int iT3 = jz1Var.T();
                    if (iT3 <= 255 && iT3 >= -128) {
                        return Byte.valueOf((byte) iT3);
                    }
                    StringBuilder sbL2 = sc0.l(iT3, "Lossy conversion from ", " to byte; at path ");
                    sbL2.append(jz1Var.E());
                    throw new ry1(sbL2.toString());
                } catch (NumberFormatException e8) {
                    throw new ry1(e8);
                }
            case 27:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                try {
                    int iT4 = jz1Var.T();
                    if (iT4 <= 65535 && iT4 >= -32768) {
                        return Short.valueOf((short) iT4);
                    }
                    StringBuilder sbL3 = sc0.l(iT4, "Lossy conversion from ", " to short; at path ");
                    sbL3.append(jz1Var.E());
                    throw new ry1(sbL3.toString());
                } catch (NumberFormatException e9) {
                    throw new ry1(e9);
                }
            default:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                try {
                    return Integer.valueOf(jz1Var.T());
                } catch (NumberFormatException e10) {
                    throw new ry1(e10);
                }
        }
    }

    public void write(tz1 tz1Var, ky1 ky1Var) throws IOException {
        if (ky1Var == null || (ky1Var instanceof xy1)) {
            tz1Var.z();
            return;
        }
        if (ky1Var instanceof hz1) {
            hz1 hz1VarI = ky1Var.i();
            Serializable serializable = hz1VarI.R;
            if (serializable instanceof Number) {
                tz1Var.Q(hz1VarI.k());
                return;
            } else if (serializable instanceof Boolean) {
                tz1Var.U(hz1VarI.e());
                return;
            } else {
                tz1Var.T(hz1VarI.l());
                return;
            }
        }
        if (ky1Var instanceof ux1) {
            tz1Var.d();
            ArrayList arrayList = ky1Var.g().R;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                write(tz1Var, (ky1) obj);
            }
            tz1Var.n();
            return;
        }
        if (!(ky1Var instanceof bz1)) {
            throw new IllegalArgumentException("Couldn't write " + ky1Var.getClass());
        }
        tz1Var.f();
        Iterator it = ((u32) ky1Var.h().R.entrySet()).iterator();
        while (((v32) it).hasNext()) {
            w32 w32VarA = ((t32) it).a();
            tz1Var.r((String) w32VarA.getKey());
            write(tz1Var, (ky1) w32VarA.getValue());
        }
        tz1Var.q();
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                Number number = (Number) obj;
                if (number == null) {
                    tz1Var.z();
                    return;
                }
                double dDoubleValue = number.doubleValue();
                jj.a(dDoubleValue);
                tz1Var.J(dDoubleValue);
                return;
            case 1:
                Number numberValueOf = (Number) obj;
                if (numberValueOf == null) {
                    tz1Var.z();
                    return;
                }
                float fFloatValue = numberValueOf.floatValue();
                jj.a(fFloatValue);
                if (!(numberValueOf instanceof Float)) {
                    numberValueOf = Float.valueOf(fFloatValue);
                }
                tz1Var.Q(numberValueOf);
                return;
            case 2:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    tz1Var.z();
                    return;
                } else {
                    tz1Var.T(number2.toString());
                    return;
                }
            case 3:
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                tz1Var.d();
                int length = atomicIntegerArray.length();
                for (int i = 0; i < length; i++) {
                    tz1Var.K(atomicIntegerArray.get(i));
                }
                tz1Var.n();
                return;
            case 4:
                Number number3 = (Number) obj;
                if (number3 == null) {
                    tz1Var.z();
                    return;
                } else {
                    tz1Var.K(number3.longValue());
                    return;
                }
            case 5:
                Number numberValueOf2 = (Number) obj;
                if (numberValueOf2 == null) {
                    tz1Var.z();
                    return;
                }
                if (!(numberValueOf2 instanceof Float)) {
                    numberValueOf2 = Float.valueOf(numberValueOf2.floatValue());
                }
                tz1Var.Q(numberValueOf2);
                return;
            case 6:
                Number number4 = (Number) obj;
                if (number4 == null) {
                    tz1Var.z();
                    return;
                } else {
                    tz1Var.J(number4.doubleValue());
                    return;
                }
            case 7:
                Character ch = (Character) obj;
                tz1Var.T(ch == null ? null : String.valueOf(ch));
                return;
            case 8:
                tz1Var.T((String) obj);
                return;
            case 9:
                tz1Var.Q((BigDecimal) obj);
                return;
            case 10:
                tz1Var.Q((BigInteger) obj);
                return;
            case 11:
                tz1Var.Q((w12) obj);
                return;
            case 12:
                StringBuilder sb = (StringBuilder) obj;
                tz1Var.T(sb == null ? null : sb.toString());
                return;
            case 13:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 14:
                StringBuffer stringBuffer = (StringBuffer) obj;
                tz1Var.T(stringBuffer == null ? null : stringBuffer.toString());
                return;
            case 15:
                URL url = (URL) obj;
                tz1Var.T(url == null ? null : url.toExternalForm());
                return;
            case 16:
                URI uri = (URI) obj;
                tz1Var.T(uri == null ? null : uri.toASCIIString());
                return;
            case 17:
                InetAddress inetAddress = (InetAddress) obj;
                tz1Var.T(inetAddress == null ? null : inetAddress.getHostAddress());
                return;
            case 18:
                UUID uuid = (UUID) obj;
                tz1Var.T(uuid == null ? null : uuid.toString());
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                tz1Var.T(((Currency) obj).getCurrencyCode());
                return;
            case 20:
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    tz1Var.z();
                    return;
                }
                tz1Var.f();
                tz1Var.r(TMDb3.Params.Key.YEAR);
                tz1Var.K(calendar.get(1));
                tz1Var.r("month");
                tz1Var.K(calendar.get(2));
                tz1Var.r("dayOfMonth");
                tz1Var.K(calendar.get(5));
                tz1Var.r("hourOfDay");
                tz1Var.K(calendar.get(11));
                tz1Var.r("minute");
                tz1Var.K(calendar.get(12));
                tz1Var.r("second");
                tz1Var.K(calendar.get(13));
                tz1Var.q();
                return;
            case 21:
                Locale locale = (Locale) obj;
                tz1Var.T(locale == null ? null : locale.toString());
                return;
            case 22:
                write(tz1Var, (ky1) obj);
                return;
            case 23:
                BitSet bitSet = (BitSet) obj;
                tz1Var.d();
                int length2 = bitSet.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    tz1Var.K(bitSet.get(i2) ? 1L : 0L);
                }
                tz1Var.n();
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                tz1Var.L((Boolean) obj);
                return;
            case 25:
                Boolean bool = (Boolean) obj;
                tz1Var.T(bool == null ? "null" : bool.toString());
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                Number number5 = (Number) obj;
                if (number5 == null) {
                    tz1Var.z();
                    return;
                } else {
                    tz1Var.K(number5.byteValue());
                    return;
                }
            case 27:
                Number number6 = (Number) obj;
                if (number6 == null) {
                    tz1Var.z();
                    return;
                } else {
                    tz1Var.K(number6.shortValue());
                    return;
                }
            default:
                Number number7 = (Number) obj;
                if (number7 == null) {
                    tz1Var.z();
                    return;
                } else {
                    tz1Var.K(number7.intValue());
                    return;
                }
        }
    }
}
