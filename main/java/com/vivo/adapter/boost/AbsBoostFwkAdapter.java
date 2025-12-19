package com.vivo.adapter.boost;

import android.app.Activity;
import android.content.Context;
import android.graphics.BLASTBufferQueue;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.ThreadedRenderer;

/* loaded from: classes5.dex */
public abstract class AbsBoostFwkAdapter {
    public abstract boolean canInitRenderThreadId();

    public abstract long getFrameTimeResult();

    public abstract boolean isFling();

    public abstract boolean isFrameScenarioNull();

    public abstract boolean isListenFrameHint();

    public abstract boolean isPreAnim();

    public abstract boolean isPreAnimEnable();

    public abstract boolean isSFPEnable();

    public abstract boolean isScrollSFPEnable();

    public abstract boolean isScrollScenarioNull();

    public void initFrameScenario() {
    }

    public void setTraversalCallbackCount(int count) {
    }

    public void setRenderThreadId() {
    }

    public void frameScenarioCallBySbe(int action) {
    }

    public void frameScenarioCallBySbe(String pacakgeName) {
    }

    public void frameScenarioCallBySbe(int action, String pacakgeName) {
    }

    public void frameScenarioCallBySbe(int action, int boostStatus) {
    }

    public void frameScenarioCallBySbe(int action, int boostStatus, long frameId) {
    }

    public void frameScenarioCallBySbe(int action, int boostStatus, int frameStep) {
    }

    public void frameScenarioInitRenderthread(ThreadedRenderer render, BLASTBufferQueue blastBufferQueue) {
    }

    public void frameScenarioCallBySbe(int action, int boostStatus, long vsyncWakeupTimeNanos, long vsyncDeadlineNanos, long frameId) {
    }

    public void frameScenarioCallBySbe(int action, Choreographer choreographer, Choreographer.FrameData frameData, long origFrameTimeNano, int boostStatus, long frameId) {
    }

    public void initScrollScenario() {
    }

    public void initScrollScenario(int scenario, int action, int boostStatus, Context context) {
    }

    public void initScrollScenario(int scenario, int action, Context context, Object object) {
    }

    public void scrollScenarioSetDuration(int duration) {
    }

    public void scrollScenariosetBoostStatus(int boostStatus) {
    }

    public void scrollScenarioCallBySbe(int boostStatus, int scenarioAction) {
    }

    public void scrollScenarioCallBySbe(int boostStatus, MotionEvent event) {
    }

    public void scrollScenarioCallBySbe(int action, int boostStatus, Context context) {
    }

    public void scrollScenarioCallBySbe(int action, int boostStatus, MotionEvent event, Context context) {
    }

    public void launchScenarioCallBySbe(int scenario, int action, Activity activty) {
    }
}
