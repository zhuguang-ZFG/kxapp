package android.net;

import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.EnumMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@Deprecated
public class NetworkInfo implements Parcelable {
    public static final Parcelable.Creator<NetworkInfo> CREATOR;
    private static final EnumMap<DetailedState, State> stateMap;
    private DetailedState mDetailedState;
    private String mExtraInfo;
    private boolean mIsAvailable;
    private boolean mIsFailover;
    private boolean mIsRoaming;
    private int mNetworkType;
    private String mReason;
    private State mState;
    private int mSubtype;
    private String mSubtypeName;
    private String mTypeName;

    @Deprecated
    public enum DetailedState {
        IDLE,
        SCANNING,
        CONNECTING,
        AUTHENTICATING,
        OBTAINING_IPADDR,
        CONNECTED,
        SUSPENDED,
        DISCONNECTING,
        DISCONNECTED,
        FAILED,
        BLOCKED,
        VERIFYING_POOR_LINK,
        CAPTIVE_PORTAL_CHECK
    }

    @Deprecated
    public enum State {
        CONNECTING,
        CONNECTED,
        SUSPENDED,
        DISCONNECTING,
        DISCONNECTED,
        UNKNOWN
    }

    static {
        EnumMap<DetailedState, State> enumMap = new EnumMap<>(DetailedState.class);
        stateMap = enumMap;
        enumMap.put(DetailedState.IDLE, State.DISCONNECTED);
        enumMap.put(DetailedState.SCANNING, State.DISCONNECTED);
        enumMap.put(DetailedState.CONNECTING, State.CONNECTING);
        enumMap.put(DetailedState.AUTHENTICATING, State.CONNECTING);
        enumMap.put(DetailedState.OBTAINING_IPADDR, State.CONNECTING);
        enumMap.put(DetailedState.VERIFYING_POOR_LINK, State.CONNECTING);
        enumMap.put(DetailedState.CAPTIVE_PORTAL_CHECK, State.CONNECTING);
        enumMap.put(DetailedState.CONNECTED, State.CONNECTED);
        enumMap.put(DetailedState.SUSPENDED, State.SUSPENDED);
        enumMap.put(DetailedState.DISCONNECTING, State.DISCONNECTING);
        enumMap.put(DetailedState.DISCONNECTED, State.DISCONNECTED);
        enumMap.put(DetailedState.FAILED, State.DISCONNECTED);
        enumMap.put(DetailedState.BLOCKED, State.DISCONNECTED);
        CREATOR = new Parcelable.Creator<NetworkInfo>() { // from class: android.net.NetworkInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NetworkInfo createFromParcel(Parcel in) {
                int netType = in.readInt();
                int subtype = in.readInt();
                String typeName = in.readString();
                String subtypeName = in.readString();
                NetworkInfo netInfo = new NetworkInfo(netType, subtype, typeName, subtypeName);
                netInfo.mState = State.valueOf(in.readString());
                netInfo.mDetailedState = DetailedState.valueOf(in.readString());
                netInfo.mIsFailover = in.readInt() != 0;
                netInfo.mIsAvailable = in.readInt() != 0;
                netInfo.mIsRoaming = in.readInt() != 0;
                netInfo.mReason = in.readString();
                netInfo.mExtraInfo = in.readString();
                return netInfo;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NetworkInfo[] newArray(int size) {
                return new NetworkInfo[size];
            }
        };
    }

    public NetworkInfo(int type, int subtype, String typeName, String subtypeName) {
        if (!ConnectivityManager.isNetworkTypeValid(type) && type != -1) {
            throw new IllegalArgumentException("Invalid network type: " + type);
        }
        this.mNetworkType = type;
        this.mSubtype = subtype;
        this.mTypeName = typeName;
        this.mSubtypeName = subtypeName;
        setDetailedState(DetailedState.IDLE, null, null);
        this.mState = State.UNKNOWN;
    }

    public NetworkInfo(NetworkInfo source) {
        if (source != null || SdkLevel.isAtLeastT()) {
            synchronized (source) {
                this.mNetworkType = source.mNetworkType;
                this.mSubtype = source.mSubtype;
                this.mTypeName = source.mTypeName;
                this.mSubtypeName = source.mSubtypeName;
                this.mState = source.mState;
                this.mDetailedState = source.mDetailedState;
                this.mReason = source.mReason;
                this.mExtraInfo = source.mExtraInfo;
                this.mIsFailover = source.mIsFailover;
                this.mIsAvailable = source.mIsAvailable;
                this.mIsRoaming = source.mIsRoaming;
            }
        }
    }

    @Deprecated
    public int getType() {
        int i;
        synchronized (this) {
            i = this.mNetworkType;
        }
        return i;
    }

    @Deprecated
    public void setType(int type) {
        synchronized (this) {
            this.mNetworkType = type;
        }
    }

    @Deprecated
    public int getSubtype() {
        int i;
        synchronized (this) {
            i = this.mSubtype;
        }
        return i;
    }

    public void setSubtype(int subtype, String subtypeName) {
        synchronized (this) {
            this.mSubtype = subtype;
            this.mSubtypeName = subtypeName;
        }
    }

