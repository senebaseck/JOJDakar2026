package Entites;

public class Resultat {

    private int id;
    private int idAthlete;
    private int idCompetition;
    private double score;
    private int rang;

    public Resultat() {
    }

    public Resultat(int id, int idAthlete, int idCompetition, double score, int rang) {
        this.id = id;
        this.idAthlete = idAthlete;
        this.idCompetition = idCompetition;
        this.score = score;
        this.rang = rang;
    }

    public Resultat(int idAthlete, int idCompetition, double score, int rang) {
        this.idAthlete = idAthlete;
        this.idCompetition = idCompetition;
        this.score = score;
        this.rang = rang;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdAthlete() {
        return idAthlete;
    }

    public void setIdAthlete(int idAthlete) {
        this.idAthlete = idAthlete;
    }

    public int getIdCompetition() {
        return idCompetition;
    }

    public void setIdCompetition(int idCompetition) {
        this.idCompetition = idCompetition;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getRang() {
        return rang;
    }

    public void setRang(int rang) {
        this.rang = rang;
    }

    @Override
    public String toString() {
        return "Resultat{" +
                "id=" + id +
                ", idAthlete=" + idAthlete +
                ", idCompetition=" + idCompetition +
                ", score=" + score +
                ", rang=" + rang +
                '}';
    }
}
