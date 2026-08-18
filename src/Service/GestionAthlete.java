
package Service;

import Entites.Athlete;
import java.util.List;

public interface GestionAthlete {

    void ajouter(Athlete a);

    void modifier(Athlete a);

    void supprimer(int id);

    Athlete rechercher(int id);

    List<Athlete> afficherTous();
}
