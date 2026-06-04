package com.revin.mybrowser;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnYandex = findViewById(R.id.btnYandex);
        Button btnGoogle = findViewById(R.id.btnGoogle);
        Button btnNstu = findViewById(R.id.btnNstu);
        Button btnVk = findViewById(R.id.btnVk);
        Button btnGithub = findViewById(R.id.btnGithub);

        btnYandex.setOnClickListener(v -> openUrl("https://yandex.ru"));
        btnGoogle.setOnClickListener(v -> openUrl("https://google.com"));
        btnNstu.setOnClickListener(v -> openUrl("https://nstu.ru"));
        btnVk.setOnClickListener(v -> openUrl("https://vk.com"));
        btnGithub.setOnClickListener(v -> openUrl("https://github.com"));
    }

    private void openUrl(String url) {
        // Предлагаем пользователю выбор: наш браузер или сторонний
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(Intent.createChooser(intent, "Открыть с помощью..."));
    }
}