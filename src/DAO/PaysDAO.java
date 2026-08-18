
package DAO;

import Entites.Pays;
import java.util.List;

public interface PaysDAO {

    void ajouter(Pays p);

    void modifier(Pays p);

    void supprimer(int id);

    Pays rechercher(int id);

    List<Pays> afficherTous();
}