package ecole;

public class Main {
	public static void main(String[] args) {
		Personne[]personnes=new Personne[4];
		personnes[0]=new Etudiant("sami","benahmed","sami@gmail.com","B01");
		personnes[1]=new Etudiant("sara","safi","sara@gmail.com","B02");
		personnes[2]=new Enseignant("Ali","bnsad","ali@gmail.com", "programmation",20);
		personnes[3]=new Enseignant("mouna","ammar","mouna@gmail.com", "reseaux",15);
		((Etudiant) personnes[0]).ajouterNote(14);
		((Etudiant) personnes[0]).ajouterNote(16);
		((Etudiant) personnes[1]).ajouterNote(12);
		((Etudiant) personnes[1]).ajouterNote(18);
		  for(int i=0;i<personnes.length;i++) {
			  personnes[i].afficherInfos();
			  System.out.println("----------------+"+ "");
		  }
		
	}

}
