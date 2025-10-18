package com.example.demo1;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ClientRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Client runner is running");

        OkHttpClient client = new OkHttpClient();
        String url = "https://jsonplaceholder.typicode.com/todos/1";

        Request request = new Request.Builder().url(url).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Something went wrong ");
            }

            System.out.println(response.body().string());
        } catch (Exception e) {
            e.printStackTrace();

        }
    }
}
