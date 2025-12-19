package com.vivo.xmp.impl;

import com.vivo.xmp.XMPConst;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.options.PropertyOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes5.dex */
class XMPNode implements Comparable {
    public static final /* synthetic */ boolean vcgoto = true;
    public boolean vcbyte;
    public boolean vccase;
    public boolean vcchar;
    public String vcdo;
    public boolean vcelse;
    public XMPNode vcfor;
    public String vcif;
    public ArrayList vcint;
    public ArrayList vcnew;
    public PropertyOptions vctry;

    public XMPNode(String str, String str2, PropertyOptions propertyOptions) {
        this.vcint = null;
        this.vcnew = null;
        this.vcdo = str;
        this.vcif = str2;
        this.vctry = propertyOptions;
    }

    public void addChild(XMPNode xMPNode) throws XMPException {
        String name = xMPNode.getName();
        if (!XMPConst.ARRAY_ITEM_NAME.equals(name) && findChildByName(name) != null) {
            throw new XMPException("Duplicate property or field node '" + name + "'", 203);
        }
        xMPNode.vcfor = this;
        ((ArrayList) vcdo()).add(xMPNode);
    }

    public void addQualifier(XMPNode xMPNode) throws XMPException {
        String name = xMPNode.getName();
        if (!XMPConst.ARRAY_ITEM_NAME.equals(name) && findQualifierByName(name) != null) {
            throw new XMPException("Duplicate '" + name + "' qualifier", 203);
        }
        xMPNode.vcfor = this;
        xMPNode.getOptions().setQualifier(true);
        getOptions().setHasQualifiers(true);
        if (XMPConst.XML_LANG.equals(xMPNode.vcdo)) {
            this.vctry.setHasLanguage(true);
            vcif().add(0, xMPNode);
        } else if (!XMPConst.RDF_TYPE.equals(xMPNode.vcdo)) {
            vcif().add(xMPNode);
        } else {
            this.vctry.setHasType(true);
            vcif().add(this.vctry.getHasLanguage() ? 1 : 0, xMPNode);
        }
    }

    public void clear() {
        this.vctry = null;
        this.vcdo = null;
        this.vcif = null;
        this.vcint = null;
        this.vcnew = null;
    }

    public Object clone() {
        PropertyOptions propertyOptions;
        try {
            propertyOptions = new PropertyOptions(getOptions().getOptions());
        } catch (XMPException e) {
            propertyOptions = new PropertyOptions();
        }
        XMPNode xMPNode = new XMPNode(this.vcdo, this.vcif, propertyOptions);
        cloneSubtree(xMPNode);
        return xMPNode;
    }

