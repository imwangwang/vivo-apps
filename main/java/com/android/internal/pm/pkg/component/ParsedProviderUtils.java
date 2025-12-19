package com.android.internal.pm.pkg.component;

import android.content.pm.PathPermission;
import android.content.pm.parsing.result.ParseInput;
import android.content.pm.parsing.result.ParseResult;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.multiuser.Flags;
import android.os.PatternMatcher;
import android.util.Slog;
import com.android.internal.R;
import com.android.internal.pm.pkg.parsing.ParsingPackage;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes5.dex */
public class ParsedProviderUtils {
    private static final String TAG = "PackageParsing";

    public static ParseResult<ParsedProvider> parseProvider(String[] separateProcesses, ParsingPackage pkg, Resources res, XmlResourceParser parser, int flags, boolean useRoundIcon, String defaultSplitName, ParseInput input) throws XmlPullParserException, IOException {
        TypedArray sa;
        int targetSdkVersion = pkg.getTargetSdkVersion();
        String packageName = pkg.getPackageName();
        ParsedProviderImpl provider = new ParsedProviderImpl();
        String tag = parser.getName();
        TypedArray sa2 = res.obtainAttributes(parser, R.styleable.AndroidManifestProvider);
        try {
            ParseResult<ParsedProviderImpl> result = ParsedMainComponentUtils.parseMainComponent(provider, tag, separateProcesses, pkg, sa2, flags, useRoundIcon, defaultSplitName, input, 17, 14, 18, 6, 1, 0, 15, 2, 8, 19, 21, 23);
            if (result.isError()) {
                try {
                    ParseResult<ParsedProvider> parseResultError = input.error(result);
                    sa2.recycle();
                    return parseResultError;
                } catch (Throwable th) {
                    th = th;
                    sa = sa2;
                }
            } else {
                sa = sa2;
                try {
                    String authority = sa.getNonConfigurationString(10, 0);
                    try {
                        try {
                            provider.setSyncable(sa.getBoolean(11, false)).setExported(sa.getBoolean(7, targetSdkVersion < 17));
                            String permission = sa.getNonConfigurationString(3, 0);
                            String readPermission = sa.getNonConfigurationString(4, 0);
                            if (readPermission == null) {
                                readPermission = permission;
                            }
                            if (readPermission == null) {
                                try {
                                    provider.setReadPermission(pkg.getPermission());
                                } catch (Throwable th2) {
                                    th = th2;
                                    sa.recycle();
                                    throw th;
                                }
                            } else {
                                provider.setReadPermission(readPermission);
                            }
                            String writePermission = sa.getNonConfigurationString(5, 0);
                            if (writePermission == null) {
                                writePermission = permission;
                            }
                            if (writePermission == null) {
                                provider.setWritePermission(pkg.getPermission());
                            } else {
                                provider.setWritePermission(writePermission);
                            }
                            provider.setGrantUriPermissions(sa.getBoolean(13, false)).setForceUriPermissions(sa.getBoolean(22, false)).setMultiProcess(sa.getBoolean(9, false)).setInitOrder(sa.getInt(12, 0)).setFlags(provider.getFlags() | ComponentParseUtils.flag(1073741824, 16, sa));
                            if (Flags.enableSystemUserOnlyForServicesAndProviders()) {
                                provider.setFlags(provider.getFlags() | ComponentParseUtils.flag(536870912, 24, sa));
                            }
                            boolean visibleToEphemeral = sa.getBoolean(20, false);
                            if (visibleToEphemeral) {
                                provider.setFlags(provider.getFlags() | 1048576);
                                try {
                                    pkg.setVisibleToInstantApps(true);
                                } catch (Throwable th3) {
                                    th = th3;
                                    sa.recycle();
                                    throw th;
                                }
                            }
                            sa.recycle();
                            if (pkg.isSaveStateDisallowed() && Objects.equals(provider.getProcessName(), packageName)) {
                                return input.error("Heavy-weight applications can not have providers in main process");
                            }
                            if (authority == null) {
                                return input.error("<provider> does not include authorities attribute");
                            }
                            if (authority.length() <= 0) {
                                return input.error("<provider> has empty authorities attribute");
                            }
                            provider.setAuthority(authority);
                            return parseProviderTags(pkg, tag, res, parser, visibleToEphemeral, provider, input);
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            sa = sa2;
        }
        sa.recycle();
        throw th;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010d, code lost:
    
        return r24.success(r23);
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.content.pm.parsing.result.ParseResult<com.android.internal.pm.pkg.component.ParsedProvider> parseProviderTags(com.android.internal.pm.pkg.parsing.ParsingPackage r18, java.lang.String r19, android.content.res.Resources r20, android.content.res.XmlResourceParser r21, boolean r22, com.android.internal.pm.pkg.component.ParsedProviderImpl r23, android.content.pm.parsing.result.ParseInput r24) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.pm.pkg.component.ParsedProviderUtils.parseProviderTags(com.android.internal.pm.pkg.parsing.ParsingPackage, java.lang.String, android.content.res.Resources, android.content.res.XmlResourceParser, boolean, com.android.internal.pm.pkg.component.ParsedProviderImpl, android.content.pm.parsing.result.ParseInput):android.content.pm.parsing.result.ParseResult");
    }

    private static ParseResult<ParsedProvider> parseGrantUriPermission(ParsedProviderImpl provider, ParsingPackage pkg, Resources resources, XmlResourceParser parser, ParseInput input) {
        TypedArray sa = resources.obtainAttributes(parser, R.styleable.AndroidManifestGrantUriPermission);
        try {
            String name = parser.getName();
            PatternMatcher pa = null;
            String str = sa.getNonConfigurationString(4, 0);
            if (str != null) {
                pa = new PatternMatcher(str, 3);
            } else {
                String str2 = sa.getNonConfigurationString(2, 0);
                if (str2 != null) {
                    pa = new PatternMatcher(str2, 2);
                } else {
                    String str3 = sa.getNonConfigurationString(1, 0);
                    if (str3 != null) {
                        pa = new PatternMatcher(str3, 1);
                    } else {
                        String str4 = sa.getNonConfigurationString(3, 0);
                        if (str4 != null) {
                            pa = new PatternMatcher(str4, 4);
                        } else {
                            String str5 = sa.getNonConfigurationString(0, 0);
                            if (str5 != null) {
                                pa = new PatternMatcher(str5, 0);
                            }
                        }
                    }
                }
            }
            if (pa != null) {
                provider.addUriPermissionPattern(pa);
                provider.setGrantUriPermissions(true);
            } else {
                Slog.w("PackageParsing", "Unknown element under <path-permission>: " + name + " at " + pkg.getBaseApkPath() + " " + parser.getPositionDescription());
            }
            return input.success(provider);
        } finally {
            sa.recycle();
        }
    }

    private static ParseResult<ParsedProvider> parsePathPermission(ParsedProviderImpl provider, ParsingPackage pkg, Resources resources, XmlResourceParser parser, ParseInput input) {
        PathPermission pa;
        TypedArray sa = resources.obtainAttributes(parser, R.styleable.AndroidManifestPathPermission);
        try {
            String name = parser.getName();
            String permission = sa.getNonConfigurationString(0, 0);
            String readPermission = sa.getNonConfigurationString(1, 0);
            if (readPermission == null) {
                readPermission = permission;
            }
            String writePermission = sa.getNonConfigurationString(2, 0);
            if (writePermission == null) {
                writePermission = permission;
            }
            boolean havePerm = false;
            if (readPermission != null) {
                readPermission = readPermission.intern();
                havePerm = true;
            }
            if (writePermission != null) {
                writePermission = writePermission.intern();
                havePerm = true;
            }
            if (havePerm) {
                String path = sa.getNonConfigurationString(7, 0);
                if (path == null) {
                    String path2 = sa.getNonConfigurationString(5, 0);
                    if (path2 == null) {
                        String path3 = sa.getNonConfigurationString(4, 0);
                        if (path3 == null) {
                            String path4 = sa.getNonConfigurationString(6, 0);
                            if (path4 == null) {
                                String path5 = sa.getNonConfigurationString(3, 0);
                                if (path5 == null) {
                                    pa = null;
                                } else {
                                    PathPermission pa2 = new PathPermission(path5, 0, readPermission, writePermission);
                                    pa = pa2;
                                }
                            } else {
                                pa = new PathPermission(path4, 4, readPermission, writePermission);
                            }
                        } else {
                            pa = new PathPermission(path3, 1, readPermission, writePermission);
                        }
                    } else {
                        pa = new PathPermission(path2, 2, readPermission, writePermission);
                    }
                } else {
                    pa = new PathPermission(path, 3, readPermission, writePermission);
                }
                if (pa != null) {
                    provider.addPathPermission(pa);
                } else {
                    Slog.w("PackageParsing", "No path, pathPrefix, or pathPattern for <path-permission>: " + name + " at " + pkg.getBaseApkPath() + " " + parser.getPositionDescription());
                }
                return input.success(provider);
            }
            Slog.w("PackageParsing", "No readPermission or writePermission for <path-permission>: " + name + " at " + pkg.getBaseApkPath() + " " + parser.getPositionDescription());
            return input.success(provider);
        } finally {
            sa.recycle();
        }
    }
}
