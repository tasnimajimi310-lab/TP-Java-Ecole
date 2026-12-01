package ecole;
import java.util.Arrays;

public class Etudiant extends Personne{
    //Attributs
    private String matricule;
    private double[] Note = new double[4];
    int i=0;
    //Constructeur
    public Etudiant(String nom,String prenom,String email, String matricule){
        super(nom, prenom, email);
        this.matricule=matricule;}
    //Methode ajouterNote
    public void ajouterNote(double note) {
        if(i<4){
        Note[i]=note;
        i++;}}
    //Methode calculerMoyenne
    public double calculerMoyenne() {
        double moy = 0;
        for (int j = 0; j < i; j++) {
            moy += Note[j];}
        if (i == 0)
            return 0;
        return moy / i;}
    //Redefinition de la methode abstraite
    public String getRole(){
        return "Etudiant";}
    //Redefinition de la methode afficherInfos
    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule: "+matricule+ "\nNotes: "+ Arrays.toString(Note));}
}
