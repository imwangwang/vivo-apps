package android.telephony;

import android.annotation.SystemApi;
import android.telephony.DomainSelectionService;

@SystemApi
/* loaded from: classes3.dex */
public interface DomainSelector {
    void finishSelection();

    void reselectDomain(DomainSelectionService.SelectionAttributes selectionAttributes);
}
