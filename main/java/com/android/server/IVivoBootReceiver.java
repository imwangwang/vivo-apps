package com.android.server;

import java.io.File;

/* loaded from: classes5.dex */
public interface IVivoBootReceiver {
    void addErrorToDropBoxByEXP(String str, StringBuilder sb);

    void addErrorToDropBoxByLogcat(String str, StringBuilder sb, int i);

    void addFdLeaklogToDropbox(File file, File file2, StringBuilder sb);

    void appendDropBoxSystemHeaders(StringBuilder sb);
}
