package com.unisoc.os;

import android.os.Process;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes5.dex */
public class UFwProcess {
    public static final int PROCESS_GROUP_NO_STATIC = 10;
    public static final int PROC_BOOST_TYPE_REQUEST = 4;
    public static final int PROC_BOOST_TYPE_SYSTEM = 2;
    public static final int PROC_BOOST_TYPE_TOP = 1;
    public static final int PROC_IO_FEATURE_KEEP_BOOST = 2;
    public static final int PROC_IO_FEATURE_NO_TOP_BOOST = 1;
    public static final int PROC_TYPE_DISALLOW_VIP_SCHED = 5;
    private static final String TAG = "UFwProcess";
    public static final int THREAD_GROUP_MAX = 10;
    public static final int THREAD_GROUP_TOP_APP_HIGH_PERF = 8;
    public static final int THREAD_GROUP_VIP_APP = 9;
    public static final String THREAD_VIP_SCHED_TYPE_ANIMATOR = "animator";
    public static final String THREAD_VIP_SCHED_TYPE_AUDIO = "audio";
    public static final String THREAD_VIP_SCHED_TYPE_CAMERA = "camera";
    public static final String THREAD_VIP_SCHED_TYPE_MISC = "misc";
    public static final String THREAD_VIP_SCHED_TYPE_UI = "ui";

    public static int findThreadIdByName(int pid, String threadName, boolean supressLogs) throws IOException {
        BufferedReader reader;
        String comm;
        File procTaskDir = new File("/proc/" + pid + "/task");
        File[] procTaskFiles = procTaskDir.listFiles();
        if (procTaskFiles != null) {
            for (File thread : procTaskFiles) {
                try {
                    reader = new BufferedReader(new FileReader(thread.getAbsolutePath() + "/comm"));
                    try {
                        comm = reader.readLine();
                    } finally {
                    }
                } catch (Exception e) {
                    if (!supressLogs) {
                        Log.w(TAG, "Find " + threadName + " for process:" + pid, e);
                    }
                }
                if (threadName.equals(comm)) {
                    int i = Integer.parseInt(thread.getName());
                    reader.close();
                    return i;
                }
                reader.close();
            }
        }
        return 0;
    }

    public static boolean setThreadPriorityResetOnFork(int tid, int policy, int priority, boolean supressLogs) {
        try {
            Process.setThreadScheduler(tid, 1073741824 | policy, priority);
            return true;
        } catch (Exception e) {
            if (!supressLogs) {
                Log.w(TAG, "Set thread SCHED_RESET_ON_FORK priority:" + priority + " for " + tid + " failed.", e);
                return false;
            }
            return false;
        }
    }
}
