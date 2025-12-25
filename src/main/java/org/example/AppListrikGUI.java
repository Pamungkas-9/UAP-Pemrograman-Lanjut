package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AppListrikGUI extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private ArrayList<Pelanggan> daftarPelanggan;
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField txtID, txtNama, txtKwh;
    private JComboBox<String> cbGol;
    private boolean isEditMode = false;
    private int selectedIndex = -1;

    public AppListrikGUI() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}

        setTitle("⚡ PLN Digital - Sistem Manajemen Tagihan");
        setSize(950, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        daftarPelanggan = DataStorage.muatData();
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(buatPanelDashboard(), "Dashboard");
        mainPanel.add(buatPanelInput(), "Input");
        mainPanel.add(buatPanelList(), "List");
        mainPanel.add(buatPanelLaporan(), "Laporan");

        add(mainPanel);
        cardLayout.show(mainPanel, "Dashboard");
    }

    private JPanel buatPanelDashboard() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 30, 30));
        panel.setBorder(BorderFactory.createEmptyBorder(100, 150, 100, 150));
        panel.setBackground(Color.WHITE);

        JButton btnInput = createStyledButton("TAMBAH PELANGGAN", new Color(41, 128, 185));
        JButton btnList = createStyledButton("DAFTAR DATA", new Color(39, 174, 96));
        JButton btnLaporan = createStyledButton("LAPORAN KEUANGAN", new Color(230, 126, 34));
        JButton btnExit = createStyledButton("KELUAR", new Color(192, 57, 43));

        btnInput.addActionListener(e -> { isEditMode = false; resetForm(); cardLayout.show(mainPanel, "Input"); });
        btnList.addActionListener(e -> { refreshTable(); cardLayout.show(mainPanel, "List"); });
        btnLaporan.addActionListener(e -> cardLayout.show(mainPanel, "Laporan"));
        btnExit.addActionListener(e -> System.exit(0));

        panel.add(btnInput); panel.add(btnList);
        panel.add(btnLaporan); panel.add(btnExit);
        return panel;
    }
