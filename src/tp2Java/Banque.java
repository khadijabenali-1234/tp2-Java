package tp2Java;

public class Banque {
	private String nom ;
    private CompteBancaire[] comptes;
    private int nbActuels;
    public Banque(String nom, int capaciteMax) {
        this.nom = nom;
        this.comptes = new CompteBancaire[capaciteMax];
        this.nbActuels = 0;
    }
    public void ajouterCompte(CompteBancaire c) {
        if (nbActuels < comptes.length) {
            comptes[nbActuels] = c;
            nbActuels++;
            System.out.println("Compte n°" + c.getNumero() + " ajouté avec succès à la banque " + nom);
        } else {
            System.out.println("Banque pleine !");
        }
    }
    public void afficherTous() {
    	System.out.println("BANQUE :" + nom);
        System.out.println("Nombre de comptes: " + nbActuels);
        if (nbActuels == 0) {
            System.out.println("Aucun compte enregistré dans cette banque.");
        } else {
        for (int i = 0; i < nbActuels; i++) {
            comptes[i].afficher();
        }
    }
  }
}
