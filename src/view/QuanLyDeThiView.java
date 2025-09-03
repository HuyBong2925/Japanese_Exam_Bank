package view;

import dao.CauHoiDAO;
import dao.DeThiDAO;
import model.CauHoi;
import model.DeThi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import util.ExportHelper;

public class QuanLyDeThiView extends JFrame {
    private JTable tableDe, tableCauHoi;
    private DefaultTableModel modelDe, modelCauHoi;
    private DeThiDAO deThiDAO = new DeThiDAO();
    private CauHoiDAO cauHoiDAO = new CauHoiDAO();

    public QuanLyDeThiView() {
        setTitle("Quản lý đề thi");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Bảng danh sách đề thi
        modelDe = new DefaultTableModel(new String[]{"ID", "Tên đề thi", "Ngày tạo"}, 0);
        tableDe = new JTable(modelDe);
        JScrollPane scrollDe = new JScrollPane(tableDe);

        // Bảng danh sách câu hỏi
        modelCauHoi = new DefaultTableModel(new String[]{"Câu hỏi", "A", "B", "C", "D", "Đáp án đúng"}, 0);
        tableCauHoi = new JTable(modelCauHoi);
        JScrollPane scrollCauHoi = new JScrollPane(tableCauHoi);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollDe, scrollCauHoi);
        splitPane.setDividerLocation(200);

        // Nút xuất file
        JPanel panelBtn = new JPanel();
        JButton btnPDF = new JButton("Xuất PDF");
        JButton btnDOC = new JButton("Xuất DOC");
        panelBtn.add(btnPDF);
        panelBtn.add(btnDOC);

        // Sự kiện chọn đề thi
        tableDe.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadCauHoiTheoDe();
            }
        });

        // Sự kiện xuất file
        btnPDF.addActionListener(e -> xuatFile("pdf"));
        btnDOC.addActionListener(e -> xuatFile("doc")); // Sẵn sàng nếu bạn dùng Apache POI sau

        add(splitPane, BorderLayout.CENTER);
        add(panelBtn, BorderLayout.SOUTH);
        loadDeThi();
    }

    private void loadDeThi() {
        modelDe.setRowCount(0);
        List<DeThi> ds = deThiDAO.getAll();
        for (DeThi d : ds) {
            modelDe.addRow(new Object[]{d.getId(), d.getTenDe(), d.getCreatedAt()});
        }
    }

    private void loadCauHoiTheoDe() {
        modelCauHoi.setRowCount(0);
        int row = tableDe.getSelectedRow();
        if (row == -1) return;

        int deThiId = (int) modelDe.getValueAt(row, 0);
        List<CauHoi> ds = cauHoiDAO.getByDeThiId(deThiId);

        for (CauHoi ch : ds) {
            modelCauHoi.addRow(new Object[]{
                    ch.getNoidungQ(), ch.getDapAnA(), ch.getDapAnB(),
                    ch.getDapAnC(), ch.getDapAnD(), ch.getDapAnDung()
            });
        }
    }

    private void xuatFile(String loai) {
        int row = tableDe.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn một đề thi để xuất");
            return;
        }

        int deThiId = (int) modelDe.getValueAt(row, 0);
        String tenDe = modelDe.getValueAt(row, 1).toString();

        List<CauHoi> ds = cauHoiDAO.getByDeThiId(deThiId);
        if (ds == null || ds.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có câu hỏi trong đề thi này.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Chọn nơi lưu file");
        chooser.setSelectedFile(new java.io.File(tenDe.replaceAll("\\s+", "_") + "." + loai));

        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = chooser.getSelectedFile().getAbsolutePath();

            if ("pdf".equalsIgnoreCase(loai)) {
                if (!filePath.endsWith(".pdf")) filePath += ".pdf";
                ExportHelper.exportToPDF(filePath, ds);
                ExportHelper.exportAnswerSheet(filePath.replace(".pdf", "_dap_an.pdf"), ds);
            } else if ("doc".equalsIgnoreCase(loai)) {
                JOptionPane.showMessageDialog(this, "Chức năng xuất DOC chưa được triển khai.");
                // Nếu muốn xuất DOC, bạn cần dùng Apache POI và viết thêm exportDoc(filePath, ds)
            }

            JOptionPane.showMessageDialog(this, "Đã xuất đề và đáp án thành công!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuanLyDeThiView().setVisible(true));
    }
}
