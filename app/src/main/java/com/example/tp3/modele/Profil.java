package com.example.tp3.modele;

public class Profil {

    // constantes
    private static final int minfemme = 15;
    private static final int maxfemme = 30;
    private static final int minhomme = 10;
    private static final int maxhomme = 25;

    // propriétés
    private int poids;
    private int taille;
    private int age;
    private int sexe; // 0 = femme, 1 = homme
    private double img;
    private String message;

    public Profil(int poids, int taille, int age, int sexe) {
        this.poids = poids;
        this.taille = taille;
        this.age = age;
        this.sexe = sexe;
        calcIMG();
        messageIMG();
    }

    public int getPoids() {
        return poids;
    }

    public int getTaille() {
        return taille;
    }

    public int getAge() {
        return age;
    }

    public int getSexe() {
        return sexe;
    }

    public double getImg() {
        return img;
    }

    public String getMessage() {
        return message;
    }

    private void calcIMG() {
        double tailleM = ((double) taille) / 100;
        img = (1.2 * poids / Math.pow(tailleM, 2)) + (0.23 * age) - (18.83 * sexe) - 5.4;
    }

    private void messageIMG() {
        int min, max;

        if (sexe == 0) {
            min = minfemme;
            max = maxfemme;
        } else {
            min = minhomme;
            max = maxhomme;
        }

        if (img >= min && img <= max) {
            message = "Normale";
        } else if (img < min) {
            message = "Trop migre";
        } else {
            message = "Trop élevé";
        }
    }
}