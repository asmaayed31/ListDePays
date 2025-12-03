package com.dsi.listdepays;

public class Pays {
    private int _id;
    private String nom;
    private int population;
    private int image;

    public Pays(String nom, int population, int tunisie) {
        this.nom = nom;
        this.population = population;
        this.image=tunisie;
    }
    public Pays(String nom, int population, int tunisie,int _id) {
        this._id=_id;
        this.nom = nom;
        this.population = population;
        this.image=tunisie;
    }

    public Pays() {

    }

    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    @Override
    public String toString() {
        return nom + " " + population;
    }
}