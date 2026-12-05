package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.proto.JwtEcdsaAlgorithm;
import com.google.crypto.tink.proto.JwtEcdsaPublicKey;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1Algorithm;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey;
import com.google.crypto.tink.proto.JwtRsaSsaPssAlgorithm;
import com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.tinkkey.KeyAccess;
import defpackage.bz1;
import defpackage.cd2;
import defpackage.ez1;
import defpackage.hz1;
import defpackage.i76;
import defpackage.jz1;
import defpackage.ky1;
import defpackage.sc0;
import defpackage.t00;
import defpackage.ux1;
import defpackage.x32;
import java.io.IOException;
import java.io.StringReader;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Optional;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class JwkSetConverter {
    private static final String JWT_ECDSA_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey";
    private static final String JWT_RSA_SSA_PKCS1_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey";
    private static final String JWT_RSA_SSA_PSS_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey";

    /* JADX INFO: renamed from: com.google.crypto.tink.jwt.JwkSetConverter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm;

        static {
            int[] iArr = new int[JwtRsaSsaPssAlgorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm = iArr;
            try {
                iArr[JwtRsaSsaPssAlgorithm.PS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[JwtRsaSsaPssAlgorithm.PS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[JwtRsaSsaPssAlgorithm.PS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[JwtRsaSsaPkcs1Algorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm = iArr2;
            try {
                iArr2[JwtRsaSsaPkcs1Algorithm.RS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[JwtRsaSsaPkcs1Algorithm.RS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[JwtRsaSsaPkcs1Algorithm.RS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[JwtEcdsaAlgorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm = iArr3;
            try {
                iArr3[JwtEcdsaAlgorithm.ES256.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[JwtEcdsaAlgorithm.ES384.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[JwtEcdsaAlgorithm.ES512.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private JwkSetConverter() {
    }

    private static bz1 convertJwtEcdsaKey(ProtoKeySerialization protoKeySerialization) throws GeneralSecurityException {
        String str;
        String str2;
        try {
            JwtEcdsaPublicKey from = JwtEcdsaPublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[from.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "ES256";
                str2 = "P-256";
            } else if (i == 2) {
                str = "ES384";
                str2 = "P-384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "ES512";
                str2 = "P-521";
            }
            bz1 bz1Var = new bz1();
            bz1Var.o("kty", "EC");
            bz1Var.o("crv", str2);
            bz1Var.o("x", Base64.urlSafeEncode(from.getX().toByteArray()));
            bz1Var.o("y", Base64.urlSafeEncode(from.getY().toByteArray()));
            bz1Var.o("use", "sig");
            bz1Var.o("alg", str);
            ux1 ux1Var = new ux1();
            ux1Var.n("verify");
            bz1Var.m("key_ops", ux1Var);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                bz1Var.o("kid", kid.get());
                return bz1Var;
            }
            if (from.hasCustomKid()) {
                bz1Var.o("kid", from.getCustomKid().getValue());
            }
            return bz1Var;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtEcdsaPublicKey proto", e);
        }
    }

    private static bz1 convertJwtRsaSsaPkcs1(ProtoKeySerialization protoKeySerialization) throws GeneralSecurityException {
        String str;
        try {
            JwtRsaSsaPkcs1PublicKey from = JwtRsaSsaPkcs1PublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[from.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "RS256";
            } else if (i == 2) {
                str = "RS384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "RS512";
            }
            bz1 bz1Var = new bz1();
            bz1Var.o("kty", "RSA");
            bz1Var.o("n", Base64.urlSafeEncode(from.getN().toByteArray()));
            bz1Var.o("e", Base64.urlSafeEncode(from.getE().toByteArray()));
            bz1Var.o("use", "sig");
            bz1Var.o("alg", str);
            ux1 ux1Var = new ux1();
            ux1Var.n("verify");
            bz1Var.m("key_ops", ux1Var);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                bz1Var.o("kid", kid.get());
                return bz1Var;
            }
            if (from.hasCustomKid()) {
                bz1Var.o("kid", from.getCustomKid().getValue());
            }
            return bz1Var;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtRsaSsaPkcs1PublicKey proto", e);
        }
    }

    private static bz1 convertJwtRsaSsaPss(ProtoKeySerialization protoKeySerialization) throws GeneralSecurityException {
        String str;
        try {
            JwtRsaSsaPssPublicKey from = JwtRsaSsaPssPublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[from.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "PS256";
            } else if (i == 2) {
                str = "PS384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "PS512";
            }
            bz1 bz1Var = new bz1();
            bz1Var.o("kty", "RSA");
            bz1Var.o("n", Base64.urlSafeEncode(from.getN().toByteArray()));
            bz1Var.o("e", Base64.urlSafeEncode(from.getE().toByteArray()));
            bz1Var.o("use", "sig");
            bz1Var.o("alg", str);
            ux1 ux1Var = new ux1();
            ux1Var.n("verify");
            bz1Var.m("key_ops", ux1Var);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                bz1Var.o("kid", kid.get());
                return bz1Var;
            }
            if (from.hasCustomKid()) {
                bz1Var.o("kid", from.getCustomKid().getValue());
            }
            return bz1Var;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtRsaSsaPssPublicKey proto", e);
        }
    }

    private static ProtoKeySerialization convertToEcdsaKey(bz1 bz1Var) throws GeneralSecurityException {
        JwtEcdsaAlgorithm jwtEcdsaAlgorithm;
        String stringItem = getStringItem(bz1Var, "alg");
        stringItem.getClass();
        switch (stringItem) {
            case "ES256":
                expectStringItem(bz1Var, "crv", "P-256");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES256;
                break;
            case "ES384":
                expectStringItem(bz1Var, "crv", "P-384");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES384;
                break;
            case "ES512":
                expectStringItem(bz1Var, "crv", "P-521");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Ecdsa Algorithm: " + getStringItem(bz1Var, "alg"));
        }
        if (bz1Var.R.containsKey("d")) {
            throw new UnsupportedOperationException("importing ECDSA private keys is not implemented");
        }
        expectStringItem(bz1Var, "kty", "EC");
        validateUseIsSig(bz1Var);
        validateKeyOpsIsVerify(bz1Var);
        JwtEcdsaPublicKey.Builder y = JwtEcdsaPublicKey.newBuilder().setVersion(0).setAlgorithm(jwtEcdsaAlgorithm).setX(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(bz1Var, "x")))).setY(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(bz1Var, "y"))));
        if (bz1Var.R.containsKey("kid")) {
            y.setCustomKid(JwtEcdsaPublicKey.CustomKid.newBuilder().setValue(getStringItem(bz1Var, "kid")).build());
        }
        return ProtoKeySerialization.create(JWT_ECDSA_PUBLIC_KEY_URL, y.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
    }

    private static ProtoKeySerialization convertToRsaSsaPkcs1Key(bz1 bz1Var) throws GeneralSecurityException {
        JwtRsaSsaPkcs1Algorithm jwtRsaSsaPkcs1Algorithm;
        String stringItem = getStringItem(bz1Var, "alg");
        stringItem.getClass();
        switch (stringItem) {
            case "RS256":
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS256;
                break;
            case "RS384":
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS384;
                break;
            case "RS512":
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Rsa Algorithm: " + getStringItem(bz1Var, "alg"));
        }
        x32 x32Var = bz1Var.R;
        x32 x32Var2 = bz1Var.R;
        if (x32Var.containsKey("p") || x32Var2.containsKey("q") || x32Var2.containsKey("dp") || x32Var2.containsKey("dq") || x32Var2.containsKey("d") || x32Var2.containsKey("qi")) {
            throw new UnsupportedOperationException("importing RSA private keys is not implemented");
        }
        expectStringItem(bz1Var, "kty", "RSA");
        validateUseIsSig(bz1Var);
        validateKeyOpsIsVerify(bz1Var);
        JwtRsaSsaPkcs1PublicKey.Builder n = JwtRsaSsaPkcs1PublicKey.newBuilder().setVersion(0).setAlgorithm(jwtRsaSsaPkcs1Algorithm).setE(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(bz1Var, "e")))).setN(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(bz1Var, "n"))));
        if (x32Var2.containsKey("kid")) {
            n.setCustomKid(JwtRsaSsaPkcs1PublicKey.CustomKid.newBuilder().setValue(getStringItem(bz1Var, "kid")).build());
        }
        return ProtoKeySerialization.create(JWT_RSA_SSA_PKCS1_PUBLIC_KEY_URL, n.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
    }

    private static ProtoKeySerialization convertToRsaSsaPssKey(bz1 bz1Var) throws GeneralSecurityException {
        JwtRsaSsaPssAlgorithm jwtRsaSsaPssAlgorithm;
        String stringItem = getStringItem(bz1Var, "alg");
        stringItem.getClass();
        switch (stringItem) {
            case "PS256":
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS256;
                break;
            case "PS384":
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS384;
                break;
            case "PS512":
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Rsa Algorithm: " + getStringItem(bz1Var, "alg"));
        }
        x32 x32Var = bz1Var.R;
        x32 x32Var2 = bz1Var.R;
        if (x32Var.containsKey("p") || x32Var2.containsKey("q") || x32Var2.containsKey("dq") || x32Var2.containsKey("dq") || x32Var2.containsKey("d") || x32Var2.containsKey("qi")) {
            throw new UnsupportedOperationException("importing RSA private keys is not implemented");
        }
        expectStringItem(bz1Var, "kty", "RSA");
        validateUseIsSig(bz1Var);
        validateKeyOpsIsVerify(bz1Var);
        JwtRsaSsaPssPublicKey.Builder n = JwtRsaSsaPssPublicKey.newBuilder().setVersion(0).setAlgorithm(jwtRsaSsaPssAlgorithm).setE(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(bz1Var, "e")))).setN(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(bz1Var, "n"))));
        if (x32Var2.containsKey("kid")) {
            n.setCustomKid(JwtRsaSsaPssPublicKey.CustomKid.newBuilder().setValue(getStringItem(bz1Var, "kid")).build());
        }
        return ProtoKeySerialization.create(JWT_RSA_SSA_PSS_PUBLIC_KEY_URL, n.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
    }

    private static void expectStringItem(bz1 bz1Var, String str, String str2) throws GeneralSecurityException {
        String stringItem = getStringItem(bz1Var, str);
        if (!stringItem.equals(str2)) {
            throw new GeneralSecurityException(sc0.g("unexpected ", str, " value: ", stringItem));
        }
    }

    @Deprecated
    public static String fromKeysetHandle(KeysetHandle keysetHandle, KeyAccess keyAccess) throws GeneralSecurityException, IOException {
        return fromPublicKeysetHandle(keysetHandle);
    }

    public static String fromPublicKeysetHandle(KeysetHandle keysetHandle) throws GeneralSecurityException, IOException {
        ux1 ux1Var = new ux1();
        for (int i = 0; i < keysetHandle.size(); i++) {
            KeysetHandle.Entry at = keysetHandle.getAt(i);
            if (at.getStatus() == KeyStatus.ENABLED) {
                Key key = at.getKey();
                if (!(key instanceof LegacyProtoKey)) {
                    throw new GeneralSecurityException("only LegacyProtoKey is currently supported");
                }
                ProtoKeySerialization serialization = ((LegacyProtoKey) key).getSerialization(null);
                if (serialization.getOutputPrefixType() != OutputPrefixType.RAW && serialization.getOutputPrefixType() != OutputPrefixType.TINK) {
                    throw new GeneralSecurityException("only OutputPrefixType RAW and TINK are supported");
                }
                if (serialization.getKeyMaterialType() != KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    throw new GeneralSecurityException("only public keys can be converted");
                }
                String typeUrl = serialization.getTypeUrl();
                typeUrl.getClass();
                switch (typeUrl) {
                    case "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey":
                        ux1Var.m(convertJwtEcdsaKey(serialization));
                        break;
                    case "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey":
                        ux1Var.m(convertJwtRsaSsaPkcs1(serialization));
                        break;
                    case "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey":
                        ux1Var.m(convertJwtRsaSsaPss(serialization));
                        break;
                    default:
                        throw new GeneralSecurityException(cd2.p("key type ", serialization.getTypeUrl(), " is not supported"));
                }
            }
        }
        bz1 bz1Var = new bz1();
        bz1Var.m("keys", ux1Var);
        return bz1Var.toString();
    }

    private static Optional<String> getKid(@Nullable Integer num) {
        return num == null ? Optional.empty() : Optional.of(Base64.urlSafeEncode(ByteBuffer.allocate(4).putInt(num.intValue()).array()));
    }

    private static String getStringItem(bz1 bz1Var, String str) throws GeneralSecurityException {
        if (!bz1Var.R.containsKey(str)) {
            throw new GeneralSecurityException(t00.p(str, " not found"));
        }
        ky1 ky1VarQ = bz1Var.q(str);
        ky1VarQ.getClass();
        if ((ky1VarQ instanceof hz1) && (bz1Var.q(str).i().R instanceof String)) {
            return bz1Var.q(str).l();
        }
        throw new GeneralSecurityException(t00.p(str, " is not a string"));
    }

    @Deprecated
    public static KeysetHandle toKeysetHandle(String str, KeyAccess keyAccess) throws GeneralSecurityException, IOException {
        return toPublicKeysetHandle(str);
    }

    public static KeysetHandle toPublicKeysetHandle(String str) throws GeneralSecurityException, IOException {
        ProtoKeySerialization protoKeySerializationConvertToEcdsaKey;
        try {
            jz1 jz1Var = new jz1(new StringReader(str));
            jz1Var.S = false;
            bz1 bz1VarH = i76.b(jz1Var).h();
            KeysetHandle.Builder builderNewBuilder = KeysetHandle.newBuilder();
            ArrayList arrayList = bz1VarH.q("keys").g().R;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bz1 bz1VarH2 = ((ky1) obj).h();
                byte b = 2;
                String strSubstring = getStringItem(bz1VarH2, "alg").substring(0, 2);
                strSubstring.getClass();
                switch (strSubstring.hashCode()) {
                    case 2222:
                        b = !strSubstring.equals("ES") ? (byte) -1 : (byte) 0;
                        break;
                    case 2563:
                        b = !strSubstring.equals("PS") ? (byte) -1 : (byte) 1;
                        break;
                    case 2625:
                        if (!strSubstring.equals("RS")) {
                            b = -1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        protoKeySerializationConvertToEcdsaKey = convertToEcdsaKey(bz1VarH2);
                        break;
                    case 1:
                        protoKeySerializationConvertToEcdsaKey = convertToRsaSsaPssKey(bz1VarH2);
                        break;
                    case 2:
                        protoKeySerializationConvertToEcdsaKey = convertToRsaSsaPkcs1Key(bz1VarH2);
                        break;
                    default:
                        throw new GeneralSecurityException("unexpected alg value: " + getStringItem(bz1VarH2, "alg"));
                }
                builderNewBuilder.addEntry(KeysetHandle.importKey(new LegacyProtoKey(protoKeySerializationConvertToEcdsaKey, null)).withRandomId());
            }
            if (builderNewBuilder.size() <= 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            builderNewBuilder.getAt(0).makePrimary();
            return builderNewBuilder.build();
        } catch (ez1 | IllegalStateException | StackOverflowError e) {
            throw new GeneralSecurityException("JWK set is invalid JSON", e);
        }
    }

    private static void validateKeyOpsIsVerify(bz1 bz1Var) throws GeneralSecurityException {
        if (bz1Var.R.containsKey("key_ops")) {
            ky1 ky1VarQ = bz1Var.q("key_ops");
            ky1VarQ.getClass();
            if (!(ky1VarQ instanceof ux1)) {
                throw new GeneralSecurityException("key_ops is not an array");
            }
            ux1 ux1VarG = bz1Var.q("key_ops").g();
            if (ux1VarG.R.size() != 1) {
                throw new GeneralSecurityException("key_ops must contain exactly one element");
            }
            ky1 ky1VarO = ux1VarG.o(0);
            ky1VarO.getClass();
            if (!(ky1VarO instanceof hz1) || !(ux1VarG.o(0).i().R instanceof String)) {
                throw new GeneralSecurityException("key_ops is not a string");
            }
            if (ux1VarG.o(0).l().equals("verify")) {
                return;
            }
            throw new GeneralSecurityException("unexpected keyOps value: " + ux1VarG.o(0).l());
        }
    }

    private static void validateUseIsSig(bz1 bz1Var) throws GeneralSecurityException {
        if (bz1Var.R.containsKey("use")) {
            expectStringItem(bz1Var, "use", "sig");
        }
    }
}
