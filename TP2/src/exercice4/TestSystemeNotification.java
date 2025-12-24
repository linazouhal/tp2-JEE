package exercice4;

public class TestSystemeNotification {

    public static void main(String[] args) {

        
        Utilisateur u1 = new Utilisateur("lina", "alice@email.com");
        Utilisateur u2 = new Utilisateur("sara", "sara@email.com");

        ServiceNotification emailService = new ServiceNotification("EmailSender");
        ServiceNotification smsService = new ServiceNotification("SMSSender");

        SystemeSurveillance systemeSecurite =
            new SystemeSurveillance("SystemeSecuritePrincipale");

        systemeSecurite.ajouterObservateur(emailService);
        systemeSecurite.ajouterObservateur(smsService);

        systemeSecurite.notifierObservateurs("alerteCritique", u1);
        systemeSecurite.notifierObservateurs("nouvelleCommande", u2);
    }
} 