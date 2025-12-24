package exercice3;



	public class Rectangle extends Forme {

	    private double longueur;
	    private double largeur;

	    public Rectangle(double lo, double la) {
	        this.longueur =lo;
	        this.largeur =la;
	    }

	    public double getLongueur() {
	        return this.longueur;
	    }

	    public double getLargeur() {
	        return this.largeur;
	    }

	    @Override
	    public double calculerAire() {
	        return this.longueur * this.largeur;
	    }

	    @Override
	    public void afficherType() {
	    	super.afficherType();
	        System.out.println("Rectangle");
	    }
	}

