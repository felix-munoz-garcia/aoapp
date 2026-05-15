package com.proyectofp.aoapp.presentation.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.proyectofp.aoapp.R;

public class InfoActivity extends AppCompatActivity {

    private Button buttonVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info); // Asegúrate de que tu archivo se llama activity_info.xml

        // Ocultar la ActionBar (barra superior)
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }


        // Referencia al botón “Voltar”
        buttonVoltar = findViewById(R.id.volver2);

        // Al pulsar “Voltar” simplemente termina esta Activity y vuelve a la anterior
        buttonVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    public void openLinkedIn(View view) {
        String url = "https://www.linkedin.com/in/felixmgdeveloper/";
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }

}
