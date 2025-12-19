package vivo.app.clipboard;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class VivoClipboardPrivacyPolicy implements Parcelable {
    public static final Parcelable.Creator<VivoClipboardPrivacyPolicy> CREATOR = new Parcelable.Creator<VivoClipboardPrivacyPolicy>() { // from class: vivo.app.clipboard.VivoClipboardPrivacyPolicy.1
        @Override // android.os.Parcelable.Creator
        public VivoClipboardPrivacyPolicy createFromParcel(Parcel source) {
            return new VivoClipboardPrivacyPolicy(source);
        }

        @Override // android.os.Parcelable.Creator
        public VivoClipboardPrivacyPolicy[] newArray(int size) {
            return new VivoClipboardPrivacyPolicy[size];
        }
    };
    public static final int TYPE_NUMBER = 3;
    public static final int TYPE_OTHER = 4;
    public static final int TYPE_STACK = 2;
    public static final int TYPE_TOKEN = 1;
    private int maxlength;
    private List<String> regexRules;
    private Map<String, String> stackRules;
    private Map<String, String> tokenRules;
    private int version;

    public static class PrivacyPolicyBean implements Parcelable {
        public static final Parcelable.Creator<PrivacyPolicyBean> CREATOR = new Parcelable.Creator<PrivacyPolicyBean>() { // from class: vivo.app.clipboard.VivoClipboardPrivacyPolicy.PrivacyPolicyBean.1
            @Override // android.os.Parcelable.Creator
            public PrivacyPolicyBean createFromParcel(Parcel source) {
                return new PrivacyPolicyBean(source);
            }

            @Override // android.os.Parcelable.Creator
            public PrivacyPolicyBean[] newArray(int size) {
                return new PrivacyPolicyBean[size];
            }
        };
        private String className;
        private String pkgName;
        private String rule;
        private int type;

        public String getRule() {
            return this.rule;
        }

        public void setRule(String rule) {
            this.rule = rule;
        }

        public String getPkgName() {
            return this.pkgName;
        }

        public void setPkgName(String pkgName) {
            this.pkgName = pkgName;
        }

        public String getClassName() {
            return this.className;
        }

        public void setClassName(String className) {
            this.className = className;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public PrivacyPolicyBean() {
        }

        public String toString() {
            return "PrivacyPolicyBean{rule='" + this.rule + DateFormat.QUOTE + ", pkgName='" + this.pkgName + DateFormat.QUOTE + ", className='" + this.className + DateFormat.QUOTE + ", type=" + this.type + '}';
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.rule);
            dest.writeString(this.pkgName);
            dest.writeString(this.className);
            dest.writeInt(this.type);
        }

        protected PrivacyPolicyBean(Parcel in) {
            this.rule = in.readString();
            this.pkgName = in.readString();
            this.className = in.readString();
            this.type = in.readInt();
        }
    }

    public VivoClipboardPrivacyPolicy() {
        this.version = 0;
        this.maxlength = 100;
        this.stackRules = new HashMap();
        this.tokenRules = new HashMap();
        this.regexRules = new ArrayList();
    }

    public Map<String, String> getStackRules() {
        return this.stackRules;
    }

    public Map<String, String> getTokenRules() {
        return this.tokenRules;
    }

    public List<String> getRegexRules() {
        return this.regexRules;
    }

    public void addToRules(PrivacyPolicyBean privacyPolicyBean) {
        int len;
        if (privacyPolicyBean.getType() == 2) {
            this.stackRules.put(privacyPolicyBean.getClassName(), privacyPolicyBean.getRule());
            return;
        }
        if (privacyPolicyBean.getType() == 1) {
            this.tokenRules.put(privacyPolicyBean.getPkgName(), privacyPolicyBean.getRule());
            return;
        }
        if (privacyPolicyBean.getType() == 3) {
            this.regexRules.add(privacyPolicyBean.getRule());
        } else if (privacyPolicyBean.getType() == 4 && "maxLength".equals(privacyPolicyBean.getPkgName()) && (len = Integer.valueOf(privacyPolicyBean.getRule()).intValue()) >= 0) {
            this.maxlength = len;
        }
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String toString() {
        return "VivoClipboardPrivacyPolicy{version=" + this.version + ", stackRules=" + this.stackRules + ", tokenRules=" + this.tokenRules + ", regexRules=" + this.regexRules + '}';
    }

    public int getMaxlength() {
        return this.maxlength;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.version);
        dest.writeInt(this.maxlength);
        dest.writeInt(this.stackRules.size());
        for (Map.Entry<String, String> entry : this.stackRules.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeInt(this.tokenRules.size());
        for (Map.Entry<String, String> entry2 : this.tokenRules.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
        dest.writeStringList(this.regexRules);
    }

    protected VivoClipboardPrivacyPolicy(Parcel in) {
        this.version = 0;
        this.maxlength = 100;
        this.version = in.readInt();
        this.maxlength = in.readInt();
        int stackRulesSize = in.readInt();
        this.stackRules = new HashMap(stackRulesSize);
        for (int i = 0; i < stackRulesSize; i++) {
            String key = in.readString();
            String value = in.readString();
            this.stackRules.put(key, value);
        }
        int tokenRulesSize = in.readInt();
        this.tokenRules = new HashMap(tokenRulesSize);
        for (int i2 = 0; i2 < tokenRulesSize; i2++) {
            String key2 = in.readString();
            String value2 = in.readString();
            this.tokenRules.put(key2, value2);
        }
        this.regexRules = in.createStringArrayList();
    }
}
