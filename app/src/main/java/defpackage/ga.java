package defpackage;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ga extends Handler {
    public static final ga a = new ga();

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i;
        int iMin;
        xv1.f(logRecord, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = fa.a;
        String loggerName = logRecord.getLoggerName();
        xv1.e(loggerName, "record.loggerName");
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i = 5;
        } else {
            i = logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = logRecord.getMessage();
        xv1.e(message, "record.message");
        Throwable thrown = logRecord.getThrown();
        String strM0 = (String) fa.b.get(loggerName);
        if (strM0 == null) {
            strM0 = c24.m0(23, loggerName);
        }
        if (Log.isLoggable(strM0, i)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i2 = 0;
            while (i2 < length) {
                int iG = c24.G(message, '\n', i2, 4);
                if (iG == -1) {
                    iG = length;
                }
                while (true) {
                    iMin = Math.min(iG, i2 + 4000);
                    String strSubstring = message.substring(i2, iMin);
                    xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i, strM0, strSubstring);
                    if (iMin >= iG) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
