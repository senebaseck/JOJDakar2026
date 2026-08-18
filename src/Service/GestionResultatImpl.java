
package Service;

import DAO.ResultatDAO;
import DAO.ResultatDAOImpl;
import Entites.Resultat;
import java.util.List;

public class GestionResultatImpl implements GestionResultat {

    private ResultatDAO resultatDAO = new ResultatDAOImpl();

    @Override
    public void ajouter(Resultat r) {
        resultatDAO.ajouter(r);
    }

    @Override
    public void modifier(Resultat r) {
        resultatDAO.modifier(r);
    }

    @Override
    public void supprimer(int id) {
        resultatDAO.supprimer(id);
    }

    @Override
    public List<Resultat> afficherTous() {
        return resultatDAO.afficherTous();
    }

    @Override
    public List<Resultat> classementParCompetition(int idCompetition) {
        return resultatDAO.classementParCompetition(idCompetition);
    }
    @Override
    public List<Object[]> tableauMedailles() {
        return resultatDAO.tableauMedailles();
    }
}