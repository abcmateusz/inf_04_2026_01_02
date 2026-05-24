package com.quiz;

public abstract class Pytanie {

    protected String trescPytania;
    protected String nazwaPliku;
    protected boolean odpowiedzPoprawna;

    public Pytanie(String trescPytania, String nazwaPliku) {
        this.trescPytania = trescPytania;
        this.nazwaPliku = nazwaPliku;
        this.odpowiedzPoprawna = false;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public String getNazwaPliku() {
        return nazwaPliku;
    }

    public abstract boolean sprawdzOdpowiedz(char odpowiedz);
}
