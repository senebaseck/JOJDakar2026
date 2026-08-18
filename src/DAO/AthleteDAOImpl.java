
package DAO;

import Entites.Athlete;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AthleteDAOImpl implements AthleteDAO {

    @Override
    public void ajouter(Athlete a) {

        String sql = "INSERT INTO athlete (nom, prenom, sexe, dateNaissance, idPays, idDiscipline) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getNom());
            ps.setString(2, a.getPrenom());
            ps.setString(3, a.getSexe());
            ps.setString(4, a.getDateNaissance());
            ps.setInt(5, a.getIdPays());
            ps.setInt(6, a.getIdDiscipline());

            ps.executeUpdate();

            System.out.println("Athlète ajouté avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    @Override
    public void modifier(Athlete a) {

        String sql = "UPDATE athlete SET nom=?, prenom=?, sexe=?, dateNaissance=?, idPays=?, idDiscipline=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getNom());
            ps.setString(2, a.getPrenom());
            ps.setString(3, a.getSexe());
            ps.setString(4, a.getDateNaissance());
            ps.setInt(5, a.getIdPays());
            ps.setInt(6, a.getIdDiscipline());
            ps.setInt(7, a.getId());

            ps.executeUpdate();

            System.out.println("Athlète modifié avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    @Override
    public void supprimer(int id) {

        String sql = "DELETE FROM athlete WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Athlète supprimé avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    @Override
    public Athlete rechercher(int id) {

        String sql = "SELECT * FROM athlete WHERE id=?";
        Athlete a = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                a = new Athlete(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getString("dateNaissance"),
                        rs.getInt("idPays"),
                        rs.getInt("idDiscipline")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }

        return a;
    }

    @Override
    public List<Athlete> afficherTous() {

        String sql = "SELECT * FROM athlete";
        List<Athlete> liste = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Athlete a = new Athlete(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getString("dateNaissance"),
                        rs.getInt("idPays"),
                        rs.getInt("idDiscipline")
                );
                liste.add(a);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }

        return liste;
    }
}
