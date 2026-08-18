
package DAO;

import Entites.Pays;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaysDAOImpl implements PaysDAO {

    @Override
    public void ajouter(Pays p) {

        String sql = "INSERT INTO pays (nomPays, continent) VALUES (?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNomPays());
            ps.setString(2, p.getContinent());

            ps.executeUpdate();

            System.out.println("Pays ajouté avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    @Override
    public void modifier(Pays p) {

        String sql = "UPDATE pays SET nomPays=?, continent=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNomPays());
            ps.setString(2, p.getContinent());
            ps.setInt(3, p.getId());

            ps.executeUpdate();

            System.out.println("Pays modifié avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    @Override
    public void supprimer(int id) {

        String sql = "DELETE FROM pays WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Pays supprimé avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    @Override
    public Pays rechercher(int id) {

        String sql = "SELECT * FROM pays WHERE id=?";
        Pays p = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Pays(
                        rs.getInt("id"),
                        rs.getString("nomPays"),
                        rs.getString("continent")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }

        return p;
    }

    @Override
    public List<Pays> afficherTous() {

        String sql = "SELECT * FROM pays";
        List<Pays> liste = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Pays p = new Pays(
                        rs.getInt("id"),
                        rs.getString("nomPays"),
                        rs.getString("continent")
                );
                liste.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }

        return liste;
    }
}
