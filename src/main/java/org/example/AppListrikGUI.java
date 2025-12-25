package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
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

    private JPanel buatPanelList() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel pnlSearch = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtSearch = new JTextField(20);
        pnlSearch.add(new JLabel("🔍 Cari Nama:"));
        pnlSearch.add(txtSearch);

        String[] kolom = {"ID", "Nama", "Gol", "kWh", "Tagihan", "Tanggal"};
        tableModel = new DefaultTableModel(kolom, 0);
        table = new JTable(tableModel);

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
                table.setRowSorter(sorter);
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + txtSearch.getText()));
            }
        });

        JButton btnEdit = new JButton("📝 Edit");
        JButton btnHapus = new JButton("🗑️ Hapus");
        JButton btnBack = new JButton("⬅ Dashboard");

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                selectedIndex = table.convertRowIndexToModel(row);
                Pelanggan p = daftarPelanggan.get(selectedIndex);
                txtID.setText(p.getId());
                txtNama.setText(p.getNama());
                for(int i=0; i<cbGol.getItemCount(); i++) {
                    if(cbGol.getItemAt(i).startsWith(p.getGolongan())) cbGol.setSelectedIndex(i);
                }
                txtKwh.setText(String.valueOf(p.getPemakaian()));
                isEditMode = true;
                cardLayout.show(mainPanel, "Input");
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                if(JOptionPane.showConfirmDialog(this, "Hapus data?") == 0) {
                    daftarPelanggan.remove(table.convertRowIndexToModel(row));
                    DataStorage.simpanData(daftarPelanggan);
                    refreshTable();
                }
            }
        });

        btnBack.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));

        panel.add(pnlSearch, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel pnlBot = new JPanel();
        pnlBot.add(btnEdit); pnlBot.add(btnHapus); pnlBot.add(btnBack);
        panel.add(pnlBot, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel buatPanelLaporan() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextArea areaLaporan = new JTextArea();
        areaLaporan.setFont(new Font("Monospaced", Font.PLAIN, 14));
        areaLaporan.setEditable(false);

        JButton btnGenerate = new JButton("🔄 Update Ringkasan");
        btnGenerate.addActionListener(e -> {
            double totalUang = 0;
            double totalKwh = 0;
            StringBuilder sb = new StringBuilder();

            sb.append("=========================================\n");
            sb.append("      RINGKASAN TRANSAKSI LISTRIK       \n");
            sb.append("=========================================\n\n");

            for (Pelanggan p : daftarPelanggan) {
                sb.append("Tanggal: ").append(p.getTanggal()).append("\n");
                sb.append("Nama   : ").append(p.getNama()).append("\n");
                sb.append("Biaya  : Rp ").append(p.getTotalTagihan()).append("\n");
                sb.append("-----------------------------------------\n");

                totalUang += p.getTotalTagihan();
                totalKwh += p.getPemakaian();
            }

            sb.append("\n=========================================\n");
            sb.append("TOTAL PELANGGAN  : ").append(daftarPelanggan.size()).append("\n");
            sb.append("TOTAL KWH TERJUAL: ").append(totalKwh).append(" kWh\n");
            sb.append("TOTAL PENDAPATAN : Rp ").append(String.format("%,.2f", totalUang)).append("\n");
            sb.append("=========================================\n");

            areaLaporan.setText(sb.toString());
        });

        JButton btnBack = new JButton("⬅ Kembali");
        btnBack.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));

        panel.add(new JScrollPane(areaLaporan), BorderLayout.CENTER);
        JPanel pnlBot = new JPanel();
        pnlBot.add(btnGenerate); pnlBot.add(btnBack);
        panel.add(pnlBot, BorderLayout.SOUTH);

        return panel;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Pelanggan p : daftarPelanggan) {
            tableModel.addRow(new Object[]{p.getId(), p.getNama(), p.getGolongan(), p.getPemakaian(), p.getTotalTagihan(), p.getTanggal()});
        }
    }

    private void resetForm() {
        txtID.setText(""); txtNama.setText(""); txtKwh.setText("");
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppListrikGUI().setVisible(true));
    }
}
