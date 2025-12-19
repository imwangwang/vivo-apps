package com.vivo.xmp.impl;

import com.vivo.xmp.XMPConst;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPMetaFactory;
import com.vivo.xmp.impl.xpath.XMPPath;
import com.vivo.xmp.impl.xpath.XMPPathSegment;
import com.vivo.xmp.options.PropertyOptions;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class XMPNodeUtils implements XMPConst {
    public static final /* synthetic */ boolean vcdo = true;

    public static XMPNode vcdo(XMPNode xMPNode, String str, String str2, boolean z) throws XMPException {
        if (!vcdo && xMPNode.getParent() != null) {
            throw new AssertionError();
        }
        XMPNode xMPNodeFindChildByName = xMPNode.findChildByName(str);
        if (xMPNodeFindChildByName == null && z) {
            xMPNodeFindChildByName = new XMPNode(str, new PropertyOptions().setSchemaNode(true));
            xMPNodeFindChildByName.setImplicit(true);
            String namespacePrefix = XMPMetaFactory.getSchemaRegistry().getNamespacePrefix(str);
            if (namespacePrefix == null) {
                if (str2 == null || str2.length() == 0) {
                    throw new XMPException("Unregistered schema namespace URI", 101);
                }
                namespacePrefix = XMPMetaFactory.getSchemaRegistry().registerNamespace(str, str2);
            }
            xMPNodeFindChildByName.setValue(namespacePrefix);
            xMPNode.addChild(xMPNodeFindChildByName);
        }
        return xMPNodeFindChildByName;
    }

    public static void vcif(XMPNode xMPNode) {
        if (xMPNode.getOptions().isArrayAltText()) {
            for (int i = 2; i <= xMPNode.getChildrenLength(); i++) {
                XMPNode child = xMPNode.getChild(i);
                if (child.hasQualifier() && XMPConst.X_DEFAULT.equals(child.getQualifier(1).getValue())) {
                    try {
                        xMPNode.removeChild(i);
                        xMPNode.addChild(1, child);
                    } catch (XMPException e) {
                        if (!vcdo) {
                            throw new AssertionError();
                        }
                    }
                    if (i == 2) {
                        xMPNode.getChild(2).setValue(child.getValue());
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static Object[] vcif(XMPNode xMPNode, String str, String str2) {
        if (xMPNode.getOptions().isArrayAltText()) {
            int i = 0;
            XMPNode xMPNode2 = null;
            if (!xMPNode.hasChildren()) {
                return new Object[]{new Integer(0), null};
            }
            Iterator itIterateChildren = xMPNode.iterateChildren();
            XMPNode xMPNode3 = null;
            while (itIterateChildren.hasNext()) {
                XMPNode xMPNode4 = (XMPNode) itIterateChildren.next();
                if (!xMPNode4.getOptions().isCompositeProperty()) {
                    if (xMPNode4.hasQualifier() && XMPConst.XML_LANG.equals(xMPNode4.getQualifier(1).getName())) {
                        String value = xMPNode4.getQualifier(1).getValue();
                        if (str2.equals(value)) {
                            return new Object[]{new Integer(1), xMPNode4};
                        }
                        if (str != null && value.startsWith(str)) {
                            if (xMPNode2 == null) {
                                xMPNode2 = xMPNode4;
                            }
                            i++;
                        } else if (XMPConst.X_DEFAULT.equals(value)) {
                            xMPNode3 = xMPNode4;
                        }
                    } else {
                        throw new XMPException("Alt-text array item has no language qualifier", 102);
                    }
                } else {
                    throw new XMPException("Alt-text array item is not simple", 102);
                }
            }
            if (i == 1) {
                return new Object[]{new Integer(2), xMPNode2};
            }
            if (i > 1) {
                return new Object[]{new Integer(3), xMPNode2};
            }
            if (xMPNode3 != null) {
                return new Object[]{new Integer(4), xMPNode3};
            }
            return new Object[]{new Integer(5), xMPNode.getChild(1)};
        }
        throw new XMPException("Localized text array is not alt-text", 102);
    }

    public static XMPNode vcdo(XMPNode xMPNode, String str, boolean z) throws XMPException {
        if (!xMPNode.getOptions().isSchemaNode() && !xMPNode.getOptions().isStruct()) {
            if (xMPNode.isImplicit()) {
                if (xMPNode.getOptions().isArray()) {
                    throw new XMPException("Named children not allowed for arrays", 102);
                }
                if (z) {
                    xMPNode.getOptions().setStruct(true);
                }
            } else {
                throw new XMPException("Named children only allowed for schemas and structs", 102);
            }
        }
        XMPNode xMPNodeFindChildByName = xMPNode.findChildByName(str);
        if (xMPNodeFindChildByName == null && z) {
            XMPNode xMPNode2 = new XMPNode(str, new PropertyOptions());
            xMPNode2.setImplicit(true);
            xMPNode.addChild(xMPNode2);
            xMPNodeFindChildByName = xMPNode2;
        }
        if (!vcdo && xMPNodeFindChildByName == null && z) {
            throw new AssertionError();
        }
        return xMPNodeFindChildByName;
    }

    public static XMPNode vcdo(XMPNode xMPNode, XMPPath xMPPath, boolean z, PropertyOptions propertyOptions) {
        XMPNode xMPNode2;
        if (xMPPath != null && xMPPath.size() != 0) {
            XMPNode xMPNodeVcdo = vcdo(xMPNode, xMPPath.getSegment(0).getName(), (String) null, z);
            if (xMPNodeVcdo == null) {
                return null;
            }
            if (!xMPNodeVcdo.isImplicit()) {
                xMPNode2 = null;
            } else {
                xMPNodeVcdo.setImplicit(false);
                xMPNode2 = xMPNodeVcdo;
            }
            for (int i = 1; i < xMPPath.size(); i++) {
                try {
                    xMPNodeVcdo = vcdo(xMPNodeVcdo, xMPPath.getSegment(i), z);
                    if (xMPNodeVcdo == null) {
                        if (z) {
                            vcdo(xMPNode2);
                        }
                        return null;
                    }
                    if (xMPNodeVcdo.isImplicit()) {
                        xMPNodeVcdo.setImplicit(false);
                        if (i != 1 || !xMPPath.getSegment(i).isAlias() || xMPPath.getSegment(i).getAliasForm() == 0) {
                            if (i < xMPPath.size() - 1 && xMPPath.getSegment(i).getKind() == 1 && !xMPNodeVcdo.getOptions().isCompositeProperty()) {
                                xMPNodeVcdo.getOptions().setStruct(true);
                            }
                        } else {
                            xMPNodeVcdo.getOptions().setOption(xMPPath.getSegment(i).getAliasForm(), true);
                        }
                        if (xMPNode2 == null) {
                            xMPNode2 = xMPNodeVcdo;
                        }
                    }
                } catch (XMPException e) {
                    if (xMPNode2 != null) {
                        vcdo(xMPNode2);
                    }
                    throw e;
                }
            }
            if (xMPNode2 != null) {
                xMPNodeVcdo.getOptions().mergeWith(propertyOptions);
                xMPNodeVcdo.setOptions(xMPNodeVcdo.getOptions());
            }
            return xMPNodeVcdo;
        }
        throw new XMPException("Empty XMPPath", 102);
    }

    public static void vcdo(XMPNode xMPNode) {
        XMPNode parent = xMPNode.getParent();
        if (xMPNode.getOptions().isQualifier()) {
            parent.removeQualifier(xMPNode);
        } else {
            parent.removeChild(xMPNode);
        }
        if (parent.hasChildren() || !parent.getOptions().isSchemaNode()) {
            return;
        }
        parent.getParent().removeChild(parent);
    }

    public static PropertyOptions vcdo(PropertyOptions propertyOptions, Object obj) {
        if (propertyOptions == null) {
            propertyOptions = new PropertyOptions();
        }
        if (propertyOptions.isArrayAltText()) {
            propertyOptions.setArrayAlternate(true);
        }
        if (propertyOptions.isArrayAlternate()) {
            propertyOptions.setArrayOrdered(true);
        }
        if (propertyOptions.isArrayOrdered()) {
            propertyOptions.setArray(true);
        }
        if (propertyOptions.isCompositeProperty() && obj != null && obj.toString().length() > 0) {
            throw new XMPException("Structs and arrays can't have values", 103);
        }
        propertyOptions.assertConsistency(propertyOptions.getOptions());
        return propertyOptions;
    }

    public static XMPNode vcdo(XMPNode xMPNode, XMPPathSegment xMPPathSegment, boolean z) throws NumberFormatException, XMPException {
        int childrenLength;
        int kind = xMPPathSegment.getKind();
        if (kind == 1) {
            return vcdo(xMPNode, xMPPathSegment.getName(), z);
        }
        if (kind == 2) {
            String strSubstring = xMPPathSegment.getName().substring(1);
            if (!vcdo && strSubstring.startsWith("?")) {
                throw new AssertionError();
            }
            XMPNode xMPNodeFindQualifierByName = xMPNode.findQualifierByName(strSubstring);
            if (xMPNodeFindQualifierByName == null && z) {
                XMPNode xMPNode2 = new XMPNode(strSubstring, null);
                xMPNode2.setImplicit(true);
                xMPNode.addQualifier(xMPNode2);
                return xMPNode2;
            }
            return xMPNodeFindQualifierByName;
        }
        if (xMPNode.getOptions().isArray()) {
            if (kind == 3) {
                String name = xMPPathSegment.getName();
                try {
                    childrenLength = Integer.parseInt(name.substring(1, name.length() - 1));
                    if (childrenLength >= 1) {
                        if (z && childrenLength == xMPNode.getChildrenLength() + 1) {
                            XMPNode xMPNode3 = new XMPNode(XMPConst.ARRAY_ITEM_NAME, null);
                            xMPNode3.setImplicit(true);
                            xMPNode.addChild(xMPNode3);
                        }
                    } else {
                        throw new XMPException("Array index must be larger than zero", 102);
                    }
                } catch (NumberFormatException e) {
                    throw new XMPException("Array index not digits.", 102);
                }
            } else if (kind == 4) {
                childrenLength = xMPNode.getChildrenLength();
            } else {
                int i = -1;
                if (kind == 6) {
                    String[] strArrVcdo = Utils.vcdo(xMPPathSegment.getName());
                    String str = strArrVcdo[0];
                    String str2 = strArrVcdo[1];
                    for (int i2 = 1; i2 <= xMPNode.getChildrenLength() && i < 0; i2++) {
                        XMPNode child = xMPNode.getChild(i2);
                        if (!child.getOptions().isStruct()) {
                            throw new XMPException("Field selector must be used on array of struct", 102);
                        }
                        int i3 = 1;
                        while (true) {
                            if (i3 <= child.getChildrenLength()) {
                                XMPNode child2 = child.getChild(i3);
                                if (str.equals(child2.getName()) && str2.equals(child2.getValue())) {
                                    i = i2;
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                    childrenLength = i;
                } else if (kind == 5) {
                    String[] strArrVcdo2 = Utils.vcdo(xMPPathSegment.getName());
                    String str3 = strArrVcdo2[0];
                    String str4 = strArrVcdo2[1];
                    int aliasForm = xMPPathSegment.getAliasForm();
                    if (XMPConst.XML_LANG.equals(str3)) {
                        int iVcdo = vcdo(xMPNode, Utils.normalizeLangValue(str4));
                        if (iVcdo < 0 && (aliasForm & 4096) > 0) {
                            XMPNode xMPNode4 = new XMPNode(XMPConst.ARRAY_ITEM_NAME, null);
                            xMPNode4.addQualifier(new XMPNode(XMPConst.XML_LANG, XMPConst.X_DEFAULT, null));
                            xMPNode.addChild(1, xMPNode4);
                            childrenLength = 1;
                        } else {
                            childrenLength = iVcdo;
                        }
                    } else {
                        childrenLength = 1;
                        loop2: while (true) {
                            if (childrenLength >= xMPNode.getChildrenLength()) {
                                childrenLength = -1;
                                break;
                            }
                            Iterator itIterateQualifier = xMPNode.getChild(childrenLength).iterateQualifier();
                            while (itIterateQualifier.hasNext()) {
                                XMPNode xMPNode5 = (XMPNode) itIterateQualifier.next();
                                if (str3.equals(xMPNode5.getName()) && str4.equals(xMPNode5.getValue())) {
                                    break loop2;
                                }
                            }
                            childrenLength++;
                        }
                    }
                } else {
                    throw new XMPException("Unknown array indexing step in FollowXPathStep", 9);
                }
            }
            if (1 > childrenLength || childrenLength > xMPNode.getChildrenLength()) {
                return null;
            }
            return xMPNode.getChild(childrenLength);
        }
        throw new XMPException("Indexing applied to non-array", 102);
    }

    public static void vcdo(XMPNode xMPNode, String str, String str2) {
        XMPNode xMPNode2 = new XMPNode(XMPConst.ARRAY_ITEM_NAME, str2, null);
        XMPNode xMPNode3 = new XMPNode(XMPConst.XML_LANG, str, null);
        xMPNode2.addQualifier(xMPNode3);
        if (!XMPConst.X_DEFAULT.equals(xMPNode3.getValue())) {
            xMPNode.addChild(xMPNode2);
        } else {
            xMPNode.addChild(1, xMPNode2);
        }
    }

    public static int vcdo(XMPNode xMPNode, String str) throws XMPException {
        if (xMPNode.getOptions().isArray()) {
            for (int i = 1; i <= xMPNode.getChildrenLength(); i++) {
                XMPNode child = xMPNode.getChild(i);
                if (child.hasQualifier() && XMPConst.XML_LANG.equals(child.getQualifier(1).getName()) && str.equals(child.getQualifier(1).getValue())) {
                    return i;
                }
            }
            return -1;
        }
        throw new XMPException("Language item must be used on array", 102);
    }
}
