package model;

import java.sql.Timestamp;

public class CauHoi {
    private int id;
    private String noidungQ;
    private String dapAnA;
    private String dapAnB;
    private String dapAnC;
    private String dapAnD;
    private String dapAnDung;
    private String loaiCauHoi;
    private String audioPath;
    private Timestamp createdAt;

    // Constructors
    public CauHoi() {}

    public CauHoi(int id, String noidungQ, String dapAnA, String dapAnB, String dapAnC, String dapAnD,
                  String dapAnDung, String loaiCauHoi, String audioPath, Timestamp createdAt) {
        this.id = id;
        this.noidungQ = noidungQ;
        this.dapAnA = dapAnA;
        this.dapAnB = dapAnB;
        this.dapAnC = dapAnC;
        this.dapAnD = dapAnD;
        this.dapAnDung = dapAnDung;
        this.loaiCauHoi = loaiCauHoi;
        this.audioPath = audioPath;
        this.createdAt = createdAt;
    }

    // Getters and setters (bạn có thể generate trong Eclipse)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNoidungQ() { return noidungQ; }
    public void setNoidungQ(String noidungQ) { this.noidungQ = noidungQ; }

    public String getDapAnA() { return dapAnA; }
    public void setDapAnA(String dapAnA) { this.dapAnA = dapAnA; }

    public String getDapAnB() { return dapAnB; }
    public void setDapAnB(String dapAnB) { this.dapAnB = dapAnB; }

    public String getDapAnC() { return dapAnC; }
    public void setDapAnC(String dapAnC) { this.dapAnC = dapAnC; }

    public String getDapAnD() { return dapAnD; }
    public void setDapAnD(String dapAnD) { this.dapAnD = dapAnD; }

    public String getDapAnDung() { return dapAnDung; }
    public void setDapAnDung(String dapAnDung) { this.dapAnDung = dapAnDung; }

    public String getLoaiCauHoi() { return loaiCauHoi; }
    public void setLoaiCauHoi(String loaiCauHoi) { this.loaiCauHoi = loaiCauHoi; }

    public String getAudioPath() { return audioPath; }
    public void setAudioPath(String audioPath) { this.audioPath = audioPath; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
