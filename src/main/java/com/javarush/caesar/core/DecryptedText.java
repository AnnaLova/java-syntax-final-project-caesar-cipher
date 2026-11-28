package com.javarush.caesar.core;

public class DecryptedText {

    private final int key;
    private final int score;
    private final String text;

    public DecryptedText(int key, int score, String text) {
        this.key = key;
        this.score = score;
        this.text = text;
    }

    public int getKey() {
        return key;
    }

    public int getScore() {
        return score;
    }

    public String getText() {
        return text;
    }
}
