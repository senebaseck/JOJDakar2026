
package Service;

import Entites.Pays;
import java.util.List;

public interface GestionPays {

    void ajouter(Pays p);

    void modifier(Pays p);

    void supprimer(int id);

    Pays rechercher(int id);

    List<Pays> afficherTous();
}
