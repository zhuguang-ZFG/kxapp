package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PartETag {
    private long crc64;
    private String eTag;
    private int partNumber;
    private long partSize;

    public PartETag(int i5, String str) {
        setPartNumber(i5);
        setETag(str);
    }

    public long getCRC64() {
        return this.crc64;
    }

    public String getETag() {
        return this.eTag;
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public long getPartSize() {
        return this.partSize;
    }

    public void setCRC64(long j5) {
        this.crc64 = j5;
    }

    public void setETag(String str) {
        this.eTag = str;
    }

    public void setPartNumber(int i5) {
        this.partNumber = i5;
    }

    public void setPartSize(long j5) {
        this.partSize = j5;
    }
}
