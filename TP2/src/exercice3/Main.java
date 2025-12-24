package exercice3;

public class Main {

	public static void main(String[] args) {
		
		
         int taille=3;
        Forme[] formes = new Forme[taille];
      
        formes[0] = new Cercle(3);
        formes[1] = new Rectangle(2, 8);
        formes[2] = new Cercle(5);

        for (int i=1;i<=taille;i++) {
        	System.out.println(i);
            formes[i].afficherType();
            System.out.println("l'Aire : " + formes[i].calculerAire());

            
            if (formes[i] instanceof Cercle) {
                Cercle c = (Cercle) formes[i];
                System.out.println("Rayon : " + c.getRayon());
            }
            else if (formes[i] instanceof Rectangle) {
                Rectangle r = (Rectangle) formes[i];
                System.out.println("Longueur : " + r.getLongueur());
                System.out.println("Largeur : " + r.getLargeur());
            }

           
        }

        testerCast();
    }
	  public static void testerCast() {

	       
	        Forme c1 = new Cercle(10);
	        System.out.println("Upcast effectué (Cercle -> Forme)");

	      
	        if (c1 instanceof Cercle) {
	            Cercle c = (Cercle) c1;
	            System.out.println("Downcast réussi (Forme -> Cercle)");
	        } else {
	            System.out.println("Downcast échoué");
	        }

	       
	        try {
	            Rectangle r = (Rectangle) c1; 
	        } catch (ClassCastException e) {
	            System.out.println("Erreur : Impossible de caster Cercle en Rectangle ");
	        }
	    }
	}

	


