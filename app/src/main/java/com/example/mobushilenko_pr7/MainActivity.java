package com.example.mobushilenko_pr7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button registerButton;
    private CheckBox agreeCheckBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.registration);

        registerButton = findViewById(R.id.button);
        agreeCheckBox = findViewById(R.id.checkBox);

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (agreeCheckBox.isChecked()) {
                    Intent intent = new Intent(MainActivity.this, Main.class);
                    startActivity(intent);
                    finish(); // ДОБАВЬТЕ ЭТУ СТРОКУ - закрывает текущую активность
                } else {
                    Toast.makeText(MainActivity.this,
                            "Пожалуйста, согласитесь с условиями",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}