package defpackage;

import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ox {
    public static final e80 a = new e80(-1, null, null, 0);
    public static final int b = b86.c(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = b86.c(ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final y11 d = new y11("BUFFERED", 4);
    public static final y11 e = new y11("SHOULD_BUFFER", 4);
    public static final y11 f = new y11("S_RESUMING_BY_RCV", 4);
    public static final y11 g = new y11("RESUMING_BY_EB", 4);
    public static final y11 h = new y11("POISONED", 4);
    public static final y11 i = new y11("DONE_RCV", 4);
    public static final y11 j = new y11("INTERRUPTED_SEND", 4);
    public static final y11 k = new y11("INTERRUPTED_RCV", 4);
    public static final y11 l = new y11("CHANNEL_CLOSED", 4);
    public static final y11 m = new y11("SUSPEND", 4);
    public static final y11 n = new y11("SUSPEND_NO_WAITER", 4);
    public static final y11 o = new y11("FAILED", 4);
    public static final y11 p = new y11("NO_RECEIVE_RESULT", 4);
    public static final y11 q = new y11("CLOSE_HANDLER_CLOSED", 4);
    public static final y11 r = new y11("CLOSE_HANDLER_INVOKED", 4);
    public static final y11 s = new y11("NO_CLOSE_CAUSE", 4);

    public static final boolean a(e40 e40Var, Object obj, vu2 vu2Var) {
        y11 y11VarC = e40Var.c(obj, vu2Var);
        if (y11VarC == null) {
            return false;
        }
        e40Var.m(y11VarC);
        return true;
    }
}
