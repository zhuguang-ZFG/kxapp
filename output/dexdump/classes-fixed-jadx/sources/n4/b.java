package n4;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import k4.i;
import k4.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<k4.i> f4003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4004b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4006d;

    public b(List<k4.i> list) {
        this.f4003a = list;
    }

    public final k4.i a(SSLSocket sSLSocket) throws UnknownServiceException {
        k4.i iVar;
        boolean z5;
        int i5 = this.f4004b;
        List<k4.i> list = this.f4003a;
        int size = list.size();
        while (true) {
            if (i5 >= size) {
                iVar = null;
                break;
            }
            iVar = list.get(i5);
            if (iVar.a(sSLSocket)) {
                this.f4004b = i5 + 1;
                break;
            }
            i5++;
        }
        if (iVar == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f4006d + ", modes=" + list + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        int i6 = this.f4004b;
        while (true) {
            if (i6 >= list.size()) {
                z5 = false;
                break;
            }
            if (list.get(i6).a(sSLSocket)) {
                z5 = true;
                break;
            }
            i6++;
        }
        this.f4005c = z5;
        u.a aVar = l4.a.f3817a;
        boolean z6 = this.f4006d;
        aVar.getClass();
        String[] strArr = iVar.f3628c;
        String[] strArrO = strArr != null ? l4.e.o(k4.h.f3608b, sSLSocket.getEnabledCipherSuites(), strArr) : sSLSocket.getEnabledCipherSuites();
        String[] strArr2 = iVar.f3629d;
        String[] strArrO2 = strArr2 != null ? l4.e.o(l4.e.f3829j, sSLSocket.getEnabledProtocols(), strArr2) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        k4.g gVar = k4.h.f3608b;
        byte[] bArr = l4.e.f3821a;
        int length = supportedCipherSuites.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                i7 = -1;
                break;
            }
            if (gVar.compare(supportedCipherSuites[i7], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i7++;
        }
        if (z6 && i7 != -1) {
            String str = supportedCipherSuites[i7];
            int length2 = strArrO.length + 1;
            String[] strArr3 = new String[length2];
            System.arraycopy(strArrO, 0, strArr3, 0, strArrO.length);
            strArr3[length2 - 1] = str;
            strArrO = strArr3;
        }
        i.a aVar2 = new i.a(iVar);
        aVar2.a(strArrO);
        aVar2.c(strArrO2);
        k4.i iVar2 = new k4.i(aVar2);
        String[] strArr4 = iVar2.f3629d;
        if (strArr4 != null) {
            sSLSocket.setEnabledProtocols(strArr4);
        }
        String[] strArr5 = iVar2.f3628c;
        if (strArr5 != null) {
            sSLSocket.setEnabledCipherSuites(strArr5);
        }
        return iVar;
    }
}
