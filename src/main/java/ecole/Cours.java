package ecole;

import java.util.List;

public class Cours {
    //Attributs
    private String intitule;
    private Enseignant enseignant;
    private List<Etudiant> liste;

    //Constructeur
    public Cours (String intitule,Enseignant enseignant,List<Etudiant> liste){
        this.intitule=intitule;
        this.enseignant=enseignant;
        this.liste=liste;}

    //Mrthode meilleur
    public void afficherMeilleur() {
        double best = 0.0;
        Etudiant meilleur = null;
        for (Etudiant x : liste) {
            if (x.calculerMoyenne() > best) {
                best = x.calculerMoyenne();
                meilleur = x;}}
        if (meilleur != null) {
            System.out.println("Meilleur étudiant : " + meilleur.getNom()+" "+meilleur.getPreneom());
            System.out.println("Moyenne : " + best);}}
}