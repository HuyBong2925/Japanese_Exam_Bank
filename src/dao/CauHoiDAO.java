package dao;

import model.CauHoi;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CauHoiDAO {

    public List<CauHoi> getAll() {
        List<CauHoi> list = new ArrayList<>();
        String sql = "SELECT * FROM cauhoi ORDER BY Id DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                CauHoi ch = new CauHoi();
                ch.setId(rs.getInt("Id"));
                ch.setNoidungQ(rs.getString("NoidungQ"));
                ch.setDapAnA(rs.getString("DapAnA"));
                ch.setDapAnB(rs.getString("DapAnB"));
                ch.setDapAnC(rs.getString("DapAnC"));
                ch.setDapAnD(rs.getString("DapAnD"));
                ch.setDapAnDung(rs.getString("DapAnDung"));
                ch.setLoaiCauHoi(rs.getString("LoaiCauHoi"));
                ch.setAudioPath(rs.getString("Audio_path"));
                ch.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(ch);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(CauHoi ch) {
        String sql = "INSERT INTO cauhoi (NoidungQ, DapAnA, DapAnB, DapAnC, DapAnD, DapAnDung, LoaiCauHoi, Audio_path) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ch.getNoidungQ());
            ps.setString(2, ch.getDapAnA());
            ps.setString(3, ch.getDapAnB());
            ps.setString(4, ch.getDapAnC());
            ps.setString(5, ch.getDapAnD());
            ps.setString(6, ch.getDapAnDung());
            ps.setString(7, ch.getLoaiCauHoi());
            ps.setString(8, ch.getAudioPath());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(CauHoi ch) {
        String sql = "UPDATE cauhoi SET NoidungQ=?, DapAnA=?, DapAnB=?, DapAnC=?, DapAnD=?, " +
                     "DapAnDung=?, LoaiCauHoi=?, Audio_path=? WHERE Id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ch.getNoidungQ());
            ps.setString(2, ch.getDapAnA());
            ps.setString(3, ch.getDapAnB());
            ps.setString(4, ch.getDapAnC());
            ps.setString(5, ch.getDapAnD());
            ps.setString(6, ch.getDapAnDung());
            ps.setString(7, ch.getLoaiCauHoi());
            ps.setString(8, ch.getAudioPath());
            ps.setInt(9, ch.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM cauhoi WHERE Id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public CauHoi getById(int id) {
        String sql = "SELECT * FROM cauhoi WHERE Id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                CauHoi ch = new CauHoi();
                ch.setId(rs.getInt("Id"));
                ch.setNoidungQ(rs.getString("NoidungQ"));
                ch.setDapAnA(rs.getString("DapAnA"));
                ch.setDapAnB(rs.getString("DapAnB"));
                ch.setDapAnC(rs.getString("DapAnC"));
                ch.setDapAnD(rs.getString("DapAnD"));
                ch.setDapAnDung(rs.getString("DapAnDung"));
                ch.setLoaiCauHoi(rs.getString("LoaiCauHoi"));
                ch.setAudioPath(rs.getString("Audio_path"));
                ch.setCreatedAt(rs.getTimestamp("created_at"));
                return ch;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    // Trong CauHoiDAO
    public List<CauHoi> getByDeThiId(int deThiId) {
        List<CauHoi> list = new ArrayList<>();
        String sql = "SELECT c.* FROM cauhoi c JOIN dethi_cauhoi dc ON c.Id = dc.Id_Cauhoi WHERE dc.Id_Dethi = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, deThiId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CauHoi ch = new CauHoi();
                ch.setId(rs.getInt("Id"));
                ch.setNoidungQ(rs.getString("NoidungQ"));
                ch.setDapAnA(rs.getString("DapAnA"));
                ch.setDapAnB(rs.getString("DapAnB"));
                ch.setDapAnC(rs.getString("DapAnC"));
                ch.setDapAnD(rs.getString("DapAnD"));
                ch.setDapAnDung(rs.getString("DapAnDung"));
                ch.setLoaiCauHoi(rs.getString("LoaiCauHoi"));
                ch.setAudioPath(rs.getString("Audio_path"));
                list.add(ch);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
