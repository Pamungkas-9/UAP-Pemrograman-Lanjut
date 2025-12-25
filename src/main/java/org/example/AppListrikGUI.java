package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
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

    private JPanel buatPanelInput() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Form Entri Data"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtID = new JTextField(15);
        txtNama = new JTextField(15);
        cbGol = new JComboBox<>(new String[]{
                "R1 - 450/900 VA (Subsidi)",
                "R2 - 3500-5500 VA (Menengah)",
                "R3 - 6600 VA+ (Mewah)"
        });
        txtKwh = new JTextField(15);

        JButton btnSimpan = new JButton("💾 Simpan Data");
        JButton btnBack = new JButton("⬅ Kembali");

        btnSimpan.addActionListener(e -> {
            try {
                String id = txtID.getText().trim();
                String nama = txtNama.getText().trim();

                if(id.isEmpty() || nama.isEmpty() || txtKwh.getText().isEmpty())
                    throw new Exception("Semua kolom harus diisi!");

                if(!nama.matches("^[a-zA-Z\\s]*$"))
                    throw new Exception("Nama hanya boleh berisi huruf!");

                int kwh = Integer.parseInt(txtKwh.getText());
                if(kwh < 0) throw new Exception("Pemakaian tidak boleh negatif!");

                String selectedGol = ((String)cbGol.getSelectedItem()).substring(0, 2);
                Pelanggan baru = new Pelanggan(id, nama, selectedGol, kwh, LocalDate.now());

                if (isEditMode) {
                    daftarPelanggan.set(selectedIndex, baru);
                } else {
                    for(Pelanggan p : daftarPelanggan) {
                        if(p.getId().equalsIgnoreCase(id)) throw new Exception("ID Pelanggan sudah ada!");
                    }
                    daftarPelanggan.add(baru);
                }

                DataStorage.simpanData(daftarPelanggan);
                JOptionPane.showMessageDialog(this, "Berhasil Disimpan!");
                cardLayout.show(mainPanel, "Dashboard");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Kesalahan: " + ex.getMessage());
            }
        });

        btnBack.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));

        gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("ID Pelanggan:"), gbc);
        gbc.gridx = 1; panel.add(txtID, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Nama Lengkap:"), gbc);
        gbc.gridx = 1; panel.add(txtNama, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Golongan Daya:"), gbc);
        gbc.gridx = 1; panel.add(cbGol, gbc);
        gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("Pemakaian (kWh):"), gbc);
        gbc.gridx = 1; panel.add(txtKwh, gbc);
        gbc.gridx = 0; gbc.gridy = 4; panel.add(btnSimpan, gbc);
        gbc.gridx = 1; panel.add(btnBack, gbc);

        return panel;
    }
