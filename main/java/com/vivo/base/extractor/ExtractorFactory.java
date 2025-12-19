package com.vivo.base.extractor;

import com.vivo.base.extractor.jpeg.MotionPhotoExtractor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class ExtractorFactory {
    public static synchronized List<Extractor> createExtractors(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList(1);
        if ("image/jpeg".equals(str)) {
            arrayList.add(new MotionPhotoExtractor());
        }
        return arrayList;
    }
}
