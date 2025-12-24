package exercice3;

public class Cercle extends Forme {

    private double rayon;

    public Cercle(double r) {
        this.rayon = r;
    }

    public double getRayon() {
        return this.rayon;
    }

    @Override
    public double calculerAire() {
        return Math.PI * this.rayon * this.rayon;
    }

    @Override
    public void afficherType() {
    	super.afficherType();
        System.out.println("Cercle");
    }
}
