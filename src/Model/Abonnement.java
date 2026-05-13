package Model;

import Execptions.PrixException;

public abstract class Abonnement{
    private String code; //(identifiant unique)
    private double prix;
    private int dureeJours;

    public Abonnement(String code, double prix, int dureeJours) {
        this.code = code;
        this.dureeJours = dureeJours;
        if(prix<0) throw new PrixException("Le prix doit etre > 0");
        this.prix = prix;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if(prix<0) throw new PrixException("Le prix doit etre > 0");
        this.prix = prix;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public void setDureeJours(int dureeJours) {
        this.dureeJours = dureeJours;
    }
}
