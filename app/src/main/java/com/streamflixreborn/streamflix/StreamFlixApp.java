package com.streamflixreborn.streamflix;

import android.app.Application;
import defpackage.r66;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class StreamFlixApp {
    public static final StreamFlixApp INSTANCE = new StreamFlixApp();

    private StreamFlixApp() {
    }

    public final Application getInstance() {
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        return r66.c();
    }
}
