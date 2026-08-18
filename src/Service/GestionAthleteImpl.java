
package Service;

import DAO.AthleteDAO;
import DAO.AthleteDAOImpl;
import Entites.Athlete;
import java.util.List;

public class GestionAthleteImpl implements GestionAthlete {

    private AthleteDAO athleteDAO = new AthleteDAOImpl();

    @Override
    public void ajouter(Athlete a) {
        athleteDAO.ajouter(a);
    }

    @Override
    public void modifier(Athlete a) {
        athleteDAO.modifier(a);
    }

    @Override
    public void supprimer(int id) {
        athleteDAO.supprimer(id);
    }

    @Override
    public Athlete rechercher(int id) {
        return athleteDAO.rechercher(id);
    }

    @Override
    public List<Athlete> afficherTous() {
        return athleteDAO.afficherTous();
    }
}
