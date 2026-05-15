package com.proyectofp.aoapp.data;

import android.content.Context;

import com.proyectofp.aoapp.domain.Word;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public static List<Word> loadWordsFromCSV(Context context, String filename) {
        List<Word> wordList = new ArrayList<>();

        try {
            InputStream is = context.getAssets().open(filename);
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            String line;
            // Saltarse la primera línea si tiene cabecera
            reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(",");
                if (tokens.length == 2) {
                    String palabra = tokens[0].trim();
                    String articulo = tokens[1].trim().toLowerCase();
                    wordList.add(new Word(palabra, articulo));
                }
            }

            reader.close();
            is.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return wordList;
    }
}
