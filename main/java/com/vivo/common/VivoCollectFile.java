package com.vivo.common;

import android.content.Context;
import android.os.FileUtils;
import android.os.SystemProperties;
import android.telecom.Logging.Session;
import android.telephony.ModemStatusTracker;
import android.text.TextUtils;
import android.util.Xml;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes5.dex */
public class VivoCollectFile {
    private static final String CONFIG_FILE_EXT = "/data/bbkcore/event_id_info.xml";
    private static final boolean DBG = false;
    private static final String DIR = "/data/vlog";
    private static final String FILE_SUFFIX = ".txt";
    private static final int MAX_FILE_NUM = 1;
    private static final String NEW_LINE = "\r\n";
    private static final int RESERVED_SPACE = 104857600;
    private static final String ROOT_DIR = "/data";
    private static final String TAG = ToolUtils.makeTag("CollectFile");
    private static final DateFormat DF_DAY = new SimpleDateFormat("yyyy-MM-dd");
    private static final DateFormat DF_SECOND = new SimpleDateFormat("yyyy-MM-dd_HHmmss");
    private static final DateFormat DF_NORMAL = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static int sTotalDirSize = 26214400;
    private static int sMaxDirSize = 1048576;
    private static int sMaxFileSize = sMaxDirSize / 1;
    private static String CONFIG_FILE = "/data/data/com.bbk.iqoo.logsystem/shared_prefs/event_id_info.xml";

    @Deprecated
    public static void init(Context context) {
        CONFIG_FILE = context.getDataDir() + "/shared_prefs/event_id_info.xml";
    }

    public static int writeData(String eventId, String fileName, String eventInfo, boolean needRecordHead, String appVersion) {
        if (ToolUtils.isEmpty(eventId) || ToolUtils.isEmpty(fileName) || !fileName.startsWith(eventId + Session.SESSION_SEPARATION_CHAR_CHILD)) {
            return -1;
        }
        return doWrite(eventId, fileName, eventInfo, true, needRecordHead, appVersion);
    }

