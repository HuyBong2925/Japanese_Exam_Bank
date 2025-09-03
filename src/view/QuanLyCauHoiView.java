
package view;

import dao.CauHoiDAO;
import model.CauHoi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.List;

public class QuanLyCauHoiView extends JFrame {
    private JTextArea txtNoiDung;
    private JTextField txtA, txtB, txtC, txtD, txtAudio;
    private JComboBox<String> cboDapAnDung, cboLoai;
    private JTable table;
    private DefaultTableModel model;
    private CauHoiDAO dao = new CauHoiDAO();

    public QuanLyCauHoiView() {
        setTitle("Quản lý câu hỏi");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        loadData();
    }

    private void initComponents() {
        JPanel panelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // === Hàng 0: Nội dung câu hỏi ===
        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(new JLabel("Nội dung câu hỏi:"), gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        gbc.gridwidth = 3;
        txtNoiDung = new JTextArea(3, 20);
        panelForm.add(new JScrollPane(txtNoiDung), gbc);
        gbc.gridwidth = 1;

        // === Hàng 1: A + B ===
        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(new JLabel("Đáp án A:"), gbc);
        gbc.gridx = 1;
        txtA = new JTextField();
        panelForm.add(txtA, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Đáp án B:"), gbc);
        gbc.gridx = 3;
        txtB = new JTextField();
        panelForm.add(txtB, gbc);

        // === Hàng 2: C + D ===
        gbc.gridx = 0; gbc.gridy = 2;
        panelForm.add(new JLabel("Đáp án C:"), gbc);
        gbc.gridx = 1;
        txtC = new JTextField();
        panelForm.add(txtC, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Đáp án D:"), gbc);
        gbc.gridx = 3;
        txtD = new JTextField();
        panelForm.add(txtD, gbc);

        // === Hàng 3: Đáp án đúng + Loại câu hỏi ===
        gbc.gridx = 0; gbc.gridy = 3;
        panelForm.add(new JLabel("Đáp án đúng:"), gbc);
        gbc.gridx = 1;
        cboDapAnDung = new JComboBox<>(new String[]{"A", "B", "C", "D"});
        panelForm.add(cboDapAnDung, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Loại câu hỏi:"), gbc);
        gbc.gridx = 3;
        cboLoai = new JComboBox<>(new String[]{"Từ vựng", "Ngữ pháp", "Nghe"});
        panelForm.add(cboLoai, gbc);

        // === Hàng 4: Chọn âm thanh ===
        gbc.gridx = 0; gbc.gridy = 4;
        panelForm.add(new JLabel("Âm thanh:"), gbc);
        gbc.gridx = 1;
        txtAudio = new JTextField();
        txtAudio.setEditable(false);
        panelForm.add(txtAudio, gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        JButton btnAudio = new JButton("Chọn âm thanh");
        btnAudio.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                txtAudio.setText(fc.getSelectedFile().getAbsolutePath());
            }
        });
        panelForm.add(btnAudio, gbc);
        gbc.gridwidth = 1;

        // === Bảng câu hỏi ===
        model = new DefaultTableModel(new String[]{"ID", "Câu hỏi", "A", "B", "C", "D", "Đúng", "Loại", "Âm thanh"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // === Nút chức năng ===
        JPanel panelBtn = new JPanel();
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xoá");
        JButton btnClear = new JButton("Làm mới");
        panelBtn.add(btnThem);
        panelBtn.add(btnSua);
        panelBtn.add(btnXoa);
        panelBtn.add(btnClear);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) return;
                txtNoiDung.setText(model.getValueAt(row, 1).toString());
                txtA.setText(model.getValueAt(row, 2).toString());
                txtB.setText(model.getValueAt(row, 3).toString());
                txtC.setText(model.getValueAt(row, 4).toString());
                txtD.setText(model.getValueAt(row, 5).toString());
                cboDapAnDung.setSelectedItem(model.getValueAt(row, 6));
                cboLoai.setSelectedItem(model.getValueAt(row, 7));
                txtAudio.setText(model.getValueAt(row, 8).toString());
            }
        });

        btnThem.addActionListener(e -> {
            CauHoi ch = getFormData();
            if (dao.insert(ch)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công!");
                loadData();
                clearForm();
            }
        });

        btnSua.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;
            int id = (int) model.getValueAt(row, 0);
            CauHoi ch = getFormData();
            ch.setId(id);
            if (dao.update(ch)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadData();
                clearForm();
            }
        });

        btnXoa.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;
            int id = (int) model.getValueAt(row, 0);
            if (dao.delete(id)) {
                JOptionPane.showMessageDialog(this, "Xoá thành công!");
                loadData();
                clearForm();
            }
        });

        btnClear.addActionListener(e -> clearForm());

        // === Add to frame ===
        setLayout(new BorderLayout());
        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBtn, BorderLayout.SOUTH);
    }

    private void loadData() {
        model.setRowCount(0);
        List<CauHoi> list = dao.getAll();
        for (CauHoi ch : list) {
            model.addRow(new Object[]{
                ch.getId(), ch.getNoidungQ(), ch.getDapAnA(), ch.getDapAnB(),
                ch.getDapAnC(), ch.getDapAnD(), ch.getDapAnDung(),
                ch.getLoaiCauHoi(), ch.getAudioPath()
            });
        }
    }

    private CauHoi getFormData() {
        return new CauHoi(0,
                txtNoiDung.getText(),
                txtA.getText(),
                txtB.getText(),
                txtC.getText(),
                txtD.getText(),
                (String) cboDapAnDung.getSelectedItem(),
                (String) cboLoai.getSelectedItem(),
                txtAudio.getText(),
                null
        );
    }

    private void clearForm() {
        txtNoiDung.setText("");
        txtA.setText("");
        txtB.setText("");
        txtC.setText("");
        txtD.setText("");
        txtAudio.setText("");
        cboDapAnDung.setSelectedIndex(0);
        cboLoai.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuanLyCauHoiView().setVisible(true));
    }
}
