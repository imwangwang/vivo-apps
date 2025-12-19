package com.android.server;

import java.io.File;
import java.util.List;

/* loaded from: classes5.dex */
public interface IVivoSystemConfig {
    List<File> loadDataUsageWhiteListConfigFile();

    boolean loadNeedRemoveESIMConfig();

    List<File> loadVgcAppOpsConfigFile();

    List<File> loadVgcPrivPermConfigFile();
}
