package com.garage;

public class Vehicule {
private String marque;
private String modele;
private int annee;
public Vehicule(String ma,String mo,int a) {
	this.marque=ma;
	this.modele=mo;
	this.annee=a;
}
public void afficherdetails() {
	System.out.println("Marque : ["+this.marque+"] , Modele : ["+this.modele+"], Annee :["+this.annee+"]");
}
}
