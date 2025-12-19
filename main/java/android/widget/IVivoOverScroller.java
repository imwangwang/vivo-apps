package android.widget;

/* loaded from: classes4.dex */
public interface IVivoOverScroller {
    public static final float ACCELERATE_FIRST_RATE = 1.5f;
    public static final float ACCELERATE_SECOND_RATE = 2.0f;
    public static final float DEFAULT_FLING_FRICTION = 2.0f;
    public static final double DEFAULT_FLING_LINEAR_FRICTION_K = -6.0E-4d;
    public static final double DEFAULT_FLING_LINEAR_FRICTION_START_VEL = 2000.0d;
    public static final double FLING_DELTA_TIME_DEVIATION_MAX = 1.5d;
    public static final double FLING_DELTA_TIME_DEVIATION_MIN = 0.5d;
    public static final int FLING_MAX_VELOCITY = 180000;
    public static final long FLYWHEEL_MAX_INTERVAL = 700;
    public static final int FLYWHEEL_MIN_NEWVELOCITY = 12000;
    public static final int FLYWHEEL_MIN_OLDVELOCITY = 2300;
    public static final float REST_SPRING_THRESHOLD_DISPLACEMENT = 0.5f;
    public static final float REST_SPRING_THRESHOLD_VELOCITY = 10.0f;
    public static final int REST_THRESHOLD_DISPLACEMENT = 5;
    public static final int REST_THRESHOLD_VELOCITY = 25;
    public static final int S_ACCELERATE_FIFTH_COUNT = 12;
    public static final int S_ACCELERATE_FIRST_COUNT = 8;
    public static final float S_ACCELERATE_FIRST_RATE = 1.5f;
    public static final int S_ACCELERATE_FOURTH_COUNT = 11;
    public static final int S_ACCELERATE_SECOND_COUNT = 9;
    public static final float S_ACCELERATE_SECOND_RATE = 2.0f;
    public static final int S_ACCELERATE_SIXTH_COUNT = 13;
    public static final int S_ACCELERATE_THIRD_COUNT = 10;
    public static final int S_MAX_FLING_VELOCITY = 180000;
    public static final long S_MAX_FLYWHEEL_INTERVAL = 700;
    public static final int S_MIN_FLYWHEEL_NEWVELOCITY = 12000;
    public static final int S_MIN_FLYWHEEL_OLDVELOCITY = 2300;
    public static final float S_REST_SPRING_THRESHOLD_DISPLACEMENT = 0.5f;
    public static final float S_REST_SPRING_THRESHOLD_VELOCITY = 10.0f;
    public static final int S_REST_THRESHOLD_DISPLACEMENT = 5;
    public static final int S_REST_THRESHOLD_VELOCITY = 25;
}
