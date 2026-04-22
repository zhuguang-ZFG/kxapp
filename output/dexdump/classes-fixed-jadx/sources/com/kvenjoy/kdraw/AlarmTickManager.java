package com.kvenjoy.kdraw;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.kvenjoy.kdraw.machine.CoreService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class AlarmTickManager {
    public static final String ACTION_ALARM = "action_alarm";
    private static volatile AlarmTickManager instance;
    public AlarmManager am;
    public PendingIntent pendingIntent;
    private final List<AlarmTicker> tickerList = new ArrayList();
    private final List<AlarmTicker> removeTickerList = new ArrayList();

    private AlarmTickManager(Context context) {
        this.am = (AlarmManager) context.getSystemService("alarm");
        Intent intent = new Intent(context, (Class<?>) CoreService.class);
        intent.setAction(ACTION_ALARM);
        this.pendingIntent = PendingIntent.getService(context, 0, intent, Build.VERSION.SDK_INT >= 31 ? 67108864 : 268435456);
    }

    public static AlarmTickManager getInstance(Context context) {
        if (instance == null) {
            synchronized (AlarmTickManager.class) {
                if (instance == null) {
                    instance = new AlarmTickManager(context);
                }
            }
        }
        return instance;
    }

    private void tick() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (AlarmTicker alarmTicker : this.tickerList) {
            if (alarmTicker.needTick(jCurrentTimeMillis)) {
                alarmTicker.tick();
            }
        }
        if (this.removeTickerList.isEmpty()) {
            return;
        }
        this.tickerList.removeAll(this.removeTickerList);
        this.removeTickerList.clear();
    }

    public void addTicker(AlarmTicker alarmTicker) {
        if (this.tickerList.contains(alarmTicker)) {
            return;
        }
        this.tickerList.add(alarmTicker);
    }

    public void cancel() {
        this.am.cancel(this.pendingIntent);
    }

    public void getUpAlarmManagerWorkOnOthers(long j5) {
        tick();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31 && !this.am.canScheduleExactAlarms()) {
            KDrawApp.getInst().exit();
        } else if (i5 >= 23) {
            this.am.setExactAndAllowWhileIdle(0, System.currentTimeMillis() + j5, this.pendingIntent);
        } else {
            this.am.setExact(0, System.currentTimeMillis() + j5, this.pendingIntent);
        }
    }

    public void removeTicker(AlarmTicker alarmTicker) {
        if (this.removeTickerList.contains(alarmTicker)) {
            return;
        }
        this.removeTickerList.add(alarmTicker);
    }
}
