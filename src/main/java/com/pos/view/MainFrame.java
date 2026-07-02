package com.pos.view;

import com.pos.service.ProductService;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private ProductService productService = new ProductService();
    private JButton btnTampil = new JButton("Tampilkan Produk");

    public MainFrame() {
        setTitle("Aplikasi POS - Main Menu");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Selamat Datang di Sistem POS"));
        add(btnTampil);

        btnTampil.addActionListener(e -> {
            // Contoh memanggil logika melalui service
            JOptionPane.showMessageDialog(this, "Jumlah produk di database: " + 
                                         productService.getAllProducts().size());
        });
    }
}