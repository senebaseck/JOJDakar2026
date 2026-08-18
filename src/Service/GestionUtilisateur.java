
package Service;

import Entites.Utilisateur;
import java.util.List;

public interface GestionUtilisateur {

    void ajouter(Utilisateur u);

    void modifier(Utilisateur u);

    void supprimer(int id);

    Utilisateur rechercher(int id);

    List<Utilisateur> afficherTous();

    Utilisateur seConnecter(String login, String password);
}