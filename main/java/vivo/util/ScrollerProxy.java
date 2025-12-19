package vivo.util;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* loaded from: classes5.dex */
public class ScrollerProxy {
    public static final int SPRING_EFFECT_FLING = 2;
    public static final int SYSTEM_DEFAULT = 1;
    private int mEffect;
    private Object mScroller;

    public ScrollerProxy(int effect, Context context) {
        this.mEffect = 1;
        this.mEffect = effect;
        switch (this.mEffect) {
            case 1:
                this.mScroller = new Scroller(context);
                break;
            case 2:
                this.mScroller = new ReboundScroller(context);
                break;
        }
    }

    public ScrollerProxy(int effect, Context context, Interpolator interpolator) {
        this.mEffect = 1;
        this.mEffect = effect;
        switch (this.mEffect) {
            case 1:
                this.mScroller = new Scroller(context, interpolator);
                break;
            case 2:
                this.mScroller = new ReboundScroller(context, interpolator);
                break;
        }
    }

    public ScrollerProxy(int effect, Context context, double fling_friction, double speed, double cubic_friction, double cubic_tension, double bounce_friction, double bounce_tension) {
        this.mEffect = 1;
        this.mEffect = effect;
        switch (this.mEffect) {
            case 1:
                this.mScroller = new Scroller(context);
                break;
            case 2:
                this.mScroller = new ReboundScroller(context);
                break;
        }
    }

    void setInterpolator(Interpolator interpolator) {
        switch (this.mEffect) {
            case 2:
                ((ReboundScroller) this.mScroller).setInterpolator(interpolator);
                break;
        }
    }

    public final void setFriction(float friction) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).setFriction(friction);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).setFriction(friction);
                break;
        }
    }

    public final boolean isFinished() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).isFinished();
            case 2:
                return ((ReboundScroller) this.mScroller).isFinished();
            default:
                return false;
        }
    }

    public final void forceFinished(boolean finished) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).forceFinished(finished);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).forceFinished(finished);
                break;
        }
    }

    public final int getCurrX() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).getCurrX();
            case 2:
                return ((ReboundScroller) this.mScroller).getCurrX();
            default:
                return 0;
        }
    }

    public final int getCurrY() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).getCurrY();
            case 2:
                return ((ReboundScroller) this.mScroller).getCurrY();
            default:
                return 0;
        }
    }

    public float getCurrVelocity() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).getCurrVelocity();
            case 2:
                return ((ReboundScroller) this.mScroller).getCurrVelocity();
            default:
                return 0.0f;
        }
    }

    public final int getStartX() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).getStartX();
            case 2:
                return ((ReboundScroller) this.mScroller).getStartX();
            default:
                return 0;
        }
    }

    public final int getStartY() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).getStartY();
            case 2:
                return ((ReboundScroller) this.mScroller).getStartY();
            default:
                return 0;
        }
    }

    public final int getFinalX() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).getFinalX();
            case 2:
                return ((ReboundScroller) this.mScroller).getFinalX();
            default:
                return 0;
        }
    }

    public final int getFinalY() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).getFinalY();
            case 2:
                return ((ReboundScroller) this.mScroller).getFinalY();
            default:
                return 0;
        }
    }

    public final int getDuration() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).getDuration();
            case 2:
                return ((ReboundScroller) this.mScroller).getDuration();
            default:
                return 0;
        }
    }

    public void extendDuration(int extend) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).extendDuration(extend);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).extendDuration(extend);
                break;
        }
    }

    public void setFinalX(int newX) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).setFinalX(newX);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).setFinalX(newX);
                break;
        }
    }

    public void setFinalY(int newY) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).setFinalY(newY);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).setFinalY(newY);
                break;
        }
    }

    public boolean computeScrollOffset() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).computeScrollOffset();
            case 2:
                return ((ReboundScroller) this.mScroller).computeScrollOffset();
            default:
                return false;
        }
    }

    public void startScroll(int startX, int startY, int dx, int dy) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).startScroll(startX, startY, dx, dy);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).startScroll(startX, startY, dx, dy);
                break;
        }
    }

    public void startScroll(int startX, int startY, int dx, int dy, int duration) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).startScroll(startX, startY, dx, dy, duration);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).startScroll(startX, startY, dx, dy, duration);
                break;
        }
    }

    public boolean springBack(int startX, int startY, int minX, int maxX, int minY, int maxY) {
        switch (this.mEffect) {
            case 1:
                return false;
            case 2:
                return ((ReboundScroller) this.mScroller).springBack(startX, startY, minX, maxX, minY, maxY);
            default:
                return false;
        }
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
                break;
        }
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
                break;
            case 2:
                ((ReboundScroller) this.mScroller).fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
                break;
        }
    }

    public void notifyHorizontalEdgeReached(int startX, int finalX, int overX) {
        switch (this.mEffect) {
            case 2:
                ((ReboundScroller) this.mScroller).notifyHorizontalEdgeReached(startX, finalX, overX);
                break;
        }
    }

    public void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
        switch (this.mEffect) {
            case 2:
                ((ReboundScroller) this.mScroller).notifyVerticalEdgeReached(startY, finalY, overY);
                break;
        }
    }

    public boolean isOverScrolled() {
        switch (this.mEffect) {
            case 1:
                return false;
            case 2:
                return ((ReboundScroller) this.mScroller).isOverScrolled();
            default:
                return false;
        }
    }

    public void abortAnimation() {
        switch (this.mEffect) {
            case 1:
                ((Scroller) this.mScroller).abortAnimation();
                break;
            case 2:
                ((ReboundScroller) this.mScroller).abortAnimation();
                break;
        }
    }

    public int timePassed() {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).timePassed();
            case 2:
                return ((ReboundScroller) this.mScroller).timePassed();
            default:
                return 0;
        }
    }

    public boolean isScrollingInDirection(float xvel, float yvel) {
        switch (this.mEffect) {
            case 1:
                return ((Scroller) this.mScroller).isScrollingInDirection(xvel, yvel);
            case 2:
                return ((ReboundScroller) this.mScroller).isScrollingInDirection(xvel, yvel);
            default:
                return false;
        }
    }

    public int getSplineFlingDistanceY(int velocity) {
        switch (this.mEffect) {
            case 1:
                return 0;
            case 2:
                return ((ReboundScroller) this.mScroller).getSplineFlingDistanceY(velocity);
            default:
                return 0;
        }
    }

    public boolean springBackY(int startY, int minY, int maxY) {
        switch (this.mEffect) {
            case 1:
                return false;
            case 2:
                return ((ReboundScroller) this.mScroller).springBackY(startY, minY, maxY);
            default:
                return false;
        }
    }

    public boolean scrollingPositioningY(int startY, int endY, int velocityY, int minY, int maxY, int overY) {
        switch (this.mEffect) {
            case 1:
                return false;
            case 2:
                return ((ReboundScroller) this.mScroller).scrollingPositioningY(startY, endY, velocityY, minY, maxY, overY);
            default:
                return false;
        }
    }
}
