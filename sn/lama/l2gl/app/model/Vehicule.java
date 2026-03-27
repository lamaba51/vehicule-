package sn.lama.l2gl.app.model;

public class Vehicule {
    private String immatriculation;
    private int km;
    private int annee;
    private boolean enPanne;
    private boolean enRevision;

    public Vehicule(String immatriculation, int km, int annee, boolean enPanne) {
        this.immatriculation = immatriculation;
        this.km = km;
        this.annee = annee;
        this.enPanne = enPanne;
        this.enRevision = false;
    }

    public String getImmatriculation() { return immatriculation; }
    public int getKm() { return km; }
    public int getAnnee() { return annee; }
    public boolean isEnPanne() { return enPanne; }
    public boolean isEnRevision() { return enRevision; }

    public void setKm(int km) { this.km = km; }
    public void setEnRevision(boolean enRevision) { this.enRevision = enRevision; }
}
