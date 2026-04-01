package tp2Java;

public class TestBanque {
	public static void main(String[] args) {
		Banque marocBank = new Banque("MarocBank", 1500);
		System.out.println(" Création des comptes ");
        CompteBancaire c1 = new CompteBancaire("Khadija Ben Ali", 5000, 1000);
        CompteBancaire c2 = new CompteBancaire("Hasna Khasou", 3000, 500);
        CompteBancaire c3 = new CompteBancaire("Hafsa Benhadou", 2000, 800);
        System.out.println(" Ajout des comptes à MarocBank ");
        marocBank.ajouterCompte(c1);
        marocBank.ajouterCompte(c2);
        marocBank.ajouterCompte(c3);
        System.out.println("Dépôt sur le compte de Khadija Ben Ali:");
        c1.deposer(1500);
        System.out.println("Retrait sur le compte de Ahmed Ben Ali:");
        c1.retirer(2000);
        System.out.println("Virement du compte de Hasna Khasou vers le compte de Hafsa Benhadou:");
        c2.virementVers(c3, 1200);
        marocBank.afficherTous();
        System.out.println("calcule solde avec interets (1.5%):");
        c2.calculerSoldeAvecInterets(0.015);
        System.out.println("Nombre total de comptes créés: " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'intérêt annuel actuel: " + (CompteBancaire.getTauxInteretAnnuel() * 100) + "%");
	}

}
