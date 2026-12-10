package com.recensepro.mobile.network;

import com.google.gson.Gson;
import com.recensepro.mobile.model.ErrorResponse;

import java.util.Map;

import okhttp3.ResponseBody;
import retrofit2.Response;

public final class ApiErrorUtils {

    private ApiErrorUtils() { }

    public static ErrorResponse parse(Response<?> response) {
        try (ResponseBody body = response.errorBody()) {
            if (body == null) return null;
            return new Gson().fromJson(body.string(), ErrorResponse.class);
        } catch (Exception e) {
            return null;
        }
    }

    public static String message(Response<?> response) {
        return formatMessage(parse(response), response.code());
    }

    public static String formatMessage(ErrorResponse erreur, int code) {
        String defaut = "Erreur " + code;
        if (erreur == null || erreur.getMessage() == null) return defaut;

        StringBuilder sb = new StringBuilder(erreur.getMessage());
        if (erreur.getErrors() != null) {
            for (Map.Entry<String, String> e : erreur.getErrors().entrySet()) {
                sb.append("\n• ").append(e.getValue());
            }
        }
        return sb.toString();
    }
}
