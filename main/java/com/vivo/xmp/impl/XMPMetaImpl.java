package com.vivo.xmp.impl;

import com.vivo.xmp.XMPConst;
import com.vivo.xmp.XMPDateTime;
import com.vivo.xmp.XMPDateTimeFactory;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPIterator;
import com.vivo.xmp.XMPMeta;
import com.vivo.xmp.XMPPathFactory;
import com.vivo.xmp.XMPUtils;
import com.vivo.xmp.impl.xpath.XMPPath;
import com.vivo.xmp.impl.xpath.XMPPathParser;
import com.vivo.xmp.options.IteratorOptions;
import com.vivo.xmp.options.ParseOptions;
import com.vivo.xmp.options.PropertyOptions;
import com.vivo.xmp.properties.XMPProperty;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes5.dex */
public class XMPMetaImpl implements XMPMeta, XMPConst {
    public static final /* synthetic */ boolean vcfor = true;
    public final XMPNode vcdo;
    public String vcif;

    /* renamed from: com.vivo.xmp.impl.XMPMetaImpl$1 */
    public class AnonymousClass1 implements XMPProperty {
        public AnonymousClass1() {
        }

        @Override // com.vivo.xmp.properties.XMPProperty
        public String getLanguage() {
            return xMPNode.getQualifier(1).getValue();
        }

        @Override // com.vivo.xmp.properties.XMPProperty
        public PropertyOptions getOptions() {
            return xMPNode.getOptions();
        }

        @Override // com.vivo.xmp.properties.XMPProperty
        public Object getValue() {
            return xMPNode.getValue();
        }

        public String toString() {
            return xMPNode.getValue().toString();
        }
    }

    /* renamed from: com.vivo.xmp.impl.XMPMetaImpl$2 */
    class AnonymousClass2 implements XMPProperty {
        public final /* synthetic */ Object vcdo;
        public final /* synthetic */ XMPNode vcif;

        public AnonymousClass2(Object obj, XMPNode xMPNode) {
            obj = obj;
            xMPNode = xMPNode;
        }

        @Override // com.vivo.xmp.properties.XMPProperty
        public String getLanguage() {
            return null;
        }

        @Override // com.vivo.xmp.properties.XMPProperty
        public PropertyOptions getOptions() {
            return xMPNode.getOptions();
        }

        @Override // com.vivo.xmp.properties.XMPProperty
        public Object getValue() {
            return obj;
        }

        public String toString() {
            return obj.toString();
        }
    }

