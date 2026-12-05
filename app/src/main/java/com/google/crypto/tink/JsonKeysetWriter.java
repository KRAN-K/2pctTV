package com.google.crypto.tink;

import com.google.crypto.tink.proto.EncryptedKeyset;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.subtle.Base64;
import defpackage.bz1;
import defpackage.ez1;
import defpackage.ux1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class JsonKeysetWriter implements KeysetWriter {
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final OutputStream outputStream;

    private JsonKeysetWriter(OutputStream outputStream) {
        this.outputStream = outputStream;
    }

    private bz1 toJson(Keyset keyset) {
        bz1 bz1Var = new bz1();
        bz1Var.n("primaryKeyId", Long.valueOf(toUnsignedLong(keyset.getPrimaryKeyId())));
        ux1 ux1Var = new ux1();
        Iterator<Keyset.Key> it = keyset.getKeyList().iterator();
        while (it.hasNext()) {
            ux1Var.m(toJson(it.next()));
        }
        bz1Var.m("key", ux1Var);
        return bz1Var;
    }

    private long toUnsignedLong(int i) {
        return ((long) i) & 4294967295L;
    }

    @Deprecated
    public static KeysetWriter withFile(File file) throws IOException {
        return withOutputStream(new FileOutputStream(file));
    }

    public static KeysetWriter withOutputStream(OutputStream outputStream) {
        return new JsonKeysetWriter(outputStream);
    }

    @Deprecated
    public static KeysetWriter withPath(String str) throws IOException {
        return withOutputStream(new FileOutputStream(new File(str)));
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(Keyset keyset) throws IOException {
        try {
            try {
                OutputStream outputStream = this.outputStream;
                String string = toJson(keyset).toString();
                Charset charset = UTF_8;
                outputStream.write(string.getBytes(charset));
                this.outputStream.write(System.lineSeparator().getBytes(charset));
                this.outputStream.close();
            } catch (ez1 e) {
                throw new IOException(e);
            }
        } catch (Throwable th) {
            this.outputStream.close();
            throw th;
        }
    }

    @Deprecated
    public static KeysetWriter withPath(Path path) throws IOException {
        return withOutputStream(new FileOutputStream(path.toFile()));
    }

    private bz1 toJson(Keyset.Key key) {
        bz1 bz1Var = new bz1();
        bz1Var.m("keyData", toJson(key.getKeyData()));
        bz1Var.o("status", key.getStatus().name());
        bz1Var.n("keyId", Long.valueOf(toUnsignedLong(key.getKeyId())));
        bz1Var.o("outputPrefixType", key.getOutputPrefixType().name());
        return bz1Var;
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(EncryptedKeyset encryptedKeyset) throws IOException {
        OutputStream outputStream = this.outputStream;
        String string = toJson(encryptedKeyset).toString();
        Charset charset = UTF_8;
        outputStream.write(string.getBytes(charset));
        this.outputStream.write(System.lineSeparator().getBytes(charset));
        this.outputStream.close();
    }

    private bz1 toJson(KeyData keyData) {
        bz1 bz1Var = new bz1();
        bz1Var.o("typeUrl", keyData.getTypeUrl());
        bz1Var.o("value", Base64.encode(keyData.getValue().toByteArray()));
        bz1Var.o("keyMaterialType", keyData.getKeyMaterialType().name());
        return bz1Var;
    }

    private bz1 toJson(EncryptedKeyset encryptedKeyset) {
        bz1 bz1Var = new bz1();
        bz1Var.o("encryptedKeyset", Base64.encode(encryptedKeyset.getEncryptedKeyset().toByteArray()));
        bz1Var.m("keysetInfo", toJson(encryptedKeyset.getKeysetInfo()));
        return bz1Var;
    }

    private bz1 toJson(KeysetInfo keysetInfo) {
        bz1 bz1Var = new bz1();
        bz1Var.n("primaryKeyId", Long.valueOf(toUnsignedLong(keysetInfo.getPrimaryKeyId())));
        ux1 ux1Var = new ux1();
        Iterator<KeysetInfo.KeyInfo> it = keysetInfo.getKeyInfoList().iterator();
        while (it.hasNext()) {
            ux1Var.m(toJson(it.next()));
        }
        bz1Var.m("keyInfo", ux1Var);
        return bz1Var;
    }

    private bz1 toJson(KeysetInfo.KeyInfo keyInfo) {
        bz1 bz1Var = new bz1();
        bz1Var.o("typeUrl", keyInfo.getTypeUrl());
        bz1Var.o("status", keyInfo.getStatus().name());
        bz1Var.n("keyId", Long.valueOf(toUnsignedLong(keyInfo.getKeyId())));
        bz1Var.o("outputPrefixType", keyInfo.getOutputPrefixType().name());
        return bz1Var;
    }
}
