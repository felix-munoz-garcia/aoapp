package com.proyectofp.aoapp.presentation.viewmodel;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.proyectofp.aoapp.data.CsvReader;
import com.proyectofp.aoapp.domain.Word;
import com.proyectofp.aoapp.utils.PrefConfig;
import com.proyectofp.aoapp.utils.TaskModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainViewModel extends ViewModel {

    private List<Word> wordList;
    private int currentIndex = 0;

    private final MutableLiveData<Word> currentWord = new MutableLiveData<>();
    private final MutableLiveData<List<TaskModel>> historyList = new MutableLiveData<>(new ArrayList<>());

    public void loadWords(Context context) {
        wordList = CsvReader.loadWordsFromCSV(context, "data.csv");
        Collections.shuffle(wordList);
        currentIndex = 0;
        if (!wordList.isEmpty()) {
            currentWord.setValue(wordList.get(currentIndex));
        }
        // Cargar historial guardado
        loadHistory(context);
    }

    public LiveData<Word> getCurrentWord() {
        return currentWord;
    }

    public boolean checkAnswer(String userAnswer) {
        if (wordList == null || currentIndex >= wordList.size()) {
            return false;
        }
        String correct = wordList.get(currentIndex).getArticle();
        return correct.equalsIgnoreCase(userAnswer);
    }

    public void nextWord() {
        currentIndex++;
        if (currentIndex < wordList.size()) {
            currentWord.setValue(wordList.get(currentIndex));
        } else {
            currentWord.setValue(null);
        }
    }

    public boolean isFinished() {
        return wordList == null || currentIndex >= wordList.size();
    }

    // ---------------------------
    // Manejo del historial persistente
    // ---------------------------

    private void loadHistory(Context context) {
        List<TaskModel> savedHistory = PrefConfig.readListFromPref(context);
        if (savedHistory == null) {
            savedHistory = new ArrayList<>();
        }
        historyList.setValue(savedHistory);
    }

    public void addGameToHistory(TaskModel task, Context context) {
        List<TaskModel> currentHistory = historyList.getValue();
        if (currentHistory == null) {
            currentHistory = new ArrayList<>();
        }
        currentHistory.add(task);
        historyList.setValue(currentHistory);
        // Guardar en SharedPreferences
        PrefConfig.writeListInPref(context, currentHistory);
    }

    public LiveData<List<TaskModel>> getGameHistory() {
        return historyList;
    }
}
