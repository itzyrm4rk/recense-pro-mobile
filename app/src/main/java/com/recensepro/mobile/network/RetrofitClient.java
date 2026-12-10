package com.recensepro.mobile.network;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public final class RetrofitClient {

    // Téléphone physique en USB (avec : adb reverse tcp:8009 tcp:8009) : http://127.0.0.1:8009/
    // Émulateur : http://10.0.2.2:8009/ | Wi-Fi : http://192.168.1.169:8009/
    private static final String BASE_URL = "http://127.0.0.1:8009/";

    private static ApiService api;

    private RetrofitClient() { }

    public static ApiService getApi() {
        if (api == null) {
            // Affiche chaque requête et réponse dans le Logcat (filtre : okhttp)
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);

            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .connectTimeout(15, TimeUnit.SECONDS)
                    .readTimeout(15, TimeUnit.SECONDS)
                    .build();

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL) // doit se terminer par /
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            api = retrofit.create(ApiService.class);
        }
        return api;
    }
}
