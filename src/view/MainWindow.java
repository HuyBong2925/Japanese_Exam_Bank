package view;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    public MainWindow() {
        setTitle("Ngân hàng đề thi Tiếng Nhật");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10));

        JButton btnQuanLyCauHoi = new JButton("Quản lý câu hỏi");
        JButton btnTaoDeThi = new JButton("Tạo đề thi");
        JButton btnXuatDeThi = new JButton("Xuất đề thi ra PDF/DOC");
        JButton btnHuongDan = new JButton("Hướng dẫn sử dụng");
        JButton btnThoat = new JButton("Thoát");

        // Xử lý sự kiện cho từng nút
        btnQuanLyCauHoi.addActionListener(e -> new QuanLyCauHoiView().setVisible(true));
        btnTaoDeThi.addActionListener(e -> new TaoDeThiDialog().setVisible(true));
        btnXuatDeThi.addActionListener(e -> new QuanLyDeThiView().setVisible(true));

        btnHuongDan.addActionListener(e -> JOptionPane.showMessageDialog(this, """
                1. Quản lý câu hỏi: thêm/sửa/xoá câu hỏi, nhập đáp án
                2. Tạo đề thi: chọn số câu hỏi, loại câu hỏi và tên đề thi
                3. Xuất đề thi: xuất ra file PDF hoặc DOC để in
                """));

        btnThoat.addActionListener(e -> System.exit(0));

        // Thêm nút vào giao diện
        add(btnQuanLyCauHoi);
        add(btnTaoDeThi);
        add(btnXuatDeThi);
        add(btnHuongDan);
        add(btnThoat);
    }

    public static void main(String[] args) {
        // Sử dụng giao diện hệ thống (nếu có)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        new MainWindow().setVisible(true);
    }
}
