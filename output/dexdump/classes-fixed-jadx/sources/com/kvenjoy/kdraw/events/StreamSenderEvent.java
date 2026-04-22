package com.kvenjoy.kdraw.events;

import c4.a;
import c4.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class StreamSenderEvent extends a {
    public static final String COMMAND_COMPLETE = "Command_complete";
    public static final String COMPLETE = "Complete";
    public static final String PAUSE = "Pause";
    public static final String PROGRESS = "Progress";
    public static final String RESUME = "Resume";
    public static final String START = "Start";
    public static final String STOP = "Stop";
    public int commandNumber;

    public StreamSenderEvent(String str, c cVar) {
        super(str, cVar);
    }
}
