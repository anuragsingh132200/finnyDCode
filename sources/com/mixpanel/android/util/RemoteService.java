package com.mixpanel.android.util;

import android.content.Context;
import java.io.IOException;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public interface RemoteService {

    public enum HttpMethod {
        GET,
        POST
    }

    void checkIsMixpanelBlocked();

    boolean isOnline(Context context, OfflineMode offlineMode);

    RequestResult performRequest(HttpMethod httpMethod, String str, ProxyServerInteractor proxyServerInteractor, Map<String, Object> map, Map<String, String> map2, byte[] bArr, SSLSocketFactory sSLSocketFactory) throws ServiceUnavailableException, IOException;

    RequestResult performRequest(String str, ProxyServerInteractor proxyServerInteractor, Map<String, Object> map, Map<String, String> map2, byte[] bArr, SSLSocketFactory sSLSocketFactory) throws ServiceUnavailableException, IOException;

    public static class ServiceUnavailableException extends Exception {
        private final int mRetryAfter;

        public ServiceUnavailableException(String str, String str2) {
            int i;
            super(str);
            try {
                i = Integer.parseInt(str2);
            } catch (NumberFormatException unused) {
                i = 0;
            }
            this.mRetryAfter = i;
        }

        public int getRetryAfter() {
            return this.mRetryAfter;
        }
    }

    public static class ClientErrorException extends IOException {
        private final int responseCode;

        public ClientErrorException(int i, String str) {
            super("Client error " + i + ": " + str);
            this.responseCode = i;
        }

        public int getResponseCode() {
            return this.responseCode;
        }
    }

    public static class RequestResult {
        private final Exception exception;
        private final boolean isClientError;
        private final String requestUrl;
        private final byte[] response;
        private final boolean success;

        public RequestResult(byte[] bArr, String str) {
            this.response = bArr;
            this.requestUrl = str;
            this.exception = null;
            this.isClientError = false;
            this.success = true;
        }

        public RequestResult(Exception exc, boolean z, String str) {
            this.response = null;
            this.requestUrl = str;
            this.exception = exc;
            this.isClientError = z;
            this.success = false;
        }

        public static RequestResult success(byte[] bArr, String str) {
            return new RequestResult(bArr, str);
        }

        public static RequestResult failure(Exception exc, boolean z, String str) {
            return new RequestResult(exc, z, str);
        }

        public byte[] getResponse() {
            return this.response;
        }

        public Exception getException() {
            return this.exception;
        }

        public boolean isClientError() {
            return this.isClientError;
        }

        public boolean isSuccess() {
            return this.success;
        }

        public String getRequestUrl() {
            return this.requestUrl;
        }
    }
}
