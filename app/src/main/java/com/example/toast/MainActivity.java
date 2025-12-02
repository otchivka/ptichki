package com.example.toast;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Обработчик для всех кнопок
    public void onButtonClick(View view) {
        String message = "";
        String birdName = "";
        int buttonId = view.getId();

        if (buttonId == R.id.button1) {
            message = "Вы выбрали Птицу 1 - она самая весёлая!";
            birdName = "Весёлая птица";
        } else if (buttonId == R.id.button2) {
            message = "Вы выбрали Птицу 2 - она самая умная!";
            birdName = "Умная птица";
        } else if (buttonId == R.id.button3) {
            message = "Вы выбрали Птицу 3 - она самая ленивая!";
            birdName = "Ленивая птица";
        }

        // Обновляем TextView
        textView.setText("Выбрано: " + birdName);

        // Создаем Toast с пользовательским расположением
        Toast toast = Toast.makeText(this, message, Toast.LENGTH_LONG);

        // Размещаем Toast вверху экрана с небольшим отступом
        toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 100);

        // Показываем Toast
        toast.show();
    }
}