
package Service;

import DAO.DisciplineDAO;
import DAO.DisciplineDAOImpl;
import Entites.Discipline;
import java.util.List;

public class GestionDisciplineImpl implements GestionDiscipline {

    private DisciplineDAO disciplineDAO = new DisciplineDAOImpl();

    @Override
    public void ajouter(Discipline d) {
        disciplineDAO.ajouter(d);
    }

    @Override
    public void modifier(Discipline d) {
        disciplineDAO.modifier(d);
    }

    @Override
    public void supprimer(int id) {
        disciplineDAO.supprimer(id);
    }

    @Override
    public Discipline rechercher(int id) {
        return disciplineDAO.rechercher(id);
    }

    @Override
    public List<Discipline> afficherTous() {
        return disciplineDAO.afficherTous();
    }
}
