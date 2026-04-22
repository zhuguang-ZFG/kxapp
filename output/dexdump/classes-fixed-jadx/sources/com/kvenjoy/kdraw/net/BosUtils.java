package com.kvenjoy.kdraw.net;

import android.content.Context;
import androidx.activity.b;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.common.auth.OSSAuthCredentialsProvider;
import com.kvenjoy.kdraw.Constants;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class BosUtils {
    private static final String endpoint = "oss-cn-beijing.aliyuncs.com";
    private static final String sts_server = "/osssession?act=user_fonts";

    public static OSSClient buildClientWithoutExp(Context context) {
        try {
            return buildClient(context);
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        }
    }

    private static OSSClient buildClient(Context context) {
        return new OSSClient(context, endpoint, new OSSAuthCredentialsProvider(b.m(new StringBuilder(), Constants.host, sts_server)));
    }
}