    public static int writeCmd(String eventId, String fileName, String[][] cmds, boolean needRecordHead, String appVersion) throws IOException {
        if (ToolUtils.isEmpty(eventId) || ToolUtils.isEmpty(fileName) || !fileName.startsWith(eventId + Session.SESSION_SEPARATION_CHAR_CHILD)) {
            return -1;
        }
        StringBuilder sb = new StringBuilder();
        InputStreamReader input = null;
        for (String[] cmd : cmds) {
            if (cmd[0].trim().length() > 0) {
                if (cmd[1] == null) {
                    cmd[1] = " ";
                }
                Process p = null;
                try {
                    try {
                        if ("logcat".equals(cmd[0].trim())) {
                            cmd[1] = "-v time -b events -b system -b main -t 500";
                        } else if ("top".equals(cmd[0].trim())) {
                            cmd[1] = "-m 10 -t -n 3";
                        }
                        p = Runtime.getRuntime().exec(cmd[0] + " " + cmd[1]);
                        try {
                            p.getOutputStream().close();
                        } catch (IOException e) {
                        }
                        try {
                            p.getErrorStream().close();
                        } catch (IOException e2) {
                        }
                        input = new InputStreamReader(p.getInputStream());
                        sb.append(NEW_LINE);
                        sb.append("cmd: ").append(cmd[0]).append(" ").append(cmd[1]).append(NEW_LINE);
                        char[] buf = new char[8192];
                        while (true) {
                            int num = input.read(buf);
                            if (num > 0) {
                                sb.append(buf, 0, num);
                            } else {
                                try {
                                    break;
                                } catch (InterruptedException e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                        p.waitFor();
                        try {
                            input.close();
                        } catch (IOException e4) {
                        }
                    } catch (IOException e5) {
                        if (input != null) {
                            try {
                                input.close();
                            } catch (IOException e6) {
                            }
                        }
                        if (0 != 0) {
                        }
                    }
                    if (p != null) {
                        p.destroy();
                    }
                } finally {
                }
            }
        }
        return writeData(eventId, fileName, sb.toString(), needRecordHead, appVersion);
    }

    @Deprecated
    public static int write(String eventId, String eventInfo) {
        return write(eventId, null, eventInfo, false);
    }

    @Deprecated
    public static int write(String eventId, String fileName, String eventInfo, boolean isAppend) {
        if (eventId == null || "".equals(eventId) || eventInfo == null || "".equals(eventInfo)) {
            return -1;
        }
        return doWrite(eventId, fileName, eventInfo, isAppend, false, null);
    }

    private static synchronized int doWrite(String eventId, String fileName, String eventInfo, boolean isAppend, boolean needRecordHead, String appVersion) {
        String s;
        if (checkDir(eventId) < 0) {
            return -1;
        }
        boolean needSuffix = true;
        File file = new File(DIR, eventId);
        String outFile = file.getAbsolutePath() + File.separator;
        if (fileName != null && fileName.length() > 0) {
            if (isAppend && (s = chooseFile(outFile + fileName)) != null) {
                File file2 = new File(outFile + s);
                if (file2.length() + eventInfo.length() > sMaxFileSize) {
                    outFile = outFile + fileName + Session.SESSION_SEPARATION_CHAR_CHILD;
                } else {
                    outFile = outFile + s;
                    needSuffix = false;
                }
            } else {
                outFile = outFile + fileName + Session.SESSION_SEPARATION_CHAR_CHILD;
            }
        }
        if (needSuffix) {
            outFile = (outFile + DF_SECOND.format(new Date())) + FILE_SUFFIX;
        }
        int len = eventInfo.length();
        String data = eventInfo;
        if (len > sMaxFileSize) {
            len = sMaxFileSize;
            data = eventInfo.substring(0, sMaxFileSize);
        }
        FileWriter writer = null;
        try {
            writer = new FileWriter(outFile, true);
            StringBuilder sb = new StringBuilder();
            if (needRecordHead) {
                sb.append(createRecordHead(appVersion));
            }
            writer.write(sb.toString());
            writer.write(data);
            writer.write(NEW_LINE);
            writer.flush();
            try {
                writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            FileUtils.setPermissions(outFile, 511, -1, -1);
            return len;
        } catch (IOException e2) {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    private static int checkDir(String eventId) throws NumberFormatException {
        int n = -1;
        try {
            n = Integer.parseInt(parseXml("file_size"));
        } catch (NumberFormatException e) {
        }
        if (n > 0) {
            sMaxDirSize = n << 20;
            sMaxFileSize = sMaxDirSize / 1;
        }
        int n2 = -1;
        try {
            n2 = Integer.parseInt(parseXml("dir_size"));
        } catch (NumberFormatException e2) {
        }
        if (n2 > 0) {
            sTotalDirSize = n2 << 20;
        }
        if (new File(ROOT_DIR).getFreeSpace() <= 104857600) {
            return -1;
        }
        File file = new File(DIR);
        if (!file.exists() && !file.mkdir()) {
            return -1;
        }
        if (file.isFile()) {
            file.delete();
            if (!file.mkdir()) {
                return -1;
            }
        }
        deleteOldDir(new File(DIR));
        File file2 = new File(DIR, eventId);
        if (!file2.exists()) {
            if (!file2.mkdir()) {
                return -1;
            }
            FileUtils.setPermissions(file2, 511, -1, -1);
            return 0;
        }
        deleteOldFile(file2, sMaxDirSize);
        return 0;
    }

    private static void deleteOldDir(File file) {
        File[] files = file.listFiles();
        if (files == null) {
            return;
        }
        long size = 0;
        long modifyTime = Long.MAX_VALUE;
        File oldFile = null;
        for (File f : files) {
            if (!f.isDirectory()) {
                f.delete();
            } else {
                if (f.lastModified() < modifyTime) {
                    oldFile = f;
                    modifyTime = f.lastModified();
                }
                File[] tmpFiles = f.listFiles();
                if (tmpFiles == null) {
                    return;
                }
                for (File t : tmpFiles) {
                    if (t.isFile()) {
                        size += t.length();
                    } else {
                        f.delete();
                    }
                }
            }
        }
        if (size >= sTotalDirSize && oldFile != null) {
            File[] files2 = oldFile.listFiles();
            if (files2 != null) {
                for (File file2 : files2) {
                    file2.delete();
                }
            }
            oldFile.delete();
        }
    }

    private static void deleteOldFile(File file, long MaxSize) {
        File[] files = file.listFiles();
        if (files == null) {
            return;
        }
        long size = 0;
        for (File f : files) {
            if (f.isFile()) {
                size += f.length();
            } else {
                f.delete();
            }
        }
        if (size >= MaxSize) {
            File oldFile = null;
            long modifyTime = Long.MAX_VALUE;
            for (File f2 : files) {
                if (f2.lastModified() < modifyTime) {
                    oldFile = f2;
                    modifyTime = f2.lastModified();
                }
            }
            if (oldFile != null) {
                oldFile.delete();
            }
        }
    }

    private static String chooseFile(String outFile) {
        boolean z;
        int index = outFile.lastIndexOf(File.separatorChar);
        boolean z2 = false;
        String dir = outFile.substring(0, index);
        File file = new File(dir);
        File[] files = file.listFiles();
        File targetFile = null;
        long time = 0;
        String name = outFile.substring(index + 1);
        if (files != null) {
            int length = files.length;
            int i = 0;
            while (i < length) {
                File f = files[i];
                String temp = f.getName();
                if (temp.startsWith(name)) {
                    String temp2 = temp.substring(temp.lastIndexOf(File.separatorChar) + 1, temp.lastIndexOf(Session.SESSION_SEPARATION_CHAR_CHILD));
                    z = false;
                    if (name.compareTo(temp2.substring(0, temp2.lastIndexOf(Session.SESSION_SEPARATION_CHAR_CHILD))) == 0 && f.lastModified() > time) {
                        time = f.lastModified();
                        targetFile = f;
                    }
                } else {
                    z = z2;
                }
                i++;
                z2 = z;
            }
        }
        if (targetFile != null) {
            if (targetFile.getName().compareTo(outFile.substring(index + 1) + Session.SESSION_SEPARATION_CHAR_CHILD + DF_DAY.format(new Date())) < 0) {
                targetFile = null;
            }
        }
        if (targetFile != null) {
            return targetFile.getName();
        }
        return null;
    }

    public static boolean needCollection(String id) {
        if (ModemStatusTracker.MODEM_RESET_ENABLE.equals(parseXml(id))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static String parseXml(String key) throws XmlPullParserException, IOException {
        String path = CONFIG_FILE_EXT;
        String ret = "";
        if (key == null || "".equals(key)) {
            return "";
        }
        boolean isFound = false;
        XmlPullParser parser = Xml.newPullParser();
        FileReader reader = null;
        try {
            try {
                File file = new File(CONFIG_FILE_EXT);
                if (!file.exists()) {
                    path = CONFIG_FILE;
                }
                reader = new FileReader(path);
                parser.setInput(reader);
                for (int eventType = parser.getEventType(); eventType != 1 && !isFound; eventType = parser.next()) {
                    switch (eventType) {
                        case 0:
                        case 1:
                        default:
                        case 2:
                            String name = parser.getName();
                            if (name.equalsIgnoreCase("string")) {
                                String id = parser.getAttributeValue(null, "name");
                                if (key.equals(id)) {
                                    ret = parser.nextText();
                                    isFound = true;
                                }
                            }
                    }
                }
                reader.close();
            } catch (Exception e) {
                if (reader != null) {
                    reader.close();
                }
            } catch (Throwable th) {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return ret;
    }

    private static String createRecordHead(String appVersion) {
        StringBuilder sb = new StringBuilder();
        sb.append(NEW_LINE).append(DF_NORMAL.format(new Date())).append(NEW_LINE).append(SystemProperties.get("ro.vivo.product.version", "unknown")).append(NEW_LINE);
        if (!TextUtils.isEmpty(appVersion)) {
            sb.append("versionName = ").append(appVersion).append(NEW_LINE);
        }
        return sb.toString();
    }
}
