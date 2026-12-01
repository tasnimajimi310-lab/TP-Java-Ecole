package ecole;

import java.util.Arrays;

public class Enseignant extends Personne{
    //Attributs
    private String specialite;
    private int nbHeures;

    //Constructeur
    public Enseignant(String nom,String prenom,String email,String specialite,int nbHeures){
        super(nom, prenom, email);
        this.specialite=specialite;
        this.nbHeures=nbHeures;}

    //Redefinition de la methode abstraite
    public String getRole(){
        return "Enseignant";}

    //Redefinition de la methode afficherInfos
    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Specialite: "+specialite+ "\nNombre d'heures de travail: "+ nbHeures);}
}
