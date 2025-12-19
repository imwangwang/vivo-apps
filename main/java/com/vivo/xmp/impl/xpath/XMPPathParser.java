package com.vivo.xmp.impl.xpath;

import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPMetaFactory;
import com.vivo.xmp.impl.Utils;
import com.vivo.xmp.properties.XMPAliasInfo;

/* loaded from: classes5.dex */
public final class XMPPathParser {
    public static XMPPath expandXPath(String str, String str2) throws XMPException {
        XMPPathSegment xMPPathSegment;
        char c;
        int i = 4;
        if (str == null || str2 == null) {
            throw new XMPException("Parameter must not be null", 4);
        }
        XMPPath xMPPath = new XMPPath();
        PathPosition pathPosition = new PathPosition();
        pathPosition.path = str2;
        while (pathPosition.vcint < pathPosition.path.length() && "/[*".indexOf(pathPosition.path.charAt(pathPosition.vcint)) < 0) {
            pathPosition.vcint++;
        }
        int i2 = pathPosition.vcint;
        int i3 = pathPosition.vcfor;
        if (i2 == i3) {
            throw new XMPException("Empty initial XMPPath step", 102);
        }
        String strVcdo = vcdo(str, pathPosition.path.substring(i3, i2));
        XMPAliasInfo xMPAliasInfoFindAlias = XMPMetaFactory.getSchemaRegistry().findAlias(strVcdo);
        int i4 = 3;
        if (xMPAliasInfoFindAlias == null) {
            xMPPath.add(new XMPPathSegment(str, Integer.MIN_VALUE));
            xMPPath.add(new XMPPathSegment(strVcdo, 1));
        } else {
            xMPPath.add(new XMPPathSegment(xMPAliasInfoFindAlias.getNamespace(), Integer.MIN_VALUE));
            XMPPathSegment xMPPathSegment2 = new XMPPathSegment(vcdo(xMPAliasInfoFindAlias.getNamespace(), xMPAliasInfoFindAlias.getPropName()), 1);
            xMPPathSegment2.setAlias(true);
            xMPPathSegment2.setAliasForm(xMPAliasInfoFindAlias.getAliasForm().getOptions());
            xMPPath.add(xMPPathSegment2);
            if (xMPAliasInfoFindAlias.getAliasForm().isArrayAltText()) {
                XMPPathSegment xMPPathSegment3 = new XMPPathSegment("[?xml:lang='x-default']", 5);
                xMPPathSegment3.setAlias(true);
                xMPPathSegment3.setAliasForm(xMPAliasInfoFindAlias.getAliasForm().getOptions());
                xMPPath.add(xMPPathSegment3);
            } else if (xMPAliasInfoFindAlias.getAliasForm().isArray()) {
                XMPPathSegment xMPPathSegment4 = new XMPPathSegment("[1]", 3);
                xMPPathSegment4.setAlias(true);
                xMPPathSegment4.setAliasForm(xMPAliasInfoFindAlias.getAliasForm().getOptions());
                xMPPath.add(xMPPathSegment4);
            }
        }
        while (pathPosition.vcint < str2.length()) {
            int i5 = pathPosition.vcint;
            pathPosition.vcfor = i5;
            if (str2.charAt(i5) == '/') {
                int i6 = pathPosition.vcfor + 1;
                pathPosition.vcfor = i6;
                if (i6 >= str2.length()) {
                    throw new XMPException("Empty XMPPath segment", 102);
                }
            }
            if (str2.charAt(pathPosition.vcfor) == '*') {
                int i7 = pathPosition.vcfor + 1;
                pathPosition.vcfor = i7;
                if (i7 >= str2.length() || str2.charAt(pathPosition.vcfor) != '[') {
                    throw new XMPException("Missing '[' after '*'", 102);
                }
            }
            int i8 = pathPosition.vcfor;
            pathPosition.vcint = i8;
            if (str2.charAt(i8) != '[') {
                pathPosition.vcdo = pathPosition.vcfor;
                while (pathPosition.vcint < pathPosition.path.length() && "/[*".indexOf(pathPosition.path.charAt(pathPosition.vcint)) < 0) {
                    pathPosition.vcint++;
                }
                int i9 = pathPosition.vcint;
                pathPosition.vcif = i9;
                int i10 = pathPosition.vcfor;
                if (i9 == i10) {
                    throw new XMPException("Empty XMPPath segment", 102);
                }
                xMPPathSegment = new XMPPathSegment(pathPosition.path.substring(i10, i9), 1);
            } else {
                int i11 = pathPosition.vcint + 1;
                pathPosition.vcint = i11;
                if ('0' > pathPosition.path.charAt(i11) || pathPosition.path.charAt(pathPosition.vcint) > '9') {
                    while (pathPosition.vcint < pathPosition.path.length() && pathPosition.path.charAt(pathPosition.vcint) != ']' && pathPosition.path.charAt(pathPosition.vcint) != '=') {
                        pathPosition.vcint++;
                    }
                    if (pathPosition.vcint >= pathPosition.path.length()) {
                        throw new XMPException("Missing ']' or '=' for array index", 102);
                    }
                    if (pathPosition.path.charAt(pathPosition.vcint) != ']') {
                        pathPosition.vcdo = pathPosition.vcfor + 1;
                        int i12 = pathPosition.vcint;
                        pathPosition.vcif = i12;
                        int i13 = i12 + 1;
                        pathPosition.vcint = i13;
                        char cCharAt = pathPosition.path.charAt(i13);
                        if (cCharAt != '\'' && cCharAt != '\"') {
                            throw new XMPException("Invalid quote in array selector", 102);
                        }
                        pathPosition.vcint++;
                        while (pathPosition.vcint < pathPosition.path.length()) {
                            if (pathPosition.path.charAt(pathPosition.vcint) == cCharAt) {
                                if (pathPosition.vcint + 1 >= pathPosition.path.length() || pathPosition.path.charAt(pathPosition.vcint + 1) != cCharAt) {
                                    break;
                                }
                                pathPosition.vcint++;
                            }
                            pathPosition.vcint++;
                        }
                        if (pathPosition.vcint >= pathPosition.path.length()) {
                            throw new XMPException("No terminating quote for array selector", 102);
                        }
                        pathPosition.vcint++;
                        xMPPathSegment = new XMPPathSegment(null, 6);
                    } else {
                        if (!"[last()".equals(pathPosition.path.substring(pathPosition.vcfor, pathPosition.vcint))) {
                            throw new XMPException("Invalid non-numeric array index", 102);
                        }
                        xMPPathSegment = new XMPPathSegment(null, i);
                    }
                } else {
                    while (pathPosition.vcint < pathPosition.path.length() && '0' <= pathPosition.path.charAt(pathPosition.vcint) && pathPosition.path.charAt(pathPosition.vcint) <= '9') {
                        pathPosition.vcint++;
                    }
                    xMPPathSegment = new XMPPathSegment(null, i4);
                }
                if (pathPosition.vcint >= pathPosition.path.length() || pathPosition.path.charAt(pathPosition.vcint) != ']') {
                    throw new XMPException("Missing ']' for array index", 102);
                }
                int i14 = pathPosition.vcint + 1;
                pathPosition.vcint = i14;
                xMPPathSegment.setName(pathPosition.path.substring(pathPosition.vcfor, i14));
            }
            if (xMPPathSegment.getKind() == 1) {
                if (xMPPathSegment.getName().charAt(0) == '@') {
                    xMPPathSegment.setName("?" + xMPPathSegment.getName().substring(1));
                    if (!"?xml:lang".equals(xMPPathSegment.getName())) {
                        throw new XMPException("Only xml:lang allowed with '@'", 102);
                    }
                }
                if (xMPPathSegment.getName().charAt(0) == '?') {
                    pathPosition.vcdo++;
                    xMPPathSegment.setKind(2);
                }
                String strSubstring = pathPosition.path.substring(pathPosition.vcdo, pathPosition.vcif);
                int iIndexOf = strSubstring.indexOf(58);
                if (iIndexOf > 0) {
                    String strSubstring2 = strSubstring.substring(0, iIndexOf);
                    if (Utils.isXMLNameNS(strSubstring2)) {
                        if (XMPMetaFactory.getSchemaRegistry().getNamespaceURI(strSubstring2) == null) {
                            throw new XMPException("Unknown namespace prefix for qualified name", 102);
                        }
                        c = 5;
                    }
                }
                throw new XMPException("Ill-formed qualified name", 102);
            }
            if (xMPPathSegment.getKind() == 6) {
                if (xMPPathSegment.getName().charAt(1) == '@') {
                    xMPPathSegment.setName("[?" + xMPPathSegment.getName().substring(2));
                    if (!xMPPathSegment.getName().startsWith("[?xml:lang=")) {
                        throw new XMPException("Only xml:lang allowed with '@'", 102);
                    }
                }
                if (xMPPathSegment.getName().charAt(1) == '?') {
                    pathPosition.vcdo++;
                    c = 5;
                    xMPPathSegment.setKind(5);
                    String strSubstring3 = pathPosition.path.substring(pathPosition.vcdo, pathPosition.vcif);
                    int iIndexOf2 = strSubstring3.indexOf(58);
                    if (iIndexOf2 > 0) {
                        String strSubstring4 = strSubstring3.substring(0, iIndexOf2);
                        if (Utils.isXMLNameNS(strSubstring4)) {
                            if (XMPMetaFactory.getSchemaRegistry().getNamespaceURI(strSubstring4) == null) {
                                throw new XMPException("Unknown namespace prefix for qualified name", 102);
                            }
                        }
                    }
                    throw new XMPException("Ill-formed qualified name", 102);
                }
                c = 5;
            } else {
                c = 5;
            }
            xMPPath.add(xMPPathSegment);
            i = 4;
            i4 = 3;
        }
        return xMPPath;
    }

