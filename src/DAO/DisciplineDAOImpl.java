

package DAO;

import Entites.Discipline;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DisciplineDAOImpl implements DisciplineDAO {

    @Override
    public void ajouter(Discipline d) {

        String sql = "INSERT INTO discipline (nomDiscipline, description) VALUES (?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getNomDiscipline());
            ps.setString(2, d.getDescription());

            ps.executeUpdate();

            System.out.println("Discipline ajoutée avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    @Override
    public void modifier(Discipline d) {

        String sql = "UPDATE discipline SET nomDiscipline=?, description=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getNomDiscipline());
            ps.setString(2, d.getDescription());
            ps.setInt(3, d.getId());

            ps.executeUpdate();

            System.out.println("Discipline modifiée avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    @Override
    public void supprimer(int id) {

        String sql = "DELETE FROM discipline WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Discipline supprimée avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    @Override
    public Discipline rechercher(int id) {

        String sql = "SELECT * FROM discipline WHERE id=?";
        Discipline d = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                d = new Discipline(
                        rs.getInt("id"),
                        rs.getString("nomDiscipline"),
                        rs.getString("description")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }

        return d;
    }

    @Override
    public List<Discipline> afficherTous() {

        String sql = "SELECT * FROM discipline";
        List<Discipline> liste = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Discipline d = new Discipline(
                        rs.getInt("id"),
                        rs.getString("nomDiscipline"),
                        rs.getString("description")
                );
                liste.add(d);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }

        return liste;
    }
}
