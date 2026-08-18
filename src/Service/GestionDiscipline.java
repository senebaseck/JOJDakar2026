
package Service;

import Entites.Discipline;
import java.util.List;

public interface GestionDiscipline {

    void ajouter(Discipline d);

    void modifier(Discipline d);

    void supprimer(int id);

    Discipline rechercher(int id);

    List<Discipline> afficherTous();
}
