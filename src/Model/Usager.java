package Model;

import Execptions.ValidationExcpetion;

public class Usager {
    private String numeroId;// (unique),
    private String nom;
    private String email;
    private int age;
    public Usager(String numeroId, String nom, String email, int age) {
        if(numeroId.isBlank() || numeroId.isEmpty()) throw new ValidationExcpetion("L'id ne doit pas etre vide");
        if(nom.length()<2) throw new ValidationExcpetion("au moins deux caracteres pour le nom");
        if(!email.contains("@")) throw new ValidationExcpetion("L'email doit avoir @");
        if(age<16) throw new ValidationExcpetion("au moins 16 ans");
        this.numeroId = numeroId;
        this.nom = nom;
        this.email = email;
        this.age = age;
    }

    public String getNumeroId() {
        return numeroId;
    }

    public void setNumeroId(String numeroId) {
        this.numeroId = numeroId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
