package com.company;

public class Project {
private String nomproject;
private Developer[] equipe;
private int nombredeveloppeurs=0;
public Project(String np) {
	this.nomproject=np;
	this.equipe=new Developer[5];
}
public void ajouterDeveloppeur(Developer dev) {
	if(this.nombredeveloppeurs<5) {
		this.equipe[this.nombredeveloppeurs]=dev;
		System.out.println("developpeur ajoute");
		this.nombredeveloppeurs++;
	}
	else {
		System.out.println("equipe pleine");
	}
}
public void afficherEquipe() {
	System.out.println("le nom du projet : "+this.nomproject);
	for(int i=0;i<this.nombredeveloppeurs;i++) {
		System.out.println("le developpeur "+i+" est :"+this.equipe[i].getnom());
	}
}
}
