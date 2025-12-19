package android.service.notification;

import java.util.List;

/* loaded from: classes3.dex */
public class AllowedContact {
    private long contactID;
    private String contactName;
    private String dataSource;
    private List<String> phoneNum;

    public void setContactID(long contactID) {
        this.contactID = contactID;
    }

    public long getContactID() {
        return this.contactID;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactName() {
        return this.contactName;
    }

    public void setPhoneNum(List<String> phoneNum) {
        this.phoneNum = phoneNum;
    }

    public List<String> getPhoneNum() {
        return this.phoneNum;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public String getDataSource() {
        return this.dataSource;
    }
}
