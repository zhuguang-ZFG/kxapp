package com.alibaba.sdk.android.oss.network;

import android.os.ParcelFileDescriptor;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.OSSRetryHandler;
import com.alibaba.sdk.android.oss.internal.OSSRetryType;
import com.alibaba.sdk.android.oss.internal.RequestMessage;
import com.alibaba.sdk.android.oss.internal.ResponseMessage;
import com.alibaba.sdk.android.oss.internal.ResponseParser;
import com.alibaba.sdk.android.oss.internal.ResponseParsers;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.stub.StubApp;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.zip.CheckedInputStream;
import k4.a0;
import k4.p;
import k4.s;
import k4.u;
import k4.w;
import k4.x;
import k4.y;
import k4.z;
import l4.e;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class OSSRequestTask<T extends OSSResult> implements Callable<T> {
    private u client;
    private ExecutionContext context;
    private int currentRetryCount = 0;
    private RequestMessage message;
    private ResponseParser<T> responseParser;
    private OSSRetryHandler retryHandler;

    /* JADX INFO: renamed from: com.alibaba.sdk.android.oss.network.OSSRequestTask$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod = iArr;
            try {
                iArr[HttpMethod.POST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.PUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.GET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.HEAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public OSSRequestTask(RequestMessage requestMessage, ResponseParser responseParser, ExecutionContext executionContext, int i5) {
        this.responseParser = responseParser;
        this.message = requestMessage;
        this.context = executionContext;
        this.client = executionContext.getClient();
        this.retryHandler = new OSSRetryHandler(i5);
    }

    private ResponseMessage buildResponseMessage(RequestMessage requestMessage, z zVar) {
        ResponseMessage responseMessage = new ResponseMessage();
        responseMessage.setRequest(requestMessage);
        responseMessage.setResponse(zVar);
        HashMap map = new HashMap();
        p pVar = zVar.f3779g;
        for (int i5 = 0; i5 < pVar.f3666a.length / 2; i5++) {
            map.put(pVar.d(i5), pVar.g(i5));
        }
        responseMessage.setHeaders(map);
        responseMessage.setStatusCode(zVar.f3777d);
        a0 a0Var = zVar.f3780h;
        responseMessage.setContentLength(a0Var.contentLength());
        responseMessage.setContent(a0Var.byteStream());
        return responseMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01b0 A[Catch: Exception -> 0x02e0, TryCatch #0 {Exception -> 0x02e0, blocks: (B:3:0x0006, B:5:0x0012, B:6:0x0023, B:8:0x0044, B:10:0x004d, B:12:0x005a, B:13:0x006b, B:15:0x0071, B:16:0x0092, B:69:0x0212, B:27:0x00d9, B:28:0x00e2, B:29:0x00e7, B:33:0x00f3, B:35:0x0100, B:62:0x01b0, B:64:0x01b8, B:65:0x01c3, B:67:0x01e3, B:68:0x01ff, B:36:0x0115, B:38:0x011f, B:41:0x013b, B:42:0x0142, B:43:0x0143, B:45:0x014b, B:48:0x0181, B:54:0x018c, B:55:0x018f, B:56:0x0190, B:58:0x0198, B:60:0x01a7, B:11:0x0054, B:87:0x02d8, B:88:0x02df), top: B:146:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e1  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T call() throws Exception {
        w wVarD;
        x xVarA;
        Exception clientException;
        ResponseMessage responseMessageBuildResponseMessage;
        OSSRequest request;
        long contentLength;
        String stringBody;
        InputStream fileInputStream;
        InputStream content;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        try {
            if (StubApp.getOrigApplicationContext(this.context.getApplicationContext()) != null) {
                OSSLog.logInfo(OSSUtils.buildBaseLogInfo(StubApp.getOrigApplicationContext(this.context.getApplicationContext())));
            }
            OSSLog.logDebug("[call] - ");
            request = this.context.getRequest();
            OSSUtils.ensureRequestValid(request, this.message);
            OSSUtils.signRequest(this.message);
        } catch (Exception e5) {
            e = e5;
            wVarD = null;
            xVarA = null;
        }
        if (this.context.getCancellationHandler().isCancelled()) {
            throw new InterruptedIOException("This task is cancelled!");
        }
        x.a aVar = new x.a();
        aVar.d(request instanceof ListBucketsRequest ? this.message.buildOSSServiceURL() : this.message.buildCanonicalURL());
        for (String str : this.message.getHeaders().keySet()) {
            String str2 = (String) this.message.getHeaders().get(str);
            p.a aVar2 = aVar.f3764c;
            aVar2.getClass();
            p.a(str);
            p.b(str2, str);
            aVar2.a(str, str2);
        }
        String str3 = (String) this.message.getHeaders().get(HttpHeaders.CONTENT_TYPE);
        OSSLog.logDebug("request method = " + this.message.getMethod());
        int i5 = AnonymousClass1.$SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[this.message.getMethod().ordinal()];
        if (i5 == 1 || i5 == 2) {
            OSSUtils.assertTrue(str3 != null, "Content type can't be null when upload!");
            if (this.message.getUploadData() != null) {
                content = new ByteArrayInputStream(this.message.getUploadData());
                contentLength = this.message.getUploadData().length;
            } else {
                contentLength = 0;
                if (this.message.getUploadFilePath() != null) {
                    File file = new File(this.message.getUploadFilePath());
                    fileInputStream = new FileInputStream(file);
                    long length = file.length();
                    if (length <= 0) {
                        throw new ClientException("the length of file is 0!");
                    }
                    stringBody = null;
                    contentLength = length;
                } else if (this.message.getUploadUri() != null) {
                    content = StubApp.getOrigApplicationContext(this.context.getApplicationContext()).getContentResolver().openInputStream(this.message.getUploadUri());
                    try {
                        parcelFileDescriptorOpenFileDescriptor = StubApp.getOrigApplicationContext(this.context.getApplicationContext()).getContentResolver().openFileDescriptor(this.message.getUploadUri(), "r");
                        try {
                            long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            contentLength = statSize;
                        } catch (Throwable th) {
                            th = th;
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        parcelFileDescriptorOpenFileDescriptor = null;
                    }
                } else if (this.message.getContent() != null) {
                    content = this.message.getContent();
                    contentLength = this.message.getContentLength();
                } else {
                    stringBody = this.message.getStringBody();
                    fileInputStream = null;
                }
                if (fileInputStream == null) {
                    if (this.message.isCheckCRC64()) {
                        fileInputStream = new CheckedInputStream(fileInputStream, new CRC64());
                    }
                    this.message.setContent(fileInputStream);
                    this.message.setContentLength(contentLength);
                    aVar.b(this.message.getMethod().toString(), NetworkProgressHelper.addProgressRequestBody(fileInputStream, contentLength, str3, this.context));
                } else if (stringBody != null) {
                    aVar.b(this.message.getMethod().toString(), y.create(s.b(str3), stringBody.getBytes("UTF-8")));
                } else {
                    aVar.b(this.message.getMethod().toString(), y.create((s) null, new byte[0]));
                }
            }
            fileInputStream = content;
            stringBody = null;
            if (fileInputStream == null) {
            }
        } else if (i5 == 3) {
            aVar.b("GET", null);
        } else if (i5 == 4) {
            aVar.b("HEAD", null);
        } else if (i5 == 5) {
            aVar.b("DELETE", e.f3825e);
        }
        xVarA = aVar.a();
        try {
            if (request instanceof GetObjectRequest) {
                this.client = NetworkProgressHelper.addProgressResponseListener(this.client, this.context);
                OSSLog.logDebug("getObject");
            }
            u uVar = this.client;
            uVar.getClass();
            wVarD = w.d(uVar, xVarA, false);
        } catch (Exception e6) {
            e = e6;
            wVarD = null;
        }
        try {
            this.context.getCancellationHandler().setCall(wVarD);
            z zVarB = wVarD.b();
            if (OSSLog.isEnableLog()) {
                TreeMap treeMapF = zVarB.f3779g.f();
                StringBuilder sb = new StringBuilder();
                sb.append("response:---------------------\n");
                sb.append("response code: " + zVarB.f3777d + " for url: " + xVarA.f3757a + "\n");
                for (String str4 : treeMapF.keySet()) {
                    sb.append("responseHeader [" + str4 + "]: ");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append((String) ((List) treeMapF.get(str4)).get(0));
                    sb2.append("\n");
                    sb.append(sb2.toString());
                }
                OSSLog.logDebug(sb.toString());
            }
            responseMessageBuildResponseMessage = buildResponseMessage(this.message, zVarB);
            clientException = null;
        } catch (Exception e7) {
            e = e7;
            OSSLog.logError("Encounter local execpiton: " + e.toString());
            if (OSSLog.isEnableLog()) {
                e.printStackTrace();
            }
            clientException = new ClientException(e.getMessage(), e);
            responseMessageBuildResponseMessage = null;
        }
        if (clientException == null && (responseMessageBuildResponseMessage.getStatusCode() == 203 || responseMessageBuildResponseMessage.getStatusCode() >= 300)) {
            clientException = ResponseParsers.parseResponseErrorXML(responseMessageBuildResponseMessage, xVarA.f3758b.equals("HEAD"));
        } else if (clientException == null) {
            try {
                T t = (T) this.responseParser.parse(responseMessageBuildResponseMessage);
                if (this.context.getCompletedCallback() != null) {
                    this.context.getCompletedCallback().onSuccess(this.context.getRequest(), t);
                }
                return t;
            } catch (IOException e8) {
                clientException = new ClientException(e8.getMessage(), e8);
            }
        }
        if ((wVarD != null && wVarD.f3751c.d()) || this.context.getCancellationHandler().isCancelled()) {
            clientException = new ClientException("Task is cancelled!", clientException.getCause(), Boolean.TRUE);
        }
        OSSRetryType oSSRetryTypeShouldRetry = this.retryHandler.shouldRetry(clientException, this.currentRetryCount);
        OSSLog.logError("[run] - retry, retry type: " + oSSRetryTypeShouldRetry);
        if (oSSRetryTypeShouldRetry == OSSRetryType.OSSRetryTypeShouldRetry) {
            this.currentRetryCount++;
            if (this.context.getRetryCallback() != null) {
                this.context.getRetryCallback().onRetryCallback();
            }
            try {
                Thread.sleep(this.retryHandler.timeInterval(this.currentRetryCount, oSSRetryTypeShouldRetry));
            } catch (InterruptedException e9) {
                Thread.currentThread().interrupt();
                e9.printStackTrace();
            }
            return (T) call();
        }
        if (oSSRetryTypeShouldRetry != OSSRetryType.OSSRetryTypeShouldFixedTimeSkewedAndRetry) {
            if (clientException instanceof ClientException) {
                if (this.context.getCompletedCallback() == null) {
                    throw clientException;
                }
                this.context.getCompletedCallback().onFailure(this.context.getRequest(), (ClientException) clientException, null);
                throw clientException;
            }
            if (this.context.getCompletedCallback() == null) {
                throw clientException;
            }
            this.context.getCompletedCallback().onFailure(this.context.getRequest(), null, (ServiceException) clientException);
            throw clientException;
        }
        if (responseMessageBuildResponseMessage != null) {
            String str5 = (String) responseMessageBuildResponseMessage.getHeaders().get(HttpHeaders.DATE);
            try {
                DateUtil.setCurrentServerTime(DateUtil.parseRfc822Date(str5).getTime());
                this.message.getHeaders().put(HttpHeaders.DATE, str5);
            } catch (Exception unused) {
                OSSLog.logError("[error] - synchronize time, reponseDate:" + str5);
            }
        }
        this.currentRetryCount++;
        if (this.context.getRetryCallback() != null) {
            this.context.getRetryCallback().onRetryCallback();
        }
        return (T) call();
    }
}
