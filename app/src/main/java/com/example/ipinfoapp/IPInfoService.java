package com.example.ipinfoapp;

import android.os.Handler;
import android.os.Looper;

import com.google.gson.Gson;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * IP信息服务类
 */
public class IPInfoService {
    
    private static final String API_URL = "http://ip-api.com/json?lang=zh-CN";
    
    private final OkHttpClient client;
    private final Gson gson;
    private final ExecutorService executor;
    private final Handler mainHandler;
    
    public IPInfoService() {
        client = new OkHttpClient.Builder()
                .connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
                .readTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
                .build();
        gson = new Gson();
        executor = Executors.newSingleThreadExecutor();
        mainHandler = new Handler(Looper.getMainLooper());
    }
    
    public interface IPInfoCallback {
        void onSuccess(IPInfo ipInfo);
        void onError(String errorMessage);
    }
    
    /**
     * 获取公网IP信息
     */
    public void fetchIPInfo(IPInfoCallback callback) {
        executor.execute(() -> {
            try {
                Request request = new Request.Builder()
                        .url(API_URL)
                        .build();
                
                try (Response response = client.newCall(request).execute()) {
                    if (!response.isSuccessful()) {
                        mainHandler.post(() -> callback.onError("请求失败: " + response.code()));
                        return;
                    }
                    
                    String responseBody = response.body() != null ? response.body().string() : "";
                    IPInfo ipInfo = gson.fromJson(responseBody, IPInfo.class);
                    
                    if (ipInfo != null && "success".equals(ipInfo.getStatus())) {
                        mainHandler.post(() -> callback.onSuccess(ipInfo));
                    } else {
                        mainHandler.post(() -> callback.onError("获取IP信息失败"));
                    }
                }
            } catch (IOException e) {
                mainHandler.post(() -> callback.onError("网络错误: " + e.getMessage()));
            } catch (Exception e) {
                mainHandler.post(() -> callback.onError("解析错误: " + e.getMessage()));
            }
        });
    }
    
    /**
     * 关闭服务
     */
    public void shutdown() {
        executor.shutdown();
    }
}
