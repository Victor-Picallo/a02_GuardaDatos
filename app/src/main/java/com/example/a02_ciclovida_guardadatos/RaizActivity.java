package com.example.a02_ciclovida_guardadatos;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class RaizActivity extends AppCompatActivity {

    TextView raiz;
    Button cerrar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_raiz);

        raiz = findViewById(R.id.res_raiz);
        Integer recibo = getIntent().getIntExtra("dato", 0);
        raiz.setText(String.valueOf(Math.sqrt(recibo)));

        cerrar = findViewById(R.id.BotonCerrar);
        cerrar.setOnClickListener(v -> finish());
    }
}
