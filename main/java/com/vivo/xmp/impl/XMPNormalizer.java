package com.vivo.xmp.impl;

import com.vivo.xmp.XMPConst;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.options.PropertyOptions;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class XMPNormalizer {
    public static final HashMap vcdo = new HashMap();

    static {
        PropertyOptions propertyOptions = new PropertyOptions();
        propertyOptions.setArray(true);
        vcdo.put("dc:contributor", propertyOptions);
        vcdo.put("dc:language", propertyOptions);
        vcdo.put("dc:publisher", propertyOptions);
        vcdo.put("dc:relation", propertyOptions);
        vcdo.put("dc:subject", propertyOptions);
        vcdo.put("dc:type", propertyOptions);
        PropertyOptions propertyOptions2 = new PropertyOptions();
        propertyOptions2.setArray(true);
        propertyOptions2.setArrayOrdered(true);
        vcdo.put("dc:creator", propertyOptions2);
        vcdo.put("dc:date", propertyOptions2);
        PropertyOptions propertyOptions3 = new PropertyOptions();
        propertyOptions3.setArray(true);
        propertyOptions3.setArrayOrdered(true);
        propertyOptions3.setArrayAlternate(true);
        propertyOptions3.setArrayAltText(true);
        vcdo.put("dc:description", propertyOptions3);
        vcdo.put("dc:rights", propertyOptions3);
        vcdo.put("dc:title", propertyOptions3);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0353 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.vivo.xmp.impl.XMPMetaImpl vcdo(com.vivo.xmp.impl.XMPMetaImpl r19, com.vivo.xmp.options.ParseOptions r20) {
        /*
            Method dump skipped, instructions count: 1099
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.xmp.impl.XMPNormalizer.vcdo(com.vivo.xmp.impl.XMPMetaImpl, com.vivo.xmp.options.ParseOptions):com.vivo.xmp.impl.XMPMetaImpl");
    }

    public static void vcdo(XMPNode xMPNode) throws XMPException {
        if (xMPNode.getOptions().isArray()) {
            xMPNode.getOptions().setArrayOrdered(true).setArrayAlternate(true).setArrayAltText(true);
            Iterator itIterateChildren = xMPNode.iterateChildren();
            while (itIterateChildren.hasNext()) {
                XMPNode xMPNode2 = (XMPNode) itIterateChildren.next();
                if (xMPNode2.getOptions().isCompositeProperty()) {
                    itIterateChildren.remove();
                } else if (!xMPNode2.getOptions().getHasLanguage()) {
                    String value = xMPNode2.getValue();
                    if (value != null && value.length() != 0) {
                        xMPNode2.addQualifier(new XMPNode(XMPConst.XML_LANG, "x-repair", null));
                    } else {
                        itIterateChildren.remove();
                    }
                }
            }
        }
    }

    public static void vcdo(XMPNode xMPNode, XMPNode xMPNode2, boolean z) throws XMPException {
        if (xMPNode.getValue().equals(xMPNode2.getValue()) && xMPNode.getChildrenLength() == xMPNode2.getChildrenLength()) {
            if (!z && (!xMPNode.getName().equals(xMPNode2.getName()) || !xMPNode.getOptions().equals(xMPNode2.getOptions()) || xMPNode.getQualifierLength() != xMPNode2.getQualifierLength())) {
                throw new XMPException("Mismatch between alias and base nodes", 203);
            }
            Iterator itIterateChildren = xMPNode.iterateChildren();
            Iterator itIterateChildren2 = xMPNode2.iterateChildren();
            while (itIterateChildren.hasNext() && itIterateChildren2.hasNext()) {
                vcdo((XMPNode) itIterateChildren.next(), (XMPNode) itIterateChildren2.next(), false);
            }
            Iterator itIterateQualifier = xMPNode.iterateQualifier();
            Iterator itIterateQualifier2 = xMPNode2.iterateQualifier();
            while (itIterateQualifier.hasNext() && itIterateQualifier2.hasNext()) {
                vcdo((XMPNode) itIterateQualifier.next(), (XMPNode) itIterateQualifier2.next(), false);
            }
            return;
        }
        throw new XMPException("Mismatch between alias and base nodes", 203);
    }
}
