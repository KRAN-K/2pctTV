package com.google.crypto.tink;

import com.google.crypto.tink.internal.JsonParser;
import com.google.crypto.tink.proto.EncryptedKeyset;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.subtle.Base64;
import defpackage.bz1;
import defpackage.ez1;
import defpackage.ky1;
import defpackage.ux1;
import defpackage.x32;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class JsonKeysetReader implements KeysetReader {
    private static final long MAX_KEY_ID = 4294967295L;
    private static final long MIN_KEY_ID = -2147483648L;
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final InputStream inputStream;
    private boolean urlSafeBase64 = false;

    private JsonKeysetReader(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    private EncryptedKeyset encryptedKeysetFromJson(bz1 bz1Var) throws IOException {
        validateEncryptedKeyset(bz1Var);
        byte[] bArrUrlSafeDecode = this.urlSafeBase64 ? Base64.urlSafeDecode(bz1Var.q("encryptedKeyset").l()) : Base64.decode(bz1Var.q("encryptedKeyset").l());
        return bz1Var.R.containsKey("keysetInfo") ? EncryptedKeyset.newBuilder().setEncryptedKeyset(ByteString.copyFrom(bArrUrlSafeDecode)).setKeysetInfo(keysetInfoFromJson(bz1Var.s("keysetInfo"))).build() : EncryptedKeyset.newBuilder().setEncryptedKeyset(ByteString.copyFrom(bArrUrlSafeDecode)).build();
    }

    private static int getKeyId(ky1 ky1Var) throws IOException {
        try {
            long parsedNumberAsLongOrThrow = JsonParser.getParsedNumberAsLongOrThrow(ky1Var);
            if (parsedNumberAsLongOrThrow > MAX_KEY_ID || parsedNumberAsLongOrThrow < MIN_KEY_ID) {
                throw new IOException("invalid key id");
            }
            return (int) ky1Var.j();
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    private static KeyData.KeyMaterialType getKeyMaterialType(String str) {
        str.getClass();
        switch (str) {
            case "REMOTE":
                return KeyData.KeyMaterialType.REMOTE;
            case "SYMMETRIC":
                return KeyData.KeyMaterialType.SYMMETRIC;
            case "ASYMMETRIC_PRIVATE":
                return KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
            case "ASYMMETRIC_PUBLIC":
                return KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC;
            default:
                throw new ez1("unknown key material type: ".concat(str));
        }
    }

    private static OutputPrefixType getOutputPrefixType(String str) {
        str.getClass();
        switch (str) {
            case "LEGACY":
                return OutputPrefixType.LEGACY;
            case "RAW":
                return OutputPrefixType.RAW;
            case "TINK":
                return OutputPrefixType.TINK;
            case "CRUNCHY":
                return OutputPrefixType.CRUNCHY;
            default:
                throw new ez1("unknown output prefix type: ".concat(str));
        }
    }

    private static KeyStatusType getStatus(String str) {
        str.getClass();
        switch (str) {
            case "ENABLED":
                return KeyStatusType.ENABLED;
            case "DESTROYED":
                return KeyStatusType.DESTROYED;
            case "DISABLED":
                return KeyStatusType.DISABLED;
            default:
                throw new ez1("unknown status: ".concat(str));
        }
    }

    private KeyData keyDataFromJson(bz1 bz1Var) {
        validateKeyData(bz1Var);
        return KeyData.newBuilder().setTypeUrl(bz1Var.q("typeUrl").l()).setValue(ByteString.copyFrom(this.urlSafeBase64 ? Base64.urlSafeDecode(bz1Var.q("value").l()) : Base64.decode(bz1Var.q("value").l()))).setKeyMaterialType(getKeyMaterialType(bz1Var.q("keyMaterialType").l())).build();
    }

    private Keyset.Key keyFromJson(bz1 bz1Var) throws IOException {
        validateKey(bz1Var);
        return Keyset.Key.newBuilder().setStatus(getStatus(bz1Var.q("status").l())).setKeyId(getKeyId(bz1Var.q("keyId"))).setOutputPrefixType(getOutputPrefixType(bz1Var.q("outputPrefixType").l())).setKeyData(keyDataFromJson(bz1Var.s("keyData"))).build();
    }

    private static KeysetInfo.KeyInfo keyInfoFromJson(bz1 bz1Var) throws IOException {
        return KeysetInfo.KeyInfo.newBuilder().setStatus(getStatus(bz1Var.q("status").l())).setKeyId(getKeyId(bz1Var.q("keyId"))).setOutputPrefixType(getOutputPrefixType(bz1Var.q("outputPrefixType").l())).setTypeUrl(bz1Var.q("typeUrl").l()).build();
    }

    private Keyset keysetFromJson(bz1 bz1Var) throws IOException {
        validateKeyset(bz1Var);
        Keyset.Builder builderNewBuilder = Keyset.newBuilder();
        if (bz1Var.R.containsKey("primaryKeyId")) {
            builderNewBuilder.setPrimaryKeyId(getKeyId(bz1Var.q("primaryKeyId")));
        }
        ux1 ux1VarR = bz1Var.r("key");
        for (int i = 0; i < ux1VarR.R.size(); i++) {
            builderNewBuilder.addKey(keyFromJson(ux1VarR.o(i).h()));
        }
        return builderNewBuilder.build();
    }

    private static KeysetInfo keysetInfoFromJson(bz1 bz1Var) throws IOException {
        KeysetInfo.Builder builderNewBuilder = KeysetInfo.newBuilder();
        if (bz1Var.R.containsKey("primaryKeyId")) {
            builderNewBuilder.setPrimaryKeyId(getKeyId(bz1Var.q("primaryKeyId")));
        }
        if (bz1Var.R.containsKey("keyInfo")) {
            ux1 ux1VarR = bz1Var.r("keyInfo");
            for (int i = 0; i < ux1VarR.R.size(); i++) {
                builderNewBuilder.addKeyInfo(keyInfoFromJson(ux1VarR.o(i).h()));
            }
        }
        return builderNewBuilder.build();
    }

    private static void validateEncryptedKeyset(bz1 bz1Var) {
        if (!bz1Var.R.containsKey("encryptedKeyset")) {
            throw new ez1("invalid encrypted keyset");
        }
    }

    private static void validateKey(bz1 bz1Var) {
        x32 x32Var = bz1Var.R;
        x32 x32Var2 = bz1Var.R;
        if (!x32Var.containsKey("keyData") || !x32Var2.containsKey("status") || !x32Var2.containsKey("keyId") || !x32Var2.containsKey("outputPrefixType")) {
            throw new ez1("invalid key");
        }
    }

    private static void validateKeyData(bz1 bz1Var) {
        x32 x32Var = bz1Var.R;
        x32 x32Var2 = bz1Var.R;
        if (!x32Var.containsKey("typeUrl") || !x32Var2.containsKey("value") || !x32Var2.containsKey("keyMaterialType")) {
            throw new ez1("invalid keyData");
        }
    }

    private static void validateKeyset(bz1 bz1Var) {
        if (!bz1Var.R.containsKey("key") || bz1Var.r("key").R.size() == 0) {
            throw new ez1("invalid keyset");
        }
    }

    public static JsonKeysetReader withBytes(byte[] bArr) {
        return new JsonKeysetReader(new ByteArrayInputStream(bArr));
    }

    @Deprecated
    public static JsonKeysetReader withFile(File file) throws IOException {
        return withInputStream(new FileInputStream(file));
    }

    public static JsonKeysetReader withInputStream(InputStream inputStream) throws IOException {
        return new JsonKeysetReader(inputStream);
    }

    @Deprecated
    public static JsonKeysetReader withJsonObject(Object obj) {
        return withString(obj.toString());
    }

    @Deprecated
    public static JsonKeysetReader withPath(String str) throws IOException {
        return withInputStream(new FileInputStream(new File(str)));
    }

    public static JsonKeysetReader withString(String str) {
        return new JsonKeysetReader(new ByteArrayInputStream(str.getBytes(UTF_8)));
    }

    @Override // com.google.crypto.tink.KeysetReader
    public Keyset read() throws IOException {
        try {
            try {
                Keyset keysetKeysetFromJson = keysetFromJson(JsonParser.parse(new String(Util.readAll(this.inputStream), UTF_8)).h());
                InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                return keysetKeysetFromJson;
            } catch (Throwable th) {
                InputStream inputStream2 = this.inputStream;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        } catch (ez1 | IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @Override // com.google.crypto.tink.KeysetReader
    public EncryptedKeyset readEncrypted() throws IOException {
        try {
            try {
                EncryptedKeyset encryptedKeysetEncryptedKeysetFromJson = encryptedKeysetFromJson(JsonParser.parse(new String(Util.readAll(this.inputStream), UTF_8)).h());
                InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                return encryptedKeysetEncryptedKeysetFromJson;
            } catch (Throwable th) {
                InputStream inputStream2 = this.inputStream;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        } catch (ez1 | IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public JsonKeysetReader withUrlSafeBase64() {
        this.urlSafeBase64 = true;
        return this;
    }

    @Deprecated
    public static JsonKeysetReader withPath(Path path) throws IOException {
        return withInputStream(new FileInputStream(path.toFile()));
    }
}
