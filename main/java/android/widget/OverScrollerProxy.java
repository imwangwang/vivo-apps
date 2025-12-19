package android.widget;

import android.content.Context;
import android.view.animation.Interpolator;

@Deprecated
/* loaded from: classes4.dex */
public class OverScrollerProxy {
    public static final int SPRING_EFFECT = 2;
    public static final int SPRING_EFFECT_EX = 3;
    public static final int SPRING_EFFECT_FLING = 4;
    public static final int SYSTEM_DEFAULT = 1;
    private int mEffect;
    private Object mScroller;

    public OverScrollerProxy(int effect, Context context) {
        this.mEffect = 1;
        this.mEffect = effect;
        switch (this.mEffect) {
            case 1:
                this.mScroller = new OverScroller(context);
                break;
            case 2:
                this.mScroller = new VivoOverScroller(context);
                break;
            case 3:
                this.mScroller = new SpringOverScroller(context);
                break;
            case 4:
                this.mScroller = new FlingOverScroller(context);
                break;
        }
    }

    public OverScrollerProxy(int effect, Context context, double fling_friction, double speed, double cubic_friction, double cubic_tension, double bounce_friction, double bounce_tension) {
        this.mEffect = 1;
        this.mEffect = effect;
        switch (this.mEffect) {
            case 1:
                this.mScroller = new OverScroller(context);
                break;
            case 2:
                this.mScroller = new VivoOverScroller(context);
                break;
            case 3:
                this.mScroller = new SpringOverScroller(context, fling_friction, speed, cubic_friction, cubic_tension, bounce_friction, bounce_tension);
                break;
            case 4:
                this.mScroller = new FlingOverScroller(context);
                break;
        }
    }

