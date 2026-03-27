package sn.lama.l2gl.app.model;

public class Location {
    private String dateFin;

    public void terminer(String date) {
        this.dateFin = date;
    }

    public String getDateFin() {
        return dateFin;
    }
}
