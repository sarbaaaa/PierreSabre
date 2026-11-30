package personnages;

public class Ronin extends Humain {
	private int honneur = 1;

	public Ronin(String nom, String boisson, int argent) {
		super(nom, boisson, argent);
	}

	public void donner(Commercant beneficiaire) {
		int sommeDonnee = getArgent() / 10;
		perdreArgent(sommeDonnee);
		parler(beneficiaire.getNom() + " prend ces " + sommeDonnee + " sous.");
		beneficiaire.recevoir(sommeDonnee);
	}
}
