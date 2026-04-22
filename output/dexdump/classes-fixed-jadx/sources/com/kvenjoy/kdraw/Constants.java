package com.kvenjoy.kdraw;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Constants {
    public static final String APP_URL = "/kvenjoyweb/drawsoftapp";
    public static String BLUCK_NAME = "drawsoft";
    public static final String CACHE_CHARS_DIR = "chars";
    public static final String ERROR_LOG_FILE = "error.txt";
    public static final String M_URL = "https://drawfont.oss-cn-beijing.aliyuncs.com/maintenance.properties";
    public static final int NOTICE_CHANGE_DELAY = 5000;
    public static final String OFFLINE_PRINT_FILE_NAME = "kdraw.gcode";
    public static final String REGISTER_URL = "http://kvenjoy.com/#drawsoft_reg";
    private static final float SIMPLE_FONTS = 0.1f;
    public static final String TEACH_URL = "https://space.bilibili.com/346342724";
    public static final String TEMP_GCODE_FOLDER = "once";
    public static final int USB_BAUD = 115200;
    public static final String USER_FONTS_PATHS = "user_fonts";
    public static String host = "http://www.kvenjoy.com";
    public static final String[] LANGUAGE_DISPLAY = {"简体中文", "English"};
    public static final String[] LANGUAGE = {"zh", "en"};

    public static float getFontSimple() {
        return com.kvenjoy.drawsoft.lib.font.f.m(SIMPLE_FONTS);
    }
}
