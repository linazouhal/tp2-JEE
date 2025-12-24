package com.garage;

public class Voiture extends Vehicule {
    private int nombreDePortes;
    public Voiture(String ma, String mo, int a, int np) {
        super(ma, mo, a);
        this.nombreDePortes = np;
    }

    @Override public void afficherdetails() {
        super.afficherdetails();
        System.out.println("Nombre de portes : " + nombreDePortes);
}
}