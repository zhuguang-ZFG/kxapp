package com.kvenjoy.kdraw.font;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.OSSObjectSummary;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.net.BosUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LoadFontTask extends AsyncTask<Object, Float, List<com.kvenjoy.drawsoft.lib.font.c>> {
    private final Listener listener;
    private final FontLocation location;
    private int totalPage;

    public interface Listener {
        void cancelled();

        void end(List<com.kvenjoy.drawsoft.lib.font.c> list, int i5);

        void progress(float f);
    }

    public LoadFontTask(FontLocation fontLocation, Listener listener) {
        this.location = fontLocation;
        this.listener = listener;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        this.listener.cancelled();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(List<com.kvenjoy.drawsoft.lib.font.c> list) {
        if (list == null) {
            Toast.makeText(KDrawApp.getContext(), R.string.check_network, 0).show();
        } else if (this.location == FontLocation.Internet) {
            Iterator<com.kvenjoy.drawsoft.lib.font.c> it = list.iterator();
            while (it.hasNext()) {
                ((NetGcodeFont) it.next()).initHandler();
            }
        }
        this.listener.end(list, this.totalPage);
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Float... fArr) {
        this.listener.progress(fArr[0].floatValue());
    }

    @Override // android.os.AsyncTask
    public List<com.kvenjoy.drawsoft.lib.font.c> doInBackground(Object... objArr) throws Throwable {
        FileInputStream fileInputStream;
        ArrayList arrayList = new ArrayList();
        FontLocation fontLocation = this.location;
        FileInputStream fileInputStream2 = null;
        if (fontLocation == FontLocation.Local) {
            Settings.getInst().checkFontAvailable();
            List<File> localFonts = k2.b.f3558a.getLocalFonts();
            int i5 = 0;
            while (i5 < localFonts.size()) {
                File file = localFonts.get(i5);
                com.kvenjoy.drawsoft.lib.font.c cVar = new com.kvenjoy.drawsoft.lib.font.c();
                cVar.fileName = file.getName();
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            cVar.readAsList(fileInputStream);
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2 = fileInputStream;
                            a5.e.a(fileInputStream2);
                            throw th;
                        }
                    } catch (Exception unused) {
                        cVar.isBadFont = true;
                    }
                } catch (Exception unused2) {
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                a5.e.a(fileInputStream);
                if (isCancelled()) {
                    break;
                }
                arrayList.add(cVar);
                i5++;
                publishProgress(Float.valueOf(i5 / localFonts.size()));
            }
        } else if (fontLocation == FontLocation.Cloud) {
            OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(KDrawApp.getContext());
            if (oSSClientBuildClientWithoutExp == null) {
                return null;
            }
            ListObjectsRequest listObjectsRequest = new ListObjectsRequest(Constants.BLUCK_NAME);
            listObjectsRequest.setPrefix("user_fonts/" + Settings.getInst().cloudOssuid);
            try {
                List<OSSObjectSummary> objectSummaries = oSSClientBuildClientWithoutExp.listObjects(listObjectsRequest).getObjectSummaries();
                for (int i6 = 0; i6 < objectSummaries.size(); i6++) {
                    OSSObjectSummary oSSObjectSummary = objectSummaries.get(i6);
                    String key = oSSObjectSummary.getKey();
                    if (key.contains(com.kvenjoy.drawsoft.lib.font.c.GCODE_FONT_EXP)) {
                        try {
                            GetObjectResult object = oSSClientBuildClientWithoutExp.getObject(new GetObjectRequest(oSSObjectSummary.getBucketName(), key));
                            com.kvenjoy.drawsoft.lib.font.c cVar2 = new com.kvenjoy.drawsoft.lib.font.c();
                            cVar2.fileName = key;
                            InputStream objectContent = object.getObjectContent();
                            cVar2.readAsList(objectContent);
                            objectContent.close();
                            if (isCancelled()) {
                                break;
                            }
                            arrayList.add(cVar2);
                            publishProgress(Float.valueOf((i6 + 1) / objectSummaries.size()));
                        } catch (Exception unused3) {
                            continue;
                        }
                    }
                }
            } catch (Exception unused4) {
                return null;
            }
        } else if (fontLocation == FontLocation.Internet) {
            HashMap map = new HashMap();
            map.put("act", 3);
            int iIntValue = ((Integer) objArr[0]).intValue();
            int iIntValue2 = ((Integer) objArr[1]).intValue();
            String str = (String) objArr[2];
            map.put("order", Integer.valueOf(iIntValue));
            map.put("page", Integer.valueOf(iIntValue2));
            if (!TextUtils.isEmpty(str)) {
                map.put("filter", str);
            }
            String str2 = KDrawApp.getInst().getNetUtils().get("/kvenjoyweb/drawsoftdo", map, null);
            if (str2 != null && !isCancelled()) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (!jSONObject.has("error")) {
                        this.totalPage = jSONObject.getInt("totalPage");
                        JSONArray jSONArray = jSONObject.getJSONArray("list");
                        int i7 = 0;
                        while (i7 < jSONArray.length()) {
                            arrayList.add(new NetGcodeFont(jSONArray.getJSONObject(i7)));
                            i7++;
                            publishProgress(Float.valueOf(i7 / jSONArray.length()));
                        }
                    }
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        }
        return arrayList;
    }
}
