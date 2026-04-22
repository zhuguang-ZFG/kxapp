package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSCustomSignerCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationToken;
import com.alibaba.sdk.android.oss.common.auth.OSSPlainTextAKSKCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.alibaba.sdk.android.oss.common.utils.HttpUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.GeneratePresignedUrlRequest;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Map;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ObjectURLPresigner {
    private ClientConfiguration conf;
    private OSSCredentialProvider credentialProvider;
    private URI endpoint;

    public ObjectURLPresigner(URI uri, OSSCredentialProvider oSSCredentialProvider, ClientConfiguration clientConfiguration) {
        this.endpoint = uri;
        this.credentialProvider = oSSCredentialProvider;
        this.conf = clientConfiguration;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String presignConstrainedURL(GeneratePresignedUrlRequest generatePresignedUrlRequest) throws ClientException {
        OSSFederationToken federationToken;
        String strBuildCanonicalString;
        OSSCredentialProvider oSSCredentialProvider;
        String strSign;
        String bucketName = generatePresignedUrlRequest.getBucketName();
        String key = generatePresignedUrlRequest.getKey();
        String strValueOf = String.valueOf(generatePresignedUrlRequest.getExpiration() + (DateUtil.getFixedSkewedTimeMillis() / 1000));
        HttpMethod method = generatePresignedUrlRequest.getMethod() != null ? generatePresignedUrlRequest.getMethod() : HttpMethod.GET;
        RequestMessage requestMessage = new RequestMessage();
        requestMessage.setEndpoint(this.endpoint);
        requestMessage.setMethod(method);
        requestMessage.setBucketName(bucketName);
        requestMessage.setObjectKey(key);
        requestMessage.getHeaders().put(HttpHeaders.DATE, strValueOf);
        if (generatePresignedUrlRequest.getContentType() != null && !generatePresignedUrlRequest.getContentType().trim().equals(GcodePreprocessorUtils.EMPTY)) {
            requestMessage.getHeaders().put(HttpHeaders.CONTENT_TYPE, generatePresignedUrlRequest.getContentType());
        }
        if (generatePresignedUrlRequest.getContentMD5() != null && !generatePresignedUrlRequest.getContentMD5().trim().equals(GcodePreprocessorUtils.EMPTY)) {
            requestMessage.getHeaders().put(HttpHeaders.CONTENT_MD5, generatePresignedUrlRequest.getContentMD5());
        }
        if (generatePresignedUrlRequest.getQueryParameter() != null && generatePresignedUrlRequest.getQueryParameter().size() > 0) {
            for (Map.Entry<String, String> entry : generatePresignedUrlRequest.getQueryParameter().entrySet()) {
                requestMessage.getParameters().put(entry.getKey(), entry.getValue());
            }
        }
        if (generatePresignedUrlRequest.getProcess() != null && !generatePresignedUrlRequest.getProcess().trim().equals(GcodePreprocessorUtils.EMPTY)) {
            requestMessage.getParameters().put(RequestParameters.X_OSS_PROCESS, generatePresignedUrlRequest.getProcess());
        }
        OSSCredentialProvider oSSCredentialProvider2 = this.credentialProvider;
        if (oSSCredentialProvider2 instanceof OSSFederationCredentialProvider) {
            federationToken = ((OSSFederationCredentialProvider) oSSCredentialProvider2).getValidFederationToken();
        } else {
            if (!(oSSCredentialProvider2 instanceof OSSStsTokenCredentialProvider)) {
                federationToken = null;
                strBuildCanonicalString = OSSUtils.buildCanonicalString(requestMessage);
                oSSCredentialProvider = this.credentialProvider;
                if (!(oSSCredentialProvider instanceof OSSFederationCredentialProvider) || (oSSCredentialProvider instanceof OSSStsTokenCredentialProvider)) {
                    strSign = OSSUtils.sign(federationToken.getTempAK(), federationToken.getTempSK(), strBuildCanonicalString);
                } else if (oSSCredentialProvider instanceof OSSPlainTextAKSKCredentialProvider) {
                    strSign = OSSUtils.sign(((OSSPlainTextAKSKCredentialProvider) oSSCredentialProvider).getAccessKeyId(), ((OSSPlainTextAKSKCredentialProvider) this.credentialProvider).getAccessKeySecret(), strBuildCanonicalString);
                } else {
                    if (!(oSSCredentialProvider instanceof OSSCustomSignerCredentialProvider)) {
                        throw new ClientException("Unknown credentialProvider!");
                    }
                    strSign = ((OSSCustomSignerCredentialProvider) oSSCredentialProvider).signContent(strBuildCanonicalString);
                }
                String strSubstring = strSign.split(":")[0].substring(4);
                String str = strSign.split(":")[1];
                String strBuildCanonicalHost = buildCanonicalHost(this.endpoint, bucketName, this.conf);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(HttpHeaders.EXPIRES, strValueOf);
                linkedHashMap.put(RequestParameters.OSS_ACCESS_KEY_ID, strSubstring);
                linkedHashMap.put(RequestParameters.SIGNATURE, str);
                linkedHashMap.putAll(requestMessage.getParameters());
                return this.endpoint.getScheme() + "://" + strBuildCanonicalHost + "/" + HttpUtil.urlEncode(key, "utf-8") + "?" + HttpUtil.paramToQueryString(linkedHashMap, "utf-8");
            }
            federationToken = ((OSSStsTokenCredentialProvider) oSSCredentialProvider2).getFederationToken();
        }
        requestMessage.getParameters().put(RequestParameters.SECURITY_TOKEN, federationToken.getSecurityToken());
        strBuildCanonicalString = OSSUtils.buildCanonicalString(requestMessage);
        oSSCredentialProvider = this.credentialProvider;
        if (oSSCredentialProvider instanceof OSSFederationCredentialProvider) {
            strSign = OSSUtils.sign(federationToken.getTempAK(), federationToken.getTempSK(), strBuildCanonicalString);
        }
        String strSubstring2 = strSign.split(":")[0].substring(4);
        String str2 = strSign.split(":")[1];
        String strBuildCanonicalHost2 = buildCanonicalHost(this.endpoint, bucketName, this.conf);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(HttpHeaders.EXPIRES, strValueOf);
        linkedHashMap2.put(RequestParameters.OSS_ACCESS_KEY_ID, strSubstring2);
        linkedHashMap2.put(RequestParameters.SIGNATURE, str2);
        linkedHashMap2.putAll(requestMessage.getParameters());
        return this.endpoint.getScheme() + "://" + strBuildCanonicalHost2 + "/" + HttpUtil.urlEncode(key, "utf-8") + "?" + HttpUtil.paramToQueryString(linkedHashMap2, "utf-8");
    }

    public String presignConstrainedURL(String str, String str2, long j5) {
        GeneratePresignedUrlRequest generatePresignedUrlRequest = new GeneratePresignedUrlRequest(str, str2);
        generatePresignedUrlRequest.setExpiration(j5);
        return presignConstrainedURL(generatePresignedUrlRequest);
    }

    public String presignPublicURL(String str, String str2) {
        return this.endpoint.getScheme() + "://" + buildCanonicalHost(this.endpoint, str, this.conf) + "/" + HttpUtil.urlEncode(str2, "utf-8");
    }

    private String buildCanonicalHost(URI uri, String str, ClientConfiguration clientConfiguration) {
        String strValueOf;
        String strC;
        StringBuilder sb;
        String host = uri.getHost();
        String path = uri.getPath();
        int port = uri.getPort();
        if (port != -1) {
            strValueOf = String.valueOf(port);
        } else {
            strValueOf = null;
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            strC = host + ":" + strValueOf;
        } else {
            strC = host;
        }
        boolean zIsValidateIP = false;
        if (!TextUtils.isEmpty(str)) {
            if (OSSUtils.isOssOriginHost(host)) {
                sb = new StringBuilder();
            } else if (OSSUtils.isInCustomCnameExcludeList(host, clientConfiguration.getCustomCnameExcludeList())) {
                if (clientConfiguration.isPathStyleAccessEnable()) {
                    zIsValidateIP = true;
                } else {
                    sb = new StringBuilder();
                }
            } else {
                try {
                    zIsValidateIP = OSSUtils.isValidateIP(host);
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
            sb.append(str);
            sb.append(".");
            sb.append(host);
            strC = sb.toString();
        }
        if (clientConfiguration.isCustomPathPrefixEnable() && path != null) {
            strC = f.c(strC, path);
        }
        if (zIsValidateIP) {
            return strC + "/" + str;
        }
        return strC;
    }
}
