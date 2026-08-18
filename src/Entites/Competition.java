package Entites;

public class Competition {

    private int id;
    private String nomCompetition;
    private String dateCompetition;
    private String lieu;
    private int idDiscipline;

    public Competition() {
    }

    public Competition(int id, String nomCompetition, String dateCompetition, String lieu, int idDiscipline) {
        this.id = id;
        this.nomCompetition = nomCompetition;
        this.dateCompetition = dateCompetition;
        this.lieu = lieu;
        this.idDiscipline = idDiscipline;
    }

    public Competition(String nomCompetition, String dateCompetition, String lieu, int idDiscipline) {
        this.nomCompetition = nomCompetition;
        this.dateCompetition = dateCompetition;
        this.lieu = lieu;
        this.idDiscipline = idDiscipline;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomCompetition() {
        return nomCompetition;
    }

    public void setNomCompetition(String nomCompetition) {
        this.nomCompetition = nomCompetition;
    }

    public String getDateCompetition() {
        return dateCompetition;
    }

    public void setDateCompetition(String dateCompetition) {
        this.dateCompetition = dateCompetition;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public int getIdDiscipline() {
        return idDiscipline;
    }

    public void setIdDiscipline(int idDiscipline) {
        this.idDiscipline = idDiscipline;
    }

    @Override
    public String toString() {
        return "Competition{" +
                "id=" + id +
                ", nomCompetition='" + nomCompetition + '\'' +
                ", dateCompetition='" + dateCompetition + '\'' +
                ", lieu='" + lieu + '\'' +
                ", idDiscipline=" + idDiscipline +
                '}';
    }
}
