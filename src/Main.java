import java.util.ArrayList;
import java.util.Scanner;

/*
 * CARNET DE CONTACTS - version en cours
 *
 * Pour l'instant, le programme permet de :
 *   1. ajouter un contact
 *   2. afficher tous les contacts (toujours classes par ordre alphabetique)
 *   3. rechercher un contact
 */
public class Main {

    // La liste qui contient tous les contacts
    static ArrayList<Contact> contacts = new ArrayList<>();

    // Le Scanner sert a lire ce que l'utilisateur tape au clavier
    static Scanner clavier = new Scanner(System.in);

    public static void main(String[] args) {
        String choix = "";

        // On repete le menu tant que l'utilisateur ne tape pas 0
        while (!choix.equals("0")) {
            System.out.println();
            System.out.println("===== CARNET DE CONTACTS =====");
            System.out.println("1. Ajouter un contact");
            System.out.println("2. Afficher tous les contacts");
            System.out.println("3. Rechercher un contact");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = clavier.nextLine();

            switch (choix) {
                case "1": ajouter(); break;
                case "2": afficherTous(); break;
                case "3": rechercher(); break;
                case "0": System.out.println("Au revoir !"); break;
                default:  System.out.println("Choix invalide.");
            }
        }
    }

    // ---------- 1. AJOUTER ----------
    static void ajouter() {
        System.out.print("Nom : ");
        String nom = clavier.nextLine();
        System.out.print("Prenom : ");
        String prenom = clavier.nextLine();
        System.out.print("Telephone : ");
        String telephone = clavier.nextLine();
        System.out.print("Email : ");
        String email = clavier.nextLine();

        Contact c = new Contact(nom, prenom, telephone, email);
        insererDansLOrdre(c);
        System.out.println("Contact ajoute !");
    }

    /*
     * Classement automatique par ordre alphabetique :
     * on cherche la premiere position ou le contact deja present
     * vient APRES le nouveau contact, et on insere le nouveau a cette place.
     * Ainsi la liste reste toujours triee.
     */
    static void insererDansLOrdre(Contact nouveau) {
        int position = 0;
        while (position < contacts.size()
                && contacts.get(position).getCle().compareToIgnoreCase(nouveau.getCle()) < 0) {
            position++;
        }
        contacts.add(position, nouveau);
    }

    // ---------- 2. AFFICHER TOUS ----------
    static void afficherTous() {
        if (contacts.isEmpty()) {
            System.out.println("Le carnet est vide.");
            return;
        }
        System.out.println("--- Liste des contacts ---");
        for (Contact c : contacts) {
            c.afficher();
        }
    }

    // ---------- 3. RECHERCHER ----------
    static void rechercher() {
        System.out.print("Nom a rechercher : ");
        String texte = clavier.nextLine().toLowerCase();

        boolean trouve = false;
        for (Contact c : contacts) {
            // contains : le nom contient le texte tape (ex : "dup" trouve "Dupont")
            if (c.getNom().toLowerCase().contains(texte)
                    || c.getPrenom().toLowerCase().contains(texte)) {
                c.afficher();
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun contact trouve.");
        }
    }
}

/*
 * La classe Contact represente UNE fiche de contact.
 * Elle regroupe les informations d'une personne.
 */
class Contact {

    // Attributs (prives = on y accede seulement par les getters)
    private String nom;
    private String prenom;
    private String telephone;
    private String email;

    // Constructeur : appele quand on fait "new Contact(...)"
    public Contact(String nom, String prenom, String telephone, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
    }

    // Getters : pour lire les attributs
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }

    // Cle utilisee pour le classement alphabetique : le nom puis le prenom
    public String getCle() {
        return nom + " " + prenom;
    }

    // Affiche le contact sur une ligne
    public void afficher() {
        System.out.println(nom.toUpperCase() + " " + prenom
                + " | Tel : " + telephone + " | Email : " + email);
    }
}
