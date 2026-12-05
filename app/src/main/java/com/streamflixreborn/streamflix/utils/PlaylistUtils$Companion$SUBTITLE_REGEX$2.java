package com.streamflixreborn.streamflix.utils;

import defpackage.bf1;
import defpackage.mi3;
import defpackage.u02;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaylistUtils$Companion$SUBTITLE_REGEX$2 extends u02 implements bf1 {
    public static final PlaylistUtils$Companion$SUBTITLE_REGEX$2 INSTANCE = new PlaylistUtils$Companion$SUBTITLE_REGEX$2();

    public PlaylistUtils$Companion$SUBTITLE_REGEX$2() {
        super(0);
    }

    @Override // defpackage.bf1
    public final mi3 invoke() {
        return new mi3("#EXT-X-MEDIA:TYPE=SUBTITLES.*?NAME=\"(.*?)\".*?URI=\"(.*?)\"");
    }
}
