package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface p8 {
    void handlePrepareComplete(u8 u8Var, int i, int i2);

    void handlePrepareError(u8 u8Var, int i, int i2, IOException iOException);

    void setSupportedContentTypes(int... iArr);

    void start(u8 u8Var, in0 in0Var, Object obj, w7 w7Var, o8 o8Var);

    void stop(u8 u8Var, o8 o8Var);
}