    public XMPMetaImpl() {
        this.vcif = null;
        this.vcdo = new XMPNode(null, null, null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void appendArrayItem(String str, String str2, PropertyOptions propertyOptions, String str3, PropertyOptions propertyOptions2) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertArrayName(str2);
        if (propertyOptions == null) {
            propertyOptions = new PropertyOptions();
        }
        if (!propertyOptions.isOnlyArrayOptions()) {
            throw new XMPException("Only array form flags allowed for arrayOptions", 103);
        }
        PropertyOptions propertyOptionsVcdo = XMPNodeUtils.vcdo(propertyOptions, (Object) null);
        XMPPath xMPPathExpandXPath = XMPPathParser.expandXPath(str, str2);
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, xMPPathExpandXPath, false, (PropertyOptions) null);
        if (xMPNodeVcdo != null) {
            if (!xMPNodeVcdo.getOptions().isArray()) {
                throw new XMPException("The named property is not an array", 102);
            }
        } else {
            if (!propertyOptionsVcdo.isArray()) {
                throw new XMPException("Explicit arrayOptions required to create new array", 103);
            }
            xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, xMPPathExpandXPath, true, propertyOptionsVcdo);
            if (xMPNodeVcdo == null) {
                throw new XMPException("Failure creating array node", 102);
            }
        }
        vcdo(xMPNodeVcdo, -1, str3, propertyOptions2, true);
    }

    @Override // com.vivo.xmp.XMPMeta
    public Object clone() {
        return new XMPMetaImpl((XMPNode) this.vcdo.clone());
    }

    @Override // com.vivo.xmp.XMPMeta
    public int countArrayItems(String str, String str2) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertArrayName(str2);
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null);
        if (xMPNodeVcdo == null) {
            return 0;
        }
        if (xMPNodeVcdo.getOptions().isArray()) {
            return xMPNodeVcdo.getChildrenLength();
        }
        throw new XMPException("The named property is not an array", 102);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void deleteArrayItem(String str, String str2, int i) {
        try {
            ParameterAsserts.assertSchemaNS(str);
            ParameterAsserts.assertArrayName(str2);
            deleteProperty(str, XMPPathFactory.composeArrayItemPath(str2, i));
        } catch (XMPException e) {
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public void deleteProperty(String str, String str2) {
        try {
            ParameterAsserts.assertSchemaNS(str);
            ParameterAsserts.assertPropName(str2);
            XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null);
            if (xMPNodeVcdo != null) {
                XMPNodeUtils.vcdo(xMPNodeVcdo);
            }
        } catch (XMPException e) {
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public void deleteQualifier(String str, String str2, String str3, String str4) {
        try {
            ParameterAsserts.assertSchemaNS(str);
            ParameterAsserts.assertPropName(str2);
            deleteProperty(str, str2 + XMPPathFactory.composeQualifierPath(str3, str4));
        } catch (XMPException e) {
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public void deleteStructField(String str, String str2, String str3, String str4) {
        try {
            ParameterAsserts.assertSchemaNS(str);
            ParameterAsserts.assertStructName(str2);
            deleteProperty(str, str2 + XMPPathFactory.composeStructFieldPath(str3, str4));
        } catch (XMPException e) {
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public boolean doesArrayItemExist(String str, String str2, int i) {
        try {
            ParameterAsserts.assertSchemaNS(str);
            ParameterAsserts.assertArrayName(str2);
            return doesPropertyExist(str, XMPPathFactory.composeArrayItemPath(str2, i));
        } catch (XMPException e) {
            return false;
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public boolean doesPropertyExist(String str, String str2) {
        try {
            ParameterAsserts.assertSchemaNS(str);
            ParameterAsserts.assertPropName(str2);
            return XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null) != null;
        } catch (XMPException e) {
            return false;
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public boolean doesQualifierExist(String str, String str2, String str3, String str4) {
        try {
            ParameterAsserts.assertSchemaNS(str);
            ParameterAsserts.assertPropName(str2);
            return doesPropertyExist(str, str2 + XMPPathFactory.composeQualifierPath(str3, str4));
        } catch (XMPException e) {
            return false;
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public boolean doesStructFieldExist(String str, String str2, String str3, String str4) {
        try {
            ParameterAsserts.assertSchemaNS(str);
            ParameterAsserts.assertStructName(str2);
            return doesPropertyExist(str, str2 + XMPPathFactory.composeStructFieldPath(str3, str4));
        } catch (XMPException e) {
            return false;
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public String dumpObject() {
        return getRoot().dumpNode(true);
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPProperty getArrayItem(String str, String str2, int i) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertArrayName(str2);
        return getProperty(str, XMPPathFactory.composeArrayItemPath(str2, i));
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPProperty getLocalizedText(String str, String str2, String str3, String str4) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertArrayName(str2);
        ParameterAsserts.assertSpecificLang(str4);
        String strNormalizeLangValue = str3 != null ? Utils.normalizeLangValue(str3) : null;
        String strNormalizeLangValue2 = Utils.normalizeLangValue(str4);
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null);
        if (xMPNodeVcdo == null) {
            return null;
        }
        Object[] objArrVcif = XMPNodeUtils.vcif(xMPNodeVcdo, strNormalizeLangValue, strNormalizeLangValue2);
        int iIntValue = ((Integer) objArrVcif[0]).intValue();
        XMPNode xMPNode = (XMPNode) objArrVcif[1];
        if (iIntValue != 0) {
            return new XMPProperty() { // from class: com.vivo.xmp.impl.XMPMetaImpl.1
                public AnonymousClass1() {
                }

                @Override // com.vivo.xmp.properties.XMPProperty
                public String getLanguage() {
                    return xMPNode.getQualifier(1).getValue();
                }

                @Override // com.vivo.xmp.properties.XMPProperty
                public PropertyOptions getOptions() {
                    return xMPNode.getOptions();
                }

                @Override // com.vivo.xmp.properties.XMPProperty
                public Object getValue() {
                    return xMPNode.getValue();
                }

                public String toString() {
                    return xMPNode.getValue().toString();
                }
            };
        }
        return null;
    }

    @Override // com.vivo.xmp.XMPMeta
    public String getObjectName() {
        return this.vcdo.getName() != null ? this.vcdo.getName() : "";
    }

    @Override // com.vivo.xmp.XMPMeta
    public String getPacketHeader() {
        return this.vcif;
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPProperty getProperty(String str, String str2) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertPropName(str2);
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null);
        if (xMPNodeVcdo != null) {
            return new XMPProperty() { // from class: com.vivo.xmp.impl.XMPMetaImpl.2
                public final /* synthetic */ Object vcdo;
                public final /* synthetic */ XMPNode vcif;

                public AnonymousClass2(Object obj, XMPNode xMPNodeVcdo2) {
                    obj = obj;
                    xMPNode = xMPNodeVcdo2;
                }

                @Override // com.vivo.xmp.properties.XMPProperty
                public String getLanguage() {
                    return null;
                }

                @Override // com.vivo.xmp.properties.XMPProperty
                public PropertyOptions getOptions() {
                    return xMPNode.getOptions();
                }

                @Override // com.vivo.xmp.properties.XMPProperty
                public Object getValue() {
                    return obj;
                }

                public String toString() {
                    return obj.toString();
                }
            };
        }
        return null;
    }

    @Override // com.vivo.xmp.XMPMeta
    public byte[] getPropertyBase64(String str, String str2) throws XMPException {
        return (byte[]) vcdo(str, str2, 7);
    }

    @Override // com.vivo.xmp.XMPMeta
    public Boolean getPropertyBoolean(String str, String str2) throws XMPException {
        return (Boolean) vcdo(str, str2, 1);
    }

    @Override // com.vivo.xmp.XMPMeta
    public Calendar getPropertyCalendar(String str, String str2) throws XMPException {
        return (Calendar) vcdo(str, str2, 6);
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPDateTime getPropertyDate(String str, String str2) throws XMPException {
        return (XMPDateTime) vcdo(str, str2, 5);
    }

    @Override // com.vivo.xmp.XMPMeta
    public Double getPropertyDouble(String str, String str2) throws XMPException {
        return (Double) vcdo(str, str2, 4);
    }

    @Override // com.vivo.xmp.XMPMeta
    public Integer getPropertyInteger(String str, String str2) throws XMPException {
        return (Integer) vcdo(str, str2, 2);
    }

    @Override // com.vivo.xmp.XMPMeta
    public Long getPropertyLong(String str, String str2) throws XMPException {
        return (Long) vcdo(str, str2, 3);
    }

    @Override // com.vivo.xmp.XMPMeta
    public String getPropertyString(String str, String str2) throws XMPException {
        return (String) vcdo(str, str2, 0);
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPProperty getQualifier(String str, String str2, String str3, String str4) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertPropName(str2);
        return getProperty(str, str2 + XMPPathFactory.composeQualifierPath(str3, str4));
    }

    public XMPNode getRoot() {
        return this.vcdo;
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPProperty getStructField(String str, String str2, String str3, String str4) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertStructName(str2);
        return getProperty(str, str2 + XMPPathFactory.composeStructFieldPath(str3, str4));
    }

    @Override // com.vivo.xmp.XMPMeta
    public void insertArrayItem(String str, String str2, int i, String str3, PropertyOptions propertyOptions) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertArrayName(str2);
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null);
        if (xMPNodeVcdo == null) {
            throw new XMPException("Specified array does not exist", 102);
        }
        vcdo(xMPNodeVcdo, i, str3, propertyOptions, true);
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPIterator iterator() throws XMPException {
        return iterator(null, null, null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void normalize(ParseOptions parseOptions) throws XMPException {
        if (parseOptions == null) {
            parseOptions = new ParseOptions();
        }
        XMPNormalizer.vcdo(this, parseOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setArrayItem(String str, String str2, int i, String str3, PropertyOptions propertyOptions) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertArrayName(str2);
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null);
        if (xMPNodeVcdo == null) {
            throw new XMPException("Specified array does not exist", 102);
        }
        vcdo(xMPNodeVcdo, i, str3, propertyOptions, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0099, code lost:
    
        throw new com.vivo.xmp.XMPException("Language qualifier must be first", 102);
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // com.vivo.xmp.XMPMeta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setLocalizedText(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, com.vivo.xmp.options.PropertyOptions r13) throws com.vivo.xmp.XMPException {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.xmp.impl.XMPMetaImpl.setLocalizedText(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.vivo.xmp.options.PropertyOptions):void");
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setObjectName(String str) {
        this.vcdo.setName(str);
    }

    public void setPacketHeader(String str) {
        this.vcif = str;
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setProperty(String str, String str2, Object obj, PropertyOptions propertyOptions) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertPropName(str2);
        PropertyOptions propertyOptionsVcdo = XMPNodeUtils.vcdo(propertyOptions, obj);
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), true, propertyOptionsVcdo);
        if (xMPNodeVcdo == null) {
            throw new XMPException("Specified property does not exist", 102);
        }
        vcdo(xMPNodeVcdo, obj, propertyOptionsVcdo, false);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyBase64(String str, String str2, byte[] bArr, PropertyOptions propertyOptions) throws XMPException {
        setProperty(str, str2, bArr, propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyBoolean(String str, String str2, boolean z, PropertyOptions propertyOptions) throws XMPException {
        setProperty(str, str2, z ? XMPConst.TRUESTR : XMPConst.FALSESTR, propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyCalendar(String str, String str2, Calendar calendar, PropertyOptions propertyOptions) throws XMPException {
        setProperty(str, str2, calendar, propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyDate(String str, String str2, XMPDateTime xMPDateTime, PropertyOptions propertyOptions) throws XMPException {
        setProperty(str, str2, xMPDateTime, propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyDouble(String str, String str2, double d, PropertyOptions propertyOptions) throws XMPException {
        setProperty(str, str2, new Double(d), propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyInteger(String str, String str2, int i, PropertyOptions propertyOptions) throws XMPException {
        setProperty(str, str2, new Integer(i), propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyLong(String str, String str2, long j, PropertyOptions propertyOptions) throws XMPException {
        setProperty(str, str2, new Long(j), propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setQualifier(String str, String str2, String str3, String str4, String str5, PropertyOptions propertyOptions) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertPropName(str2);
        if (!doesPropertyExist(str, str2)) {
            throw new XMPException("Specified property does not exist!", 102);
        }
        setProperty(str, str2 + XMPPathFactory.composeQualifierPath(str3, str4), str5, propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setStructField(String str, String str2, String str3, String str4, String str5, PropertyOptions propertyOptions) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertStructName(str2);
        setProperty(str, str2 + XMPPathFactory.composeStructFieldPath(str3, str4), str5, propertyOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void sort() {
        this.vcdo.sort();
    }

    public final Object vcdo(String str, String str2, int i) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertPropName(str2);
        XMPNode xMPNodeVcdo = XMPNodeUtils.vcdo(this.vcdo, XMPPathParser.expandXPath(str, str2), false, (PropertyOptions) null);
        if (xMPNodeVcdo == null) {
            return null;
        }
        if (i == 0 || !xMPNodeVcdo.getOptions().isCompositeProperty()) {
            return vcdo(i, xMPNodeVcdo);
        }
        throw new XMPException("Property must be simple when a value type is requested", 102);
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPIterator iterator(IteratorOptions iteratorOptions) throws XMPException {
        return iterator(null, null, iteratorOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyBase64(String str, String str2, byte[] bArr) throws XMPException {
        setProperty(str, str2, bArr, null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyBoolean(String str, String str2, boolean z) throws XMPException {
        setProperty(str, str2, z ? XMPConst.TRUESTR : XMPConst.FALSESTR, null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyCalendar(String str, String str2, Calendar calendar) throws XMPException {
        setProperty(str, str2, calendar, null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyDate(String str, String str2, XMPDateTime xMPDateTime) throws XMPException {
        setProperty(str, str2, xMPDateTime, null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyDouble(String str, String str2, double d) throws XMPException {
        setProperty(str, str2, new Double(d), null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyInteger(String str, String str2, int i) throws XMPException {
        setProperty(str, str2, new Integer(i), null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setPropertyLong(String str, String str2, long j) throws XMPException {
        setProperty(str, str2, new Long(j), null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public XMPIterator iterator(String str, String str2, IteratorOptions iteratorOptions) throws XMPException {
        return new XMPIteratorImpl(this, str, str2, iteratorOptions);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setStructField(String str, String str2, String str3, String str4, String str5) throws XMPException {
        setStructField(str, str2, str3, str4, str5, null);
    }

    public XMPMetaImpl(XMPNode xMPNode) {
        this.vcif = null;
        this.vcdo = xMPNode;
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setQualifier(String str, String str2, String str3, String str4, String str5) throws XMPException {
        setQualifier(str, str2, str3, str4, str5, null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void insertArrayItem(String str, String str2, int i, String str3) throws XMPException {
        insertArrayItem(str, str2, i, str3, null);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setArrayItem(String str, String str2, int i, String str3) throws XMPException {
        setArrayItem(str, str2, i, str3, null);
    }

    public static void vcdo(XMPNode xMPNode, int i, String str, PropertyOptions propertyOptions, boolean z) throws XMPException {
        XMPNode xMPNode2 = new XMPNode(XMPConst.ARRAY_ITEM_NAME, null);
        PropertyOptions propertyOptionsVcdo = XMPNodeUtils.vcdo(propertyOptions, str);
        int childrenLength = z ? xMPNode.getChildrenLength() + 1 : xMPNode.getChildrenLength();
        if (i == -1) {
            i = childrenLength;
        }
        if (1 <= i && i <= childrenLength) {
            if (!z) {
                xMPNode.removeChild(i);
            }
            xMPNode.addChild(i, xMPNode2);
            vcdo(xMPNode2, str, propertyOptionsVcdo, false);
            return;
        }
        throw new XMPException("Array index out of bounds", 104);
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setProperty(String str, String str2, Object obj) throws XMPException {
        setProperty(str, str2, obj, null);
    }

    public static void vcdo(XMPNode xMPNode, Object obj, PropertyOptions propertyOptions, boolean z) throws XMPException {
        String string;
        if (z) {
            xMPNode.clear();
        }
        xMPNode.getOptions().mergeWith(propertyOptions);
        if (!xMPNode.getOptions().isCompositeProperty()) {
            boolean z2 = XMPNodeUtils.vcdo;
            String string2 = null;
            if (obj == null) {
                string = null;
            } else if (obj instanceof Boolean) {
                string = XMPUtils.convertFromBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                string = XMPUtils.convertFromInteger(((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                string = XMPUtils.convertFromLong(((Long) obj).longValue());
            } else if (obj instanceof Double) {
                string = XMPUtils.convertFromDouble(((Double) obj).doubleValue());
            } else if (obj instanceof XMPDateTime) {
                string = XMPUtils.convertFromDate((XMPDateTime) obj);
            } else if (obj instanceof GregorianCalendar) {
                string = XMPUtils.convertFromDate(XMPDateTimeFactory.createFromCalendar((GregorianCalendar) obj));
            } else if (obj instanceof byte[]) {
                string = XMPUtils.encodeBase64((byte[]) obj);
            } else {
                string = obj.toString();
            }
            if (string != null) {
                int i = Utils.UUID_SEGMENT_COUNT;
                StringBuffer stringBuffer = new StringBuffer(string);
                for (int i2 = 0; i2 < stringBuffer.length(); i2++) {
                    if (Utils.vcdo(stringBuffer.charAt(i2))) {
                        stringBuffer.setCharAt(i2, ' ');
                    }
                }
                string2 = stringBuffer.toString();
            }
            if (xMPNode.getOptions().isQualifier() && XMPConst.XML_LANG.equals(xMPNode.getName())) {
                xMPNode.setValue(Utils.normalizeLangValue(string2));
                return;
            } else {
                xMPNode.setValue(string2);
                return;
            }
        }
        if (obj != null && obj.toString().length() > 0) {
            throw new XMPException("Composite nodes can't have values", 102);
        }
        xMPNode.removeChildren();
    }

    @Override // com.vivo.xmp.XMPMeta
    public void appendArrayItem(String str, String str2, String str3) throws XMPException {
        appendArrayItem(str, str2, null, str3, null);
    }

    public static Object vcdo(int i, XMPNode xMPNode) {
        String value = xMPNode.getValue();
        switch (i) {
            case 1:
                return new Boolean(XMPUtils.convertToBoolean(value));
            case 2:
                return new Integer(XMPUtils.convertToInteger(value));
            case 3:
                return new Long(XMPUtils.convertToLong(value));
            case 4:
                return new Double(XMPUtils.convertToDouble(value));
            case 5:
                return XMPUtils.convertToDate(value);
            case 6:
                return XMPUtils.convertToDate(value).getCalendar();
            case 7:
                return XMPUtils.decodeBase64(value);
            default:
                if (value == null && !xMPNode.getOptions().isCompositeProperty()) {
                    return "";
                }
                return value;
        }
    }

    @Override // com.vivo.xmp.XMPMeta
    public void setLocalizedText(String str, String str2, String str3, String str4, String str5) throws XMPException {
        setLocalizedText(str, str2, str3, str4, str5, null);
    }
}
