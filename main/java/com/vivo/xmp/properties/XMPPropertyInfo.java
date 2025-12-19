package com.vivo.xmp.properties;

import com.vivo.xmp.options.PropertyOptions;

/* loaded from: classes5.dex */
public interface XMPPropertyInfo extends XMPProperty {
    String getNamespace();

    @Override // com.vivo.xmp.properties.XMPProperty
    PropertyOptions getOptions();

    String getPath();

    @Override // com.vivo.xmp.properties.XMPProperty
    Object getValue();
}
