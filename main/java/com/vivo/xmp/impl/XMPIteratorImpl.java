package com.vivo.xmp.impl;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPIterator;
import com.vivo.xmp.impl.xpath.XMPPath;
import com.vivo.xmp.impl.xpath.XMPPathParser;
import com.vivo.xmp.options.IteratorOptions;
import com.vivo.xmp.options.PropertyOptions;
import com.vivo.xmp.properties.XMPPropertyInfo;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes5.dex */
public class XMPIteratorImpl implements XMPIterator {
    public final IteratorOptions vcdo;
    public boolean vcfor = false;
    public String vcif;
    public final Iterator vcint;

    public class NodeIteratorChildren extends NodeIterator {
        public final String vcchar;
        public final Iterator vcelse;
        public int vcgoto;

        public NodeIteratorChildren(XMPNode xMPNode, String str) {
            super();
            this.vcgoto = 0;
            if (xMPNode.getOptions().isSchemaNode()) {
                XMPIteratorImpl.this.vcif = xMPNode.getName();
            }
            this.vcchar = vcdo(xMPNode, str, 1);
            this.vcelse = xMPNode.iterateChildren();
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
        @Override // com.vivo.xmp.impl.XMPIteratorImpl.NodeIterator, java.util.Iterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean hasNext() {
            /*
                r6 = this;
                com.vivo.xmp.properties.XMPPropertyInfo r0 = r6.vcbyte
                r1 = 1
                if (r0 == 0) goto L6
                return r1
            L6:
                com.vivo.xmp.impl.XMPIteratorImpl r0 = com.vivo.xmp.impl.XMPIteratorImpl.this
                boolean r0 = r0.vcfor
                r2 = 0
                if (r0 == 0) goto Le
                return r2
            Le:
                java.util.Iterator r0 = r6.vcelse
                boolean r0 = r0.hasNext()
                if (r0 == 0) goto L78
                java.util.Iterator r0 = r6.vcelse
                java.lang.Object r0 = r0.next()
                com.vivo.xmp.impl.XMPNode r0 = (com.vivo.xmp.impl.XMPNode) r0
                int r2 = r6.vcgoto
                int r2 = r2 + r1
                r6.vcgoto = r2
                com.vivo.xmp.options.PropertyOptions r2 = r0.getOptions()
                boolean r2 = r2.isSchemaNode()
                r3 = 0
                if (r2 == 0) goto L37
                com.vivo.xmp.impl.XMPIteratorImpl r2 = com.vivo.xmp.impl.XMPIteratorImpl.this
                java.lang.String r4 = r0.getName()
                r2.vcif = r4
                goto L46
            L37:
                com.vivo.xmp.impl.XMPNode r2 = r0.getParent()
                if (r2 == 0) goto L46
                java.lang.String r2 = r6.vcchar
                int r4 = r6.vcgoto
                java.lang.String r2 = r6.vcdo(r0, r2, r4)
                goto L47
            L46:
                r2 = r3
            L47:
                com.vivo.xmp.impl.XMPIteratorImpl r4 = com.vivo.xmp.impl.XMPIteratorImpl.this
                com.vivo.xmp.options.IteratorOptions r4 = r4.vcdo
                boolean r4 = r4.isJustLeafnodes()
                if (r4 == 0) goto L5d
                boolean r4 = r0.hasChildren()
                if (r4 != 0) goto L58
                goto L5d
            L58:
                boolean r0 = r6.hasNext()
                return r0
            L5d:
                com.vivo.xmp.impl.XMPIteratorImpl r4 = com.vivo.xmp.impl.XMPIteratorImpl.this
                java.lang.String r4 = r4.vcif
                com.vivo.xmp.options.PropertyOptions r5 = r0.getOptions()
                boolean r5 = r5.isSchemaNode()
                if (r5 == 0) goto L6c
                goto L70
            L6c:
                java.lang.String r3 = r0.getValue()
            L70:
                com.vivo.xmp.impl.XMPIteratorImpl$NodeIterator$1 r5 = new com.vivo.xmp.impl.XMPIteratorImpl$NodeIterator$1
                r5.<init>(r4, r2, r3, r0)
                r6.vcbyte = r5
                return r1
            L78:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.vivo.xmp.impl.XMPIteratorImpl.NodeIteratorChildren.hasNext():boolean");
        }
    }

    public XMPIteratorImpl(XMPMetaImpl xMPMetaImpl, String str, String str2, IteratorOptions iteratorOptions) throws XMPException {
        XMPNode xMPNodeVcdo;
        String string = null;
        this.vcif = null;
        this.vcint = null;
        this.vcdo = iteratorOptions == null ? new IteratorOptions() : iteratorOptions;
        boolean z = str != null && str.length() > 0;
        boolean z2 = str2 != null && str2.length() > 0;
        if (!z && !z2) {
            xMPNodeVcdo = xMPMetaImpl.getRoot();
        } else if (z && z2) {
            XMPPath xMPPathExpandXPath = XMPPathParser.expandXPath(str, str2);
            XMPPath xMPPath = new XMPPath();
            for (int i = 0; i < xMPPathExpandXPath.size() - 1; i++) {
                xMPPath.add(xMPPathExpandXPath.getSegment(i));
            }
            xMPNodeVcdo = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), xMPPathExpandXPath, false, (PropertyOptions) null);
            this.vcif = str;
            string = xMPPath.toString();
        } else {
            if (!z || z2) {
                throw new XMPException("Schema namespace URI is required", 101);
            }
            xMPNodeVcdo = XMPNodeUtils.vcdo(xMPMetaImpl.getRoot(), str, (String) null, false);
        }
        if (xMPNodeVcdo == null) {
            this.vcint = Collections.EMPTY_LIST.iterator();
        } else if (this.vcdo.isJustChildren()) {
            this.vcint = new NodeIteratorChildren(xMPNodeVcdo, string);
        } else {
            this.vcint = new NodeIterator(xMPNodeVcdo, string, 1);
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.vcint.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.vcint.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("The XMPIterator does not support remove().");
    }

    @Override // com.vivo.xmp.XMPIterator
    public void skipSiblings() {
        skipSubtree();
        this.vcfor = true;
    }

    @Override // com.vivo.xmp.XMPIterator
    public void skipSubtree() {
    }

    public class NodeIterator implements Iterator {
        public XMPPropertyInfo vcbyte;
        public int vcdo;
        public final String vcfor;
        public final XMPNode vcif;
        public Iterator vcint;
        public int vcnew;
        public Iterator vctry;

        /* renamed from: com.vivo.xmp.impl.XMPIteratorImpl$NodeIterator$1, reason: invalid class name */
        class AnonymousClass1 implements XMPPropertyInfo {
            public final /* synthetic */ String vcdo;
            public final /* synthetic */ Object vcfor;
            public final /* synthetic */ String vcif;
            public final /* synthetic */ XMPNode vcint;

            public AnonymousClass1(String str, String str2, String str3, XMPNode xMPNode) {
                this.vcdo = str;
                this.vcif = str2;
                this.vcfor = str3;
                this.vcint = xMPNode;
            }

            @Override // com.vivo.xmp.properties.XMPProperty
            public String getLanguage() {
                return null;
            }

            @Override // com.vivo.xmp.properties.XMPPropertyInfo
            public String getNamespace() {
                return this.vcdo;
            }

            @Override // com.vivo.xmp.properties.XMPPropertyInfo, com.vivo.xmp.properties.XMPProperty
            public PropertyOptions getOptions() {
                return this.vcint.getOptions();
            }

            @Override // com.vivo.xmp.properties.XMPPropertyInfo
            public String getPath() {
                return this.vcif;
            }

            @Override // com.vivo.xmp.properties.XMPPropertyInfo, com.vivo.xmp.properties.XMPProperty
            public Object getValue() {
                return this.vcfor;
            }
        }

        public NodeIterator() {
            this.vcdo = 0;
            this.vcint = null;
            this.vcnew = 0;
            this.vctry = Collections.EMPTY_LIST.iterator();
            this.vcbyte = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.vcbyte != null) {
                return true;
            }
            int i = this.vcdo;
            if (i == 0) {
                this.vcdo = 1;
                if (this.vcif.getParent() == null || (XMPIteratorImpl.this.vcdo.isJustLeafnodes() && this.vcif.hasChildren())) {
                    return hasNext();
                }
                XMPNode xMPNode = this.vcif;
                this.vcbyte = new AnonymousClass1(XMPIteratorImpl.this.vcif, this.vcfor, xMPNode.getOptions().isSchemaNode() ? null : xMPNode.getValue(), xMPNode);
                return true;
            }
            if (i != 1) {
                if (this.vcint == null) {
                    this.vcint = this.vcif.iterateQualifier();
                }
                return vcdo(this.vcint);
            }
            if (this.vcint == null) {
                this.vcint = this.vcif.iterateChildren();
            }
            boolean zVcdo = vcdo(this.vcint);
            if (zVcdo || !this.vcif.hasQualifier() || XMPIteratorImpl.this.vcdo.isOmitQualifiers()) {
                return zVcdo;
            }
            this.vcdo = 2;
            this.vcint = null;
            return hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException("There are no more nodes to return");
            }
            XMPPropertyInfo xMPPropertyInfo = this.vcbyte;
            this.vcbyte = null;
            return xMPPropertyInfo;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public final boolean vcdo(Iterator it) {
            XMPIteratorImpl xMPIteratorImpl = XMPIteratorImpl.this;
            if (xMPIteratorImpl.vcfor) {
                xMPIteratorImpl.vcfor = false;
                this.vctry = Collections.EMPTY_LIST.iterator();
            }
            if (!this.vctry.hasNext() && it.hasNext()) {
                XMPNode xMPNode = (XMPNode) it.next();
                int i = this.vcnew + 1;
                this.vcnew = i;
                this.vctry = XMPIteratorImpl.this.new NodeIterator(xMPNode, this.vcfor, i);
            }
            if (!this.vctry.hasNext()) {
                return false;
            }
            this.vcbyte = (XMPPropertyInfo) this.vctry.next();
            return true;
        }

