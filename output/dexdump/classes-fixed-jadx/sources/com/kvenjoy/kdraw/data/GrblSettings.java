package com.kvenjoy.kdraw.data;

import com.kvenjoy.drawsoft.lib.CreaterParameters;
import com.kvenjoy.drawsoft.lib.data.FontsSetData;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.drawsoft.lib.grbl.GrblParameters;
import com.kvenjoy.drawsoft.lib.grbl.Type;
import com.kvenjoy.kdraw.picture.PictureFragment;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Properties;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class GrblSettings extends MachineSettings {
    public boolean ecoServo;
    public Type type = Type.valueOf(com.kvenjoy.drawsoft.lib.data.a.f2507a.getString("grbl_type", Type.Servo.name()));
    public final transient HashMap<Integer, Float> kv = new HashMap<>();
    public float zOn = com.kvenjoy.drawsoft.lib.data.a.f2507a.getFloat("zOn", 2.0f);
    public float zOff = com.kvenjoy.drawsoft.lib.data.a.f2507a.getFloat("zOff", 0.0f);
    public int laserS = com.kvenjoy.drawsoft.lib.data.a.f2507a.getInteger("laser_power", 1000);
    public int zSpeed = com.kvenjoy.drawsoft.lib.data.a.f2507a.getInteger("zSpeed", 3000);
    public String gcode_toolOn = "M3";
    public String gcode_toolOff = "M5";

    @Override // com.kvenjoy.kdraw.data.MachineSettings
    public void applyProperties(Properties properties) {
        super.applyProperties(properties);
        this.type = Type.valueOf(properties.getProperty(PictureFragment.KEY_TYPE, Type.Stepper.name()));
        this.zOn = Float.parseFloat(properties.getProperty("zOn", "2"));
        this.zOff = Float.parseFloat(properties.getProperty("zOff", "0"));
        this.zSpeed = Integer.parseInt(properties.getProperty("zSpeed", "5000"));
    }

    public GrblParameters buildGrblPars() {
        GrblParameters grblParameters = new GrblParameters();
        grblParameters.toolOnDelay = this.toolOnDelay;
        grblParameters.toolOffDelay = this.toolOffDelay;
        return grblParameters;
    }

    public void readFromMachine(int i5, float f) {
        if (i5 == 6) {
            this.ecoServo = f == 0.0f;
        }
        this.kv.put(Integer.valueOf(i5), Float.valueOf(f));
    }

    @Override // com.kvenjoy.kdraw.data.MachineSettings
    public void reset() {
        this.penUpPos = 50;
        this.penDownPos = 0;
        this.type = Type.Servo;
        this.ecoServo = false;
    }

    @Override // com.kvenjoy.kdraw.data.MachineSettings
    public CreaterParameters toParams() {
        GrblParameters grblParameters = new GrblParameters();
        grblParameters.feedRate = this.feedRate;
        grblParameters.jogSpeed = this.jogSpeed;
        grblParameters.laserS = this.laserS;
        grblParameters.penDownPos = this.penDownPos;
        grblParameters.penUpPos = this.penUpPos;
        grblParameters.type = this.type;
        grblParameters.zOff = this.zOff;
        grblParameters.zOn = this.zOn;
        grblParameters.zSpeed = this.zSpeed;
        grblParameters.toolOffDelay = this.toolOffDelay;
        grblParameters.toolOnDelay = this.toolOnDelay;
        grblParameters.enableLongPenUp = this.enableLongPenUp;
        grblParameters.longPenUpMM = this.longPenUpMM;
        grblParameters.longMoveDist = this.longMoveDist;
        grblParameters.customOn = this.customOnCode;
        grblParameters.customOff = this.customOffCode;
        grblParameters.enableTail = ((FontsSetData) Storage.getStore(FontsSetData.class)).enableTail;
        grblParameters.minTailSize = r1.minTail;
        grblParameters.maxTailSize = r1.maxTail;
        return grblParameters;
    }

    public Properties toProperties() {
        Properties properties = new Properties();
        Iterator<Integer> it = this.kv.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            float fFloatValue = this.kv.get(Integer.valueOf(iIntValue)).floatValue();
            properties.put(iIntValue + GcodePreprocessorUtils.EMPTY, fFloatValue + GcodePreprocessorUtils.EMPTY);
        }
        return properties;
    }
}
