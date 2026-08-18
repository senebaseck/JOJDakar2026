
package Service;

import DAO.CompetitionDAO;
import DAO.CompetitionDAOImpl;
import Entites.Competition;
import java.util.List;

public class GestionCompetitionImpl implements GestionCompetition {

    private CompetitionDAO competitionDAO = new CompetitionDAOImpl();

    @Override
    public void ajouter(Competition c) {
        competitionDAO.ajouter(c);
    }

    @Override
    public void modifier(Competition c) {
        competitionDAO.modifier(c);
    }

    @Override
    public void supprimer(int id) {
        competitionDAO.supprimer(id);
    }

    @Override
    public Competition rechercher(int id) {
        return competitionDAO.rechercher(id);
    }

    @Override
    public List<Competition> afficherTous() {
        return competitionDAO.afficherTous();
    }
}