        public NodeIterator(XMPNode xMPNode, String str, int i) {
            this.vcdo = 0;
            this.vcint = null;
            this.vcnew = 0;
            this.vctry = Collections.EMPTY_LIST.iterator();
            this.vcbyte = null;
            this.vcif = xMPNode;
            this.vcdo = 0;
            if (xMPNode.getOptions().isSchemaNode()) {
                XMPIteratorImpl.this.vcif = xMPNode.getName();
            }
            this.vcfor = vcdo(xMPNode, str, i);
        }

        public final String vcdo(XMPNode xMPNode, String str, int i) {
            String name;
            String str2;
            if (xMPNode.getParent() == null || xMPNode.getOptions().isSchemaNode()) {
                return null;
            }
            if (xMPNode.getParent().getOptions().isArray()) {
                name = NavigationBarInflaterView.SIZE_MOD_START + String.valueOf(i) + NavigationBarInflaterView.SIZE_MOD_END;
                str2 = "";
            } else {
                name = xMPNode.getName();
                str2 = "/";
            }
            if (str == null || str.length() == 0) {
                return name;
            }
            if (XMPIteratorImpl.this.vcdo.isJustLeafname()) {
                return !name.startsWith("?") ? name : name.substring(1);
            }
            return str + str2 + name;
        }
    }
}
