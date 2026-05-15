package com.proyectofp.aoapp.domain;

public class WordItem {
    private final String word;
    private final String correctArticle; // "A" ou "O"

    public WordItem(String word, String correctArticle) {
        this.word = word;
        this.correctArticle = correctArticle;
    }

    public String getWord() {
        return word;
    }

    public String getCorrectArticle() {
        return correctArticle;
    }
}
