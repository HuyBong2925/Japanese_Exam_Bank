package model;

import java.sql.Timestamp;

public class DeThi {
    private int id;
    private String tenDe;
    private Timestamp createdAt;

    public DeThi() {}

    public DeThi(int id, String tenDe, Timestamp createdAt) {
        this.id = id;
        this.tenDe = tenDe;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTenDe() { return tenDe; }
    public void setTenDe(String tenDe) { this.tenDe = tenDe; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
