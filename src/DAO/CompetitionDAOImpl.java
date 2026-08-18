
package DAO;

import Entites.Competition;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompetitionDAOImpl implements CompetitionDAO {

    @Override
    public void ajouter(Competition c) {

        String sql = "INSERT INTO competition (nomCompetition, dateCompetition, lieu, idDiscipline) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNomCompetition());
            ps.setString(2, c.getDateCompetition());
            ps.setString(3, c.getLieu());
            ps.setInt(4, c.getIdDiscipline());

            ps.executeUpdate();

            System.out.println("Compétition ajoutée avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    @Override
    public void modifier(Competition c) {

        String sql = "UPDATE competition SET nomCompetition=?, dateCompetition=?, lieu=?, idDiscipline=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNomCompetition());
            ps.setString(2, c.getDateCompetition());
            ps.setString(3, c.getLieu());
            ps.setInt(4, c.getIdDiscipline());
            ps.setInt(5, c.getId());

            ps.executeUpdate();

            System.out.println("Compétition modifiée avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    @Override
    public void supprimer(int id) {

        String sql = "DELETE FROM competition WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Compétition supprimée avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    @Override
    public Competition rechercher(int id) {

        String sql = "SELECT * FROM competition WHERE id=?";
        Competition c = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                c = new Competition(
                        rs.getInt("id"),
                        rs.getString("nomCompetition"),
                        rs.getString("dateCompetition"),
                        rs.getString("lieu"),
                        rs.getInt("idDiscipline")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }

        return c;
    }

    @Override
    public List<Competition> afficherTous() {

        String sql = "SELECT * FROM competition";
        List<Competition> liste = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Competition c = new Competition(
                        rs.getInt("id"),
                        rs.getString("nomCompetition"),
                        rs.getString("dateCompetition"),
                        rs.getString("lieu"),
                        rs.getInt("idDiscipline")
                );
                liste.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }

        return liste;
    }
}