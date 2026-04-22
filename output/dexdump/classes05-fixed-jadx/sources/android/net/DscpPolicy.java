package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.net.module.util.InetAddressUtils;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Range;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@SystemApi
public final class DscpPolicy implements Parcelable {

    @SystemApi
    public static final Parcelable.Creator<DscpPolicy> CREATOR = new Parcelable.Creator<DscpPolicy>() { // from class: android.net.DscpPolicy.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DscpPolicy[] newArray(int size) {
            return new DscpPolicy[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DscpPolicy createFromParcel(Parcel in) {
            return new DscpPolicy(in);
        }
    };
    public static final int PROTOCOL_ANY = -1;
    public static final int SOURCE_PORT_ANY = -1;
    private final int mDscp;
    private final InetAddress mDstAddr;
    private final Range<Integer> mDstPortRange;
    private final int mPolicyId;
    private final int mProtocol;
    private final InetAddress mSrcAddr;
    private final int mSrcPort;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    DscpPolicy(int policyId, int dscp, InetAddress srcAddr, InetAddress dstAddr, int srcPort, int protocol, Range<Integer> dstPortRange) {
        this.mPolicyId = policyId;
        this.mDscp = dscp;
        this.mSrcAddr = srcAddr;
        this.mDstAddr = dstAddr;
        this.mSrcPort = srcPort;
        this.mProtocol = protocol;
        this.mDstPortRange = dstPortRange;
        if (policyId < 1 || policyId > 255) {
            throw new IllegalArgumentException("Policy ID not in valid range: " + policyId);
        }
        if (dscp < 0 || dscp > 63) {
            throw new IllegalArgumentException("DSCP value not in valid range: " + dscp);
        }
        if (srcPort < -1 || srcPort > 65535) {
            throw new IllegalArgumentException("Source port not in valid range: " + srcPort);
        }
        if (dstPortRange != null && ((((Integer) dstPortRange.getLower()).intValue() < 0 || ((Integer) dstPortRange.getLower()).intValue() > 65535) && (((Integer) dstPortRange.getUpper()).intValue() < 0 || ((Integer) dstPortRange.getUpper()).intValue() > 65535))) {
            throw new IllegalArgumentException("Destination port not in valid range");
        }
        if (srcAddr != null && dstAddr != null && (srcAddr instanceof Inet6Address) != (dstAddr instanceof Inet6Address)) {
            throw new IllegalArgumentException("Source/destination address of different family");
        }
    }

    public int getPolicyId() {
        return this.mPolicyId;
    }

    public int getDscpValue() {
        return this.mDscp;
    }

    public InetAddress getSourceAddress() {
        return this.mSrcAddr;
    }

    public InetAddress getDestinationAddress() {
        return this.mDstAddr;
    }

    public int getSourcePort() {
        return this.mSrcPort;
    }

    public int getProtocol() {
        return this.mProtocol;
    }

    public Range<Integer> getDestinationPortRange() {
        return this.mDstPortRange;
    }

    public String toString() {
        StringBuilder sbAppend = new StringBuilder().append("DscpPolicy { policyId = ").append(this.mPolicyId).append(", dscp = ").append(this.mDscp).append(", srcAddr = ").append(this.mSrcAddr).append(", dstAddr = ").append(this.mDstAddr).append(", srcPort = ").append(this.mSrcPort).append(", protocol = ").append(this.mProtocol).append(", dstPortRange = ");
        Range<Integer> range = this.mDstPortRange;
        return sbAppend.append(range == null ? "none" : range.toString()).append(" }").toString();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DscpPolicy)) {
            return false;
        }
        DscpPolicy that = (DscpPolicy) o;
        return this.mPolicyId == that.mPolicyId && this.mDscp == that.mDscp && Objects.equals(this.mSrcAddr, that.mSrcAddr) && Objects.equals(this.mDstAddr, that.mDstAddr) && this.mSrcPort == that.mSrcPort && this.mProtocol == that.mProtocol && Objects.equals(this.mDstPortRange, that.mDstPortRange);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mPolicyId), Integer.valueOf(this.mDscp), Integer.valueOf(this.mSrcAddr.hashCode()), Integer.valueOf(this.mDstAddr.hashCode()), Integer.valueOf(this.mSrcPort), Integer.valueOf(this.mProtocol), Integer.valueOf(this.mDstPortRange.hashCode()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mPolicyId);
        dest.writeInt(this.mDscp);
        InetAddressUtils.parcelInetAddress(dest, this.mSrcAddr, flags);
        InetAddressUtils.parcelInetAddress(dest, this.mDstAddr, flags);
        dest.writeInt(this.mSrcPort);
        dest.writeInt(this.mProtocol);
        dest.writeBoolean(this.mDstPortRange != null);
        Range<Integer> range = this.mDstPortRange;
        if (range != null) {
            dest.writeInt(((Integer) range.getLower()).intValue());
            dest.writeInt(((Integer) this.mDstPortRange.getUpper()).intValue());
        }
    }

    DscpPolicy(Parcel in) {
        this.mPolicyId = in.readInt();
        this.mDscp = in.readInt();
        this.mSrcAddr = InetAddressUtils.unparcelInetAddress(in);
        this.mDstAddr = InetAddressUtils.unparcelInetAddress(in);
        this.mSrcPort = in.readInt();
        this.mProtocol = in.readInt();
        if (in.readBoolean()) {
            this.mDstPortRange = new Range<>(Integer.valueOf(in.readInt()), Integer.valueOf(in.readInt()));
        } else {
            this.mDstPortRange = null;
        }
    }

    public static final class Builder {
        private final int mDscp;
        private InetAddress mDstAddr;
        private Range<Integer> mDstPortRange;
        private final int mPolicyId;
        private InetAddress mSrcAddr;
        private int mSrcPort = -1;
        private int mProtocol = -1;
        private long mBuilderFieldsSet = 0;

        public Builder(int policyId, int dscpValue) {
            this.mPolicyId = policyId;
            this.mDscp = dscpValue;
        }

        public Builder setSourceAddress(InetAddress value) {
            this.mSrcAddr = value;
            return this;
        }

        public Builder setDestinationAddress(InetAddress value) {
            this.mDstAddr = value;
            return this;
        }

        public Builder setSourcePort(int value) {
            this.mSrcPort = value;
            return this;
        }

        public Builder setProtocol(int value) {
            this.mProtocol = value;
            return this;
        }

        public Builder setDestinationPortRange(Range<Integer> range) {
            this.mDstPortRange = range;
            return this;
        }

        public DscpPolicy build() {
            return new DscpPolicy(this.mPolicyId, this.mDscp, this.mSrcAddr, this.mDstAddr, this.mSrcPort, this.mProtocol, this.mDstPortRange);
        }
    }
}
