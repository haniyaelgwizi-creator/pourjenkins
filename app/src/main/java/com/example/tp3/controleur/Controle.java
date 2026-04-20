package com.example.tp3.controleur;



import com.example.tp3.modele.Profil;

public final class Controle {

    private static Controle instance = null;
    private Profil profil;

    private Controle() {
        super();
    }

    public static Controle getInstance() {
        if (Controle.instance == null) {
            Controle.instance = new Controle();
        }
        return Controle.instance;
    }

    public void creer_profil(Integer poids, Integer taille, Integer age, Integer sexe) {
        profil = new Profil(poids, taille, age, sexe);
    }

    public double getIMG() {
        return profil.getImg();
    }

    public String getMessage() {
        return profil.getMessage();
    }
}
