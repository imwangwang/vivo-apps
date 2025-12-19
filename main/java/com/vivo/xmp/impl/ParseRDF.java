package com.vivo.xmp.impl;

import com.android.internal.accessibility.common.ShortcutConstants;
import com.vivo.xmp.XMPConst;
import com.vivo.xmp.XMPError;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPMetaFactory;
import com.vivo.xmp.XMPSchemaRegistry;
import com.vivo.xmp.options.PropertyOptions;
import java.util.ArrayList;
import java.util.Iterator;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* loaded from: classes5.dex */
public class ParseRDF implements XMPError, XMPConst {
    public static final String DEFAULT_PREFIX = "_dflt";
    public static final int RDFTERM_ABOUT = 3;
    public static final int RDFTERM_ABOUT_EACH = 10;
    public static final int RDFTERM_ABOUT_EACH_PREFIX = 11;
    public static final int RDFTERM_BAG_ID = 12;
    public static final int RDFTERM_DATATYPE = 7;
    public static final int RDFTERM_DESCRIPTION = 8;
    public static final int RDFTERM_FIRST_CORE = 1;
    public static final int RDFTERM_FIRST_OLD = 10;
    public static final int RDFTERM_FIRST_SYNTAX = 1;
    public static final int RDFTERM_ID = 2;
    public static final int RDFTERM_LAST_CORE = 7;
    public static final int RDFTERM_LAST_OLD = 12;
    public static final int RDFTERM_LAST_SYNTAX = 9;
    public static final int RDFTERM_LI = 9;
    public static final int RDFTERM_NODE_ID = 6;
    public static final int RDFTERM_OTHER = 0;
    public static final int RDFTERM_PARSE_TYPE = 4;
    public static final int RDFTERM_RDF = 1;
    public static final int RDFTERM_RESOURCE = 5;
    public static final /* synthetic */ boolean vcdo = true;

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void vcdo(com.vivo.xmp.impl.XMPMetaImpl r16, com.vivo.xmp.impl.XMPNode r17, org.w3c.dom.Node r18, boolean r19) throws com.vivo.xmp.XMPException {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.xmp.impl.ParseRDF.vcdo(com.vivo.xmp.impl.XMPMetaImpl, com.vivo.xmp.impl.XMPNode, org.w3c.dom.Node, boolean):void");
    }

