package androidx.media3.exoplayer.ima;

import android.net.Uri;
import android.text.TextUtils;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import defpackage.cd2;
import defpackage.ij3;
import defpackage.r26;
import defpackage.ut1;
import defpackage.uu4;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ImaServerSideAdInsertionUriBuilder {
    private static final String ADS_ID = "adsId";
    private static final String AD_TAG_PARAMETERS = "adTagParameters";
    private static final String API_KEY = "apiKey";
    private static final String ASSET_KEY = "assetKey";
    private static final String AUTH_TOKEN = "authToken";
    private static final String CONTENT_SOURCE_ID = "contentSourceId";
    private static final String CONTENT_URL = "contentUrl";
    public static final int DEFAULT_LOAD_VIDEO_TIMEOUT_MS = 10000;
    private static final String FORMAT = "format";
    static final String IMA_AUTHORITY = "dai.google.com";
    private static final String LOAD_VIDEO_TIMEOUT_MS = "loadVideoTimeoutMs";
    private static final String MANIFEST_SUFFIX = "manifestSuffix";
    private static final String STREAM_ACTIVITY_MONITOR_ID = "streamActivityMonitorId";
    private static final String VIDEO_ID = "videoId";
    private String adsId;
    private String apiKey;
    private String assetKey;
    private String authToken;
    private String contentSourceId;
    private String contentUrl;
    private String manifestSuffix;
    private String streamActivityMonitorId;
    private String videoId;
    private ut1 adTagParameters = ij3.X;
    private int loadVideoTimeoutMs = DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
    public int format = 4;

    public static StreamRequest createStreamRequest(Uri uri) {
        StreamRequest streamRequestCreateVodStreamRequest;
        if (!"ssai".equals(uri.getScheme()) || !IMA_AUTHORITY.equals(uri.getAuthority())) {
            throw new IllegalArgumentException("Invalid URI scheme or authority.");
        }
        String queryParameter = uri.getQueryParameter(ASSET_KEY);
        String queryParameter2 = uri.getQueryParameter(API_KEY);
        String queryParameter3 = uri.getQueryParameter(CONTENT_SOURCE_ID);
        String queryParameter4 = uri.getQueryParameter(VIDEO_ID);
        if (TextUtils.isEmpty(queryParameter)) {
            ImaSdkFactory imaSdkFactory = ImaSdkFactory.getInstance();
            queryParameter3.getClass();
            queryParameter4.getClass();
            streamRequestCreateVodStreamRequest = imaSdkFactory.createVodStreamRequest(queryParameter3, queryParameter4, queryParameter2);
        } else {
            streamRequestCreateVodStreamRequest = ImaSdkFactory.getInstance().createLiveStreamRequest(queryParameter, queryParameter2);
        }
        int i = Integer.parseInt(uri.getQueryParameter(FORMAT));
        if (i == 0) {
            streamRequestCreateVodStreamRequest.setFormat(StreamRequest.StreamFormat.DASH);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(cd2.l(i, "Unsupported stream format:"));
            }
            streamRequestCreateVodStreamRequest.setFormat(StreamRequest.StreamFormat.HLS);
        }
        String queryParameter5 = uri.getQueryParameter(AD_TAG_PARAMETERS);
        if (!TextUtils.isEmpty(queryParameter5)) {
            HashMap map = new HashMap();
            Uri uri2 = Uri.parse(queryParameter5);
            for (String str : uri2.getQueryParameterNames()) {
                String queryParameter6 = uri2.getQueryParameter(str);
                if (!TextUtils.isEmpty(queryParameter6)) {
                    map.put(str, queryParameter6);
                }
            }
            streamRequestCreateVodStreamRequest.setAdTagParameters(map);
        }
        String queryParameter7 = uri.getQueryParameter(MANIFEST_SUFFIX);
        if (queryParameter7 != null) {
            streamRequestCreateVodStreamRequest.setManifestSuffix(queryParameter7);
        }
        String queryParameter8 = uri.getQueryParameter(CONTENT_URL);
        if (queryParameter8 != null) {
            streamRequestCreateVodStreamRequest.setContentUrl(queryParameter8);
        }
        String queryParameter9 = uri.getQueryParameter(AUTH_TOKEN);
        if (queryParameter9 != null) {
            streamRequestCreateVodStreamRequest.setAuthToken(queryParameter9);
        }
        String queryParameter10 = uri.getQueryParameter(STREAM_ACTIVITY_MONITOR_ID);
        if (queryParameter10 != null) {
            streamRequestCreateVodStreamRequest.setStreamActivityMonitorId(queryParameter10);
        }
        return streamRequestCreateVodStreamRequest;
    }

    public static String getAdsId(Uri uri) {
        String queryParameter = uri.getQueryParameter(ADS_ID);
        queryParameter.getClass();
        return queryParameter;
    }

    public static int getLoadVideoTimeoutMs(Uri uri) {
        String queryParameter = uri.getQueryParameter(LOAD_VIDEO_TIMEOUT_MS);
        return TextUtils.isEmpty(queryParameter) ? DEFAULT_LOAD_VIDEO_TIMEOUT_MS : Integer.parseInt(queryParameter);
    }

    public static boolean isLiveStream(Uri uri) {
        return !TextUtils.isEmpty(uri.getQueryParameter(ASSET_KEY));
    }

    public Uri build() {
        r26.g(!(!TextUtils.isEmpty(this.assetKey) || TextUtils.isEmpty(this.contentSourceId) || TextUtils.isEmpty(this.videoId)) || (!TextUtils.isEmpty(this.assetKey) && TextUtils.isEmpty(this.contentSourceId) && TextUtils.isEmpty(this.videoId)));
        r26.g(this.format != 4);
        String str = this.adsId;
        if (str == null && (str = this.assetKey) == null) {
            str = this.videoId;
            str.getClass();
        }
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("ssai");
        builder.authority(IMA_AUTHORITY);
        builder.appendQueryParameter(ADS_ID, str);
        int i = this.loadVideoTimeoutMs;
        if (i != 10000) {
            builder.appendQueryParameter(LOAD_VIDEO_TIMEOUT_MS, String.valueOf(i));
        }
        String str2 = this.assetKey;
        if (str2 != null) {
            builder.appendQueryParameter(ASSET_KEY, str2);
        }
        String str3 = this.apiKey;
        if (str3 != null) {
            builder.appendQueryParameter(API_KEY, str3);
        }
        String str4 = this.contentSourceId;
        if (str4 != null) {
            builder.appendQueryParameter(CONTENT_SOURCE_ID, str4);
        }
        String str5 = this.videoId;
        if (str5 != null) {
            builder.appendQueryParameter(VIDEO_ID, str5);
        }
        String str6 = this.manifestSuffix;
        if (str6 != null) {
            builder.appendQueryParameter(MANIFEST_SUFFIX, str6);
        }
        String str7 = this.contentUrl;
        if (str7 != null) {
            builder.appendQueryParameter(CONTENT_URL, str7);
        }
        String str8 = this.authToken;
        if (str8 != null) {
            builder.appendQueryParameter(AUTH_TOKEN, str8);
        }
        String str9 = this.streamActivityMonitorId;
        if (str9 != null) {
            builder.appendQueryParameter(STREAM_ACTIVITY_MONITOR_ID, str9);
        }
        if (!this.adTagParameters.isEmpty()) {
            Uri.Builder builder2 = new Uri.Builder();
            uu4 it = this.adTagParameters.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                builder2.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            builder.appendQueryParameter(AD_TAG_PARAMETERS, builder2.build().toString());
        }
        builder.appendQueryParameter(FORMAT, String.valueOf(this.format));
        return builder.build();
    }

    public ImaServerSideAdInsertionUriBuilder setAdTagParameters(Map<String, String> map) {
        this.adTagParameters = ut1.a(map);
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setAdsId(String str) {
        this.adsId = str;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setApiKey(String str) {
        this.apiKey = str;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setAssetKey(String str) {
        this.assetKey = str;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setAuthToken(String str) {
        this.authToken = str;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setContentSourceId(String str) {
        this.contentSourceId = str;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setContentUrl(String str) {
        this.contentUrl = str;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setFormat(int i) {
        r26.c(i == 0 || i == 2);
        this.format = i;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setLoadVideoTimeoutMs(int i) {
        this.loadVideoTimeoutMs = i;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setManifestSuffix(String str) {
        this.manifestSuffix = str;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setStreamActivityMonitorId(String str) {
        this.streamActivityMonitorId = str;
        return this;
    }

    public ImaServerSideAdInsertionUriBuilder setVideoId(String str) {
        this.videoId = str;
        return this;
    }
}
