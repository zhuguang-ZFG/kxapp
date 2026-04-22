package com.alibaba.sdk.android.oss.internal;

import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.activity.b;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.TaskCancelException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.OSSSharedPreferences;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListPartsRequest;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.PartSummary;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.stub.StubApp;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.CheckedInputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SequenceUploadTask extends BaseMultipartUploadTask<ResumableUploadRequest, ResumableUploadResult> {
    private List<Integer> mAlreadyUploadIndex;
    private File mCRC64RecordFile;
    private long mFirstPartSize;
    private File mRecordFile;
    private OSSSharedPreferences mSp;

    public SequenceUploadTask(ResumableUploadRequest resumableUploadRequest, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> oSSCompletedCallback, ExecutionContext executionContext, InternalRequestOperation internalRequestOperation) {
        super(internalRequestOperation, resumableUploadRequest, oSSCompletedCallback, executionContext);
        this.mAlreadyUploadIndex = new ArrayList();
        this.mSp = OSSSharedPreferences.instance(StubApp.getOrigApplicationContext(this.mContext.getApplicationContext()));
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    public void abortThisUpload() {
        if (this.mUploadId != null) {
            this.mApiOperation.abortMultipartUpload(new AbortMultipartUploadRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId), null).waitUntilFinished();
        }
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    public void checkException() throws Throwable {
        ObjectOutputStream objectOutputStream;
        if (this.mContext.getCancellationHandler().isCancelled()) {
            if (((ResumableUploadRequest) this.mRequest).deleteUploadOnCancelling().booleanValue()) {
                abortThisUpload();
                File file = this.mRecordFile;
                if (file != null) {
                    file.delete();
                }
            } else {
                List<PartETag> list = this.mPartETags;
                if (list != null && list.size() > 0 && this.mCheckCRC64 && ((ResumableUploadRequest) this.mRequest).getRecordDirectory() != null) {
                    HashMap map = new HashMap();
                    for (PartETag partETag : this.mPartETags) {
                        map.put(Integer.valueOf(partETag.getPartNumber()), Long.valueOf(partETag.getCRC64()));
                    }
                    ObjectOutputStream objectOutputStream2 = null;
                    try {
                        try {
                            File file2 = new File(((ResumableUploadRequest) this.mRequest).getRecordDirectory() + File.separator + this.mUploadId);
                            this.mCRC64RecordFile = file2;
                            if (!file2.exists()) {
                                this.mCRC64RecordFile.createNewFile();
                            }
                            objectOutputStream = new ObjectOutputStream(new FileOutputStream(this.mCRC64RecordFile));
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                    try {
                        objectOutputStream.writeObject(map);
                        objectOutputStream.close();
                    } catch (IOException e6) {
                        e = e6;
                        objectOutputStream2 = objectOutputStream;
                        OSSLog.logThrowable2Local(e);
                        if (objectOutputStream2 != null) {
                            objectOutputStream2.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream2 = objectOutputStream;
                        if (objectOutputStream2 != null) {
                            objectOutputStream2.close();
                        }
                        throw th;
                    }
                }
            }
        }
        super.checkException();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    public ResumableUploadResult doMultipartUpload() throws Throwable {
        long j5 = this.mUploadedLength;
        checkCancel();
        int[] iArr = this.mPartAttr;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (this.mPartETags.size() > 0 && this.mAlreadyUploadIndex.size() > 0) {
            long jLongValue = this.mUploadedLength;
            if (jLongValue > this.mFileLength) {
                throw new ClientException("The uploading file is inconsistent with before");
            }
            if (this.mFirstPartSize != i5) {
                throw new ClientException("The part size setting is inconsistent with before");
            }
            if (!TextUtils.isEmpty(this.mSp.getStringValue(this.mUploadId))) {
                jLongValue = Long.valueOf(this.mSp.getStringValue(this.mUploadId)).longValue();
            }
            long j6 = jLongValue;
            OSSProgressCallback<Request> oSSProgressCallback = this.mProgressCallback;
            if (oSSProgressCallback != 0) {
                oSSProgressCallback.onProgress(this.mRequest, j6, this.mFileLength);
            }
            this.mSp.removeKey(this.mUploadId);
        }
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.mAlreadyUploadIndex.size() == 0 || !this.mAlreadyUploadIndex.contains(Integer.valueOf(i7 + 1))) {
                if (i7 == i6 - 1) {
                    i5 = (int) (this.mFileLength - j5);
                }
                OSSLog.logDebug("upload part readByte : " + i5);
                j5 += (long) i5;
                uploadPart(i7, i5, i6);
                if (this.mUploadException != null) {
                    break;
                }
            }
        }
        checkException();
        CompleteMultipartUploadResult completeMultipartUploadResult = completeMultipartUploadResult();
        ResumableUploadResult resumableUploadResult = completeMultipartUploadResult != null ? new ResumableUploadResult(completeMultipartUploadResult) : null;
        File file = this.mRecordFile;
        if (file != null) {
            file.delete();
        }
        File file2 = this.mCRC64RecordFile;
        if (file2 != null) {
            file2.delete();
        }
        return resumableUploadResult;
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    public void processException(Exception exc) {
        if (this.mUploadException == null || !exc.getMessage().equals(this.mUploadException.getMessage())) {
            this.mUploadException = exc;
        }
        OSSLog.logThrowable2Local(exc);
        if (!this.mContext.getCancellationHandler().isCancelled() || this.mIsCancel) {
            return;
        }
        this.mIsCancel = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01bd A[Catch: IOException -> 0x01b4, TRY_LEAVE, TryCatch #6 {IOException -> 0x01b4, blocks: (B:94:0x01b0, B:98:0x01b8, B:100:0x01bd), top: B:106:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be A[Catch: ServiceException -> 0x0110, Exception -> 0x0113, all -> 0x01ac, TryCatch #0 {ServiceException -> 0x0110, blocks: (B:30:0x008e, B:32:0x00be, B:33:0x00c9, B:35:0x00e2, B:43:0x00fd, B:44:0x010f), top: B:104:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2 A[Catch: ServiceException -> 0x0110, Exception -> 0x0113, all -> 0x01ac, TRY_LEAVE, TryCatch #0 {ServiceException -> 0x0110, blocks: (B:30:0x008e, B:32:0x00be, B:33:0x00c9, B:35:0x00e2, B:43:0x00fd, B:44:0x010f), top: B:104:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd A[Catch: ServiceException -> 0x0110, Exception -> 0x0113, all -> 0x01ac, TRY_ENTER, TryCatch #0 {ServiceException -> 0x0110, blocks: (B:30:0x008e, B:32:0x00be, B:33:0x00c9, B:35:0x00e2, B:43:0x00fd, B:44:0x010f), top: B:104:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0132 A[Catch: IOException -> 0x0136, TRY_ENTER, TryCatch #3 {IOException -> 0x0136, blocks: (B:37:0x00ee, B:39:0x00f3, B:41:0x00f8, B:64:0x0132, B:68:0x013a, B:70:0x013f, B:85:0x019e, B:87:0x01a3, B:89:0x01a8), top: B:105:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013a A[Catch: IOException -> 0x0136, TryCatch #3 {IOException -> 0x0136, blocks: (B:37:0x00ee, B:39:0x00f3, B:41:0x00f8, B:64:0x0132, B:68:0x013a, B:70:0x013f, B:85:0x019e, B:87:0x01a3, B:89:0x01a8), top: B:105:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f A[Catch: IOException -> 0x0136, TRY_LEAVE, TryCatch #3 {IOException -> 0x0136, blocks: (B:37:0x00ee, B:39:0x00f3, B:41:0x00f8, B:64:0x0132, B:68:0x013a, B:70:0x013f, B:85:0x019e, B:87:0x01a3, B:89:0x01a8), top: B:105:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0155 A[Catch: all -> 0x01ac, TryCatch #11 {all -> 0x01ac, blocks: (B:29:0x0075, B:30:0x008e, B:32:0x00be, B:33:0x00c9, B:35:0x00e2, B:43:0x00fd, B:44:0x010f, B:77:0x014d, B:79:0x0155, B:80:0x0159, B:82:0x0173, B:83:0x0191), top: B:110:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0159 A[Catch: all -> 0x01ac, TryCatch #11 {all -> 0x01ac, blocks: (B:29:0x0075, B:30:0x008e, B:32:0x00be, B:33:0x00c9, B:35:0x00e2, B:43:0x00fd, B:44:0x010f, B:77:0x014d, B:79:0x0155, B:80:0x0159, B:82:0x0173, B:83:0x0191), top: B:110:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019e A[Catch: IOException -> 0x0136, TRY_ENTER, TryCatch #3 {IOException -> 0x0136, blocks: (B:37:0x00ee, B:39:0x00f3, B:41:0x00f8, B:64:0x0132, B:68:0x013a, B:70:0x013f, B:85:0x019e, B:87:0x01a3, B:89:0x01a8), top: B:105:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a3 A[Catch: IOException -> 0x0136, TryCatch #3 {IOException -> 0x0136, blocks: (B:37:0x00ee, B:39:0x00f3, B:41:0x00f8, B:64:0x0132, B:68:0x013a, B:70:0x013f, B:85:0x019e, B:87:0x01a3, B:89:0x01a8), top: B:105:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a8 A[Catch: IOException -> 0x0136, TRY_LEAVE, TryCatch #3 {IOException -> 0x0136, blocks: (B:37:0x00ee, B:39:0x00f3, B:41:0x00f8, B:64:0x0132, B:68:0x013a, B:70:0x013f, B:85:0x019e, B:87:0x01a3, B:89:0x01a8), top: B:105:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b8 A[Catch: IOException -> 0x01b4, TryCatch #6 {IOException -> 0x01b4, blocks: (B:94:0x01b0, B:98:0x01b8, B:100:0x01bd), top: B:106:0x01b0 }] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.alibaba.sdk.android.oss.model.UploadPartRequest] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask, com.alibaba.sdk.android.oss.internal.SequenceUploadTask] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void uploadPart(int i5, int i6, int i7) throws Throwable {
        ?? r12;
        ?? bufferedInputStream;
        ?? randomAccessFile;
        UploadPartRequest uploadPartRequest;
        ?? r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        try {
            try {
            } catch (IOException e5) {
                OSSLog.logThrowable2Local(e5);
                return;
            }
        } catch (ServiceException e6) {
            e = e6;
            r12 = r0;
            randomAccessFile = r12;
            bufferedInputStream = randomAccessFile;
        } catch (Exception e7) {
            e = e7;
            ?? r13 = r0;
            bufferedInputStream = r13;
            r0 = r0;
            r12 = r13;
        } catch (Throwable th) {
            th = th;
            r12 = r0;
            bufferedInputStream = r12;
        }
        if (this.mContext.getCancellationHandler().isCancelled()) {
            return;
        }
        this.mRunPartTaskCount++;
        preUploadPart(i5, i6, i7);
        long partSize = ((long) i5) * ((ResumableUploadRequest) this.mRequest).getPartSize();
        byte[] bArr = new byte[i6];
        if (this.mUploadUri != null) {
            InputStream inputStreamOpenInputStream = StubApp.getOrigApplicationContext(this.mContext.getApplicationContext()).getContentResolver().openInputStream(this.mUploadUri);
            try {
                bufferedInputStream = new BufferedInputStream(inputStreamOpenInputStream);
                try {
                    bufferedInputStream.skip(partSize);
                    bufferedInputStream.read(bArr, 0, i6);
                    r12 = inputStreamOpenInputStream;
                    randomAccessFile = 0;
                    bufferedInputStream = bufferedInputStream;
                    try {
                        try {
                            try {
                                uploadPartRequest = new UploadPartRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId, i5 + 1);
                                try {
                                    uploadPartRequest.setPartContent(bArr);
                                    uploadPartRequest.setMd5Digest(BinaryUtil.calculateBase64Md5(bArr));
                                    uploadPartRequest.setCRC64(((ResumableUploadRequest) this.mRequest).getCRC64());
                                    UploadPartResult uploadPartResultSyncUploadPart = this.mApiOperation.syncUploadPart(uploadPartRequest);
                                    PartETag partETag = new PartETag(uploadPartRequest.getPartNumber(), uploadPartResultSyncUploadPart.getETag());
                                    long j5 = i6;
                                    partETag.setPartSize(j5);
                                    if (this.mCheckCRC64) {
                                        partETag.setCRC64(uploadPartResultSyncUploadPart.getClientCRC().longValue());
                                    }
                                    this.mPartETags.add(partETag);
                                    this.mUploadedLength += j5;
                                    uploadPartFinish(partETag);
                                    if (!this.mContext.getCancellationHandler().isCancelled()) {
                                        TaskCancelException taskCancelException = new TaskCancelException("sequence upload task cancel");
                                        throw new ClientException(taskCancelException.getMessage(), taskCancelException, Boolean.TRUE);
                                    }
                                    onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);
                                    if (randomAccessFile != 0) {
                                        randomAccessFile.close();
                                    }
                                    if (r12 != 0) {
                                        r12.close();
                                    }
                                    if (bufferedInputStream != 0) {
                                        bufferedInputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (ServiceException e8) {
                                    e = e8;
                                    r0 = uploadPartRequest;
                                    if (e.getStatusCode() == 409) {
                                    }
                                    if (randomAccessFile != 0) {
                                    }
                                    if (r12 != 0) {
                                    }
                                    if (bufferedInputStream == 0) {
                                    }
                                }
                            } catch (ServiceException e9) {
                                e = e9;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r0 = randomAccessFile;
                            if (r0 != 0) {
                            }
                            if (r12 != 0) {
                            }
                            if (bufferedInputStream != 0) {
                            }
                            throw th;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        r0 = randomAccessFile;
                        r12 = r12;
                        bufferedInputStream = bufferedInputStream;
                        try {
                            processException(e);
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (r12 != 0) {
                                r12.close();
                            }
                            if (bufferedInputStream != 0) {
                                bufferedInputStream.close();
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (ServiceException e11) {
                    e = e11;
                    r12 = inputStreamOpenInputStream;
                    randomAccessFile = 0;
                    if (e.getStatusCode() == 409) {
                    }
                    if (randomAccessFile != 0) {
                    }
                    if (r12 != 0) {
                    }
                    if (bufferedInputStream == 0) {
                    }
                } catch (Exception e12) {
                    e = e12;
                    r12 = inputStreamOpenInputStream;
                    bufferedInputStream = bufferedInputStream;
                    processException(e);
                    if (r0 != 0) {
                    }
                    if (r12 != 0) {
                    }
                    if (bufferedInputStream != 0) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r12 = inputStreamOpenInputStream;
                    if (r0 != 0) {
                    }
                    if (r12 != 0) {
                    }
                    if (bufferedInputStream != 0) {
                    }
                    throw th;
                }
            } catch (ServiceException e13) {
                e = e13;
                bufferedInputStream = 0;
                r12 = inputStreamOpenInputStream;
                randomAccessFile = 0;
            } catch (Exception e14) {
                e = e14;
                bufferedInputStream = 0;
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = 0;
            }
        } else {
            randomAccessFile = new RandomAccessFile(this.mUploadFile, "r");
            try {
                randomAccessFile.seek(partSize);
                randomAccessFile.readFully(bArr, 0, i6);
                r12 = 0;
                bufferedInputStream = 0;
                randomAccessFile = randomAccessFile;
                uploadPartRequest = new UploadPartRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId, i5 + 1);
                uploadPartRequest.setPartContent(bArr);
                uploadPartRequest.setMd5Digest(BinaryUtil.calculateBase64Md5(bArr));
                uploadPartRequest.setCRC64(((ResumableUploadRequest) this.mRequest).getCRC64());
                UploadPartResult uploadPartResultSyncUploadPart2 = this.mApiOperation.syncUploadPart(uploadPartRequest);
                PartETag partETag2 = new PartETag(uploadPartRequest.getPartNumber(), uploadPartResultSyncUploadPart2.getETag());
                long j52 = i6;
                partETag2.setPartSize(j52);
                if (this.mCheckCRC64) {
                }
                this.mPartETags.add(partETag2);
                this.mUploadedLength += j52;
                uploadPartFinish(partETag2);
                if (!this.mContext.getCancellationHandler().isCancelled()) {
                }
            } catch (ServiceException e15) {
                e = e15;
                r12 = 0;
                bufferedInputStream = 0;
                if (e.getStatusCode() == 409) {
                }
                if (randomAccessFile != 0) {
                }
                if (r12 != 0) {
                }
                if (bufferedInputStream == 0) {
                }
            } catch (Exception e16) {
                e = e16;
                r12 = 0;
                bufferedInputStream = 0;
                r0 = randomAccessFile;
                r12 = r12;
                bufferedInputStream = bufferedInputStream;
                processException(e);
                if (r0 != 0) {
                }
                if (r12 != 0) {
                }
                if (bufferedInputStream != 0) {
                }
            } catch (Throwable th6) {
                th = th6;
                r12 = 0;
                bufferedInputStream = 0;
                r0 = randomAccessFile;
                if (r0 != 0) {
                }
                if (r12 != 0) {
                }
                if (bufferedInputStream != 0) {
                }
                throw th;
            }
        }
        if (r0 != 0) {
            try {
                r0.close();
            } catch (IOException e17) {
                OSSLog.logThrowable2Local(e17);
            }
        }
        if (r12 != 0) {
            r12.close();
        }
        if (bufferedInputStream != 0) {
            bufferedInputStream.close();
        }
        throw th;
        if (e.getStatusCode() == 409) {
            processException(e);
        } else {
            PartETag partETag3 = new PartETag(r0.getPartNumber(), e.getPartEtag());
            partETag3.setPartSize(r0.getPartContent().length);
            if (this.mCheckCRC64) {
                partETag3.setCRC64(new CheckedInputStream(new ByteArrayInputStream(r0.getPartContent()), new CRC64()).getChecksum().getValue());
            }
            this.mPartETags.add(partETag3);
            this.mUploadedLength += (long) i6;
        }
        if (randomAccessFile != 0) {
            randomAccessFile.close();
        }
        if (r12 != 0) {
            r12.close();
        }
        if (bufferedInputStream == 0) {
            bufferedInputStream.close();
        }
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    public void uploadPartFinish(PartETag partETag) {
        if (!this.mContext.getCancellationHandler().isCancelled() || this.mSp.contains(this.mUploadId)) {
            return;
        }
        this.mSp.setStringValue(this.mUploadId, String.valueOf(this.mUploadedLength));
        onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0136  */
    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initMultipartUploadId() throws ServiceException, ClientException, IOException {
        String strCalculateMd5Str;
        Map map;
        boolean zIsTruncated;
        ClassNotFoundException e5;
        if (!OSSUtils.isEmptyString(((ResumableUploadRequest) this.mRequest).getRecordDirectory())) {
            if (this.mUploadUri != null) {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = StubApp.getOrigApplicationContext(this.mContext.getApplicationContext()).getContentResolver().openFileDescriptor(this.mUploadUri, "r");
                try {
                    strCalculateMd5Str = BinaryUtil.calculateMd5Str(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    throw th;
                }
            } else {
                strCalculateMd5Str = BinaryUtil.calculateMd5Str(this.mUploadFilePath);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strCalculateMd5Str);
            sb.append(((ResumableUploadRequest) this.mRequest).getBucketName());
            sb.append(((ResumableUploadRequest) this.mRequest).getObjectKey());
            sb.append(String.valueOf(((ResumableUploadRequest) this.mRequest).getPartSize()));
            sb.append(this.mCheckCRC64 ? "-crc64" : GcodePreprocessorUtils.EMPTY);
            sb.append("-sequence");
            String strCalculateMd5Str2 = BinaryUtil.calculateMd5Str(sb.toString().getBytes());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(((ResumableUploadRequest) this.mRequest).getRecordDirectory());
            String str = File.separator;
            File file = new File(b.m(sb2, str, strCalculateMd5Str2));
            this.mRecordFile = file;
            if (file.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(this.mRecordFile));
                this.mUploadId = bufferedReader.readLine();
                bufferedReader.close();
                OSSLog.logDebug("sequence [initUploadId] - Found record file, uploadid: " + this.mUploadId);
            }
            if (!OSSUtils.isEmptyString(this.mUploadId)) {
                if (this.mCheckCRC64) {
                    File file2 = new File(((ResumableUploadRequest) this.mRequest).getRecordDirectory() + str + this.mUploadId);
                    if (file2.exists()) {
                        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file2));
                        try {
                            try {
                                map = (Map) objectInputStream.readObject();
                            } finally {
                                objectInputStream.close();
                                file2.delete();
                            }
                        } catch (ClassNotFoundException e6) {
                            e5 = e6;
                            map = null;
                        }
                        try {
                            file2.delete();
                        } catch (ClassNotFoundException e7) {
                            e5 = e7;
                            OSSLog.logThrowable2Local(e5);
                        }
                    } else {
                        map = null;
                    }
                    int nextPartNumberMarker = 0;
                    do {
                        ListPartsRequest listPartsRequest = new ListPartsRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId);
                        if (nextPartNumberMarker > 0) {
                            listPartsRequest.setPartNumberMarker(Integer.valueOf(nextPartNumberMarker));
                        }
                        OSSAsyncTask<ListPartsResult> oSSAsyncTaskListParts = this.mApiOperation.listParts(listPartsRequest, null);
                        try {
                            ListPartsResult listPartsResult = (ListPartsResult) oSSAsyncTaskListParts.getResult();
                            zIsTruncated = listPartsResult.isTruncated();
                            nextPartNumberMarker = listPartsResult.getNextPartNumberMarker();
                            List<PartSummary> parts = listPartsResult.getParts();
                            for (int i5 = 0; i5 < parts.size(); i5++) {
                                PartSummary partSummary = parts.get(i5);
                                PartETag partETag = new PartETag(partSummary.getPartNumber(), partSummary.getETag());
                                partETag.setPartSize(partSummary.getSize());
                                if (map != null && map.size() > 0 && map.containsKey(Integer.valueOf(partETag.getPartNumber()))) {
                                    partETag.setCRC64(((Long) map.get(Integer.valueOf(partETag.getPartNumber()))).longValue());
                                }
                                this.mPartETags.add(partETag);
                                this.mUploadedLength += partSummary.getSize();
                                this.mAlreadyUploadIndex.add(Integer.valueOf(partSummary.getPartNumber()));
                                if (i5 == 0) {
                                    this.mFirstPartSize = partSummary.getSize();
                                }
                            }
                        } catch (ClientException e8) {
                            throw e8;
                        } catch (ServiceException e9) {
                            if (e9.getStatusCode() != 404) {
                                throw e9;
                            }
                            this.mUploadId = null;
                            zIsTruncated = false;
                        }
                        oSSAsyncTaskListParts.waitUntilFinished();
                    } while (zIsTruncated);
                }
            }
            if (!this.mRecordFile.exists() && !this.mRecordFile.createNewFile()) {
                throw new ClientException("Can't create file at path: " + this.mRecordFile.getAbsolutePath() + "\nPlease make sure the directory exist!");
            }
        }
        if (OSSUtils.isEmptyString(this.mUploadId)) {
            InitiateMultipartUploadRequest initiateMultipartUploadRequest = new InitiateMultipartUploadRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), ((ResumableUploadRequest) this.mRequest).getMetadata());
            initiateMultipartUploadRequest.isSequential = true;
            this.mUploadId = ((InitiateMultipartUploadResult) this.mApiOperation.initMultipartUpload(initiateMultipartUploadRequest, null).getResult()).getUploadId();
            if (this.mRecordFile != null) {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.mRecordFile));
                bufferedWriter.write(this.mUploadId);
                bufferedWriter.close();
            }
        }
        ((ResumableUploadRequest) this.mRequest).setUploadId(this.mUploadId);
    }
}
