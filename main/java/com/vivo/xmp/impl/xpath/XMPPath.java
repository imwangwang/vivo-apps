package com.vivo.xmp.impl.xpath;

import java.util.ArrayList;

/* loaded from: classes5.dex */
public class XMPPath {
    public static final int ARRAY_INDEX_STEP = 3;
    public static final int ARRAY_LAST_STEP = 4;
    public static final int FIELD_SELECTOR_STEP = 6;
    public static final int QUALIFIER_STEP = 2;
    public static final int QUAL_SELECTOR_STEP = 5;
    public static final int SCHEMA_NODE = Integer.MIN_VALUE;
    public static final int STEP_ROOT_PROP = 1;
    public static final int STEP_SCHEMA = 0;
    public static final int STRUCT_FIELD_STEP = 1;
    public final ArrayList vcdo = new ArrayList(5);

    public void add(XMPPathSegment xMPPathSegment) {
        this.vcdo.add(xMPPathSegment);
    }

    public XMPPathSegment getSegment(int i) {
        return (XMPPathSegment) this.vcdo.get(i);
    }

    public int size() {
        return this.vcdo.size();
    }

    public String toString() {
        int kind;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 1; i < size(); i++) {
            stringBuffer.append(getSegment(i));
            if (i < size() - 1 && ((kind = getSegment(i + 1).getKind()) == 1 || kind == 2)) {
                stringBuffer.append('/');
            }
        }
        return stringBuffer.toString();
    }
}
