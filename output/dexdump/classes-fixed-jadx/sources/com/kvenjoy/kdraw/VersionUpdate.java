package com.kvenjoy.kdraw;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.text.Html;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;
import k4.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class VersionUpdate {
    private static VersionUpdate instance;
    private Config config;
    private androidx.appcompat.app.i context;
    private DownloadTask downloadTask;
    private LoadConfigTask loadConfigTask;
    private androidx.activity.result.c<Intent> versionUpdateLauncher;
    private WaitingDialog waitingDialog;

    public static class Config {
        public String authority;
        public String updateConfigFileUrl;

        public Config(String str, String str2) {
            this.updateConfigFileUrl = str;
            this.authority = str2;
        }
    }

    public interface DownloadCallback {
        void onDownload(String str);

        void onProgressUpdate(float f);
    }

    public static class DownloadTask extends AsyncTask<String, Float, String> {
        private final DownloadCallback callback;

        public DownloadTask(DownloadCallback downloadCallback) {
            this.callback = downloadCallback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00b4 A[Catch: IOException -> 0x00b0, TRY_LEAVE, TryCatch #4 {IOException -> 0x00b0, blocks: (B:44:0x00ac, B:48:0x00b4), top: B:53:0x00ac }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.io.FileOutputStream] */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, k4.u] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r3v6, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r4v3 */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String doInBackground(String... strArr) throws Throwable {
            ?? r12;
            FileOutputStream fileOutputStream;
            String str = strArr[0];
            String strSubstring = str.substring(str.lastIndexOf("/") + 1);
            ?? httpClient = KDrawApp.getInst().getNetUtils().getHttpClient();
            x.a aVar = new x.a();
            aVar.d(str);
            k4.x xVarA = aVar.a();
            ?? r42 = 0;
            try {
                try {
                    httpClient.getClass();
                    k4.a0 a0Var = k4.w.d(httpClient, xVarA, false).b().f3780h;
                    if (a0Var == null) {
                        return null;
                    }
                    httpClient = a0Var.byteStream();
                    try {
                        long jContentLength = a0Var.contentLength();
                        File file = new File(k2.b.f3558a.getAppPath(), strSubstring);
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[128];
                            int i5 = 0;
                            while (true) {
                                int i6 = httpClient.read(bArr);
                                if (i6 == -1 || isCancelled()) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i6);
                                i5 += i6;
                                publishProgress(Float.valueOf(i5 / jContentLength));
                            }
                            String path = file.getPath();
                            try {
                                httpClient.close();
                                fileOutputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                            return path;
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        fileOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        strSubstring = null;
                        r42 = httpClient;
                        r12 = strSubstring;
                        if (r42 != 0) {
                        }
                        if (r12 != 0) {
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e8) {
                e = e8;
                fileOutputStream = null;
                httpClient = 0;
            } catch (Throwable th3) {
                th = th3;
                r12 = 0;
                if (r42 != 0) {
                    try {
                        r42.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                        throw th;
                    }
                }
                if (r12 != 0) {
                    r12.close();
                }
                throw th;
            }
            e.printStackTrace();
            if (httpClient != 0) {
                try {
                    httpClient.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            this.callback.onDownload(str);
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Float... fArr) {
            this.callback.onProgressUpdate(fArr[0].floatValue());
        }
    }

    public interface LoadConfigCallback {
        void onLoadedConfig(Properties properties);
    }

    public static class LoadConfigTask extends AsyncTask<Object, Float, Properties> {
        private final LoadConfigCallback callback;

        public LoadConfigTask(LoadConfigCallback loadConfigCallback) {
            this.callback = loadConfigCallback;
        }

        @Override // android.os.AsyncTask
        public Properties doInBackground(Object[] objArr) {
            k4.a0 a0Var;
            String str = (String) objArr[0];
            int iIntValue = ((Integer) objArr[1]).intValue();
            try {
                k4.u httpClient = KDrawApp.getInst().getNetUtils().getHttpClient();
                x.a aVar = new x.a();
                aVar.d(str);
                k4.x xVarA = aVar.a();
                httpClient.getClass();
                k4.z zVarB = k4.w.d(httpClient, xVarA, false).b();
                if (!zVarB.b() || (a0Var = zVarB.f3780h) == null) {
                    return null;
                }
                InputStream inputStreamByteStream = a0Var.byteStream();
                Properties properties = new Properties();
                properties.load(new InputStreamReader(inputStreamByteStream, StandardCharsets.UTF_8));
                zVarB.close();
                if (Integer.parseInt(properties.getProperty("versionCode", "0")) > iIntValue) {
                    return properties;
                }
                return null;
            } catch (Exception e5) {
                e5.printStackTrace();
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Properties properties) {
            this.callback.onLoadedConfig(properties);
        }
    }

    public static VersionUpdate getInstance() {
        if (instance == null) {
            instance = new VersionUpdate();
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkUpdate$0(androidx.activity.result.a aVar) {
        installApk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkUpdate$1(Properties properties, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            startDownload(properties.getProperty("downloadUrl"));
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkUpdate$2(androidx.appcompat.app.i iVar, Properties properties) {
        this.loadConfigTask = null;
        if (properties == null || iVar.isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(iVar, R.style.AlertDialogStyle);
        builder.setTitle(R.string.new_version_found);
        builder.setMessage(Html.fromHtml(iVar.getString(R.string.new_version_message) + "<br/>" + properties.getProperty("updateLog", GcodePreprocessorUtils.EMPTY)));
        b bVar = new b(2, this, properties);
        builder.setPositiveButton(R.string.update, bVar);
        builder.setNegativeButton(R.string.cancel, bVar);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$installApk$3(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            try {
                this.versionUpdateLauncher.a(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES"));
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(this.context, R.string.install_from_web, 0).show();
            }
        }
    }

    private void startDownload(String str) {
        this.downloadTask = new DownloadTask(new DownloadCallback() { // from class: com.kvenjoy.kdraw.VersionUpdate.1
            @Override // com.kvenjoy.kdraw.VersionUpdate.DownloadCallback
            public void onDownload(String str2) {
                VersionUpdate.this.waitingDialog.dismissAllowingStateLoss();
                VersionUpdate.this.downloadTask = null;
                if (str2 != null) {
                    VersionUpdate.this.installApk();
                }
            }

            @Override // com.kvenjoy.kdraw.VersionUpdate.DownloadCallback
            public void onProgressUpdate(float f) {
                VersionUpdate.this.waitingDialog.setProgress(f, 1.0f);
            }
        });
        WaitingDialog waitingDialog = new WaitingDialog(this.downloadTask, true);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(this.context.getSupportFragmentManager(), "download");
        this.downloadTask.execute(str);
    }

    public void checkUpdate(final androidx.appcompat.app.i iVar, Config config) {
        this.context = iVar;
        this.config = config;
        this.versionUpdateLauncher = iVar.registerForActivityResult(new b.c(), new w(1, this));
        LoadConfigTask loadConfigTask = new LoadConfigTask(new LoadConfigCallback() { // from class: com.kvenjoy.kdraw.k0
            @Override // com.kvenjoy.kdraw.VersionUpdate.LoadConfigCallback
            public final void onLoadedConfig(Properties properties) {
                this.f2711a.lambda$checkUpdate$2(iVar, properties);
            }
        });
        this.loadConfigTask = loadConfigTask;
        loadConfigTask.execute(config.updateConfigFileUrl, Integer.valueOf(Utils.getVersionCode(iVar)));
    }

    public void installApk() {
        int i5 = Build.VERSION.SDK_INT;
        int i6 = 1;
        if (i5 >= 26 && !this.context.getPackageManager().canRequestPackageInstalls()) {
            Utils.showChooseDialog(this.context, R.string.request_install_apk, new c0(i6, this));
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        String str = k2.b.f3558a.getAppPath() + "/kdraw.apk";
        if (i5 >= 24) {
            intent.setFlags(1);
            intent.setDataAndType(FileProvider.a(this.context, this.config.authority).b(new File(str)), "application/vnd.android.package-archive");
        } else {
            intent.setDataAndType(Uri.parse(str), "application/vnd.android.package-archive");
            intent.setFlags(268435456);
        }
        this.context.startActivity(intent);
    }
}
