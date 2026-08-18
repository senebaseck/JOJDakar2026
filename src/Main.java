import Entites.*;
import Service.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static GestionUtilisateur gestionUtilisateur = new GestionUtilisateurImpl();
    static GestionPays gestionPays = new GestionPaysImpl();
    static GestionDiscipline gestionDiscipline = new GestionDisciplineImpl();
    static GestionAthlete gestionAthlete = new GestionAthleteImpl();
    static GestionCompetition gestionCompetition = new GestionCompetitionImpl();
    static GestionResultat gestionResultat = new GestionResultatImpl();

    static Utilisateur utilisateurConnecte = null;

    public static void main(String[] args) {

        seConnecter();

        if (utilisateurConnecte != null) {
            menuPrincipal();
        }
    }

    // ================= AUTHENTIFICATION =================

    public static void seConnecter() {

        System.out.println("===================================");
        System.out.println("   CONNEXION - JOJ DAKAR 2026");
        System.out.println("===================================");

        System.out.print("Login : ");
        String login = sc.nextLine();

        System.out.print("Mot de passe : ");
        String password = sc.nextLine();

        Utilisateur u = gestionUtilisateur.seConnecter(login, password);

        if (u != null) {
            utilisateurConnecte = u;
            System.out.println("Connexion réussie. Bienvenue " + u.getNomComplet() + " !");
        } else {
            System.out.println("Login ou mot de passe incorrect.");
        }
    }
    // ================= TABLEAU DES MEDAILLES =================

    public static void afficherTableauMedailles() {

        System.out.println("\n--- Tableau des médailles ---");
        System.out.printf("%-20s %-5s %-8s %-8s %-8s%n", "Pays", "Or", "Argent", "Bronze", "Total");

        List<Object[]> tableau = gestionResultat.tableauMedailles();

        for (Object[] ligne : tableau) {
            System.out.printf("%-20s %-5s %-8s %-8s %-8s%n",
                    ligne[0], ligne[1], ligne[2], ligne[3], ligne[4]);
        }
    }
    // ================= MENU PRINCIPAL =================

    public static void menuPrincipal() {

        int choix;

        do {
            System.out.println("\n===================================");
            System.out.println("JEUX OLYMPIQUES DE LA JEUNESSE 2026");
            System.out.println("===================================");
            System.out.println("1. Gestion des utilisateurs");
            System.out.println("2. Gestion des pays");
            System.out.println("3. Gestion des disciplines");
            System.out.println("4. Gestion des athlètes");
            System.out.println("5. Gestion des compétitions");
            System.out.println("6. Gestion des résultats");
            System.out.println("7. Statistiques");
            System.out.println("8. Tableau des médailles");
            System.out.println("9. Déconnexion");
            System.out.println("10. Quitter");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1: menuUtilisateurs(); break;
                case 2: menuPays(); break;
                case 3: menuDisciplines(); break;
                case 4: menuAthletes(); break;
                case 5: menuCompetitions(); break;
                case 6: menuResultats(); break;
                case 7: afficherStatistiques(); break;
                case 8: afficherTableauMedailles(); break;
                case 9:
                    utilisateurConnecte = null;
                    seConnecter();
                    if (utilisateurConnecte == null) {
                        choix = 10;
                    }
                    break;
                case 10:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 10);
    }

    // ================= MODULE UTILISATEURS =================

    public static void menuUtilisateurs() {

        int choix;

        do {
            System.out.println("\n--- Gestion des utilisateurs ---");
            System.out.println("1. Ajouter utilisateur");
            System.out.println("2. Modifier utilisateur");
            System.out.println("3. Supprimer utilisateur");
            System.out.println("4. Rechercher utilisateur");
            System.out.println("5. Afficher utilisateurs");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Nom complet : ");
                    String nomComplet = sc.nextLine();
                    System.out.print("Login : ");
                    String login = sc.nextLine();
                    System.out.print("Mot de passe : ");
                    String password = sc.nextLine();
                    System.out.print("Rôle (ADMIN/USER) : ");
                    String role = sc.nextLine();
                    gestionUtilisateur.ajouter(new Utilisateur(nomComplet, login, password, role));
                    break;

                case 2:
                    System.out.print("Id de l'utilisateur à modifier : ");
                    int idMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouveau nom complet : ");
                    String nomMod = sc.nextLine();
                    System.out.print("Nouveau login : ");
                    String loginMod = sc.nextLine();
                    System.out.print("Nouveau mot de passe : ");
                    String passMod = sc.nextLine();
                    System.out.print("Nouveau rôle : ");
                    String roleMod = sc.nextLine();
                    gestionUtilisateur.modifier(new Utilisateur(idMod, nomMod, loginMod, passMod, roleMod));
                    break;

                case 3:
                    System.out.print("Id de l'utilisateur à supprimer : ");
                    int idSup = Integer.parseInt(sc.nextLine());
                    gestionUtilisateur.supprimer(idSup);
                    break;

                case 4:
                    System.out.print("Id de l'utilisateur à rechercher : ");
                    int idRech = Integer.parseInt(sc.nextLine());
                    Utilisateur uTrouve = gestionUtilisateur.rechercher(idRech);
                    System.out.println(uTrouve != null ? uTrouve : "Utilisateur introuvable.");
                    break;

                case 5:
                    List<Utilisateur> utilisateurs = gestionUtilisateur.afficherTous();
                    for (Utilisateur u : utilisateurs) {
                        System.out.println(u);
                    }
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 6);
    }

    // ================= MODULE PAYS =================

    public static void menuPays() {

        int choix;

        do {
            System.out.println("\n--- Gestion des pays ---");
            System.out.println("1. Ajouter pays");
            System.out.println("2. Modifier pays");
            System.out.println("3. Supprimer pays");
            System.out.println("4. Rechercher pays");
            System.out.println("5. Liste des pays");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Nom du pays : ");
                    String nomPays = sc.nextLine();
                    System.out.print("Continent : ");
                    String continent = sc.nextLine();
                    gestionPays.ajouter(new Pays(nomPays, continent));
                    break;

                case 2:
                    System.out.print("Id du pays à modifier : ");
                    int idMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouveau nom : ");
                    String nomMod = sc.nextLine();
                    System.out.print("Nouveau continent : ");
                    String contMod = sc.nextLine();
                    gestionPays.modifier(new Pays(idMod, nomMod, contMod));
                    break;

                case 3:
                    System.out.print("Id du pays à supprimer : ");
                    int idSup = Integer.parseInt(sc.nextLine());
                    gestionPays.supprimer(idSup);
                    break;

                case 4:
                    System.out.print("Id du pays à rechercher : ");
                    int idRech = Integer.parseInt(sc.nextLine());
                    Pays pTrouve = gestionPays.rechercher(idRech);
                    System.out.println(pTrouve != null ? pTrouve : "Pays introuvable.");
                    break;

                case 5:
                    List<Pays> paysListe = gestionPays.afficherTous();
                    for (Pays p : paysListe) {
                        System.out.println(p);
                    }
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 6);
    }

    // ================= MODULE DISCIPLINES =================

    public static void menuDisciplines() {

        int choix;

        do {
            System.out.println("\n--- Gestion des disciplines ---");
            System.out.println("1. Ajouter discipline");
            System.out.println("2. Modifier discipline");
            System.out.println("3. Supprimer discipline");
            System.out.println("4. Rechercher discipline");
            System.out.println("5. Afficher disciplines");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Nom de la discipline : ");
                    String nomDisc = sc.nextLine();
                    System.out.print("Description : ");
                    String descDisc = sc.nextLine();
                    gestionDiscipline.ajouter(new Discipline(nomDisc, descDisc));
                    break;

                case 2:
                    System.out.print("Id de la discipline à modifier : ");
                    int idMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouveau nom : ");
                    String nomMod = sc.nextLine();
                    System.out.print("Nouvelle description : ");
                    String descMod = sc.nextLine();
                    gestionDiscipline.modifier(new Discipline(idMod, nomMod, descMod));
                    break;

                case 3:
                    System.out.print("Id de la discipline à supprimer : ");
                    int idSup = Integer.parseInt(sc.nextLine());
                    gestionDiscipline.supprimer(idSup);
                    break;

                case 4:
                    System.out.print("Id de la discipline à rechercher : ");
                    int idRech = Integer.parseInt(sc.nextLine());
                    Discipline dTrouve = gestionDiscipline.rechercher(idRech);
                    System.out.println(dTrouve != null ? dTrouve : "Discipline introuvable.");
                    break;

                case 5:
                    List<Discipline> disciplines = gestionDiscipline.afficherTous();
                    for (Discipline d : disciplines) {
                        System.out.println(d);
                    }
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 6);
    }

    // ================= MODULE ATHLETES =================

    public static void menuAthletes() {

        int choix;

        do {
            System.out.println("\n--- Gestion des athlètes ---");
            System.out.println("1. Ajouter athlète");
            System.out.println("2. Modifier athlète");
            System.out.println("3. Supprimer athlète");
            System.out.println("4. Rechercher athlète");
            System.out.println("5. Afficher athlètes");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prénom : ");
                    String prenom = sc.nextLine();
                    System.out.print("Sexe (M/F) : ");
                    String sexe = sc.nextLine();
                    System.out.print("Date de naissance (AAAA-MM-JJ) : ");
                    String dateNaissance = sc.nextLine();
                    System.out.print("Id du pays : ");
                    int idPays = Integer.parseInt(sc.nextLine());
                    System.out.print("Id de la discipline : ");
                    int idDiscipline = Integer.parseInt(sc.nextLine());
                    gestionAthlete.ajouter(new Athlete(nom, prenom, sexe, dateNaissance, idPays, idDiscipline));
                    break;

                case 2:
                    System.out.print("Id de l'athlète à modifier : ");
                    int idMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouveau nom : ");
                    String nomMod = sc.nextLine();
                    System.out.print("Nouveau prénom : ");
                    String prenomMod = sc.nextLine();
                    System.out.print("Nouveau sexe : ");
                    String sexeMod = sc.nextLine();
                    System.out.print("Nouvelle date de naissance : ");
                    String dateMod = sc.nextLine();
                    System.out.print("Nouvel id pays : ");
                    int idPaysMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouvel id discipline : ");
                    int idDiscMod = Integer.parseInt(sc.nextLine());
                    gestionAthlete.modifier(new Athlete(idMod, nomMod, prenomMod, sexeMod, dateMod, idPaysMod, idDiscMod));
                    break;

                case 3:
                    System.out.print("Id de l'athlète à supprimer : ");
                    int idSup = Integer.parseInt(sc.nextLine());
                    gestionAthlete.supprimer(idSup);
                    break;

                case 4:
                    System.out.print("Id de l'athlète à rechercher : ");
                    int idRech = Integer.parseInt(sc.nextLine());
                    Athlete aTrouve = gestionAthlete.rechercher(idRech);
                    System.out.println(aTrouve != null ? aTrouve : "Athlète introuvable.");
                    break;

                case 5:
                    List<Athlete> athletes = gestionAthlete.afficherTous();
                    for (Athlete a : athletes) {
                        System.out.println(a);
                    }
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 6);
    }

    // ================= MODULE COMPETITIONS =================

    public static void menuCompetitions() {

        int choix;

        do {
            System.out.println("\n--- Gestion des compétitions ---");
            System.out.println("1. Ajouter compétition");
            System.out.println("2. Modifier compétition");
            System.out.println("3. Supprimer compétition");
            System.out.println("4. Rechercher compétition");
            System.out.println("5. Afficher compétitions");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Nom de la compétition : ");
                    String nomComp = sc.nextLine();
                    System.out.print("Date (AAAA-MM-JJ) : ");
                    String dateComp = sc.nextLine();
                    System.out.print("Lieu (Dakar/Diamniadio/Saly) : ");
                    String lieu = sc.nextLine();
                    System.out.print("Id de la discipline : ");
                    int idDiscipline = Integer.parseInt(sc.nextLine());
                    gestionCompetition.ajouter(new Competition(nomComp, dateComp, lieu, idDiscipline));
                    break;

                case 2:
                    System.out.print("Id de la compétition à modifier : ");
                    int idMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouveau nom : ");
                    String nomMod = sc.nextLine();
                    System.out.print("Nouvelle date : ");
                    String dateMod = sc.nextLine();
                    System.out.print("Nouveau lieu : ");
                    String lieuMod = sc.nextLine();
                    System.out.print("Nouvel id discipline : ");
                    int idDiscMod = Integer.parseInt(sc.nextLine());
                    gestionCompetition.modifier(new Competition(idMod, nomMod, dateMod, lieuMod, idDiscMod));
                    break;

                case 3:
                    System.out.print("Id de la compétition à supprimer : ");
                    int idSup = Integer.parseInt(sc.nextLine());
                    gestionCompetition.supprimer(idSup);
                    break;

                case 4:
                    System.out.print("Id de la compétition à rechercher : ");
                    int idRech = Integer.parseInt(sc.nextLine());
                    Competition cTrouve = gestionCompetition.rechercher(idRech);
                    System.out.println(cTrouve != null ? cTrouve : "Compétition introuvable.");
                    break;

                case 5:
                    List<Competition> competitions = gestionCompetition.afficherTous();
                    for (Competition c : competitions) {
                        System.out.println(c);
                    }
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 6);
    }

    // ================= MODULE RESULTATS =================

    public static void menuResultats() {

        int choix;

        do {
            System.out.println("\n--- Gestion des résultats ---");
            System.out.println("1. Enregistrer résultat");
            System.out.println("2. Modifier résultat");
            System.out.println("3. Supprimer résultat");
            System.out.println("4. Classement compétition");
            System.out.println("5. Afficher résultats");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Id de l'athlète : ");
                    int idAthlete = Integer.parseInt(sc.nextLine());
                    System.out.print("Id de la compétition : ");
                    int idCompetition = Integer.parseInt(sc.nextLine());
                    System.out.print("Score : ");
                    double score = Double.parseDouble(sc.nextLine());
                    System.out.print("Rang : ");
                    int rang = Integer.parseInt(sc.nextLine());
                    gestionResultat.ajouter(new Resultat(idAthlete, idCompetition, score, rang));
                    break;

                case 2:
                    System.out.print("Id du résultat à modifier : ");
                    int idMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouvel id athlète : ");
                    int idAthMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouvel id compétition : ");
                    int idCompMod = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouveau score : ");
                    double scoreMod = Double.parseDouble(sc.nextLine());
                    System.out.print("Nouveau rang : ");
                    int rangMod = Integer.parseInt(sc.nextLine());
                    gestionResultat.modifier(new Resultat(idMod, idAthMod, idCompMod, scoreMod, rangMod));
                    break;

                case 3:
                    System.out.print("Id du résultat à supprimer : ");
                    int idSup = Integer.parseInt(sc.nextLine());
                    gestionResultat.supprimer(idSup);
                    break;

                case 4:
                    System.out.print("Id de la compétition : ");
                    int idComp = Integer.parseInt(sc.nextLine());
                    List<Resultat> classement = gestionResultat.classementParCompetition(idComp);
                    for (Resultat r : classement) {
                        System.out.println(r);
                    }
                    break;

                case 5:
                    List<Resultat> resultats = gestionResultat.afficherTous();
                    for (Resultat r : resultats) {
                        System.out.println(r);
                    }
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 6);
    }

    // ================= STATISTIQUES =================

    public static void afficherStatistiques() {
        System.out.println("\n--- Statistiques ---");
        System.out.println("Nombre de pays : " + gestionPays.afficherTous().size());
        System.out.println("Nombre d'athlètes : " + gestionAthlete.afficherTous().size());
        System.out.println("Nombre de disciplines : " + gestionDiscipline.afficherTous().size());
        System.out.println("Nombre de compétitions : " + gestionCompetition.afficherTous().size());
        System.out.println("Nombre de résultats : " + gestionResultat.afficherTous().size());
    }
}