package com.kvenjoy.kdraw.events;

import c4.a;
import c4.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class MainEvent extends a {
    public static final String SERVICE_CONNECTED_TYPE = "main_service_connected";
    public static final String SERVICE_DISCONNECTED_TYPE = "main_service_disconnected";
    public Object data;

    public MainEvent(String str, c cVar) {
        super(str, cVar);
    }
}
