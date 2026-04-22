package com.kvenjoy.drawsoft.lib.data;

import b2.i;
import com.kvenjoy.drawsoft.lib.remote.DrawQuality;
import d4.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.util.Properties;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class KATMachineSettings implements Cloneable {
    public float enableRepeatSensor;
    public int feedRate;
    public int jogSpeed;
    public String uuid;
    public float rotateMin = 0.0f;
    public float rotateMax = 0.0f;
    public float offsetX = 7.5f;
    public float offsetY = -61.0f;
    public float penUpMM = 4.0f;
    public float penDownMM = 8.0f;
    public boolean enableLongPenUp = true;
    public float longPenUpMM = 0.0f;
    public float longMoveDist = 10.0f;
    public float minPenLimit = 0.0f;
    public float maxPenLimit = 8.0f;
    public float installPenPos = 7.5f;
    public float targetDistY = 0.0f;
    public String name = "Machine";
    public DrawQuality drawQuality = DrawQuality.VeryLow;
    public int homeDelay = 1;
    public boolean enableR = false;
    public float offsetR = 0.5f;

    public static KATMachineSettings load(File file) {
        try {
            return (KATMachineSettings) new i().d(new InputStreamReader(new FileInputStream(file), "utf-8"), KATMachineSettings.class);
        } catch (FileNotFoundException | UnsupportedEncodingException unused) {
            return null;
        }
    }

    public void apply(KATMachineSettings kATMachineSettings) {
        try {
            for (Field field : KATMachineSettings.class.getFields()) {
                field.set(this, field.get(kATMachineSettings));
            }
        } catch (IllegalAccessException | IllegalArgumentException e5) {
            e5.printStackTrace();
        }
    }

    public KATMachineSettings copy() {
        try {
            return (KATMachineSettings) super.clone();
        } catch (CloneNotSupportedException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public boolean save(File file) {
        String strJ = new i().j(this, KATMachineSettings.class);
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), "utf-8");
            outputStreamWriter.write(strJ);
            outputStreamWriter.close();
            return true;
        } catch (IOException e5) {
            e5.printStackTrace();
            return false;
        }
    }

    public Properties toProperties() {
        Properties properties = new Properties();
        try {
            for (Field field : KATMachineSettings.class.getFields()) {
                properties.put(field.getName(), field.get(this).toString());
            }
        } catch (IllegalAccessException | IllegalArgumentException e5) {
            e5.printStackTrace();
        }
        return properties;
    }

    public void write(b bVar) {
        try {
            byte[] bytes = new i().i(this).getBytes("utf-8");
            bVar.l(bytes.length);
            bVar.j(bytes);
        } catch (UnsupportedEncodingException e5) {
            e5.printStackTrace();
        }
    }

    public void read(b bVar) {
        i iVar = new i();
        int iE = bVar.e();
        byte[] bArr = new byte[iE];
        bVar.f2962a.f(iE - 0, bArr);
        try {
            KATMachineSettings kATMachineSettings = (KATMachineSettings) iVar.e(new String(bArr, "utf-8"));
            for (Field field : KATMachineSettings.class.getFields()) {
                field.set(this, field.get(kATMachineSettings));
            }
        } catch (UnsupportedEncodingException | IllegalAccessException | IllegalArgumentException e5) {
            e5.printStackTrace();
        }
    }
}
