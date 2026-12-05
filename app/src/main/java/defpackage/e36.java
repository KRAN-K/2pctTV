package defpackage;

import com.google.mlkit.common.MlKitException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public enum e36 implements jg5 {
    NO_ERROR(0),
    /* JADX INFO: Fake field, exist only in values array */
    INCOMPATIBLE_INPUT(1),
    /* JADX INFO: Fake field, exist only in values array */
    INCOMPATIBLE_OUTPUT(2),
    /* JADX INFO: Fake field, exist only in values array */
    INCOMPATIBLE_TFLITE_VERSION(3),
    /* JADX INFO: Fake field, exist only in values array */
    MISSING_OP(4),
    /* JADX INFO: Fake field, exist only in values array */
    DATA_TYPE_ERROR(6),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_TYPE_MISUSE(7),
    /* JADX INFO: Fake field, exist only in values array */
    TFLITE_UNKNOWN_ERROR(8),
    /* JADX INFO: Fake field, exist only in values array */
    MEDIAPIPE_ERROR(9),
    /* JADX INFO: Fake field, exist only in values array */
    TIME_OUT_FETCHING_MODEL_METADATA(5),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_NOT_DOWNLOADED(100),
    /* JADX INFO: Fake field, exist only in values array */
    URI_EXPIRED(MlKitException.NOT_ENOUGH_SPACE),
    /* JADX INFO: Fake field, exist only in values array */
    NO_NETWORK_CONNECTION(MlKitException.MODEL_HASH_MISMATCH),
    /* JADX INFO: Fake field, exist only in values array */
    METERED_NETWORK(103),
    DOWNLOAD_FAILED(104),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_TYPE_MISUSE(105),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_NOT_REGISTERED(106),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_TYPE_MISUSE(107),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_NOT_REGISTERED(108),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_TYPE_MISUSE(109),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_NOT_REGISTERED(110),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_TYPE_MISUSE(111),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_NOT_REGISTERED(112),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_TYPE_MISUSE(113),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_NOT_REGISTERED(114),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_TYPE_MISUSE(115),
    MODEL_HASH_MISMATCH(116),
    /* JADX INFO: Fake field, exist only in values array */
    OPTIONAL_MODULE_NOT_AVAILABLE(MlKitException.CODE_SCANNER_CANCELLED),
    /* JADX INFO: Fake field, exist only in values array */
    OPTIONAL_MODULE_INIT_ERROR(MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED),
    /* JADX INFO: Fake field, exist only in values array */
    OPTIONAL_MODULE_INFERENCE_ERROR(MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE),
    /* JADX INFO: Fake field, exist only in values array */
    OPTIONAL_MODULE_RELEASE_ERROR(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS),
    /* JADX INFO: Fake field, exist only in values array */
    OPTIONAL_TFLITE_MODULE_INIT_ERROR(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR),
    /* JADX INFO: Fake field, exist only in values array */
    NATIVE_LIBRARY_LOAD_ERROR(MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR),
    /* JADX INFO: Fake field, exist only in values array */
    OPTIONAL_MODULE_CREATE_ERROR(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD),
    /* JADX INFO: Fake field, exist only in values array */
    CAMERAX_SOURCE_ERROR(MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE),
    /* JADX INFO: Fake field, exist only in values array */
    CAMERA1_SOURCE_CANT_START_ERROR(302),
    /* JADX INFO: Fake field, exist only in values array */
    CAMERA1_SOURCE_NO_SUITABLE_SIZE_ERROR(303),
    /* JADX INFO: Fake field, exist only in values array */
    CAMERA1_SOURCE_NO_SUITABLE_FPS_ERROR(304),
    /* JADX INFO: Fake field, exist only in values array */
    CAMERA1_SOURCE_NO_BYTE_SOURCE_FOUND_ERROR(305),
    /* JADX INFO: Fake field, exist only in values array */
    CODE_SCANNER_UNAVAILABLE(400),
    /* JADX INFO: Fake field, exist only in values array */
    CODE_SCANNER_CANCELLED(401),
    /* JADX INFO: Fake field, exist only in values array */
    CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED(402),
    /* JADX INFO: Fake field, exist only in values array */
    CODE_SCANNER_APP_NAME_UNAVAILABLE(403),
    /* JADX INFO: Fake field, exist only in values array */
    CODE_SCANNER_TASK_IN_PROGRESS(404),
    /* JADX INFO: Fake field, exist only in values array */
    CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR(405),
    /* JADX INFO: Fake field, exist only in values array */
    CODE_SCANNER_PIPELINE_INFERENCE_ERROR(406),
    /* JADX INFO: Fake field, exist only in values array */
    CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD(407),
    /* JADX INFO: Fake field, exist only in values array */
    LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE(500),
    /* JADX INFO: Fake field, exist only in values array */
    LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE(501),
    /* JADX INFO: Fake field, exist only in values array */
    PERMISSION_DENIED(600),
    /* JADX INFO: Fake field, exist only in values array */
    CANCELLED(601),
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD(602),
    /* JADX INFO: Fake field, exist only in values array */
    LOW_MEMORY(603),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_ERROR(9999);

    public final int R;

    e36(int i) {
        this.R = i;
    }

    @Override // defpackage.jg5
    public final int zza() {
        return this.R;
    }
}
