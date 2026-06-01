package com.example.airticket.Activity;

import okhttp3.OkHttpClient;
import okhttp3.Request;

public class SupabaseClient {
    private static final String SUPABASE_URL = "https://vwyuebbleqaanbioiird.supabase.co/rest/v1/";
    private static final String ANON_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InZ3eXVlYmJsZXFhYW5iaW9paXJkIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Nzk5MzgyNTEsImV4cCI6MjA5NTUxNDI1MX0.TJgBlWOjXsB9kVna8eWlSicZHChU5P-iKu8bxWvl0VY";

    private static OkHttpClient client;

    // Get a single instance of OkHttpClient (Singleton pattern)
    public static synchronized OkHttpClient getClient() {
        if (client == null) {
            client = new OkHttpClient();
        }
        return client;
    }

    // Helper method to build a base request with required Supabase headers
    public static Request.Builder getBaseRequestBuilder(String tableOrRpc) {
        return new Request.Builder()
                .url(SUPABASE_URL + tableOrRpc)
                .addHeader("apikey", ANON_KEY)
                .addHeader("Authorization", "Bearer " + ANON_KEY)
                .addHeader("Content-Type", "application/json");
    }
}
