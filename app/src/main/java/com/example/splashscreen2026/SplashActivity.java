package com.example.splashscreen2026;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private TextView logoTop, logoBottom;
    private TableLayout table;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_activity);

        logoTop = findViewById(R.id.TextViewTopTitle);
        logoBottom = findViewById(R.id.TextViewBottomTitle);
        table = findViewById(R.id.TableLayout01);

        // 1) Fade-in del título superior
        Animation fade1 = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        logoTop.startAnimation(fade1);

        // 2) Fade-in del título inferior + listener para pasar a Main
        Animation fade2 = AnimationUtils.loadAnimation(this, R.anim.fade_in2);
        fade2.setAnimationListener(new AnimationListener() {
            @Override public void onAnimationStart(Animation animation) {}

            @Override
            public void onAnimationEnd(Animation animation) {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                finish(); // para que Back no vuelva al splash
            }

            @Override public void onAnimationRepeat(Animation animation) {}
        });
        logoBottom.startAnimation(fade2);

        // 3) Animación “spin” en los TableRow (efecto cascada)
        Animation spinin = AnimationUtils.loadAnimation(this, R.anim.custom_anim);
        LayoutAnimationController controller = new LayoutAnimationController(spinin);
        // opcional: ajusta el delay entre filas (0.5 = 50% del duration)
        controller.setDelay(0.5f);

        for (int i = 0; i < table.getChildCount(); i++) {
            TableRow row = (TableRow) table.getChildAt(i);
            row.setLayoutAnimation(controller);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // detener animaciones (buena práctica)
        if (logoTop != null) logoTop.clearAnimation();
        if (logoBottom != null) logoBottom.clearAnimation();

        if (table != null) {
            for (int i = 0; i < table.getChildCount(); i++) {
                TableRow row = (TableRow) table.getChildAt(i);
                row.clearAnimation();
            }
        }
    }
}
