package com.proyectofp.aoapp.presentation.view;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.proyectofp.aoapp.R;
import com.proyectofp.aoapp.presentation.viewmodel.MainViewModel;
import com.proyectofp.aoapp.utils.TaskModel;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class GameActivity extends ComponentActivity {

    private MainViewModel viewModel;

    private TextView tituloHistorial;
    private Button buttonA;
    private Button buttonO;
    private Button buttonTerminar;
    private EditText puntuacionEditText;
    private EditText tiempoCroEditText;
    private Chronometer chronometer;

    private double score = 0;
    private long startTime;

    private CountDownTimer countDownTimer;
    private long timeLeftInMillis;
    private String dificultad = "medio";

    private int originalButtonColor;
    private int originalTimeColor;
    private int originalPuntuacionColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        dificultad = getIntent().getStringExtra("dificultad");
        if (dificultad == null) {
            dificultad = "medio";
        }

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        viewModel.loadWords(this);  // Carga palabras y también historial

        bindViews();
        setupColors();

        puntuacionEditText.setText(String.valueOf(score));
        puntuacionEditText.setEnabled(false);

        startTime = SystemClock.elapsedRealtime();
        chronometer.setBase(startTime);
        chronometer.start();

        setupInitialTime();
        startCountDown();

        setupObservers();
        setupListeners();
    }

    private void bindViews() {
        tituloHistorial = findViewById(R.id.titulo_historial);
        buttonA = findViewById(R.id.volver2);
        buttonO = findViewById(R.id.O);
        buttonTerminar = findViewById(R.id.terminar);
        puntuacionEditText = findViewById(R.id.puntuacion);
        tiempoCroEditText = findViewById(R.id.tiempocro);
        chronometer = findViewById(R.id.simpleChronometer);
    }

    private void setupColors() {
        originalButtonColor = getDefaultColor(buttonA);
        originalTimeColor = getDefaultColor(tiempoCroEditText);
        originalPuntuacionColor = getDefaultColor(puntuacionEditText);
    }

    private int getDefaultColor(EditText editText) {
        return editText.getBackgroundTintList() != null ?
                editText.getBackgroundTintList().getDefaultColor() :
                ContextCompat.getColor(this, android.R.color.transparent);
    }

    private int getDefaultColor(Button button) {
        return button.getBackgroundTintList() != null ?
                button.getBackgroundTintList().getDefaultColor() :
                ContextCompat.getColor(this, android.R.color.darker_gray);
    }

    private void setupObservers() {
        viewModel.getCurrentWord().observe(this, word -> {
            if (word != null) {
                tituloHistorial.setText(word.getWord());
            } else {
                // Fin de la ronda, reiniciar tras un delay
                chronometer.stop();
                cancelCountDown();
                buttonA.setEnabled(false);
                buttonO.setEnabled(false);

                new Handler().postDelayed(() -> {
                    viewModel.loadWords(this); // recarga palabras + historial
                    score = 0;
                    setupInitialTime();
                    puntuacionEditText.setText(String.valueOf(score));
                    chronometer.setBase(SystemClock.elapsedRealtime());
                    chronometer.start();
                    buttonA.setEnabled(true);
                    buttonO.setEnabled(true);
                    viewModel.nextWord();
                    restartCountDown();
                }, 1500);
            }
        });
    }

    private void setupListeners() {
        buttonA.setOnClickListener(v -> handleAnswer("a", buttonA));
        buttonO.setOnClickListener(v -> handleAnswer("o", buttonO));
        buttonTerminar.setOnClickListener(v -> saveResultAndFinish());
    }

    private void setupInitialTime() {
        switch (dificultad.toLowerCase()) {
            case "doado":
            case "facil":
                timeLeftInMillis = 15000;
                break;
            case "medio":
                timeLeftInMillis = 10000;
                break;
            case "dificil":
                timeLeftInMillis = 5000;
                break;
            default:
                timeLeftInMillis = 10000;
        }
    }

    private void startCountDown() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                int secondsLeft = (int) (millisUntilFinished / 1000);
                tiempoCroEditText.setText(String.valueOf(secondsLeft));
            }

            @Override
            public void onFinish() {
                tiempoCroEditText.setText("0");
                // Desactivar botones durante el feedback visual
                buttonA.setEnabled(false);
                buttonO.setEnabled(false);

                score -= 0.5;
                puntuacionEditText.setText(String.valueOf(score));

                int redColor = ContextCompat.getColor(GameActivity.this, R.color.red);
                tiempoCroEditText.setBackgroundTintList(ColorStateList.valueOf(redColor));
                chronometer.setBackgroundTintList(ColorStateList.valueOf(redColor));
                puntuacionEditText.setBackgroundTintList(ColorStateList.valueOf(redColor));

                // Al agotarse el tiempo, finalizamos la partida automáticamente tras el feedback visual
                new Handler().postDelayed(() -> {
                    saveResultAndFinish();
                }, 1000);
            }
        }.start();
    }

    private void cancelCountDown() {
        if (countDownTimer != null) countDownTimer.cancel();
    }

    private void restartCountDown() {
        cancelCountDown();
        startCountDown();
    }

    private void handleAnswer(String userAnswer, Button pressedButton) {
        cancelCountDown(); // Detener el tiempo actual
        boolean isCorrect = viewModel.checkAnswer(userAnswer);

        // Bloquear botones para evitar clics múltiples durante el delay
        buttonA.setEnabled(false);
        buttonO.setEnabled(false);

        int color = isCorrect ?
                ContextCompat.getColor(this, R.color.green) :
                ContextCompat.getColor(this, R.color.red);

        score += isCorrect ? 1 : -1;

        // Bonificación de tiempo según dificultad (solo si acierta)
        if (isCorrect) {
            if (dificultad.equalsIgnoreCase("doado") || dificultad.equalsIgnoreCase("facil")) {
                timeLeftInMillis += 3000; // +3 segundos
            } else if (dificultad.equalsIgnoreCase("medio")) {
                timeLeftInMillis += 2000; // +2 segundos
            } else if (dificultad.equalsIgnoreCase("dificil")) {
                timeLeftInMillis += 1000; // +1 segundo
            }
        }

        puntuacionEditText.setText(String.valueOf(score));

        pressedButton.setBackgroundTintList(ColorStateList.valueOf(color));
        puntuacionEditText.setBackgroundTintList(ColorStateList.valueOf(color));

        new Handler().postDelayed(() -> {
            pressedButton.setBackgroundTintList(ColorStateList.valueOf(originalButtonColor));
            puntuacionEditText.setBackgroundTintList(ColorStateList.valueOf(originalPuntuacionColor));

            // Ahora que el color ha vuelto a la normalidad, pasamos a la siguiente palabra
            viewModel.nextWord();
            restartCountDown();
            
            buttonA.setEnabled(true);
            buttonO.setEnabled(true);
        }, 1000);
    }

    private void saveResultAndFinish() {
        chronometer.stop();
        cancelCountDown();

        long elapsedMillis = SystemClock.elapsedRealtime() - startTime;
        int elapsedSeconds = (int) (elapsedMillis / 1000);
        String time = elapsedSeconds + "s";

        String finalScore = String.valueOf(score);
        String currentDate = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

        TaskModel task = new TaskModel(time, finalScore, currentDate);
        // Guardar resultado en el historial persistente a través del ViewModel
        viewModel.addGameToHistory(task, this);

        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        cancelCountDown();
    }
}
