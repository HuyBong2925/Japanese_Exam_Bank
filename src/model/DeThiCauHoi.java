package model;

public class DeThiCauHoi {
    private int idDethi;
    private int idCauhoi;

    public DeThiCauHoi() {}

    public DeThiCauHoi(int idDethi, int idCauhoi) {
        this.idDethi = idDethi;
        this.idCauhoi = idCauhoi;
    }

    public int getIdDethi() { return idDethi; }
    public void setIdDethi(int idDethi) { this.idDethi = idDethi; }

    public int getIdCauhoi() { return idCauhoi; }
    public void setIdCauhoi(int idCauhoi) { this.idCauhoi = idCauhoi; }
}
