package android.net;

import android.annotation.SystemApi;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@SystemApi
public abstract class QosCallback {

    public static class QosCallbackRegistrationException extends RuntimeException {
    }

    public void onError(QosCallbackException exception) {
    }

    public void onQosSessionAvailable(QosSession session, QosSessionAttributes sessionAttributes) {
    }

    public void onQosSessionLost(QosSession session) {
    }
}
