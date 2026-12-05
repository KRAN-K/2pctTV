package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ke {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        yi0 m35Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                m35Var = new m35(clipData, 3);
            } else {
                zi0 zi0Var = new zi0();
                zi0Var.S = clipData;
                zi0Var.T = 3;
                m35Var = zi0Var;
            }
            zz4.i(textView, m35Var.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        yi0 m35Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            m35Var = new m35(clipData, 3);
        } else {
            zi0 zi0Var = new zi0();
            zi0Var.S = clipData;
            zi0Var.T = 3;
            m35Var = zi0Var;
        }
        zz4.i(view, m35Var.build());
        return true;
    }
}
