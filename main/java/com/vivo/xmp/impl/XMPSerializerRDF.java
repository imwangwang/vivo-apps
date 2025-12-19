package com.vivo.xmp.impl;

import android.telephony.PhoneNumberUtils;
import com.vivo.xmp.XMPConst;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPMeta;
import com.vivo.xmp.XMPMetaFactory;
import com.vivo.xmp.options.SerializeOptions;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class XMPSerializerRDF {
    public static final HashSet vcbyte = new HashSet(Arrays.asList(XMPConst.XML_LANG, "rdf:resource", "rdf:ID", "rdf:bagID", "rdf:nodeID"));
    public XMPMetaImpl vcdo;
    public OutputStreamWriter vcfor;
    public CountOutputStream vcif;
    public SerializeOptions vcint;
    public int vcnew = 1;
    public int vctry;

    public void serialize(XMPMeta xMPMeta, OutputStream outputStream, SerializeOptions serializeOptions) throws IOException, XMPException {
        try {
            this.vcif = new CountOutputStream(outputStream);
            this.vcfor = new OutputStreamWriter(this.vcif, serializeOptions.getEncoding());
            this.vcdo = (XMPMetaImpl) xMPMeta;
            this.vcint = serializeOptions;
            this.vctry = serializeOptions.getPadding();
            this.vcfor = new OutputStreamWriter(this.vcif, serializeOptions.getEncoding());
            vcdo();
            String strVcif = vcif();
            this.vcfor.flush();
            vcdo(strVcif.length());
            this.vcfor.write(strVcif);
            this.vcfor.flush();
            this.vcif.close();
        } catch (IOException e) {
            throw new XMPException("Error writing to the OutputStream", 0);
        }
    }

    public final void vcdo(int i) throws IOException, XMPException {
        int i2;
        if (this.vcint.getExactPacketLength()) {
            int bytesWritten = (i * this.vcnew) + this.vcif.getBytesWritten();
            int i3 = this.vctry;
            if (bytesWritten > i3) {
                throw new XMPException("Can't fit into specified packet size", 107);
            }
            this.vctry = i3 - bytesWritten;
        }
        this.vctry /= this.vcnew;
        int length = this.vcint.getNewline().length();
        int i4 = this.vctry;
        if (i4 < length) {
            while (i4 > 0) {
                this.vcfor.write(32);
                i4--;
            }
            return;
        }
        this.vctry = i4 - length;
        while (true) {
            i2 = this.vctry;
            int i5 = length + 100;
            if (i2 < i5) {
                break;
            }
            for (int i6 = 100; i6 > 0; i6--) {
                this.vcfor.write(32);
            }
            this.vcfor.write(this.vcint.getNewline());
            this.vctry -= i5;
        }
        while (i2 > 0) {
            this.vcfor.write(32);
            i2--;
        }
        this.vcfor.write(this.vcint.getNewline());
    }

    public final void vcfor() throws IOException {
        this.vcfor.write(34);
        String name = this.vcdo.getRoot().getName();
        if (name != null) {
            vcdo(name, true);
        }
        this.vcfor.write(34);
    }

    public final String vcif() throws IOException, XMPException {
        if (!this.vcint.getOmitPacketWrapper()) {
            vcif(0);
            this.vcfor.write("<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>");
            this.vcfor.write(this.vcint.getNewline());
        }
        vcif(0);
        this.vcfor.write("<x:xmpmeta xmlns:x=\"adobe:ns:meta/\" x:xmptk=\"");
        if (!this.vcint.getOmitVersionAttribute()) {
            this.vcfor.write(XMPMetaFactory.getVersionInfo().getMessage());
        }
        this.vcfor.write("\">");
        this.vcfor.write(this.vcint.getNewline());
        vcif(1);
        this.vcfor.write("<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">");
        this.vcfor.write(this.vcint.getNewline());
        if (this.vcint.getUseCompactFormat()) {
            vcif(2);
            this.vcfor.write("<rdf:Description rdf:about=");
            vcfor();
            HashSet hashSet = new HashSet();
            hashSet.add("xml");
            hashSet.add("rdf");
            Iterator itIterateChildren = this.vcdo.getRoot().iterateChildren();
            while (itIterateChildren.hasNext()) {
                vcdo((XMPNode) itIterateChildren.next(), hashSet);
            }
            Iterator itIterateChildren2 = this.vcdo.getRoot().iterateChildren();
            boolean zVcdo = true;
            while (itIterateChildren2.hasNext()) {
                zVcdo &= vcdo(3, (XMPNode) itIterateChildren2.next());
            }
            if (zVcdo) {
                this.vcfor.write("/>");
                this.vcfor.write(this.vcint.getNewline());
            } else {
                this.vcfor.write(62);
                this.vcfor.write(this.vcint.getNewline());
                Iterator itIterateChildren3 = this.vcdo.getRoot().iterateChildren();
                while (itIterateChildren3.hasNext()) {
                    vcif(3, (XMPNode) itIterateChildren3.next());
                }
                vcif(2);
                this.vcfor.write("</rdf:Description>");
                this.vcfor.write(this.vcint.getNewline());
            }
        } else if (this.vcdo.getRoot().getChildrenLength() > 0) {
            Iterator itIterateChildren4 = this.vcdo.getRoot().iterateChildren();
            while (itIterateChildren4.hasNext()) {
                XMPNode xMPNode = (XMPNode) itIterateChildren4.next();
                vcif(2);
                this.vcfor.write("<rdf:Description rdf:about=");
                vcfor();
                HashSet hashSet2 = new HashSet();
                hashSet2.add("xml");
                hashSet2.add("rdf");
                vcdo(xMPNode, hashSet2);
                this.vcfor.write(62);
                this.vcfor.write(this.vcint.getNewline());
                Iterator itIterateChildren5 = xMPNode.iterateChildren();
                while (itIterateChildren5.hasNext()) {
                    vcif((XMPNode) itIterateChildren5.next(), false, 3);
                }
                vcif(2);
                this.vcfor.write("</rdf:Description>");
                this.vcfor.write(this.vcint.getNewline());
            }
        } else {
            vcif(2);
            this.vcfor.write("<rdf:Description rdf:about=");
            vcfor();
            this.vcfor.write("/>");
            this.vcfor.write(this.vcint.getNewline());
        }
        vcif(1);
        this.vcfor.write("</rdf:RDF>");
        this.vcfor.write(this.vcint.getNewline());
        vcif(0);
        this.vcfor.write("</x:xmpmeta>");
        this.vcfor.write(this.vcint.getNewline());
        String str = "";
        if (this.vcint.getOmitPacketWrapper()) {
            return "";
        }
        for (int baseIndent = this.vcint.getBaseIndent(); baseIndent > 0; baseIndent--) {
            str = str + this.vcint.getIndent();
        }
        return ((str + "<?xpacket end=\"") + (this.vcint.getReadOnlyPacket() ? 'r' : PhoneNumberUtils.BBK_WAIT)) + "\"?>";
    }

    public final void vcdo() throws XMPException {
        if (this.vcint.getEncodeUTF16BE() | this.vcint.getEncodeUTF16LE()) {
            this.vcnew = 2;
        }
        if (this.vcint.getExactPacketLength()) {
            if (!(this.vcint.getOmitPacketWrapper() | this.vcint.getIncludeThumbnailPad())) {
                if ((this.vcint.getPadding() & (this.vcnew - 1)) != 0) {
                    throw new XMPException("Exact size must be a multiple of the Unicode element", 103);
                }
                return;
            }
            throw new XMPException("Inconsistent options for exact size serialize", 103);
        }
        if (this.vcint.getReadOnlyPacket()) {
            if (!(this.vcint.getOmitPacketWrapper() | this.vcint.getIncludeThumbnailPad())) {
                this.vctry = 0;
                return;
            }
            throw new XMPException("Inconsistent options for read-only packet", 103);
        }
        if (this.vcint.getOmitPacketWrapper()) {
            if (!this.vcint.getIncludeThumbnailPad()) {
                this.vctry = 0;
                return;
            }
            throw new XMPException("Inconsistent options for non-packet serialize", 103);
        }
        if (this.vctry == 0) {
            this.vctry = this.vcnew * 2048;
        }
        if (!this.vcint.getIncludeThumbnailPad() || this.vcdo.doesPropertyExist(XMPConst.NS_XMP, "Thumbnails")) {
            return;
        }
        this.vctry = (this.vcnew * 10000) + this.vctry;
    }

    public final boolean vcdo(int i, XMPNode xMPNode) throws IOException {
        Iterator itIterateChildren = xMPNode.iterateChildren();
        boolean z = true;
        while (itIterateChildren.hasNext()) {
            XMPNode xMPNode2 = (XMPNode) itIterateChildren.next();
            if (vcdo(xMPNode2)) {
                this.vcfor.write(this.vcint.getNewline());
                vcif(i);
                this.vcfor.write(xMPNode2.getName());
                this.vcfor.write("=\"");
                vcdo(xMPNode2.getValue(), true);
                this.vcfor.write(34);
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void vcdo(XMPNode xMPNode, HashSet hashSet) throws IOException {
        if (xMPNode.getOptions().isSchemaNode()) {
            vcdo(xMPNode.getValue().substring(0, xMPNode.getValue().length() - 1), xMPNode.getName(), hashSet);
        } else if (xMPNode.getOptions().isStruct()) {
            Iterator itIterateChildren = xMPNode.iterateChildren();
            while (itIterateChildren.hasNext()) {
                vcdo(((XMPNode) itIterateChildren.next()).getName(), (String) null, hashSet);
            }
        }
        Iterator itIterateChildren2 = xMPNode.iterateChildren();
        while (itIterateChildren2.hasNext()) {
            vcdo((XMPNode) itIterateChildren2.next(), hashSet);
        }
        Iterator itIterateQualifier = xMPNode.iterateQualifier();
        while (itIterateQualifier.hasNext()) {
            XMPNode xMPNode2 = (XMPNode) itIterateQualifier.next();
            vcdo(xMPNode2.getName(), (String) null, hashSet);
            vcdo(xMPNode2, hashSet);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x024b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0004 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void vcif(int r14, com.vivo.xmp.impl.XMPNode r15) throws java.io.IOException, com.vivo.xmp.XMPException {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.xmp.impl.XMPSerializerRDF.vcif(int, com.vivo.xmp.impl.XMPNode):void");
    }

    public final void vcdo(String str, String str2, HashSet hashSet) throws IOException {
        if (str2 == null) {
            QName qName = new QName(str);
            if (!qName.hasPrefix()) {
                return;
            }
            str = qName.getPrefix();
            str2 = XMPMetaFactory.getSchemaRegistry().getNamespaceURI(str + ":");
            vcdo(str, str2, hashSet);
        }
        if (hashSet.contains(str)) {
            return;
        }
        this.vcfor.write(this.vcint.getNewline());
        vcif(4);
        this.vcfor.write("xmlns:");
        this.vcfor.write(str);
        this.vcfor.write("=\"");
        this.vcfor.write(str2);
        this.vcfor.write(34);
        hashSet.add(str);
    }

    public final void vcdo(XMPNode xMPNode, boolean z, int i) throws IOException {
        if (z || xMPNode.hasChildren()) {
            vcif(i);
            this.vcfor.write(z ? "<rdf:" : "</rdf:");
            if (xMPNode.getOptions().isArrayAlternate()) {
                this.vcfor.write("Alt");
            } else if (xMPNode.getOptions().isArrayOrdered()) {
                this.vcfor.write("Seq");
            } else {
                this.vcfor.write("Bag");
            }
            if (z && !xMPNode.hasChildren()) {
                this.vcfor.write("/>");
            } else {
                this.vcfor.write(">");
            }
            this.vcfor.write(this.vcint.getNewline());
        }
    }

    public final void vcdo(String str, boolean z) throws IOException {
        this.vcfor.write(Utils.escapeXML(str, z, true));
    }

    public static boolean vcdo(XMPNode xMPNode) {
        return (xMPNode.hasQualifier() || xMPNode.getOptions().isURI() || xMPNode.getOptions().isCompositeProperty() || XMPConst.ARRAY_ITEM_NAME.equals(xMPNode.getName())) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void vcif(com.vivo.xmp.impl.XMPNode r17, boolean r18, int r19) throws java.io.IOException, com.vivo.xmp.XMPException {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.xmp.impl.XMPSerializerRDF.vcif(com.vivo.xmp.impl.XMPNode, boolean, int):void");
    }

    public final void vcif(int i) throws IOException {
        for (int baseIndent = this.vcint.getBaseIndent() + i; baseIndent > 0; baseIndent--) {
            this.vcfor.write(this.vcint.getIndent());
        }
    }
}
