package com.company;

public class test {

	public static void main(String[] args) {
		Developer d1=new Developer("lina");
		Developer d2=new Developer("sara");
		Developer d3=new Developer("mohamed");
		Project p=new Project("tp2");
		p.ajouterDeveloppeur(d1);
		p.ajouterDeveloppeur(d2);
		p.ajouterDeveloppeur(d3);
		p.afficherEquipe(); 

	}

}
