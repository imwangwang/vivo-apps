package com.vivo.xmp.impl;

import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPMeta;
import com.vivo.xmp.options.ParseOptions;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* loaded from: classes5.dex */
public class XMPMetaParser {
    public static final Object vcdo = new Object();
    public static final DocumentBuilderFactory vcif;

    static {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        documentBuilderFactoryNewInstance.setIgnoringComments(true);
        try {
            documentBuilderFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        } catch (Exception e) {
        }
        vcif = documentBuilderFactoryNewInstance;
    }

    public static XMPMeta parse(Object obj, ParseOptions parseOptions) throws ParserConfigurationException, DOMException, XMPException {
        Document documentVcdo;
        ParameterAsserts.assertNotNull(obj);
        if (parseOptions == null) {
            parseOptions = new ParseOptions();
        }
        if (obj instanceof InputStream) {
            InputStream inputStream = (InputStream) obj;
            if (parseOptions.getAcceptLatin1() || parseOptions.getFixControlChars()) {
                try {
                    documentVcdo = vcdo(new ByteBuffer(inputStream), parseOptions);
                } catch (IOException e) {
                    throw new XMPException("Error reading the XML-file", 204, e);
                }
            } else {
                documentVcdo = vcdo(new InputSource(inputStream));
            }
        } else if (obj instanceof byte[]) {
            documentVcdo = vcdo(new ByteBuffer((byte[]) obj), parseOptions);
        } else {
            String str = (String) obj;
            try {
                documentVcdo = vcdo(new InputSource(new StringReader(str)));
            } catch (XMPException e2) {
                if (e2.getErrorCode() != 201 || !parseOptions.getFixControlChars()) {
                    throw e2;
                }
                documentVcdo = vcdo(new InputSource(new FixASCIIControlsReader(new StringReader(str))));
            }
        }
        Object[] objArrVcdo = vcdo(documentVcdo, parseOptions.getRequireXMPMeta(), new Object[3]);
        if (objArrVcdo == null || objArrVcdo[1] != vcdo) {
            return new XMPMetaImpl();
        }
        Node node = (Node) objArrVcdo[0];
        int i = ParseRDF.RDFTERM_OTHER;
        XMPMetaImpl xMPMetaImpl = new XMPMetaImpl();
        if (!node.hasAttributes()) {
            throw new XMPException("Invalid attributes of rdf:RDF element", 202);
        }
        XMPNode root = xMPMetaImpl.getRoot();
        for (int i2 = 0; i2 < node.getChildNodes().getLength(); i2++) {
            Node nodeItem = node.getChildNodes().item(i2);
            if (!ParseRDF.vcif(nodeItem)) {
                ParseRDF.vcfor(xMPMetaImpl, root, nodeItem, true);
            }
        }
        xMPMetaImpl.setPacketHeader((String) objArrVcdo[2]);
        return !parseOptions.getOmitNormalization() ? XMPNormalizer.vcdo(xMPMetaImpl, parseOptions) : xMPMetaImpl;
    }

    public static Document vcdo(ByteBuffer byteBuffer, ParseOptions parseOptions) throws XMPException {
        try {
            return vcdo(new InputSource(byteBuffer.getByteStream()));
        } catch (XMPException e) {
            if (e.getErrorCode() != 201 && e.getErrorCode() != 204) {
                throw e;
            }
            if (parseOptions.getAcceptLatin1()) {
                byteBuffer = Latin1Converter.convert(byteBuffer);
            }
            if (!parseOptions.getFixControlChars()) {
                return vcdo(new InputSource(byteBuffer.getByteStream()));
            }
            try {
                return vcdo(new InputSource(new FixASCIIControlsReader(new InputStreamReader(byteBuffer.getByteStream(), byteBuffer.getEncoding()))));
            } catch (UnsupportedEncodingException e2) {
                throw new XMPException("Unsupported Encoding", 9, e);
            }
        }
    }

    public static Document vcdo(InputSource inputSource) throws ParserConfigurationException, XMPException {
        try {
            DocumentBuilder documentBuilderNewDocumentBuilder = vcif.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setErrorHandler(null);
            return documentBuilderNewDocumentBuilder.parse(inputSource);
        } catch (IOException e) {
            throw new XMPException("Error reading the XML-file", 204, e);
        } catch (ParserConfigurationException e2) {
            throw new XMPException("XML Parser not correctly configured", 0, e2);
        } catch (SAXException e3) {
            throw new XMPException("XML parsing failure", 201, e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] vcdo(org.w3c.dom.Node r7, boolean r8, java.lang.Object[] r9) {
        /*
            org.w3c.dom.NodeList r7 = r7.getChildNodes()
            r0 = 0
            r1 = r0
        L6:
            int r2 = r7.getLength()
            if (r1 >= r2) goto L83
            org.w3c.dom.Node r2 = r7.item(r1)
            short r3 = r2.getNodeType()
            r4 = 7
            if (r4 != r3) goto L2b
            r3 = r2
            org.w3c.dom.ProcessingInstruction r3 = (org.w3c.dom.ProcessingInstruction) r3
            java.lang.String r5 = r3.getTarget()
            java.lang.String r6 = "xpacket"
            if (r5 != r6) goto L2b
            java.lang.String r2 = r3.getData()
            r3 = 2
            r9[r3] = r2
            goto L80
        L2b:
            short r3 = r2.getNodeType()
            r5 = 3
            if (r5 == r3) goto L80
            short r3 = r2.getNodeType()
            if (r4 == r3) goto L80
            java.lang.String r3 = r2.getNamespaceURI()
            java.lang.String r4 = r2.getLocalName()
            java.lang.String r5 = "xmpmeta"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L52
            java.lang.String r5 = "xapmeta"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L5f
        L52:
            java.lang.String r5 = "adobe:ns:meta/"
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L5f
            java.lang.Object[] r7 = vcdo(r2, r0, r9)
            return r7
        L5f:
            if (r8 != 0) goto L79
            java.lang.String r5 = "RDF"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L79
            java.lang.String r4 = "http://www.w3.org/1999/02/22-rdf-syntax-ns#"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L79
            r9[r0] = r2
            java.lang.Object r7 = com.vivo.xmp.impl.XMPMetaParser.vcdo
            r8 = 1
            r9[r8] = r7
            return r9
        L79:
            java.lang.Object[] r2 = vcdo(r2, r8, r9)
            if (r2 == 0) goto L80
            return r2
        L80:
            int r1 = r1 + 1
            goto L6
        L83:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.xmp.impl.XMPMetaParser.vcdo(org.w3c.dom.Node, boolean, java.lang.Object[]):java.lang.Object[]");
    }
}
