package com.egzamin.kosc;

import java.util.Random;

public class Kosc {
    public static int liczbaInstancji = 0;
    
    public String[] obrazy = {"kosc0.png", "kosc1.png", "kosc2.png", "kosc3.png", "kosc4.png", "kosc5.png", "kosc6.png"};
    public int liczbaOczek;
    public int idObrazu;
    public boolean czyDostepna;

    public Kosc() {
        Random rand = new Random();
        this.liczbaOczek = rand.nextInt(6) + 1;
        this.idObrazu = this.liczbaOczek;
        this.czyDostepna = true;
        liczbaInstancji++;
    }

    public Kosc(int wartosc) {
        if (wartosc >= 1 && wartosc <= 6) {
            this.liczbaOczek = wartosc;
        } else {
            this.liczbaOczek = 0;
        }
        this.idObrazu = this.liczbaOczek;
        this.czyDostepna = true;
        liczbaInstancji++;
    }

    public void rzut() {
        if (this.czyDostepna) {
            Random rand = new Random();
            this.liczbaOczek = rand.nextInt(6) + 1;
            this.idObrazu = this.liczbaOczek;
        }
    }

    public void blokuj() {
        this.czyDostepna = false;
    }

    public String wartoscSlownie() {
        String[] slownik = {"zero", "jeden", "dwa", "trzy", "cztery", "piec", "szesc"};
        if (liczbaOczek >= 0 && liczbaOczek <= 6) {
            return slownik[liczbaOczek];
        }
        return "nieznana";
    }
}
