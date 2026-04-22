package android.system;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class IcmpHeaders {
    private IcmpHeaders() {
    }

    public static byte[] createIcmpEchoHdr(boolean ipv4, int seq) {
        byte[] bytes = new byte[8];
        bytes[0] = (byte) (ipv4 ? OsConstants.ICMP_ECHO : OsConstants.ICMP6_ECHO_REQUEST);
        bytes[6] = (byte) (seq >> 8);
        bytes[7] = (byte) seq;
        return bytes;
    }
}
