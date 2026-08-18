

package Service;

import Entites.Competition;
import java.util.List;

public interface GestionCompetition {

    void ajouter(Competition c);

    void modifier(Competition c);

    void supprimer(int id);

    Competition rechercher(int id);

    List<Competition> afficherTous();
}