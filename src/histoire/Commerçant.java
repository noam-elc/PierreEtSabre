package histoire;

public class Commerçant extends Humain {

	public Commerçant(String nom, int argent) {
		super(nom, "thé", argent);
	}

	public int seFaireExtorquer() {
		int monnaieAvantVol = getArgent();
		perdreArgent(getArgent());
		parler("J'ai tout perdu ! Le monde est trop injuste...");
		return monnaieAvantVol;
	}
	
	public void recevoirArgent(int argent) {
		gagnerArgent(argent);
		parler(argent + " sous ! Je te remercie généreux donateur !");
	}
	
}
