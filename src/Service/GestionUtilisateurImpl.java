package Service;

import DAO.UtilisateurDAO;
import DAO.UtilisateurDAOImpl;
import Entites.Utilisateur;
import java.util.List;

public class GestionUtilisateurImpl implements GestionUtilisateur {

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAOImpl();

    @Override
    public void ajouter(Utilisateur u) {
        utilisateurDAO.ajouter(u);
    }

    @Override
    public void modifier(Utilisateur u) {
        utilisateurDAO.modifier(u);
    }

    @Override
    public void supprimer(int id) {
        utilisateurDAO.supprimer(id);
    }

    @Override
    public Utilisateur rechercher(int id) {
        return utilisateurDAO.rechercher(id);
    }

    @Override
    public List<Utilisateur> afficherTous() {
        return utilisateurDAO.afficherTous();
    }

    @Override
    public Utilisateur seConnecter(String login, String password) {
        return utilisateurDAO.seConnecter(login, password);
    }
}