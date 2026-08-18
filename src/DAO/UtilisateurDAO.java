package DAO;

import Entites.Utilisateur;
import java.util.List;

public interface UtilisateurDAO {

    void ajouter(Utilisateur u);

    void modifier(Utilisateur u);

    void supprimer(int id);

    Utilisateur rechercher(int id);

    List<Utilisateur> afficherTous();

    Utilisateur seConnecter(String login, String password);
}