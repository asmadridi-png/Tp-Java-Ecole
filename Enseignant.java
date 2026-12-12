package ecole;

public class Enseignant extends Personne {
	private String specialite;
	private int nbHeures;
	public Enseignant (String nom,String prenom,String email,String specialite,int nbHeures) {
		super(nom, prenom, email);
		this.nbHeures=nbHeures;
		this.specialite=specialite;
	}
	@Override
	public String getRole() {
		return "Enseignant";
	}
	@Override
	public void afficherInfos() {
		super.afficherInfos();
	System.out.println("specialite:" +specialite);
	System.out.println("nbHeures:"+ nbHeures);
	}
}
