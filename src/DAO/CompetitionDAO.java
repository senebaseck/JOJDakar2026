
package DAO;

import Entites.Competition;
import java.util.List;

public interface CompetitionDAO {

    void ajouter(Competition c);

    void modifier(Competition c);

    void supprimer(int id);

    Competition rechercher(int id);

    List<Competition> afficherTous();
}
