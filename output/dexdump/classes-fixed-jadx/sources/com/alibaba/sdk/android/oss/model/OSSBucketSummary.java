package com.alibaba.sdk.android.oss.model;

import androidx.activity.b;
import java.util.Date;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class OSSBucketSummary {
    private CannedAccessControlList acl;
    public Date createDate;
    public String extranetEndpoint;
    public String intranetEndpoint;
    public String location;
    public String name;
    public Owner owner;
    public String storageClass;

    public String getAcl() {
        CannedAccessControlList cannedAccessControlList = this.acl;
        if (cannedAccessControlList != null) {
            return cannedAccessControlList.toString();
        }
        return null;
    }

    public void setAcl(String str) {
        this.acl = CannedAccessControlList.parseACL(str);
    }

    public String toString() {
        StringBuilder sb;
        String str;
        if (this.storageClass == null) {
            sb = new StringBuilder("OSSBucket [name=");
            sb.append(this.name);
            sb.append(", creationDate=");
            sb.append(this.createDate);
            sb.append(", owner=");
            sb.append(this.owner.toString());
            sb.append(", location=");
            str = this.location;
        } else {
            sb = new StringBuilder("OSSBucket [name=");
            sb.append(this.name);
            sb.append(", creationDate=");
            sb.append(this.createDate);
            sb.append(", owner=");
            sb.append(this.owner.toString());
            sb.append(", location=");
            sb.append(this.location);
            sb.append(", storageClass=");
            str = this.storageClass;
        }
        return b.m(sb, str, "]");
    }
}
