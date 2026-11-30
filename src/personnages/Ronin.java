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

	public void provoquer(Yakuza adversaire) {
		parler("Je t'ai retrouvé petite vermine, tu vas payer pour ce que tu as fait à ce pauvre marchand!");
		if (2 * this.honneur < adversaire.getReputation()) {
			int sommeGagnee = getArgent();
			this.honneur--;
			perdreArgent(sommeGagnee);
			parler("J'ai perdu contre ce yakuza, mon honneur et ma bourse en ont pris un coup.");
			adversaire.gagner(sommeGagnee);
		} else {
			int sommeGagnee = adversaire.getArgent();
			gagnerArgent(sommeGagnee);
			this.honneur++;
			parler("Je t'ai eu petit yakuza!");
			adversaire.perdre();
		}
	}
}
