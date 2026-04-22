package com.kvenjoy.kdraw.machine;

import com.kvenjoy.kdraw.AlarmTicker;
import com.kvenjoy.kdraw.KDrawApp;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class KeepAvailableTicker extends AlarmTicker {
    private static final int AVAILABLE_INVALID_COUNT = 5;
    private int keepErrorCount;

    public KeepAvailableTicker() {
        super(120000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tick$0(JSONObject jSONObject) {
        if (jSONObject != null) {
            KDrawApp.getInst().getNetUtils().setServerTime(jSONObject.optLong("serverTime"));
            KDrawApp.getInst().getNetUtils().updateToken(jSONObject.optString("token"));
            return;
        }
        int i5 = this.keepErrorCount + 1;
        this.keepErrorCount = i5;
        if (i5 >= 5) {
            KDrawApp.getInst().getNetUtils().lostLogin();
        }
    }

    @Override // com.kvenjoy.kdraw.AlarmTicker
    public void tick() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("act", "keep");
        } catch (JSONException e5) {
            e5.printStackTrace();
        }
        KDrawApp.getInst().getNetUtils().asyncPost("kvenjoyweb/cgi_bin", jSONObject, new s2.d(this));
    }
}
