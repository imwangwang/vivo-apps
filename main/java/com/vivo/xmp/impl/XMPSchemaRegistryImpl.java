package com.vivo.xmp.impl;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.ExifInterface;
import android.provider.Telephony;
import android.telecom.Logging.Session;
import com.vivo.xmp.XMPConst;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPSchemaRegistry;
import com.vivo.xmp.options.AliasOptions;
import com.vivo.xmp.properties.XMPAliasInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public final class XMPSchemaRegistryImpl implements XMPSchemaRegistry, XMPConst {
    public final HashMap vcdo = new HashMap();
    public final HashMap vcif = new HashMap();
    public final HashMap vcfor = new HashMap();
    public final Pattern vcint = Pattern.compile("[/*?\\[\\]]");

    public XMPSchemaRegistryImpl() {
        try {
            vcif();
            vcdo();
        } catch (XMPException e) {
            throw new RuntimeException("The XMPSchemaRegistry cannot be initialized!");
        }
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized void deleteNamespace(String str) {
        String namespacePrefix = getNamespacePrefix(str);
        if (namespacePrefix != null) {
            this.vcdo.remove(str);
            this.vcif.remove(namespacePrefix);
        }
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized XMPAliasInfo findAlias(String str) {
        return (XMPAliasInfo) this.vcfor.get(str);
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized XMPAliasInfo[] findAliases(String str) {
        ArrayList arrayList;
        String namespacePrefix = getNamespacePrefix(str);
        arrayList = new ArrayList();
        if (namespacePrefix != null) {
            for (String str2 : this.vcfor.keySet()) {
                if (str2.startsWith(namespacePrefix)) {
                    arrayList.add(findAlias(str2));
                }
            }
        }
        return (XMPAliasInfo[]) arrayList.toArray(new XMPAliasInfo[arrayList.size()]);
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized Map getAliases() {
        return Collections.unmodifiableMap(new TreeMap(this.vcfor));
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized String getNamespacePrefix(String str) {
        return (String) this.vcdo.get(str);
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized String getNamespaceURI(String str) {
        if (str != null) {
            if (!str.endsWith(":")) {
                str = str.concat(":");
            }
        }
        return (String) this.vcif.get(str);
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized Map getNamespaces() {
        return Collections.unmodifiableMap(new TreeMap(this.vcdo));
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized Map getPrefixes() {
        return Collections.unmodifiableMap(new TreeMap(this.vcif));
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized String registerNamespace(String str, String str2) throws XMPException {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertPrefix(str2);
        if (str2.charAt(str2.length() - 1) != ':') {
            str2 = str2.concat(":");
        }
        if (!Utils.isXMLNameNS(str2.substring(0, str2.length() - 1))) {
            throw new XMPException("The prefix is a bad XML name", 201);
        }
        String str3 = (String) this.vcdo.get(str);
        String str4 = (String) this.vcif.get(str2);
        if (str3 != null) {
            return str3;
        }
        if (str4 != null) {
            String str5 = str2;
            int i = 1;
            while (this.vcif.containsKey(str5)) {
                str5 = str2.substring(0, str2.length() - 1) + Session.SESSION_SEPARATION_CHAR_CHILD + i + "_:";
                i++;
            }
            str2 = str5;
        }
        this.vcif.put(str2, str);
        this.vcdo.put(str, str2);
        return str2;
    }

    @Override // com.vivo.xmp.XMPSchemaRegistry
    public synchronized XMPAliasInfo resolveAlias(String str, String str2) {
        String namespacePrefix = getNamespacePrefix(str);
        if (namespacePrefix == null) {
            return null;
        }
        return (XMPAliasInfo) this.vcfor.get(namespacePrefix + str2);
    }

    public final synchronized void vcdo(String str, String str2, final String str3, final String str4, AliasOptions aliasOptions) {
        ParameterAsserts.assertSchemaNS(str);
        ParameterAsserts.assertPropName(str2);
        ParameterAsserts.assertSchemaNS(str3);
        ParameterAsserts.assertPropName(str4);
        final AliasOptions aliasOptions2 = aliasOptions != null ? new AliasOptions(XMPNodeUtils.vcdo(aliasOptions.toPropertyOptions(), (Object) null).getOptions()) : new AliasOptions();
        if (this.vcint.matcher(str2).find() || this.vcint.matcher(str4).find()) {
            throw new XMPException("Alias and actual property names must be simple", 102);
        }
        String namespacePrefix = getNamespacePrefix(str);
        final String namespacePrefix2 = getNamespacePrefix(str3);
        if (namespacePrefix == null) {
            throw new XMPException("Alias namespace is not registered", 101);
        }
        if (namespacePrefix2 == null) {
            throw new XMPException("Actual namespace is not registered", 101);
        }
        String strConcat = namespacePrefix.concat(str2);
        if (this.vcfor.containsKey(strConcat)) {
            throw new XMPException("Alias is already existing", 4);
        }
        if (this.vcfor.containsKey(namespacePrefix2.concat(str4))) {
            throw new XMPException("Actual property is already an alias, use the base property", 4);
        }
        this.vcfor.put(strConcat, new XMPAliasInfo() { // from class: com.vivo.xmp.impl.XMPSchemaRegistryImpl.1
            @Override // com.vivo.xmp.properties.XMPAliasInfo
            public AliasOptions getAliasForm() {
                return aliasOptions2;
            }

            @Override // com.vivo.xmp.properties.XMPAliasInfo
            public String getNamespace() {
                return str3;
            }

            @Override // com.vivo.xmp.properties.XMPAliasInfo
            public String getPrefix() {
                return namespacePrefix2;
            }

            @Override // com.vivo.xmp.properties.XMPAliasInfo
            public String getPropName() {
                return str4;
            }

            public String toString() {
                return namespacePrefix2 + str4 + " NS(" + str3 + "), FORM (" + getAliasForm() + NavigationBarInflaterView.KEY_CODE_END;
            }
        });
    }

    public final void vcif() throws XMPException {
        registerNamespace(XMPConst.NS_XML, "xml");
        registerNamespace(XMPConst.NS_RDF, "rdf");
        registerNamespace(XMPConst.NS_DC, "dc");
        registerNamespace(XMPConst.NS_IPTCCORE, "Iptc4xmpCore");
        registerNamespace(XMPConst.NS_X, "x");
        registerNamespace(XMPConst.NS_IX, "iX");
        registerNamespace(XMPConst.NS_XMP, "xmp");
        registerNamespace(XMPConst.NS_XMP_RIGHTS, "xmpRights");
        registerNamespace(XMPConst.NS_XMP_MM, "xmpMM");
        registerNamespace(XMPConst.NS_XMP_BJ, "xmpBJ");
        registerNamespace(XMPConst.NS_XMP_NOTE, "xmpNote");
        registerNamespace(XMPConst.NS_PDF, "pdf");
        registerNamespace(XMPConst.NS_PDFX, "pdfx");
        registerNamespace(XMPConst.NS_PDFX_ID, "pdfxid");
        registerNamespace(XMPConst.NS_PDFA_SCHEMA, "pdfaSchema");
        registerNamespace(XMPConst.NS_PDFA_PROPERTY, "pdfaProperty");
        registerNamespace(XMPConst.NS_PDFA_TYPE, "pdfaType");
        registerNamespace(XMPConst.NS_PDFA_FIELD, "pdfaField");
        registerNamespace(XMPConst.NS_PDFA_ID, "pdfaid");
        registerNamespace(XMPConst.NS_PDFA_EXTENSION, "pdfaExtension");
        registerNamespace(XMPConst.NS_PHOTOSHOP, "photoshop");
        registerNamespace(XMPConst.NS_PSALBUM, "album");
        registerNamespace(XMPConst.NS_EXIF, "exif");
        registerNamespace(XMPConst.NS_EXIF_AUX, "aux");
        registerNamespace(XMPConst.NS_TIFF, "tiff");
        registerNamespace(XMPConst.NS_PNG, "png");
        registerNamespace(XMPConst.NS_JPEG, "jpeg");
        registerNamespace(XMPConst.NS_JP2K, "jp2k");
        registerNamespace(XMPConst.NS_CAMERARAW, "crs");
        registerNamespace(XMPConst.NS_ADOBESTOCKPHOTO, "bmsp");
        registerNamespace(XMPConst.NS_CREATOR_ATOM, "creatorAtom");
        registerNamespace(XMPConst.NS_ASF, "asf");
        registerNamespace(XMPConst.NS_WAV, "wav");
        registerNamespace(XMPConst.NS_DM, "xmpDM");
        registerNamespace(XMPConst.NS_TRANSIENT, "xmpx");
        registerNamespace(XMPConst.TYPE_TEXT, "xmpT");
        registerNamespace(XMPConst.TYPE_PAGEDFILE, "xmpTPg");
        registerNamespace(XMPConst.TYPE_GRAPHICS, "xmpG");
        registerNamespace(XMPConst.TYPE_IMAGE, "xmpGImg");
        registerNamespace(XMPConst.TYPE_FONT, "stFNT");
        registerNamespace(XMPConst.TYPE_DIMENSIONS, "stDim");
        registerNamespace(XMPConst.TYPE_RESOURCEEVENT, "stEvt");
        registerNamespace(XMPConst.TYPE_RESOURCEREF, "stRef");
        registerNamespace(XMPConst.TYPE_ST_VERSION, "stVer");
        registerNamespace(XMPConst.TYPE_ST_JOB, "stJob");
        registerNamespace(XMPConst.TYPE_MANIFESTITEM, "stMfs");
        registerNamespace(XMPConst.TYPE_IDENTIFIERQUAL, "xmpidq");
    }

    public final void vcdo() {
        AliasOptions arrayOrdered = new AliasOptions().setArrayOrdered(true);
        AliasOptions arrayAltText = new AliasOptions().setArrayAltText(true);
        vcdo(XMPConst.NS_XMP, "Author", XMPConst.NS_DC, "creator", arrayOrdered);
        vcdo(XMPConst.NS_XMP, "Authors", XMPConst.NS_DC, "creator", null);
        vcdo(XMPConst.NS_XMP, "Description", XMPConst.NS_DC, "description", null);
        vcdo(XMPConst.NS_XMP, "Format", XMPConst.NS_DC, Telephony.CellBroadcasts.MESSAGE_FORMAT, null);
        vcdo(XMPConst.NS_XMP, "Keywords", XMPConst.NS_DC, "subject", null);
        vcdo(XMPConst.NS_XMP, "Locale", XMPConst.NS_DC, "language", null);
        vcdo(XMPConst.NS_XMP, "Title", XMPConst.NS_DC, "title", null);
        vcdo(XMPConst.NS_XMP_RIGHTS, ExifInterface.TAG_COPYRIGHT, XMPConst.NS_DC, "rights", null);
        vcdo(XMPConst.NS_PDF, "Author", XMPConst.NS_DC, "creator", arrayOrdered);
        vcdo(XMPConst.NS_PDF, "BaseURL", XMPConst.NS_XMP, "BaseURL", null);
        vcdo(XMPConst.NS_PDF, "CreationDate", XMPConst.NS_XMP, "CreateDate", null);
        vcdo(XMPConst.NS_PDF, "Creator", XMPConst.NS_XMP, "CreatorTool", null);
        vcdo(XMPConst.NS_PDF, "ModDate", XMPConst.NS_XMP, "ModifyDate", null);
        vcdo(XMPConst.NS_PDF, "Subject", XMPConst.NS_DC, "description", arrayAltText);
        vcdo(XMPConst.NS_PDF, "Title", XMPConst.NS_DC, "title", arrayAltText);
        vcdo(XMPConst.NS_PHOTOSHOP, "Author", XMPConst.NS_DC, "creator", arrayOrdered);
        vcdo(XMPConst.NS_PHOTOSHOP, "Caption", XMPConst.NS_DC, "description", arrayAltText);
        vcdo(XMPConst.NS_PHOTOSHOP, ExifInterface.TAG_COPYRIGHT, XMPConst.NS_DC, "rights", arrayAltText);
        vcdo(XMPConst.NS_PHOTOSHOP, "Keywords", XMPConst.NS_DC, "subject", null);
        vcdo(XMPConst.NS_PHOTOSHOP, "Marked", XMPConst.NS_XMP_RIGHTS, "Marked", null);
        vcdo(XMPConst.NS_PHOTOSHOP, "Title", XMPConst.NS_DC, "title", arrayAltText);
        vcdo(XMPConst.NS_PHOTOSHOP, "WebStatement", XMPConst.NS_XMP_RIGHTS, "WebStatement", null);
        vcdo(XMPConst.NS_TIFF, ExifInterface.TAG_ARTIST, XMPConst.NS_DC, "creator", arrayOrdered);
        vcdo(XMPConst.NS_TIFF, ExifInterface.TAG_COPYRIGHT, XMPConst.NS_DC, "rights", null);
        vcdo(XMPConst.NS_TIFF, ExifInterface.TAG_DATETIME, XMPConst.NS_XMP, "ModifyDate", null);
        vcdo(XMPConst.NS_TIFF, ExifInterface.TAG_IMAGE_DESCRIPTION, XMPConst.NS_DC, "description", null);
        vcdo(XMPConst.NS_TIFF, ExifInterface.TAG_SOFTWARE, XMPConst.NS_XMP, "CreatorTool", null);
        vcdo(XMPConst.NS_PNG, "Author", XMPConst.NS_DC, "creator", arrayOrdered);
        vcdo(XMPConst.NS_PNG, ExifInterface.TAG_COPYRIGHT, XMPConst.NS_DC, "rights", arrayAltText);
        vcdo(XMPConst.NS_PNG, "CreationTime", XMPConst.NS_XMP, "CreateDate", null);
        vcdo(XMPConst.NS_PNG, "Description", XMPConst.NS_DC, "description", arrayAltText);
        vcdo(XMPConst.NS_PNG, "ModificationTime", XMPConst.NS_XMP, "ModifyDate", null);
        vcdo(XMPConst.NS_PNG, ExifInterface.TAG_SOFTWARE, XMPConst.NS_XMP, "CreatorTool", null);
        vcdo(XMPConst.NS_PNG, "Title", XMPConst.NS_DC, "title", arrayAltText);
    }
}
