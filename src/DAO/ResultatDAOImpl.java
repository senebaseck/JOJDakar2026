
package DAO;

import Entites.Resultat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ResultatDAOImpl implements ResultatDAO {

    @Override
    public void ajouter(Resultat r) {

        String sql = "INSERT INTO resultat (idAthlete, idCompetition, score, rang) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, r.getIdAthlete());
            ps.setInt(2, r.getIdCompetition());
            ps.setDouble(3, r.getScore());
            ps.setInt(4, r.getRang());

            ps.executeUpdate();

            System.out.println("Résultat enregistré avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    @Override
    public void modifier(Resultat r) {

        String sql = "UPDATE resultat SET idAthlete=?, idCompetition=?, score=?, rang=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, r.getIdAthlete());
            ps.setInt(2, r.getIdCompetition());
            ps.setDouble(3, r.getScore());
            ps.setInt(4, r.getRang());
            ps.setInt(5, r.getId());

            ps.executeUpdate();

            System.out.println("Résultat modifié avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    @Override
    public void supprimer(int id) {

        String sql = "DELETE FROM resultat WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Résultat supprimé avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    @Override
    public List<Resultat> afficherTous() {

        String sql = "SELECT * FROM resultat";
        List<Resultat> liste = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Resultat r = new Resultat(
                        rs.getInt("id"),
                        rs.getInt("idAthlete"),
                        rs.getInt("idCompetition"),
                        rs.getDouble("score"),
                        rs.getInt("rang")
                );
                liste.add(r);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }

        return liste;
    }

    @Override
    public List<Resultat> classementParCompetition(int idCompetition) {

        String sql = "SELECT * FROM resultat WHERE idCompetition=? ORDER BY rang ASC";
        List<Resultat> liste = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCompetition);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Resultat r = new Resultat(
                        rs.getInt("id"),
                        rs.getInt("idAthlete"),
                        rs.getInt("idCompetition"),
                        rs.getDouble("score"),
                        rs.getInt("rang")
                );
                liste.add(r);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors du classement : " + e.getMessage());
        }

        return liste;
    }
    @Override
    public List<Object[]> tableauMedailles() {

        String sql = "SELECT p.nomPays, " +
                "SUM(CASE WHEN r.rang = 1 THEN 1 ELSE 0 END) AS or_, " +
                "SUM(CASE WHEN r.rang = 2 THEN 1 ELSE 0 END) AS argent, " +
                "SUM(CASE WHEN r.rang = 3 THEN 1 ELSE 0 END) AS bronze, " +
                "COUNT(*) AS total " +
                "FROM resultat r " +
                "JOIN athlete a ON r.idAthlete = a.id " +
                "JOIN pays p ON a.idPays = p.id " +
                "WHERE r.rang IN (1,2,3) " +
                "GROUP BY p.nomPays " +
                "ORDER BY or_ DESC, argent DESC, bronze DESC";

        List<Object[]> liste = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] ligne = new Object[]{
                        rs.getString("nomPays"),
                        rs.getInt("or_"),
                        rs.getInt("argent"),
                        rs.getInt("bronze"),
                        rs.getInt("total")
                };
                liste.add(ligne);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors du calcul du tableau des médailles : " + e.getMessage());
        }

        return liste;
    }
}
