package com.app.dashboard.infrastructure.api.client;
import com.app.dashboard.config.ApiConfig;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class FootballApiClient {
    private static final OkHttpClient client = new OkHttpClient();

    public static void call(String endpoint) {

        Request request = new Request.Builder()
                .url(ApiConfig.BASE_URL + endpoint)
                .addHeader(ApiConfig.API_KEY_NAME, ApiConfig.API_KEY_VALUE)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                String responseData = response.body().string();
                System.out.println("API Response: " + responseData);
            } else {
                System.err.println("API call failed with code: " + response.code());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
