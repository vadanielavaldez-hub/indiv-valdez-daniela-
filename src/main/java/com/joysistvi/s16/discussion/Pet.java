package com.joysistvi.s16.discussion;

public interface Pet {
    //NOTE: Variable in an interface are automatically public static final (static constants)
    int MAX_PLAY_MINUTES = 30;
    // NOTE: methods in an interface are automatically public abstract
    void play();
    void showAffection();
}

