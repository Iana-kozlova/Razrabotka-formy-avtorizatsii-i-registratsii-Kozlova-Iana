package com.example.pr;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
public class MainActivity extends AppCompatActivity {
    int start_x = 0; // Координата нажатия
    int end_x = 0;   // Координата отпускания
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setupLoginButton(); // Настройка кнопки
    }
    // Привязка кнопки войти
    private void setupLoginButton() {
        Button buttonLogin = findViewById(R.id.button2);
        if (buttonLogin != null) {
            buttonLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    setContentView(R.layout.regin); // Смена экрана
                    applyAnimation(R.anim.anim_left); // Анимация
                    setupRegButton(); // Привязка новой
                }
            });
        }
    }
    // Привязка кнопки продолжить
    private void setupRegButton() {
        Button buttonReg = findViewById(R.id.button);
        if (buttonReg != null) {
            buttonReg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    setContentView(R.layout.activity_main); // Назад
                    applyAnimation(R.anim.anim_right); // Анимация
                    setupLoginButton(); // Привязка кнопки
                }
            });
        }
    }
    // Запуск анимации
    private void applyAnimation(int animResId) {
        View rootView = findViewById(android.R.id.content);
        Animation animation = AnimationUtils.loadAnimation(this, animResId);
        if (rootView != null && animation != null) {
            rootView.startAnimation(animation);
        }
    }
    @Override
    // Определение свайпа
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_UP:
                start_x = (int) event.getX(); // Конец
                break;
            case MotionEvent.ACTION_DOWN:
                end_x = (int) event.getX(); // Начало
                break;
        }
        if (start_x != 0 && end_x != 0) {
            if (start_x > end_x) { // Свайп влево
                setContentView(R.layout.activity_main);
                applyAnimation(R.anim.anim_right); // Анимация
                setupLoginButton(); // Кнопки
            } else if (start_x < end_x) { // Свайп вправо
                setContentView(R.layout.regin);
                applyAnimation(R.anim.anim_left); // Анимация
                setupRegButton(); // Кнопки
            }
            start_x = 0; // Сброс
            end_x = 0;   // Сброс
        }
        return false;
    }
}