    public static String vcdo(String str, String str2) throws XMPException {
        if (str == null || str.length() == 0) {
            throw new XMPException("Schema namespace URI is required", 101);
        }
        if (str2.charAt(0) == '?' || str2.charAt(0) == '@') {
            throw new XMPException("Top level name must not be a qualifier", 102);
        }
        if (str2.indexOf(47) >= 0 || str2.indexOf(91) >= 0) {
            throw new XMPException("Top level name must be simple", 102);
        }
        String namespacePrefix = XMPMetaFactory.getSchemaRegistry().getNamespacePrefix(str);
        if (namespacePrefix == null) {
            throw new XMPException("Unregistered schema namespace URI", 101);
        }
        int iIndexOf = str2.indexOf(58);
        if (iIndexOf < 0) {
            if (Utils.isXMLName(str2)) {
                return namespacePrefix.concat(str2);
            }
            throw new XMPException("Bad XML name", 102);
        }
        if (!Utils.isXMLName(str2.substring(0, iIndexOf))) {
            throw new XMPException("Bad XML name", 102);
        }
        if (!Utils.isXMLName(str2.substring(iIndexOf))) {
            throw new XMPException("Bad XML name", 102);
        }
        String strSubstring = str2.substring(0, iIndexOf + 1);
        String namespacePrefix2 = XMPMetaFactory.getSchemaRegistry().getNamespacePrefix(str);
        if (namespacePrefix2 == null) {
            throw new XMPException("Unknown schema namespace prefix", 101);
        }
        if (strSubstring.equals(namespacePrefix2)) {
            return str2;
        }
        throw new XMPException("Schema namespace URI and prefix mismatch", 101);
    }
}
