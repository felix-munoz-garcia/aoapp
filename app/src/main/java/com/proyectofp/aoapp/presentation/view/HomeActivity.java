package com.proyectofp.aoapp.presentation.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

import com.proyectofp.aoapp.R;

public class HomeActivity extends AppCompatActivity {

    private RadioGroup radioGroup;
    private RadioButton doado, medio, dificil;
    private Button botonXogar, historial, info;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Ocultar la ActionBar (barra superior)
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Inicializar vistas
        radioGroup = findViewById(R.id.radioGroup);
        doado = findViewById(R.id.doado);
        medio = findViewById(R.id.medio);
        dificil = findViewById(R.id.dificil);

        botonXogar = findViewById(R.id.boton_xogar);
        historial = findViewById(R.id.historial);
        info = findViewById(R.id.info);

        // Botón Xogar → iniciar juego con dificultad seleccionada
        botonXogar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = radioGroup.getCheckedRadioButtonId();
                String dificultad = "doado"; // valor por defecto

                if (selectedId == R.id.medio) {
                    dificultad = "medio";
                } else if (selectedId == R.id.dificil) {
                    dificultad = "dificil";
                }

                Intent intent = new Intent(HomeActivity.this, GameActivity.class);
                intent.putExtra("dificultad", dificultad);
                startActivity(intent);
            }
        });

        // Botón Historial → otra Activity
        historial.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, HistoryActivity.class);
            startActivity(intent);
        });

        // Botón Información → otra Activity
        info.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, InfoActivity.class);
            startActivity(intent);
        });
    }
}
