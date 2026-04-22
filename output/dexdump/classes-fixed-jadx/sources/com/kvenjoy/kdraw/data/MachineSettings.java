package com.kvenjoy.kdraw.data;

import com.kvenjoy.drawsoft.lib.CreaterParameters;
import com.kvenjoy.drawsoft.lib.data.AxesData;
import com.kvenjoy.drawsoft.lib.data.Position;
import com.kvenjoy.drawsoft.lib.data.Storage;
import java.util.Properties;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public abstract class MachineSettings {
    public int penDownPos;
    public int penUpPos;
    public boolean enableLongPenUp = com.kvenjoy.drawsoft.lib.data.a.f2507a.getBoolean("enable_long_pen_up", false);
    public float longPenUpMM = com.kvenjoy.drawsoft.lib.data.a.f2507a.getFloat("long_pen_up_pos", 0.0f);
    public float longMoveDist = com.kvenjoy.drawsoft.lib.data.a.f2507a.getFloat("long_move_dist", 20.0f);
    public int feedRate = com.kvenjoy.drawsoft.lib.data.a.f2507a.getInteger("feed_rate", 3000);
    public int jogSpeed = com.kvenjoy.drawsoft.lib.data.a.f2507a.getInteger("jog_speed", 4000);
    public float toolOffDelay = com.kvenjoy.drawsoft.lib.data.a.f2507a.getFloat("tool_off_delay", 0.0f);
    public float toolOnDelay = com.kvenjoy.drawsoft.lib.data.a.f2507a.getFloat("tool_on_delay", 0.0f);
    public String customOnCode = com.kvenjoy.drawsoft.lib.data.a.f2507a.getString("custom_on_code", "M3");
    public String customOffCode = com.kvenjoy.drawsoft.lib.data.a.f2507a.getString("custom_off_code", "M5");

    public void applyProperties(Properties properties) {
        this.feedRate = Integer.parseInt(properties.getProperty("feedRate", "3000"));
        this.jogSpeed = Integer.parseInt(properties.getProperty("jogSpeed", "5000"));
        AxesData axesData = (AxesData) Storage.getStore(AxesData.class);
        axesData.revxy = Boolean.parseBoolean(properties.getProperty("axe_rev_xy", "false"));
        axesData.xAxeRev = Boolean.parseBoolean(properties.getProperty("axe_reverse_x", "false"));
        axesData.yAxeRev = Boolean.parseBoolean(properties.getProperty("axe_reverse_y", "false"));
        axesData.pos = Position.valueOf(properties.getProperty("axe_pos", "LeftUp"));
    }

    public abstract void reset();

    public abstract CreaterParameters toParams();
}
