package exercice4;

public class Utilisateur implements Notifiable {

    private String nom;
    private String email;

    public Utilisateur(String n, String e) {
        this.nom = n;
        this.email = e;
    }

    @Override
    public void recevoirNotification(String message) {
        System.out.println("[Utilisateur: " + this.nom + "] a reçu une notification: '" + message + "'");
    }

    public String getNom() {
        return this.nom;
    }

    public String getEmail() {
        return this.email;
    }

    @Override
    public String toString() {
        return "Utilisateur{nom='" + this.nom + "', email='" + email + "'}";
    }
}