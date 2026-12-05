package androidx.media3.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import defpackage.lw4;
import defpackage.mc1;
import defpackage.nl2;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class DefaultTrackNameProvider implements TrackNameProvider {
    private final Resources resources;

    public DefaultTrackNameProvider(Resources resources) {
        resources.getClass();
        this.resources = resources;
    }

    private String buildAudioChannelString(mc1 mc1Var) {
        int i = mc1Var.A;
        if (i == -1 || i < 1) {
            return "";
        }
        if (i == 1) {
            return this.resources.getString(R.string.exo_track_mono);
        }
        if (i == 2) {
            return this.resources.getString(R.string.exo_track_stereo);
        }
        if (i == 6 || i == 7) {
            return this.resources.getString(R.string.exo_track_surround_5_point_1);
        }
        return i != 8 ? this.resources.getString(R.string.exo_track_surround) : this.resources.getString(R.string.exo_track_surround_7_point_1);
    }

    private String buildBitrateString(mc1 mc1Var) {
        int i = mc1Var.i;
        return i == -1 ? "" : this.resources.getString(R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    private String buildLabelString(mc1 mc1Var) {
        return TextUtils.isEmpty(mc1Var.b) ? "" : mc1Var.b;
    }

    private String buildLanguageOrLabelString(mc1 mc1Var) {
        String strJoinWithSeparator = joinWithSeparator(buildLanguageString(mc1Var), buildRoleString(mc1Var));
        return TextUtils.isEmpty(strJoinWithSeparator) ? buildLabelString(mc1Var) : strJoinWithSeparator;
    }

    private String buildLanguageString(mc1 mc1Var) {
        String str = mc1Var.d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        int i = lw4.a;
        Locale localeForLanguageTag = i >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale locale = i >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
        String displayName = localeForLanguageTag.getDisplayName(locale);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(locale) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String buildResolutionString(mc1 mc1Var) {
        int i = mc1Var.s;
        int i2 = mc1Var.t;
        return (i == -1 || i2 == -1) ? "" : this.resources.getString(R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    private String buildRoleString(mc1 mc1Var) {
        int i = mc1Var.f;
        int i2 = mc1Var.f;
        String string = (i & 2) != 0 ? this.resources.getString(R.string.exo_track_role_alternate) : "";
        if ((i2 & 4) != 0) {
            string = joinWithSeparator(string, this.resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i2 & 8) != 0) {
            string = joinWithSeparator(string, this.resources.getString(R.string.exo_track_role_commentary));
        }
        return (i2 & 1088) != 0 ? joinWithSeparator(string, this.resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    private static int inferPrimaryTrackType(mc1 mc1Var) {
        String str = mc1Var.m;
        String str2 = mc1Var.j;
        int iH = nl2.h(str);
        if (iH != -1) {
            return iH;
        }
        if (nl2.i(str2) != null) {
            return 2;
        }
        if (nl2.a(str2) != null) {
            return 1;
        }
        if (mc1Var.s == -1 && mc1Var.t == -1) {
            return (mc1Var.A == -1 && mc1Var.B == -1) ? -1 : 1;
        }
        return 2;
    }

    private String joinWithSeparator(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.resources.getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // androidx.media3.ui.TrackNameProvider
    public String getTrackName(mc1 mc1Var) {
        String strJoinWithSeparator;
        int iInferPrimaryTrackType = inferPrimaryTrackType(mc1Var);
        if (iInferPrimaryTrackType == 2) {
            strJoinWithSeparator = joinWithSeparator(buildRoleString(mc1Var), buildResolutionString(mc1Var), buildBitrateString(mc1Var));
        } else {
            strJoinWithSeparator = iInferPrimaryTrackType == 1 ? joinWithSeparator(buildLanguageOrLabelString(mc1Var), buildAudioChannelString(mc1Var), buildBitrateString(mc1Var)) : buildLanguageOrLabelString(mc1Var);
        }
        if (strJoinWithSeparator.length() != 0) {
            return strJoinWithSeparator;
        }
        String str = mc1Var.d;
        return (str == null || str.trim().isEmpty()) ? this.resources.getString(R.string.exo_track_unknown) : this.resources.getString(R.string.exo_track_unknown_name, str);
    }
}
