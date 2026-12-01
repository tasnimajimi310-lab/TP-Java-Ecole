package ecole;

public abstract class Personne{
    //Attribus
    private String nom;
    private String preneom;
    private String email;

    //Constructeur
    public Personne (String nom,String prenom,String email){
        this.nom=nom;
        this.preneom=prenom;
        this.email=email;}

    //Getters
    public String getNom(){
        return nom;}
    public String getPreneom(){
        return preneom;}
    public String getEmail(){
        return email;}

    //Methode abstraite
    public abstract String getRole();

    //Affichage
    public void afficherInfos(){
        System.out.println("Role: "+getRole()+
                            "\nNom: "+getNom()+
                            "\nPrenom: "+getPreneom()+
                            "\nEmail: "+getEmail());}
}