    void setInterpolator(Interpolator interpolator) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).setInterpolator(interpolator);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).setInterpolator(interpolator);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).setInterpolator(interpolator);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).setInterpolator(interpolator);
                break;
        }
    }

    public final void setFriction(float friction) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).setFriction(friction);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).setFriction(friction);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).setFriction(friction);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).setFriction(friction);
                break;
        }
    }

    public final boolean isFinished() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).isFinished();
            case 2:
                return ((VivoOverScroller) this.mScroller).isFinished();
            case 3:
                return ((SpringOverScroller) this.mScroller).isFinished();
            case 4:
                return ((FlingOverScroller) this.mScroller).isFinished();
            default:
                return false;
        }
    }

    public final void forceFinished(boolean finished) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).forceFinished(finished);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).forceFinished(finished);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).forceFinished(finished);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).forceFinished(finished);
                break;
        }
    }

    public final int getCurrX() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).getCurrX();
            case 2:
                return ((VivoOverScroller) this.mScroller).getCurrX();
            case 3:
                return ((SpringOverScroller) this.mScroller).getCurrX();
            case 4:
                return ((FlingOverScroller) this.mScroller).getCurrX();
            default:
                return 0;
        }
    }

    public final int getCurrY() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).getCurrY();
            case 2:
                return ((VivoOverScroller) this.mScroller).getCurrY();
            case 3:
                return ((SpringOverScroller) this.mScroller).getCurrY();
            case 4:
                return ((FlingOverScroller) this.mScroller).getCurrY();
            default:
                return 0;
        }
    }

    public float getCurrVelocity() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).getCurrVelocity();
            case 2:
                return ((VivoOverScroller) this.mScroller).getCurrVelocity();
            case 3:
                return ((SpringOverScroller) this.mScroller).getCurrVelocity();
            case 4:
                return ((FlingOverScroller) this.mScroller).getCurrVelocity();
            default:
                return 0.0f;
        }
    }

    public final int getStartX() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).getStartX();
            case 2:
                return ((VivoOverScroller) this.mScroller).getStartX();
            case 3:
                return ((SpringOverScroller) this.mScroller).getStartX();
            case 4:
                return ((FlingOverScroller) this.mScroller).getStartX();
            default:
                return 0;
        }
    }

    public final int getStartY() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).getStartY();
            case 2:
                return ((VivoOverScroller) this.mScroller).getStartY();
            case 3:
                return ((SpringOverScroller) this.mScroller).getStartY();
            case 4:
                return ((FlingOverScroller) this.mScroller).getStartY();
            default:
                return 0;
        }
    }

    public final int getFinalX() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).getFinalX();
            case 2:
                return ((VivoOverScroller) this.mScroller).getFinalX();
            case 3:
                return ((SpringOverScroller) this.mScroller).getFinalX();
            case 4:
                return ((FlingOverScroller) this.mScroller).getFinalX();
            default:
                return 0;
        }
    }

    public final int getFinalY() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).getFinalY();
            case 2:
                return ((VivoOverScroller) this.mScroller).getFinalY();
            case 3:
                return ((SpringOverScroller) this.mScroller).getFinalY();
            case 4:
                return ((FlingOverScroller) this.mScroller).getFinalY();
            default:
                return 0;
        }
    }

    public final int getDuration() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).getDuration();
            case 2:
                return ((VivoOverScroller) this.mScroller).getDuration();
            case 3:
                return ((SpringOverScroller) this.mScroller).getDuration();
            case 4:
                return ((FlingOverScroller) this.mScroller).getDuration();
            default:
                return 0;
        }
    }

    public void extendDuration(int extend) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).extendDuration(extend);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).extendDuration(extend);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).extendDuration(extend);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).extendDuration(extend);
                break;
        }
    }

    public void setFinalX(int newX) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).setFinalX(newX);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).setFinalX(newX);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).setFinalX(newX);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).setFinalX(newX);
                break;
        }
    }

    public void setFinalY(int newY) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).setFinalY(newY);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).setFinalY(newY);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).setFinalY(newY);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).setFinalY(newY);
                break;
        }
    }

    public boolean computeScrollOffset() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).computeScrollOffset();
            case 2:
                return ((VivoOverScroller) this.mScroller).computeScrollOffset();
            case 3:
                return ((SpringOverScroller) this.mScroller).computeScrollOffset();
            case 4:
                return ((FlingOverScroller) this.mScroller).computeScrollOffset();
            default:
                return false;
        }
    }

    public void startScroll(int startX, int startY, int dx, int dy) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).startScroll(startX, startY, dx, dy);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).startScroll(startX, startY, dx, dy);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).startScroll(startX, startY, dx, dy);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).startScroll(startX, startY, dx, dy);
                break;
        }
    }

    public void startScroll(int startX, int startY, int dx, int dy, int duration) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).startScroll(startX, startY, dx, dy, duration);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).startScroll(startX, startY, dx, dy, duration);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).startScroll(startX, startY, dx, dy, duration);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).startScroll(startX, startY, dx, dy, duration);
                break;
        }
    }

    public boolean springBack(int startX, int startY, int minX, int maxX, int minY, int maxY) {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).springBack(startX, startY, minX, maxX, minY, maxY);
            case 2:
                return ((VivoOverScroller) this.mScroller).springBack(startX, startY, minX, maxX, minY, maxY);
            case 3:
                return ((SpringOverScroller) this.mScroller).springBack(startX, startY, minX, maxX, minY, maxY);
            case 4:
                return ((FlingOverScroller) this.mScroller).springBack(startX, startY, minX, maxX, minY, maxY);
            default:
                return false;
        }
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
                break;
        }
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
                break;
        }
    }

    public void notifyHorizontalEdgeReached(int startX, int finalX, int overX) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).notifyHorizontalEdgeReached(startX, finalX, overX);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).notifyHorizontalEdgeReached(startX, finalX, overX);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).notifyHorizontalEdgeReached(startX, finalX, overX);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).notifyHorizontalEdgeReached(startX, finalX, overX);
                break;
        }
    }

    public void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).notifyVerticalEdgeReached(startY, finalY, overY);
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).notifyVerticalEdgeReached(startY, finalY, overY);
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).notifyVerticalEdgeReached(startY, finalY, overY);
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).notifyVerticalEdgeReached(startY, finalY, overY);
                break;
        }
    }

    public boolean isOverScrolled() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).isOverScrolled();
            case 2:
                return ((VivoOverScroller) this.mScroller).isOverScrolled();
            case 3:
                return ((SpringOverScroller) this.mScroller).isOverScrolled();
            case 4:
                return ((FlingOverScroller) this.mScroller).isOverScrolled();
            default:
                return false;
        }
    }

    public void abortAnimation() {
        switch (this.mEffect) {
            case 1:
                ((OverScroller) this.mScroller).abortAnimation();
                break;
            case 2:
                ((VivoOverScroller) this.mScroller).abortAnimation();
                break;
            case 3:
                ((SpringOverScroller) this.mScroller).abortAnimation();
                break;
            case 4:
                ((FlingOverScroller) this.mScroller).abortAnimation();
                break;
        }
    }

    public int timePassed() {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).timePassed();
            case 2:
                return ((VivoOverScroller) this.mScroller).timePassed();
            case 3:
                return ((SpringOverScroller) this.mScroller).timePassed();
            case 4:
                return ((FlingOverScroller) this.mScroller).timePassed();
            default:
                return 0;
        }
    }

    public boolean isScrollingInDirection(float xvel, float yvel) {
        switch (this.mEffect) {
            case 1:
                return ((OverScroller) this.mScroller).isScrollingInDirection(xvel, yvel);
            case 2:
                return ((VivoOverScroller) this.mScroller).isScrollingInDirection(xvel, yvel);
            case 3:
                return ((SpringOverScroller) this.mScroller).isScrollingInDirection(xvel, yvel);
            case 4:
                return ((FlingOverScroller) this.mScroller).isScrollingInDirection(xvel, yvel);
            default:
                return false;
        }
    }
}
