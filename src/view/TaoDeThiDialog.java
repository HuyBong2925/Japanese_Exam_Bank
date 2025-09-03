
package view;

import dao.CauHoiDAO;
import dao.DeThiDAO;
import model.CauHoi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaoDeThiDialog extends JDialog {
    private JTextField txtTenDe;
    private JTable table;
    private DefaultTableModel model;
    private CauHoiDAO cauHoiDAO = new CauHoiDAO();
    private DeThiDAO deThiDAO = new DeThiDAO();

    public TaoDeThiDialog() {
        setTitle("Tạo đề thi mới");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setModal(true);
        setLayout(new BorderLayout());

        // Panel nhập tên đề + số lượng + chọn ngẫu nhiên
        JPanel panelTop = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelTop.add(new JLabel("Tên đề thi:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtTenDe = new JTextField();
        panelTop.add(txtTenDe, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 1;
        panelTop.add(new JLabel("Số câu hỏi ngẫu nhiên:"), gbc);

        gbc.gridx = 1;
        JTextField txtSoLuong = new JTextField(5);
        panelTop.add(txtSoLuong, gbc);

        gbc.gridx = 2;
        JButton btnChonNgauNhien = new JButton("Chọn ngẫu nhiên");
        panelTop.add(btnChonNgauNhien, gbc);

        btnChonNgauNhien.addActionListener(e -> {
            try {
                int soLuong = Integer.parseInt(txtSoLuong.getText());
                if (soLuong <= 0) {
                    JOptionPane.showMessageDialog(this, "Vui lòng nhập số > 0");
                    return;
                }
                chonCauHoiNgauNhien(soLuong);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số lượng phải là số nguyên");
            }
        });

        add(panelTop, BorderLayout.NORTH);

        // Bảng chọn câu hỏi
        model = new DefaultTableModel(new Object[]{"Chọn", "ID", "Câu hỏi", "Đúng"}, 0) {
            public Class<?> getColumnClass(int column) {
                return column == 0 ? Boolean.class : super.getColumnClass(column);
            }

            public boolean isCellEditable(int row, int column) {
                return column == 0;
            }
        };

        table = new JTable(model);
        loadCauHoiData();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Nút tạo đề
        JButton btnTao = new JButton("Tạo đề");
        btnTao.addActionListener(e -> taoDeThi());
        add(btnTao, BorderLayout.SOUTH);
    }

    private void loadCauHoiData() {
        model.setRowCount(0);
        List<CauHoi> list = cauHoiDAO.getAll();
        for (CauHoi ch : list) {
            model.addRow(new Object[]{false, ch.getId(), ch.getNoidungQ(), ch.getDapAnDung()});
        }
    }

    private void taoDeThi() {
        String tenDe = txtTenDe.getText().trim();
        if (tenDe.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên đề thi không được để trống");
            return;
        }

        int deThiId = deThiDAO.insert(tenDe);
        if (deThiId == -1) {
            JOptionPane.showMessageDialog(this, "Tạo đề thất bại");
            return;
        }

        int count = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            boolean selected = (boolean) model.getValueAt(i, 0);
            if (selected) {
                int cauHoiId = (int) model.getValueAt(i, 1);
                deThiDAO.insertCauHoi(deThiId, cauHoiId);
                count++;
            }
        }

        JOptionPane.showMessageDialog(this, "Tạo đề thành công với " + count + " câu hỏi.");
        dispose();
    }

    private void chonCauHoiNgauNhien(int soLuong) {
        int tong = model.getRowCount();
        if (soLuong > tong) {
            JOptionPane.showMessageDialog(this, "Số lượng vượt quá số câu hỏi có sẵn (" + tong + ")");
            return;
        }

        for (int i = 0; i < tong; i++) {
            model.setValueAt(false, i, 0);
        }

        List<Integer> indexList = new ArrayList<>();
        for (int i = 0; i < tong; i++) indexList.add(i);
        Collections.shuffle(indexList);

        for (int i = 0; i < soLuong; i++) {
            int row = indexList.get(i);
            model.setValueAt(true, row, 0);
        }
    }
}

