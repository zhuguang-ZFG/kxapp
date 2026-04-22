package com.kvenjoy.kdraw.events;

import c4.a;
import c4.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class MachineEvent extends a {
    public static final String ERROR = "Error";
    public static final String ESP_CMD = "Esp command";
    public static final String ESP_MSG = "Esp msg";
    public static final String JSON = "Json";
    public static final String RECEIVE_MESSAGE = "Receive message";
    public static final String RESEND = "Resend";
    public static final String RESPONSE_OK = "Response OK";
    public static final String SETTINGS = "Settings";
    public static final String STATUS = "status";
    public static final String TYPE_COMMAND_LOG = "command log";
    public static final String TYPE_CONNECTED = "connected";
    public static final String TYPE_DISCONNECTED = "disconnected";
    public Object data;

    public MachineEvent(String str, c cVar) {
        super(str, cVar);
    }
}
