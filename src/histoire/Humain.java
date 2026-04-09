package histoire;

public class Humain {
	private String nom;
	private String boisson;
	private int argent;

	public Humain(String nom, String boisson, int argent) {
		this.nom = nom;
		this.boisson = boisson;
		this.argent = argent;
	}

	public void direBonjour() {
		parler("Bonjour ! Je m'appelle " + nom + " et j'aime boire du " + boisson + ".");
	}

	public void boire() {
		parler("Mhmm, un bon verre de " + boisson + " ! GLOUPS !");
	}

	private void gagnerArgent(int gain) {
		argent += gain;
	}

	private void perdreArgent(int perte) {
		argent -= perte;
	}

	public void acheter(String bien, int prix) {
		perdreArgent(prix);
		parler("Même si j'ai dépensé " + prix + " sous, j'ai pu m'acheter du " + bien + " ! Il me reste " + argent
				+ " sous.");
	}

	public void parler(String texte) {
		System.out.println("(" + nom + ") - " + texte);
	}

}
