package histoire;
import personnages.Humain;

public class HistoireTP4 {

	public static void main(String[] args) {
		Humain jin = new Humain("Jin Sakai", "thé", 100);
		
		jin.direBonjour();
		
		jin.annoncer("Jin Sakai : \"J'ai " + jin.getArgent()
				+ " sous en poche. Je vais pouvoir m'offrir du thé à 12 sous.\"");
		jin.acheter("du thé", 12);
		jin.boire();
		
		jin.annoncer("J'ai " + jin.getArgent()
		+ " sous en poche. Je vais pouvoir m'offrir un katana à 45 sous");
		jin.acheter("un katana", 45);
		
		jin.annoncer("Je n'ai plus que " +  jin.getArgent() 
		+ " sous en poche. Je ne peux même pas m'offrir une armure à 70 sous.");
	}

}