    public static void vcfor(XMPMetaImpl xMPMetaImpl, XMPNode xMPNode, Node node, boolean z) throws DOMException, XMPException {
        int iVcdo = vcdo(node);
        if (iVcdo != 8 && iVcdo != 0) {
            throw new XMPException("Node element must be rdf:Description or typed node", 202);
        }
        if (z && iVcdo == 0) {
            throw new XMPException("Top level typed node not allowed", 203);
        }
        int i = 0;
        for (int i2 = 0; i2 < node.getAttributes().getLength(); i2++) {
            Node nodeItem = node.getAttributes().item(i2);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                int iVcdo2 = vcdo(nodeItem);
                if (iVcdo2 == 0) {
                    vcdo(xMPMetaImpl, xMPNode, nodeItem, nodeItem.getNodeValue(), z);
                } else {
                    if (iVcdo2 != 6 && iVcdo2 != 2 && iVcdo2 != 3) {
                        throw new XMPException("Invalid nodeElement attribute", 202);
                    }
                    if (i > 0) {
                        throw new XMPException("Mutally exclusive about, ID, nodeID attributes", 202);
                    }
                    i++;
                    if (z && iVcdo2 == 3) {
                        if (xMPNode.getName() == null || xMPNode.getName().length() <= 0) {
                            xMPNode.setName(nodeItem.getNodeValue());
                        } else if (!xMPNode.getName().equals(nodeItem.getNodeValue())) {
                            throw new XMPException("Mismatched top level rdf:about values", 203);
                        }
                    }
                }
            }
        }
        vcint(xMPMetaImpl, xMPNode, node, z);
    }

    public static void vcif(XMPMetaImpl xMPMetaImpl, XMPNode xMPNode, Node node, boolean z) throws XMPException {
        XMPNode xMPNodeVcdo = vcdo(xMPMetaImpl, xMPNode, node, null, z);
        for (int i = 0; i < node.getAttributes().getLength(); i++) {
            Node nodeItem = node.getAttributes().item(i);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                String namespaceURI = nodeItem.getNamespaceURI();
                String localName = nodeItem.getLocalName();
                if (XMPConst.XML_LANG.equals(nodeItem.getNodeName())) {
                    vcdo(xMPNodeVcdo, XMPConst.XML_LANG, nodeItem.getNodeValue());
                } else if (!XMPConst.NS_RDF.equals(namespaceURI) || (!"ID".equals(localName) && !"datatype".equals(localName))) {
                    throw new XMPException("Invalid attribute for literal property element", 202);
                }
            }
        }
        String str = "";
        for (int i2 = 0; i2 < node.getChildNodes().getLength(); i2++) {
            Node nodeItem2 = node.getChildNodes().item(i2);
            if (nodeItem2.getNodeType() != 3) {
                throw new XMPException("Invalid child of literal property element", 202);
            }
            str = str + nodeItem2.getNodeValue();
        }
        xMPNodeVcdo.setValue(str);
    }

    public static void vcint(XMPMetaImpl xMPMetaImpl, XMPNode xMPNode, Node node, boolean z) throws DOMException, XMPException {
        boolean z2;
        for (int i = 0; i < node.getChildNodes().getLength(); i++) {
            Node nodeItem = node.getChildNodes().item(i);
            if (!vcif(nodeItem)) {
                if (nodeItem.getNodeType() != 1) {
                    throw new XMPException("Expected property element node not found", 202);
                }
                int iVcdo = vcdo(nodeItem);
                if (!((iVcdo == 8 || (10 <= iVcdo && iVcdo <= 12)) ? false : !(1 <= iVcdo && iVcdo <= 7))) {
                    throw new XMPException("Invalid property element name", 202);
                }
                NamedNodeMap attributes = nodeItem.getAttributes();
                ArrayList arrayList = null;
                for (int i2 = 0; i2 < attributes.getLength(); i2++) {
                    Node nodeItem2 = attributes.item(i2);
                    if ("xmlns".equals(nodeItem2.getPrefix()) || (nodeItem2.getPrefix() == null && "xmlns".equals(nodeItem2.getNodeName()))) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(nodeItem2.getNodeName());
                    }
                }
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        attributes.removeNamedItem((String) it.next());
                    }
                }
                if (attributes.getLength() > 3) {
                    vcdo(xMPMetaImpl, xMPNode, nodeItem, z);
                } else {
                    for (int i3 = 0; i3 < attributes.getLength(); i3++) {
                        Node nodeItem3 = attributes.item(i3);
                        String localName = nodeItem3.getLocalName();
                        String namespaceURI = nodeItem3.getNamespaceURI();
                        String nodeValue = nodeItem3.getNodeValue();
                        if (!XMPConst.XML_LANG.equals(nodeItem3.getNodeName()) || ("ID".equals(localName) && XMPConst.NS_RDF.equals(namespaceURI))) {
                            if ("datatype".equals(localName) && XMPConst.NS_RDF.equals(namespaceURI)) {
                                vcif(xMPMetaImpl, xMPNode, nodeItem, z);
                            } else if ("parseType".equals(localName) && XMPConst.NS_RDF.equals(namespaceURI)) {
                                if ("Literal".equals(nodeValue)) {
                                    throw new XMPException("ParseTypeLiteral property element not allowed", 203);
                                }
                                if (!"Resource".equals(nodeValue)) {
                                    if (!"Collection".equals(nodeValue)) {
                                        throw new XMPException("ParseTypeOther property element not allowed", 203);
                                    }
                                    throw new XMPException("ParseTypeCollection property element not allowed", 203);
                                }
                                XMPNode xMPNodeVcdo = vcdo(xMPMetaImpl, xMPNode, nodeItem, "", z);
                                xMPNodeVcdo.getOptions().setStruct(true);
                                for (int i4 = 0; i4 < nodeItem.getAttributes().getLength(); i4++) {
                                    Node nodeItem4 = nodeItem.getAttributes().item(i4);
                                    if (!"xmlns".equals(nodeItem4.getPrefix()) && (nodeItem4.getPrefix() != null || !"xmlns".equals(nodeItem4.getNodeName()))) {
                                        String localName2 = nodeItem4.getLocalName();
                                        String namespaceURI2 = nodeItem4.getNamespaceURI();
                                        if (XMPConst.XML_LANG.equals(nodeItem4.getNodeName())) {
                                            vcdo(xMPNodeVcdo, XMPConst.XML_LANG, nodeItem4.getNodeValue());
                                        } else if (!XMPConst.NS_RDF.equals(namespaceURI2) || (!"ID".equals(localName2) && !"parseType".equals(localName2))) {
                                            throw new XMPException("Invalid attribute for ParseTypeResource property element", 202);
                                        }
                                    }
                                }
                                vcint(xMPMetaImpl, xMPNodeVcdo, nodeItem, false);
                                if (xMPNodeVcdo.getHasValueChild()) {
                                    vcdo(xMPNodeVcdo);
                                }
                            } else {
                                vcdo(xMPMetaImpl, xMPNode, nodeItem, z);
                            }
                        }
                    }
                    if (nodeItem.hasChildNodes()) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= nodeItem.getChildNodes().getLength()) {
                                vcif(xMPMetaImpl, xMPNode, nodeItem, z);
                                break;
                            }
                            if (nodeItem.getChildNodes().item(i5).getNodeType() == 3) {
                                i5++;
                            } else if (!z || !"iX:changes".equals(nodeItem.getNodeName())) {
                                XMPNode xMPNodeVcdo2 = vcdo(xMPMetaImpl, xMPNode, nodeItem, "", z);
                                for (int i6 = 0; i6 < nodeItem.getAttributes().getLength(); i6++) {
                                    Node nodeItem5 = nodeItem.getAttributes().item(i6);
                                    if (!"xmlns".equals(nodeItem5.getPrefix()) && (nodeItem5.getPrefix() != null || !"xmlns".equals(nodeItem5.getNodeName()))) {
                                        String localName3 = nodeItem5.getLocalName();
                                        String namespaceURI3 = nodeItem5.getNamespaceURI();
                                        if (XMPConst.XML_LANG.equals(nodeItem5.getNodeName())) {
                                            vcdo(xMPNodeVcdo2, XMPConst.XML_LANG, nodeItem5.getNodeValue());
                                        } else if (!"ID".equals(localName3) || !XMPConst.NS_RDF.equals(namespaceURI3)) {
                                            throw new XMPException("Invalid attribute for resource property element", 202);
                                        }
                                    }
                                }
                                boolean z3 = false;
                                for (int i7 = 0; i7 < nodeItem.getChildNodes().getLength(); i7++) {
                                    Node nodeItem6 = nodeItem.getChildNodes().item(i7);
                                    if (!vcif(nodeItem6)) {
                                        if (nodeItem6.getNodeType() != 1 || z3) {
                                            if (!z3) {
                                                throw new XMPException("Children of resource property element must be XML elements", 202);
                                            }
                                            throw new XMPException("Invalid child of resource property element", 202);
                                        }
                                        boolean zEquals = XMPConst.NS_RDF.equals(nodeItem6.getNamespaceURI());
                                        String localName4 = nodeItem6.getLocalName();
                                        if (zEquals && "Bag".equals(localName4)) {
                                            xMPNodeVcdo2.getOptions().setArray(true);
                                        } else if (zEquals && "Seq".equals(localName4)) {
                                            xMPNodeVcdo2.getOptions().setArray(true).setArrayOrdered(true);
                                        } else if (zEquals && "Alt".equals(localName4)) {
                                            xMPNodeVcdo2.getOptions().setArray(true).setArrayOrdered(true).setArrayAlternate(true);
                                        } else {
                                            boolean z4 = true;
                                            xMPNodeVcdo2.getOptions().setStruct(z4);
                                            if (!zEquals && !"Description".equals(localName4)) {
                                                String namespaceURI4 = nodeItem6.getNamespaceURI();
                                                if (namespaceURI4 == null) {
                                                    throw new XMPException("All XML elements must be in a namespace", 203);
                                                }
                                                vcdo(xMPNodeVcdo2, XMPConst.RDF_TYPE, namespaceURI4 + ShortcutConstants.SERVICES_SEPARATOR + localName4);
                                            }
                                        }
                                        vcfor(xMPMetaImpl, xMPNodeVcdo2, nodeItem6, false);
                                        if (xMPNodeVcdo2.getHasValueChild()) {
                                            vcdo(xMPNodeVcdo2);
                                            z2 = true;
                                        } else if (xMPNodeVcdo2.getOptions().isArrayAlternate()) {
                                            boolean z5 = XMPNodeUtils.vcdo;
                                            if (xMPNodeVcdo2.getOptions().isArrayAlternate() && xMPNodeVcdo2.hasChildren()) {
                                                Iterator itIterateChildren = xMPNodeVcdo2.iterateChildren();
                                                while (true) {
                                                    if (itIterateChildren.hasNext()) {
                                                        if (((XMPNode) itIterateChildren.next()).getOptions().getHasLanguage()) {
                                                            z2 = true;
                                                            xMPNodeVcdo2.getOptions().setArrayAltText(true);
                                                            XMPNodeUtils.vcif(xMPNodeVcdo2);
                                                            break;
                                                        }
                                                    } else {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                z2 = true;
                                            }
                                        } else {
                                            z2 = true;
                                        }
                                        z3 = z2;
                                    }
                                }
                                if (!z3) {
                                    throw new XMPException("Missing child of resource property element", 202);
                                }
                            }
                        }
                    } else {
                        vcdo(xMPMetaImpl, xMPNode, nodeItem, z);
                    }
                }
            }
        }
    }

    public static boolean vcif(Node node) throws DOMException {
        if (node.getNodeType() != 3) {
            return false;
        }
        String nodeValue = node.getNodeValue();
        for (int i = 0; i < nodeValue.length(); i++) {
            if (!Character.isWhitespace(nodeValue.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static XMPNode vcdo(XMPMetaImpl xMPMetaImpl, XMPNode xMPNode, Node node, String str, boolean z) throws XMPException {
        XMPSchemaRegistry schemaRegistry = XMPMetaFactory.getSchemaRegistry();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI != null) {
            if (XMPConst.NS_DC_DEPRECATED.equals(namespaceURI)) {
                namespaceURI = XMPConst.NS_DC;
            }
            String namespacePrefix = schemaRegistry.getNamespacePrefix(namespaceURI);
            if (namespacePrefix == null) {
                namespacePrefix = schemaRegistry.registerNamespace(namespaceURI, node.getPrefix() != null ? node.getPrefix() : DEFAULT_PREFIX);
            }
            String str2 = namespacePrefix + node.getLocalName();
            PropertyOptions propertyOptions = new PropertyOptions();
            boolean z2 = false;
            if (z) {
                xMPNode = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), namespaceURI, DEFAULT_PREFIX, true);
                xMPNode.setImplicit(false);
                if (schemaRegistry.findAlias(str2) != null) {
                    xMPMetaImpl.getRoot().setHasAliases(true);
                    xMPNode.setHasAliases(true);
                    z2 = true;
                }
            }
            boolean zEquals = "rdf:li".equals(str2);
            boolean zEquals2 = "rdf:value".equals(str2);
            XMPNode xMPNode2 = new XMPNode(str2, str, propertyOptions);
            xMPNode2.setAlias(z2);
            if (!zEquals2) {
                xMPNode.addChild(xMPNode2);
            } else {
                xMPNode.addChild(1, xMPNode2);
            }
            if (zEquals2) {
                if (!z && xMPNode.getOptions().isStruct()) {
                    xMPNode.setHasValueChild(true);
                } else {
                    throw new XMPException("Misplaced rdf:value element", 202);
                }
            }
            if (zEquals) {
                if (xMPNode.getOptions().isArray()) {
                    xMPNode2.setName(XMPConst.ARRAY_ITEM_NAME);
                } else {
                    throw new XMPException("Misplaced rdf:li element", 202);
                }
            }
            return xMPNode2;
        }
        throw new XMPException("XML namespace required for all elements and attributes", 202);
    }

    public static void vcdo(XMPNode xMPNode, String str, String str2) throws XMPException {
        if (XMPConst.XML_LANG.equals(str)) {
            str2 = Utils.normalizeLangValue(str2);
        }
        xMPNode.addQualifier(new XMPNode(str, str2, null));
    }

    public static void vcdo(XMPNode xMPNode) throws XMPException {
        boolean z = vcdo;
        if (!z && (!xMPNode.getOptions().isStruct() || !xMPNode.hasChildren())) {
            throw new AssertionError();
        }
        XMPNode child = xMPNode.getChild(1);
        if (!z && !"rdf:value".equals(child.getName())) {
            throw new AssertionError();
        }
        if (child.getOptions().getHasLanguage()) {
            if (!xMPNode.getOptions().getHasLanguage()) {
                XMPNode qualifier = child.getQualifier(1);
                child.removeQualifier(qualifier);
                xMPNode.addQualifier(qualifier);
            } else {
                throw new XMPException("Redundant xml:lang for rdf:value element", 203);
            }
        }
        for (int i = 1; i <= child.getQualifierLength(); i++) {
            xMPNode.addQualifier(child.getQualifier(i));
        }
        for (int i2 = 2; i2 <= xMPNode.getChildrenLength(); i2++) {
            xMPNode.addQualifier(xMPNode.getChild(i2));
        }
        if (!vcdo && !xMPNode.getOptions().isStruct() && !xMPNode.getHasValueChild()) {
            throw new AssertionError();
        }
        xMPNode.setHasValueChild(false);
        xMPNode.getOptions().setStruct(false);
        xMPNode.getOptions().mergeWith(child.getOptions());
        xMPNode.setValue(child.getValue());
        xMPNode.removeChildren();
        Iterator itIterateChildren = child.iterateChildren();
        while (itIterateChildren.hasNext()) {
            xMPNode.addChild((XMPNode) itIterateChildren.next());
        }
    }

    public static int vcdo(Node node) {
        String localName = node.getLocalName();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null && (("about".equals(localName) || "ID".equals(localName)) && (node instanceof Attr) && XMPConst.NS_RDF.equals(((Attr) node).getOwnerElement().getNamespaceURI()))) {
            namespaceURI = XMPConst.NS_RDF;
        }
        if (!XMPConst.NS_RDF.equals(namespaceURI)) {
            return 0;
        }
        if ("li".equals(localName)) {
            return 9;
        }
        if ("parseType".equals(localName)) {
            return 4;
        }
        if ("Description".equals(localName)) {
            return 8;
        }
        if ("about".equals(localName)) {
            return 3;
        }
        if ("resource".equals(localName)) {
            return 5;
        }
        if ("RDF".equals(localName)) {
            return 1;
        }
        if ("ID".equals(localName)) {
            return 2;
        }
        if ("nodeID".equals(localName)) {
            return 6;
        }
        if ("datatype".equals(localName)) {
            return 7;
        }
        if ("aboutEach".equals(localName)) {
            return 10;
        }
        if ("aboutEachPrefix".equals(localName)) {
            return 11;
        }
        return "bagID".equals(localName) ? 12 : 0;
    }
}
