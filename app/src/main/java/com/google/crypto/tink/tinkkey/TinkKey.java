package com.google.crypto.tink.tinkkey;

import com.google.crypto.tink.KeyTemplate;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface TinkKey {
    KeyTemplate getKeyTemplate();

    boolean hasSecret();
}
