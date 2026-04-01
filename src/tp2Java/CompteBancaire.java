package tp2Java;
import java.util.Scanner;
public class CompteBancaire {
	private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;
    private static int nbComptes = 0;
    private static double tauxInteret = 0.03;
    private static int compteur = 1;
	private static double tauxInteretAnnuel;
    public CompteBancaire() {
        this.numero = compteur++;
        this.titulaire = "Inconnu";
        this.solde = 0;
        this.decouvertAutorise = 0;
        nbComptes++;
    }
    public CompteBancaire( String titulaire, double solde, double decouvertAutorise) {
        this.titulaire = titulaire;
        this.solde = solde;
        this.decouvertAutorise = decouvertAutorise;
        nbComptes++;
    }
    public String getTitulaire() {
        return titulaire;
    }
    public void setTitulaire(String titulaire){
        if (titulaire != null ) {
            this.titulaire = titulaire;
        }
    }
    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }
    public void setDecouvertAutorise(double decouvertAutorise) {
        if (decouvertAutorise >= 0) {
            this.decouvertAutorise = decouvertAutorise;
        }
    }
    public void afficher() {
        System.out.println("Compte N°: " + numero);
        System.out.println("Titulaire: " + titulaire);
        System.out.println("Solde: " + solde + " MAD");
        System.out.println("Découvert autorisé: " + decouvertAutorise + " MAD");
    }
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            System.out.println("Montant de dépôt invalide.");
        }
    }
    public void retirer(double montant) {
        if (montant > 0 && (solde - montant) >= -decouvertAutorise) {
            solde -= montant;
        } else {
            System.out.println("Retrait refusé.");
        }
    }
    public void virementVers(CompteBancaire autre, double montant) {
        if (montant > 0 && (solde - montant) >= -decouvertAutorise) {
            this.retirer(montant);
            autre.deposer(montant);
        } else {
            System.out.println("Virement impossible : montant ou solde insuffisant.");
        }
    }
    public double calculerSoldeAvecInterets() {
    	double interets ;
    	double nouveauSolde ;
    	interets = solde * tauxInteretAnnuel;
    	nouveauSolde = solde + interets;
    	System.out.println("Calcul des intérêts (taux: " + (tauxInteretAnnuel * 100) + "%):");
    	System.out.println("Intérêts: " + interets + " MAD");
        System.out.println("Nouveau solde: " + nouveauSolde + " MAD");
    	return nouveauSolde;
    }
    public double calculerSoldeAvecInterets(double bonus) {
    	double tauxAvecBonus;
    	double interets;
    	double nouveauSolde;
    	tauxAvecBonus = tauxInteretAnnuel + bonus;
    	interets = solde * tauxAvecBonus;
    	nouveauSolde = solde + interets;
    	System.out.println("Calcul des intérêts (taux: " + (tauxAvecBonus * 100) + "%):");
        System.out.println("Intérêts: " + interets + " MAD");
        System.out.println("Nouveau solde: " + nouveauSolde + " MAD");
    	return nouveauSolde;
    }
    public static int getNbComptes() {
        return nbComptes;
    }
    public static double getTauxInteretAnnuel() {
        return tauxInteretAnnuel;
    }
    public static void setTauxInteretAnnuel(double taux) {
        if (taux >= 0) {
            tauxInteretAnnuel = taux;
    }
    }
	public int getNumero(){
		return numero;
	}
}
    
    


