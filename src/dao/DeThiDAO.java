package dao;

import util.DBUtil;

import java.sql.*;
import model.DeThi;
import model.CauHoi;
import java.util.ArrayList;
import java.util.List;


public class DeThiDAO {

    // Thêm đề thi mới → trả về ID mới tạo
    public int insert(String tenDe) {
        String sql = "INSERT INTO dethi (Tende) VALUES (?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, tenDe);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // trả về ID đề thi vừa tạo
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Gán 1 câu hỏi vào đề thi trong bảng trung gian
    public boolean insertCauHoi(int idDeThi, int idCauHoi) {
        String sql = "INSERT INTO dethi_cauhoi (Id_Dethi, Id_Cauhoi) VALUES (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idDeThi);
            ps.setInt(2, idCauHoi);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
 // Trong DeThiDAO
    public List<DeThi> getAll() {
        List<DeThi> list = new ArrayList<>();
        String sql = "SELECT * FROM dethi ORDER BY Id DESC";
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                DeThi d = new DeThi();
                d.setId(rs.getInt("Id"));
                d.setTenDe(rs.getString("Tende"));
                d.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public List<CauHoi> getCauHoiTheoDeThi(int idDeThi) {
        List<CauHoi> ds = new ArrayList<>();
        String sql = "SELECT c.* FROM dethi_cauhoi dc " +
                     "JOIN cauhoi c ON dc.Id_Cauhoi = c.Id " +
                     "WHERE dc.Id_Dethi = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idDeThi);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CauHoi c = new CauHoi();
                c.setId(rs.getInt("Id"));
                c.setNoidungQ(rs.getString("NoidungQ"));
                c.setDapAnA(rs.getString("DapAnA"));
                c.setDapAnB(rs.getString("DapAnB"));
                c.setDapAnC(rs.getString("DapAnC"));
                c.setDapAnD(rs.getString("DapAnD"));
                c.setDapAnDung(rs.getString("DapAnDung"));
                c.setLoaiCauHoi(rs.getString("LoaiCauHoi"));
                c.setAudioPath(rs.getString("Audio_path"));
                ds.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }


   

}
