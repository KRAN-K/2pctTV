package com.google.mlkit.nl.translate;

import com.google.mlkit.common.model.DownloadConditions;
import defpackage.c32;
import defpackage.g94;
import defpackage.q22;
import defpackage.ru2;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface Translator extends Closeable, c32 {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @ru2(q22.ON_DESTROY)
    void close();

    g94 downloadModelIfNeeded();

    g94 downloadModelIfNeeded(DownloadConditions downloadConditions);

    g94 translate(String str);
}