    @Deprecated
    public String getTypeName() {
        String str;
        synchronized (this) {
            str = this.mTypeName;
        }
        return str;
    }

    @Deprecated
    public String getSubtypeName() {
        String str;
        synchronized (this) {
            str = this.mSubtypeName;
        }
        return str;
    }

    @Deprecated
    public boolean isConnectedOrConnecting() {
        boolean z;
        synchronized (this) {
            z = this.mState == State.CONNECTED || this.mState == State.CONNECTING;
        }
        return z;
    }

    @Deprecated
    public boolean isConnected() {
        boolean z;
        synchronized (this) {
            z = this.mState == State.CONNECTED;
        }
        return z;
    }

    @Deprecated
    public boolean isSuspended() {
        boolean z;
        synchronized (this) {
            z = this.mState == State.SUSPENDED;
        }
        return z;
    }

    @Deprecated
    public boolean isAvailable() {
        boolean z;
        synchronized (this) {
            z = this.mIsAvailable;
        }
        return z;
    }

    @Deprecated
    public void setIsAvailable(boolean isAvailable) {
        synchronized (this) {
            this.mIsAvailable = isAvailable;
        }
    }

    @Deprecated
    public boolean isFailover() {
        boolean z;
        synchronized (this) {
            z = this.mIsFailover;
        }
        return z;
    }

    @Deprecated
    public void setFailover(boolean isFailover) {
        synchronized (this) {
            this.mIsFailover = isFailover;
        }
    }

    @Deprecated
    public boolean isRoaming() {
        boolean z;
        synchronized (this) {
            z = this.mIsRoaming;
        }
        return z;
    }

    @Deprecated
    public void setRoaming(boolean isRoaming) {
        synchronized (this) {
            this.mIsRoaming = isRoaming;
        }
    }

    @Deprecated
    public State getState() {
        State state;
        synchronized (this) {
            state = this.mState;
        }
        return state;
    }

    @Deprecated
    public DetailedState getDetailedState() {
        DetailedState detailedState;
        synchronized (this) {
            detailedState = this.mDetailedState;
        }
        return detailedState;
    }

    @Deprecated
    public void setDetailedState(DetailedState detailedState, String reason, String extraInfo) {
        synchronized (this) {
            this.mDetailedState = detailedState;
            State state = stateMap.get(detailedState);
            this.mState = state;
            this.mReason = reason;
            this.mExtraInfo = extraInfo;
            if (state == null && SdkLevel.isAtLeastT()) {
                throw new NullPointerException("Unknown DetailedState : " + detailedState);
            }
        }
    }

    @Deprecated
    public void setExtraInfo(String extraInfo) {
        synchronized (this) {
            this.mExtraInfo = extraInfo;
        }
    }

    public String getReason() {
        String str;
        synchronized (this) {
            str = this.mReason;
        }
        return str;
    }

    @Deprecated
    public String getExtraInfo() {
        String str;
        synchronized (this) {
            str = this.mExtraInfo;
        }
        return str;
    }

    public String toString() {
        String string;
        synchronized (this) {
            StringBuilder builder = new StringBuilder("[");
            StringBuilder sbAppend = builder.append("type: ").append(getTypeName()).append("[").append(getSubtypeName()).append("], state: ").append(this.mState).append("/").append(this.mDetailedState).append(", reason: ");
            String str = this.mReason;
            if (str == null) {
                str = "(unspecified)";
            }
            StringBuilder sbAppend2 = sbAppend.append(str).append(", extra: ");
            String str2 = this.mExtraInfo;
            if (str2 == null) {
                str2 = "(none)";
            }
            sbAppend2.append(str2).append(", failover: ").append(this.mIsFailover).append(", available: ").append(this.mIsAvailable).append(", roaming: ").append(this.mIsRoaming).append("]");
            string = builder.toString();
        }
        return string;
    }

    public String toShortString() {
        String string;
        synchronized (this) {
            StringBuilder builder = new StringBuilder();
            builder.append(getTypeName());
            String subtype = getSubtypeName();
            if (!TextUtils.isEmpty(subtype)) {
                builder.append("[").append(subtype).append("]");
            }
            builder.append(" ");
            builder.append(this.mDetailedState);
            if (this.mIsRoaming) {
                builder.append(" ROAMING");
            }
            if (this.mExtraInfo != null) {
                builder.append(" extra: ").append(this.mExtraInfo);
            }
            string = builder.toString();
        }
        return string;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        synchronized (this) {
            dest.writeInt(this.mNetworkType);
            dest.writeInt(this.mSubtype);
            dest.writeString(this.mTypeName);
            dest.writeString(this.mSubtypeName);
            dest.writeString(this.mState.name());
            dest.writeString(this.mDetailedState.name());
            int i = 1;
            dest.writeInt(this.mIsFailover ? 1 : 0);
            dest.writeInt(this.mIsAvailable ? 1 : 0);
            if (!this.mIsRoaming) {
                i = 0;
            }
            dest.writeInt(i);
            dest.writeString(this.mReason);
            dest.writeString(this.mExtraInfo);
        }
    }
}
