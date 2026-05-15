package com.proyectofp.aoapp.domain;

public class Word {
    private final String word;
    private final String article;

    public Word(String word, String article) {
        this.word = word;
        this.article = article;
    }

    public String getWord() {
        return word;
    }

    public String getArticle() {
        return article;
    }
}
