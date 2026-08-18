package DAO;

import Entites.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAOImpl implements UtilisateurDAO {

    @Override
    public void ajouter(Utilisateur u) {

        String sql = "INSERT INTO utilisateur (nomComplet, login, password, role) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getNomComplet());
            ps.setString(2, u.getLogin());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getRole());

            ps.executeUpdate();

            System.out.println("Utilisateur ajouté avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    @Override
    public void modifier(Utilisateur u) {

        String sql = "UPDATE utilisateur SET nomComplet=?, login=?, password=?, role=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getNomComplet());
            ps.setString(2, u.getLogin());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getRole());
            ps.setInt(5, u.getId());

            ps.executeUpdate();

            System.out.println("Utilisateur modifié avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    @Override
    public void supprimer(int id) {

        String sql = "DELETE FROM utilisateur WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Utilisateur supprimé avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    @Override
    public Utilisateur rechercher(int id) {

        String sql = "SELECT * FROM utilisateur WHERE id=?";
        Utilisateur u = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                u = new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("nomComplet"),
                        rs.getString("login"),
                        rs.getString("password"),
                        rs.getString("role")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }

        return u;
    }

    @Override
    public List<Utilisateur> afficherTous() {

        String sql = "SELECT * FROM utilisateur";
        List<Utilisateur> liste = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Utilisateur u = new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("nomComplet"),
                        rs.getString("login"),
                        rs.getString("password"),
                        rs.getString("role")
                );
                liste.add(u);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }

        return liste;
    }

    @Override
    public Utilisateur seConnecter(String login, String password) {

        String sql = "SELECT * FROM utilisateur WHERE login=? AND password=?";
        Utilisateur u = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, login);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                u = new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("nomComplet"),
                        rs.getString("login"),
                        rs.getString("password"),
                        rs.getString("role")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la connexion : " + e.getMessage());
        }

        return u;
    }
}
