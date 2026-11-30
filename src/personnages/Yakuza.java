package personnages;

public class Yakuza extends Humain {
	private String clan;
	private int reputation = 4;

	public Yakuza(String nom, String boisson, int argent, String clan) {
		super(nom, boisson, argent);
		this.clan = clan;
	}

	public int getReputation() {
		return reputation;
	}

	public void extorquer(Commercant victime) {
		int sommeExtorquee = victime.getArgent();
		parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
		parler(victime.getNom() + ", si tu tiens à la vie donne moi ta bourse !");
		gagnerArgent(sommeExtorquee);
		victime.seFaireExtorquer();
		parler("J'ai piqué les " + sommeExtorquee + " sous de " + victime.getNom() + ", ce qui me fait " + getArgent()
				+ " sous dans ma poche. Hi ! Hi !");
	}

	public int perdre() {
		int perte = getArgent();
		perdreArgent(perte);
		this.reputation--;
		parler("J'ai perdu mon duel et mes " + perte + " sous, snif... J'ai déshonoré le clan " + this.clan);
		return perte;
	}

	public void gagner(int gain) {
		gagnerArgent(gain);
		this.reputation++;
		parler("Ce ronin pensait vraiment battre " + getNom() + " du clan de " + this.clan
				+ " ? Je l'ai dépouillé de ses " + gain + " sous.");
	}
}
