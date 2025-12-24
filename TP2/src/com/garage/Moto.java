package com.garage;

public class Moto extends Vehicule{
	private int cylindree;
	public Moto(String ma,String mo,int an,int cyl) {
		super(ma,mo,an);
		this.cylindree=cyl;
	}
	@Override
    public void afficherdetails() {
    	super.afficherdetails();
    	System.out.println("cylindree : " + this.cylindree);
    }
}  
