package DAO;

import Entites.Resultat;
import java.util.List;

public interface ResultatDAO {

    void ajouter(Resultat r);

    void modifier(Resultat r);

    void supprimer(int id);

    List<Resultat> afficherTous();

    List<Resultat> classementParCompetition(int idCompetition);

    List<Object[]> tableauMedailles();
}