    public void cloneSubtree(XMPNode xMPNode) {
        try {
            Iterator itIterateChildren = iterateChildren();
            while (itIterateChildren.hasNext()) {
                xMPNode.addChild((XMPNode) ((XMPNode) itIterateChildren.next()).clone());
            }
            Iterator itIterateQualifier = iterateQualifier();
            while (itIterateQualifier.hasNext()) {
                xMPNode.addQualifier((XMPNode) ((XMPNode) itIterateQualifier.next()).clone());
            }
        } catch (XMPException e) {
            if (!vcgoto) {
                throw new AssertionError();
            }
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return getOptions().isSchemaNode() ? this.vcif.compareTo(((XMPNode) obj).getValue()) : this.vcdo.compareTo(((XMPNode) obj).getName());
    }

    public String dumpNode(boolean z) {
        StringBuffer stringBuffer = new StringBuffer(512);
        vcdo(stringBuffer, z, 0, 0);
        return stringBuffer.toString();
    }

    public XMPNode findChildByName(String str) {
        List listVcdo = vcdo();
        if (listVcdo != null) {
            Iterator it = ((ArrayList) listVcdo).iterator();
            while (it.hasNext()) {
                XMPNode xMPNode = (XMPNode) it.next();
                if (xMPNode.getName().equals(str)) {
                    return xMPNode;
                }
            }
        }
        return null;
    }

    public XMPNode findQualifierByName(String str) {
        ArrayList arrayList = this.vcnew;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                XMPNode xMPNode = (XMPNode) it.next();
                if (xMPNode.getName().equals(str)) {
                    return xMPNode;
                }
            }
        }
        return null;
    }

    public XMPNode getChild(int i) {
        return (XMPNode) vcdo().get(i - 1);
    }

    public int getChildrenLength() {
        ArrayList arrayList = this.vcint;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public boolean getHasAliases() {
        return this.vccase;
    }

    public boolean getHasValueChild() {
        return this.vcelse;
    }

    public String getName() {
        return this.vcdo;
    }

    public PropertyOptions getOptions() {
        if (this.vctry == null) {
            this.vctry = new PropertyOptions();
        }
        return this.vctry;
    }

    public XMPNode getParent() {
        return this.vcfor;
    }

    public XMPNode getQualifier(int i) {
        return (XMPNode) vcif().get(i - 1);
    }

    public int getQualifierLength() {
        ArrayList arrayList = this.vcnew;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public List getUnmodifiableChildren() {
        return Collections.unmodifiableList(new ArrayList(vcdo()));
    }

    public String getValue() {
        return this.vcif;
    }

    public boolean hasChildren() {
        ArrayList arrayList = this.vcint;
        return arrayList != null && arrayList.size() > 0;
    }

    public boolean hasQualifier() {
        ArrayList arrayList = this.vcnew;
        return arrayList != null && arrayList.size() > 0;
    }

    public boolean isAlias() {
        return this.vcchar;
    }

    public boolean isImplicit() {
        return this.vcbyte;
    }

    public Iterator iterateChildren() {
        return this.vcint != null ? ((ArrayList) vcdo()).iterator() : Collections.EMPTY_LIST.listIterator();
    }

    public Iterator iterateQualifier() {
        if (this.vcnew == null) {
            return Collections.EMPTY_LIST.iterator();
        }
        final Iterator it = ((ArrayList) vcif()).iterator();
        return new Iterator() { // from class: com.vivo.xmp.impl.XMPNode.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return it.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("remove() is not allowed due to the internal contraints");
            }
        };
    }

    public void removeChild(int i) {
        ((ArrayList) vcdo()).remove(i - 1);
        if (this.vcint.isEmpty()) {
            this.vcint = null;
        }
    }

    public void removeChildren() {
        this.vcint = null;
    }

    public void removeQualifier(XMPNode xMPNode) {
        PropertyOptions options = getOptions();
        if (XMPConst.XML_LANG.equals(xMPNode.vcdo)) {
            options.setHasLanguage(false);
        } else if (XMPConst.RDF_TYPE.equals(xMPNode.vcdo)) {
            options.setHasType(false);
        }
        ((ArrayList) vcif()).remove(xMPNode);
        if (this.vcnew.isEmpty()) {
            options.setHasQualifiers(false);
            this.vcnew = null;
        }
    }

    public void removeQualifiers() {
        PropertyOptions options = getOptions();
        options.setHasQualifiers(false);
        options.setHasLanguage(false);
        options.setHasType(false);
        this.vcnew = null;
    }

    public void replaceChild(int i, XMPNode xMPNode) {
        xMPNode.vcfor = this;
        vcdo().set(i - 1, xMPNode);
    }

    public void setAlias(boolean z) {
        this.vcchar = z;
    }

    public void setHasAliases(boolean z) {
        this.vccase = z;
    }

    public void setHasValueChild(boolean z) {
        this.vcelse = z;
    }

    public void setImplicit(boolean z) {
        this.vcbyte = z;
    }

    public void setName(String str) {
        this.vcdo = str;
    }

    public void setOptions(PropertyOptions propertyOptions) {
        this.vctry = propertyOptions;
    }

    public void setValue(String str) {
        this.vcif = str;
    }

    public void sort() {
        if (hasQualifier()) {
            XMPNode[] xMPNodeArr = (XMPNode[]) ((ArrayList) vcif()).toArray(new XMPNode[getQualifierLength()]);
            int i = 0;
            while (xMPNodeArr.length > i && (XMPConst.XML_LANG.equals(xMPNodeArr[i].getName()) || XMPConst.RDF_TYPE.equals(xMPNodeArr[i].getName()))) {
                xMPNodeArr[i].sort();
                i++;
            }
            Arrays.sort(xMPNodeArr, i, xMPNodeArr.length);
            ListIterator listIterator = this.vcnew.listIterator();
            for (int i2 = 0; i2 < xMPNodeArr.length; i2++) {
                listIterator.next();
                listIterator.set(xMPNodeArr[i2]);
                xMPNodeArr[i2].sort();
            }
        }
        if (hasChildren()) {
            if (!getOptions().isArray()) {
                Collections.sort(this.vcint);
            }
            Iterator itIterateChildren = iterateChildren();
            while (itIterateChildren.hasNext()) {
                ((XMPNode) itIterateChildren.next()).sort();
            }
        }
    }

    public final void vcdo(StringBuffer stringBuffer, boolean z, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            stringBuffer.append('\t');
        }
        if (this.vcfor == null) {
            stringBuffer.append("ROOT NODE");
            String str = this.vcdo;
            if (str != null && str.length() > 0) {
                stringBuffer.append(" (");
                stringBuffer.append(this.vcdo);
                stringBuffer.append(')');
            }
        } else if (getOptions().isQualifier()) {
            stringBuffer.append('?');
            stringBuffer.append(this.vcdo);
        } else if (getParent().getOptions().isArray()) {
            stringBuffer.append('[');
            stringBuffer.append(i2);
            stringBuffer.append(']');
        } else {
            stringBuffer.append(this.vcdo);
        }
        String str2 = this.vcif;
        if (str2 != null && str2.length() > 0) {
            stringBuffer.append(" = \"");
            stringBuffer.append(this.vcif);
            stringBuffer.append('\"');
        }
        if (getOptions().containsOneOf(-1)) {
            stringBuffer.append("\t(");
            stringBuffer.append(getOptions().toString());
            stringBuffer.append(" : ");
            stringBuffer.append(getOptions().getOptionsString());
            stringBuffer.append(')');
        }
        stringBuffer.append('\n');
        if (z && hasQualifier()) {
            XMPNode[] xMPNodeArr = (XMPNode[]) ((ArrayList) vcif()).toArray(new XMPNode[getQualifierLength()]);
            int i5 = 0;
            while (xMPNodeArr.length > i5 && (XMPConst.XML_LANG.equals(xMPNodeArr[i5].getName()) || XMPConst.RDF_TYPE.equals(xMPNodeArr[i5].getName()))) {
                i5++;
            }
            Arrays.sort(xMPNodeArr, i5, xMPNodeArr.length);
            int i6 = 0;
            while (i6 < xMPNodeArr.length) {
                i6++;
                xMPNodeArr[i6].vcdo(stringBuffer, z, i + 2, i6);
            }
        }
        if (z && hasChildren()) {
            XMPNode[] xMPNodeArr2 = (XMPNode[]) ((ArrayList) vcdo()).toArray(new XMPNode[getChildrenLength()]);
            if (!getOptions().isArray()) {
                Arrays.sort(xMPNodeArr2);
            }
            while (i3 < xMPNodeArr2.length) {
                i3++;
                xMPNodeArr2[i3].vcdo(stringBuffer, z, i + 1, i3);
            }
        }
    }

    public final List vcif() {
        if (this.vcnew == null) {
            this.vcnew = new ArrayList(0);
        }
        return this.vcnew;
    }

    public void removeChild(XMPNode xMPNode) {
        ((ArrayList) vcdo()).remove(xMPNode);
        if (this.vcint.isEmpty()) {
            this.vcint = null;
        }
    }

    public void addChild(int i, XMPNode xMPNode) throws XMPException {
        String name = xMPNode.getName();
        if (!XMPConst.ARRAY_ITEM_NAME.equals(name) && findChildByName(name) != null) {
            throw new XMPException("Duplicate property or field node '" + name + "'", 203);
        }
        xMPNode.vcfor = this;
        ((ArrayList) vcdo()).add(i - 1, xMPNode);
    }

    public XMPNode(String str, PropertyOptions propertyOptions) {
        this(str, null, propertyOptions);
    }

    public final List vcdo() {
        if (this.vcint == null) {
            this.vcint = new ArrayList(0);
        }
        return this.vcint;
    }
}
