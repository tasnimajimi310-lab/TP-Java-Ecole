package ecole;
import java.util.List;
import java.util.ArrayList;

public class Main {
    static void main() {
        Etudiant et1 = new Etudiant("Amri", "Ahmed", "ahmedamri@gmail.com", "et001");
        Etudiant et2 = new Etudiant("Kemel","Arij","arijkemel@gmail.com","et002");
        Enseignant ens1 = new Enseignant("Khaldi", "Semeh", "samehkhali@gmail.com", "Analyse", 15);
        Enseignant ens2 = new Enseignant("Racched", "Khalil", "khalilracghed@gmail.com", "Java", 16);
        et1.ajouterNote(17.0);
        et2.ajouterNote(16.0);
        et1.ajouterNote(11.5);
        et2.ajouterNote(14.75);
        et1.ajouterNote(10.0);
        et2.ajouterNote(18.25);
        et1.ajouterNote(17.5);
        et2.ajouterNote(17.5);
        Personne []p = {et1,et2,ens1,ens2};
        for (int i=0; i<4; i++){
            p[i].afficherInfos();
            System.out.println("------------------------------");}
        List<Etudiant> liste = new ArrayList<>();
        liste.add(et1);
        liste.add(et2);
        Cours m= new Cours("Matrice",ens1,liste);
        m.afficherMeilleur();
    }}

