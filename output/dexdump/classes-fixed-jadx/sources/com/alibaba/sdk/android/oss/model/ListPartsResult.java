package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ListPartsResult extends OSSResult {
    private String bucketName;
    private String key;
    private String storageClass;
    private String uploadId;
    private int maxParts = 0;
    private int partNumberMarker = 0;
    private boolean isTruncated = false;
    private int nextPartNumberMarker = 0;
    private List<PartSummary> parts = new ArrayList();

    public String getBucketName() {
        return this.bucketName;
    }

    public String getKey() {
        return this.key;
    }

    public int getMaxParts() {
        return this.maxParts;
    }

    public int getNextPartNumberMarker() {
        return this.nextPartNumberMarker;
    }

    public int getPartNumberMarker() {
        return this.partNumberMarker;
    }

    public List<PartSummary> getParts() {
        return this.parts;
    }

    public String getStorageClass() {
        return this.storageClass;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public boolean isTruncated() {
        return this.isTruncated;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setMaxParts(int i5) {
        this.maxParts = i5;
    }

    public void setNextPartNumberMarker(int i5) {
        this.nextPartNumberMarker = i5;
    }

    public void setPartNumberMarker(int i5) {
        this.partNumberMarker = i5;
    }

    public void setParts(List<PartSummary> list) {
        this.parts.clear();
        if (list == null || list.isEmpty()) {
            return;
        }
        this.parts.addAll(list);
    }

    public void setStorageClass(String str) {
        this.storageClass = str;
    }

    public void setTruncated(boolean z5) {
        this.isTruncated = z5;
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }
}
