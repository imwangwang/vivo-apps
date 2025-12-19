package com.vivo.xmp.impl;

import android.bluetooth.hci.BluetoothHciProtoEnums;
import com.vivo.xmp.XMPConst;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPMeta;
import com.vivo.xmp.XMPMetaFactory;
import com.vivo.xmp.impl.xpath.XMPPath;
import com.vivo.xmp.impl.xpath.XMPPathParser;
import com.vivo.xmp.options.PropertyOptions;
import com.vivo.xmp.properties.XMPAliasInfo;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class XMPUtilsImpl implements XMPConst {
    public static final /* synthetic */ boolean vcdo = true;

    public static void appendProperties(XMPMeta xMPMeta, XMPMeta xMPMeta2, boolean z, boolean z2, boolean z3) throws XMPException {
        ParameterAsserts.assertImplementation(xMPMeta);
        ParameterAsserts.assertImplementation(xMPMeta2);
        XMPMetaImpl xMPMetaImpl = (XMPMetaImpl) xMPMeta2;
        Iterator itIterateChildren = ((XMPMetaImpl) xMPMeta).getRoot().iterateChildren();
        while (itIterateChildren.hasNext()) {
            XMPNode xMPNode = (XMPNode) itIterateChildren.next();
            boolean z4 = false;
            XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), xMPNode.getName(), (String) null, false);
            if (xMPNodeVcdo == null) {
                xMPNodeVcdo = new XMPNode(xMPNode.getName(), xMPNode.getValue(), new PropertyOptions().setSchemaNode(true));
                xMPMetaImpl.getRoot().addChild(xMPNodeVcdo);
                z4 = true;
            }
            Iterator itIterateChildren2 = xMPNode.iterateChildren();
            while (itIterateChildren2.hasNext()) {
                XMPNode xMPNode2 = (XMPNode) itIterateChildren2.next();
                if (z || !Utils.vcdo(xMPNode.getName(), xMPNode2.getName())) {
                    vcdo(xMPMetaImpl, xMPNode2, xMPNodeVcdo, z2, z3);
                }
            }
            if (!xMPNodeVcdo.hasChildren() && (z4 || z3)) {
                xMPMetaImpl.getRoot().removeChild(xMPNodeVcdo);
            }
        }
    }

    public static String catenateArrayItems(XMPMeta xMPMeta, String str, String str2, String str3, String str4, boolean z) throws XMPException {
        char cCharAt;
        char cCharAt2;
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertArrayName(str2);
        ParameterAsserts.assertImplementation(xMPMeta);
        if (str3 == null || str3.length() == 0) {
            str3 = "; ";
        }
        if (str4 == null || str4.length() == 0) {
            str4 = "\"";
        }
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(((XMPMetaImpl) xMPMeta).getRoot(), XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null);
        if (xMPNodeVcdo == null) {
            return "";
        }
        if (!xMPNodeVcdo.getOptions().isArray() || xMPNodeVcdo.getOptions().isArrayAlternate()) {
            throw new XMPException("Named property must be non-alternate array", 4);
        }
        boolean z2 = false;
        for (int i = 0; i < str3.length(); i++) {
            int iVcdo = vcdo(str3.charAt(i));
            if (iVcdo == 3) {
                if (z2) {
                    throw new XMPException("Separator can have only one semicolon", 4);
                }
                z2 = true;
            } else if (iVcdo != 1) {
                throw new XMPException("Separator can have only spaces and one semicolon", 4);
            }
        }
        if (!z2) {
            throw new XMPException("Separator must have one semicolon", 4);
        }
        char cCharAt3 = str4.charAt(0);
        if (vcdo(cCharAt3) != 4) {
            throw new XMPException("Invalid quoting character", 4);
        }
        if (str4.length() == 1) {
            cCharAt = cCharAt3;
        } else {
            cCharAt = str4.charAt(1);
            if (vcdo(cCharAt) != 4) {
                throw new XMPException("Invalid quoting character", 4);
            }
        }
        if (cCharAt != vcif(cCharAt3)) {
            throw new XMPException("Mismatched quote pair", 4);
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator itIterateChildren = xMPNodeVcdo.iterateChildren();
        while (itIterateChildren.hasNext()) {
            XMPNode xMPNode = (XMPNode) itIterateChildren.next();
            if (xMPNode.getOptions().isCompositeProperty()) {
                throw new XMPException("Array items must be simple", 4);
            }
            String value = xMPNode.getValue();
            if (value == null) {
                value = "";
            }
            int i2 = 0;
            boolean z3 = false;
            while (i2 < value.length()) {
                int iVcdo2 = vcdo(value.charAt(i2));
                if (i2 == 0 && iVcdo2 == 4) {
                    break;
                }
                if (iVcdo2 == 1) {
                    if (z3) {
                        break;
                    }
                    z3 = true;
                    i2++;
                } else {
                    if (iVcdo2 == 3 || iVcdo2 == 5 || (iVcdo2 == 2 && !z)) {
                        break;
                    }
                    z3 = false;
                    i2++;
                }
            }
            if (i2 < value.length()) {
                StringBuffer stringBuffer2 = new StringBuffer(value.length() + 2);
                int i3 = 0;
                while (i3 <= i2 && vcdo(value.charAt(i2)) != 4) {
                    i3++;
                }
                stringBuffer2.append(cCharAt3).append(value.substring(0, i3));
                while (i3 < value.length()) {
                    stringBuffer2.append(value.charAt(i3));
                    if (vcdo(value.charAt(i3)) == 4 && ((cCharAt2 = value.charAt(i3)) == cCharAt3 || cCharAt2 == cCharAt || ((cCharAt3 == 12317 && cCharAt2 == 12318) || cCharAt2 == 12319))) {
                        stringBuffer2.append(value.charAt(i3));
                    }
                    i3++;
                }
                stringBuffer2.append(cCharAt);
                value = stringBuffer2.toString();
            }
            stringBuffer.append(value);
            if (itIterateChildren.hasNext()) {
                stringBuffer.append(str3);
            }
        }
        return stringBuffer.toString();
    }

    public static void removeProperties(XMPMeta xMPMeta, String str, String str2, boolean z, boolean z2) throws XMPException {
        ParameterAsserts.assertImplementation(xMPMeta);
        XMPMetaImpl xMPMetaImpl = (XMPMetaImpl) xMPMeta;
        if (str2 != null && str2.length() > 0) {
            if (str == null || str.length() == 0) {
                throw new XMPException("Property name requires schema namespace", 4);
            }
            XMPPath xMPPathExpandXPath = XMPPathParser.expandXPath(str, str2);
            XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), xMPPathExpandXPath, false, (PropertyOptions) null);
            if (xMPNodeVcdo != null) {
                if (z || !Utils.vcdo(xMPPathExpandXPath.getSegment(0).getName(), xMPPathExpandXPath.getSegment(1).getName())) {
                    XMPNode parent = xMPNodeVcdo.getParent();
                    parent.removeChild(xMPNodeVcdo);
                    if (!parent.getOptions().isSchemaNode() || parent.hasChildren()) {
                        return;
                    }
                    parent.getParent().removeChild(parent);
                    return;
                }
                return;
            }
            return;
        }
        if (str == null || str.length() <= 0) {
            Iterator itIterateChildren = xMPMetaImpl.getRoot().iterateChildren();
            while (itIterateChildren.hasNext()) {
                XMPNode xMPNode = (XMPNode) itIterateChildren.next();
                Iterator itIterateChildren2 = xMPNode.iterateChildren();
                while (itIterateChildren2.hasNext()) {
                    XMPNode xMPNode2 = (XMPNode) itIterateChildren2.next();
                    if (z || !Utils.vcdo(xMPNode.getName(), xMPNode2.getName())) {
                        itIterateChildren2.remove();
                    }
                }
                if (!xMPNode.hasChildren()) {
                    itIterateChildren.remove();
                }
            }
            return;
        }
        XMPNode xMPNodeVcdo2 = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), str, (String) null, false);
        if (xMPNodeVcdo2 != null) {
            Iterator itIterateChildren3 = xMPNodeVcdo2.iterateChildren();
            while (itIterateChildren3.hasNext()) {
                XMPNode xMPNode3 = (XMPNode) itIterateChildren3.next();
                if (z || !Utils.vcdo(xMPNodeVcdo2.getName(), xMPNode3.getName())) {
                    itIterateChildren3.remove();
                }
            }
            if (!xMPNodeVcdo2.hasChildren()) {
                xMPMetaImpl.getRoot().removeChild(xMPNodeVcdo2);
            }
        }
        if (z2) {
            for (XMPAliasInfo xMPAliasInfo : XMPMetaFactory.getSchemaRegistry().findAliases(str)) {
                XMPNode xMPNodeVcdo3 = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), XMPPathParser.expandXPath(xMPAliasInfo.getNamespace(), xMPAliasInfo.getPropName()), false, (PropertyOptions) null);
                if (xMPNodeVcdo3 != null) {
                    xMPNodeVcdo3.getParent().removeChild(xMPNodeVcdo3);
                }
            }
        }
    }

    public static void separateArrayItems(XMPMeta xMPMeta, String str, String str2, String str3, PropertyOptions propertyOptions, boolean z) throws XMPException {
        int i;
        String strSubstring;
        char cCharAt;
        int i2;
        int iVcdo;
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertArrayName(str2);
        int i3 = 4;
        if (str3 == null) {
            throw new XMPException("Parameter must not be null", 4);
        }
        ParameterAsserts.assertImplementation(xMPMeta);
        XMPMetaImpl xMPMetaImpl = (XMPMetaImpl) xMPMeta;
        PropertyOptions propertyOptionsVcdo = XMPNodeUtils.vcdo(propertyOptions, (Object) null);
        if (!propertyOptionsVcdo.isOnlyArrayOptions()) {
            throw new XMPException("Options can only provide array form", 103);
        }
        XMPPath xMPPathExpandXPath = XMPPathParser.expandXPath(str, str2);
        int i4 = 0;
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), xMPPathExpandXPath, false, (PropertyOptions) null);
        if (xMPNodeVcdo != null) {
            PropertyOptions options = xMPNodeVcdo.getOptions();
            if (!options.isArray() || options.isArrayAlternate()) {
                throw new XMPException("Named property must be non-alternate array", 102);
            }
            if (propertyOptionsVcdo.equalArrayTypes(options)) {
                throw new XMPException("Mismatch of specified and existing array form", 102);
            }
        } else {
            xMPNodeVcdo = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), xMPPathExpandXPath, true, propertyOptionsVcdo.setArray(true));
            if (xMPNodeVcdo == null) {
                throw new XMPException("Failed to create named array", 102);
            }
        }
        int length = str3.length();
        int iVcdo2 = 0;
        char cCharAt2 = 0;
        while (i4 < length) {
            while (i4 < length) {
                cCharAt2 = str3.charAt(i4);
                iVcdo2 = vcdo(cCharAt2);
                if (iVcdo2 == 0 || iVcdo2 == i3) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 >= length) {
                return;
            }
            if (iVcdo2 != i3) {
                int i5 = i4;
                while (i5 < length) {
                    cCharAt2 = str3.charAt(i5);
                    iVcdo2 = vcdo(cCharAt2);
                    if (iVcdo2 != 0 && iVcdo2 != i3 && ((iVcdo2 != 2 || !z) && (iVcdo2 != 1 || (i2 = i5 + 1) >= length || ((iVcdo = vcdo((cCharAt2 = str3.charAt(i2)))) != 0 && iVcdo != i3 && (iVcdo != 2 || !z))))) {
                        break;
                    } else {
                        i5++;
                    }
                }
                strSubstring = str3.substring(i4, i5);
                i = i5;
            } else {
                char cVcif = vcif(cCharAt2);
                int i6 = i4 + 1;
                String str4 = "";
                char cCharAt3 = cCharAt2;
                while (i6 < length) {
                    cCharAt3 = str3.charAt(i6);
                    iVcdo2 = vcdo(cCharAt3);
                    if (iVcdo2 == i3 && (cCharAt3 == cCharAt2 || cCharAt3 == cVcif || ((cCharAt2 == 12317 && cCharAt3 == 12318) || cCharAt3 == 12319))) {
                        i = i6 + 1;
                        if (i < length) {
                            cCharAt = str3.charAt(i);
                            vcdo(cCharAt);
                        } else {
                            cCharAt = ';';
                        }
                        if (cCharAt3 == cCharAt) {
                            str4 = str4 + cCharAt3;
                            i6 = i;
                        } else {
                            if (cCharAt3 == cVcif || ((cCharAt2 == 12317 && cCharAt3 == 12318) || cCharAt3 == 12319)) {
                                strSubstring = str4;
                                cCharAt2 = cCharAt3;
                                break;
                            }
                            str4 = str4 + cCharAt3;
                        }
                    } else {
                        str4 = str4 + cCharAt3;
                    }
                    i6++;
                    i3 = 4;
                }
                i = i6;
                strSubstring = str4;
                cCharAt2 = cCharAt3;
            }
            int i7 = 1;
            while (true) {
                if (i7 > xMPNodeVcdo.getChildrenLength()) {
                    i7 = -1;
                    break;
                } else if (strSubstring.equals(xMPNodeVcdo.getChild(i7).getValue())) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 < 0) {
                xMPNodeVcdo.addChild(new XMPNode(XMPConst.ARRAY_ITEM_NAME, strSubstring, null));
            }
            i4 = i;
            i3 = 4;
        }
    }

    public static void vcdo(XMPMetaImpl xMPMetaImpl, XMPNode xMPNode, XMPNode xMPNode2, boolean z, boolean z2) throws XMPException {
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(xMPNode2, xMPNode.getName(), false);
        boolean z3 = z2 ? !xMPNode.getOptions().isSimple() ? xMPNode.hasChildren() : !(xMPNode.getValue() == null || xMPNode.getValue().length() == 0) : false;
        if (z2 && z3) {
            if (xMPNodeVcdo != null) {
                xMPNode2.removeChild(xMPNodeVcdo);
                return;
            }
            return;
        }
        if (xMPNodeVcdo == null) {
            xMPNode2.addChild((XMPNode) xMPNode.clone());
            return;
        }
        if (z) {
            String value = xMPNode.getValue();
            PropertyOptions options = xMPNode.getOptions();
            xMPMetaImpl.getClass();
            XMPMetaImpl.vcdo(xMPNodeVcdo, value, options, true);
            xMPNode2.removeChild(xMPNodeVcdo);
            xMPNode2.addChild((XMPNode) xMPNode.clone());
            return;
        }
        PropertyOptions options2 = xMPNode.getOptions();
        if (options2 != xMPNodeVcdo.getOptions()) {
            return;
        }
        if (options2.isStruct()) {
            Iterator itIterateChildren = xMPNode.iterateChildren();
            while (itIterateChildren.hasNext()) {
                vcdo(xMPMetaImpl, (XMPNode) itIterateChildren.next(), xMPNodeVcdo, z, z2);
                if (z2 && !xMPNodeVcdo.hasChildren()) {
                    xMPNode2.removeChild(xMPNodeVcdo);
                }
            }
            return;
        }
        if (!options2.isArrayAltText()) {
            if (options2.isArray()) {
                Iterator itIterateChildren2 = xMPNode.iterateChildren();
                while (itIterateChildren2.hasNext()) {
                    XMPNode xMPNode3 = (XMPNode) itIterateChildren2.next();
                    Iterator itIterateChildren3 = xMPNodeVcdo.iterateChildren();
                    boolean z4 = false;
                    while (itIterateChildren3.hasNext()) {
                        if (vcdo(xMPNode3, (XMPNode) itIterateChildren3.next())) {
                            z4 = true;
                        }
                    }
                    if (!z4) {
                        xMPNodeVcdo = (XMPNode) xMPNode3.clone();
                        xMPNode2.addChild(xMPNodeVcdo);
                    }
                }
                return;
            }
            return;
        }
        Iterator itIterateChildren4 = xMPNode.iterateChildren();
        while (itIterateChildren4.hasNext()) {
            XMPNode xMPNode4 = (XMPNode) itIterateChildren4.next();
            if (xMPNode4.hasQualifier() && XMPConst.XML_LANG.equals(xMPNode4.getQualifier(1).getName())) {
                int iVcdo = XMPNodeUtils.vcdo(xMPNodeVcdo, xMPNode4.getQualifier(1).getValue());
                if (z2 && (xMPNode4.getValue() == null || xMPNode4.getValue().length() == 0)) {
                    if (iVcdo != -1) {
                        xMPNodeVcdo.removeChild(iVcdo);
                        if (!xMPNodeVcdo.hasChildren()) {
                            xMPNode2.removeChild(xMPNodeVcdo);
                        }
                    }
                } else if (iVcdo == -1) {
                    if (XMPConst.X_DEFAULT.equals(xMPNode4.getQualifier(1).getValue()) && xMPNodeVcdo.hasChildren()) {
                        XMPNode xMPNode5 = new XMPNode(xMPNode4.getName(), xMPNode4.getValue(), xMPNode4.getOptions());
                        xMPNode4.cloneSubtree(xMPNode5);
                        xMPNodeVcdo.addChild(1, xMPNode5);
                    } else {
                        xMPNode4.cloneSubtree(xMPNodeVcdo);
                    }
                }
            }
        }
    }

    public static char vcif(char c) {
        switch (c) {
            case '\"':
                return '\"';
            case '[':
                return ']';
            case 171:
                return (char) 187;
            case 187:
                return (char) 171;
            case 8213:
                return (char) 8213;
            case 8216:
                return (char) 8217;
            case 8218:
                return (char) 8219;
            case 8220:
                return (char) 8221;
            case 8222:
                return (char) 8223;
            case BluetoothHciProtoEnums.CMD_BLE_SET_EXT_ADVERTISING_ENABLE /* 8249 */:
                return (char) 8250;
            case BluetoothHciProtoEnums.CMD_BLE_READ_MAXIMUM_ADVERTISING_DATA_LENGTH /* 8250 */:
                return (char) 8249;
            case 12296:
                return (char) 12297;
            case 12298:
                return (char) 12299;
            case 12300:
                return (char) 12301;
            case 12302:
                return (char) 12303;
            case 12317:
                return (char) 12319;
            default:
                return (char) 0;
        }
    }

    public static boolean vcdo(XMPNode xMPNode, XMPNode xMPNode2) throws XMPException {
        PropertyOptions options = xMPNode.getOptions();
        if (options.equals(xMPNode2.getOptions())) {
            return false;
        }
        if (options.getOptions() == 0) {
            if (!xMPNode.getValue().equals(xMPNode2.getValue()) || xMPNode.getOptions().getHasLanguage() != xMPNode2.getOptions().getHasLanguage()) {
                return false;
            }
            if (xMPNode.getOptions().getHasLanguage() && !xMPNode.getQualifier(1).getValue().equals(xMPNode2.getQualifier(1).getValue())) {
                return false;
            }
        } else if (options.isStruct()) {
            if (xMPNode.getChildrenLength() != xMPNode2.getChildrenLength()) {
                return false;
            }
            Iterator itIterateChildren = xMPNode.iterateChildren();
            while (itIterateChildren.hasNext()) {
                XMPNode xMPNode3 = (XMPNode) itIterateChildren.next();
                XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(xMPNode2, xMPNode3.getName(), false);
                if (xMPNodeVcdo == null || !vcdo(xMPNode3, xMPNodeVcdo)) {
                    return false;
                }
            }
        } else {
            if (!vcdo && !options.isArray()) {
                throw new AssertionError();
            }
            Iterator itIterateChildren2 = xMPNode.iterateChildren();
            while (itIterateChildren2.hasNext()) {
                XMPNode xMPNode4 = (XMPNode) itIterateChildren2.next();
                Iterator itIterateChildren3 = xMPNode2.iterateChildren();
                while (itIterateChildren3.hasNext()) {
                    if (vcdo(xMPNode4, (XMPNode) itIterateChildren3.next())) {
                        break;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static int vcdo(char c) {
        if (" \u3000〿".indexOf(c) >= 0) {
            return 1;
        }
        if (8192 <= c && c <= 8203) {
            return 1;
        }
        if (",，､﹐﹑、،՝".indexOf(c) >= 0) {
            return 2;
        }
        if (";；﹔؛;".indexOf(c) >= 0) {
            return 3;
        }
        if ("\"[]«»〝〞〟―‹›".indexOf(c) >= 0) {
            return 4;
        }
        if (12296 <= c && c <= 12303) {
            return 4;
        }
        if (8216 > c || c > 8223) {
            return (c < ' ' || "\u2028\u2029".indexOf(c) >= 0) ? 5 : 0;
        }
        return 4;
    }
}
