
package Service;

import DAO.PaysDAO;
import DAO.PaysDAOImpl;
import Entites.Pays;
import java.util.List;

public class GestionPaysImpl implements GestionPays {

    private PaysDAO paysDAO = new PaysDAOImpl();

    @Override
    public void ajouter(Pays p) {
        paysDAO.ajouter(p);
    }

    @Override
    public void modifier(Pays p) {
        paysDAO.modifier(p);
    }

    @Override
    public void supprimer(int id) {
        paysDAO.supprimer(id);
    }

    @Override
    public Pays rechercher(int id) {
        return paysDAO.rechercher(id);
    }

    @Override
    public List<Pays> afficherTous() {
        return paysDAO.afficherTous();
    }
}