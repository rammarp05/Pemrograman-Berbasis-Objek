package com.mycompany.pbo_p14;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormLaundry_Akhir extends JFrame {

    JLabel lblId = new JLabel("ID Transaksi");
    JLabel lblNama = new JLabel("Nama Pelanggan");
    JLabel lblHP = new JLabel("No HP");
    JLabel lblJenis = new JLabel("Jenis Laundry");
    JLabel lblBerat = new JLabel("Berat (Kg)");
    JLabel lblHarga = new JLabel("Harga / Kg");
    JLabel lblTotal = new JLabel("Total");

    JTextField txtId = new JTextField();
    JTextField txtNama = new JTextField();
    JTextField txtHP = new JTextField();
    JTextField txtJenis = new JTextField();
    JTextField txtBerat = new JTextField();
    JTextField txtHarga = new JTextField();
    JTextField txtTotal = new JTextField();

    JButton btnSimpan = new JButton("Simpan");
    JButton btnCari = new JButton("Cari");
    JButton btnUbah = new JButton("Ubah");
    JButton btnHapus = new JButton("Hapus");
    JButton btnBersih = new JButton("Bersih");
    JButton btnLihat = new JButton("Lihat Data");
    JButton btnKeluar = new JButton("Keluar");

    LaundryDAO_Akhir dao = new LaundryDAO_Akhir();

    public FormLaundry_Akhir() {

        setTitle("APLIKASI LAUNDRY");
        setSize(500, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Posisi Label dan TextField

        lblId.setBounds(30, 20, 100, 25);
        txtId.setBounds(150, 20, 120, 25);

        lblNama.setBounds(30, 60, 100, 25);
        txtNama.setBounds(150, 60, 250, 25);

        lblHP.setBounds(30, 100, 100, 25);
        txtHP.setBounds(150, 100, 180, 25);

        lblJenis.setBounds(30, 140, 100, 25);
        txtJenis.setBounds(150, 140, 180, 25);

        lblBerat.setBounds(30, 180, 100, 25);
        txtBerat.setBounds(150, 180, 120, 25);

        lblHarga.setBounds(30, 220, 100, 25);
        txtHarga.setBounds(150, 220, 120, 25);

        lblTotal.setBounds(30, 260, 100, 25);
        txtTotal.setBounds(150, 260, 120, 25);

        txtId.setEditable(false);
        txtTotal.setEditable(false);

        // Posisi Tombol

        btnSimpan.setBounds(30, 310, 90, 30);
        btnCari.setBounds(130, 310, 90, 30);
        btnUbah.setBounds(230, 310, 90, 30);
        btnHapus.setBounds(330, 310, 90, 30);

        btnBersih.setBounds(30, 350, 90, 30);
        btnLihat.setBounds(130, 350, 120, 30);
        btnKeluar.setBounds(270, 350, 90, 30);

        // Menambahkan Komponen

        add(lblId);
        add(txtId);
        add(lblNama);
        add(txtNama);
        add(lblHP);
        add(txtHP);
        add(lblJenis);
        add(txtJenis);
        add(lblBerat);
        add(txtBerat);
        add(lblHarga);
        add(txtHarga);
        add(lblTotal);
        add(txtTotal);

        add(btnSimpan);
        add(btnCari);
        add(btnUbah);
        add(btnHapus);
        add(btnBersih);
        add(btnLihat);
        add(btnKeluar);

        // Tombol Simpan

        btnSimpan.addActionListener(e -> {

            try {
                Laundry_Akhir laundry = new Laundry_Akhir(
                        0,
                        txtNama.getText(),
                        txtHP.getText(),
                        txtJenis.getText(),
                        Double.parseDouble(txtBerat.getText()),
                        Double.parseDouble(txtHarga.getText())
                );

                dao.simpan(laundry);

                hitungTotal();
                bersih();

                JOptionPane.showMessageDialog(
                        this, "Data berhasil disimpan!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this, "Periksa kembali data yang dimasukkan!");
            }
        });

        // Tombol Cari

        btnCari.addActionListener(e -> {

            try {
                int id = Integer.parseInt(txtId.getText());

                Laundry_Akhir laundry = dao.cari(id);

                if (laundry != null) {

                    txtNama.setText(laundry.getNamaPelanggan());
                    txtHP.setText(laundry.getNoHP());
                    txtJenis.setText(laundry.getJenisLaundry());
                    txtBerat.setText(String.valueOf(laundry.getBerat()));
                    txtHarga.setText(String.valueOf(laundry.getHargaPerKg()));
                    hitungTotal();

                } else {
                    JOptionPane.showMessageDialog(
                            this, "Data tidak ditemukan!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this, "Masukkan ID Transaksi yang benar!");
            }
        });

        // Tombol Ubah

        btnUbah.addActionListener(e -> {

            try {
                Laundry_Akhir laundry = new Laundry_Akhir(
                        Integer.parseInt(txtId.getText()),
                        txtNama.getText(),
                        txtHP.getText(),
                        txtJenis.getText(),
                        Double.parseDouble(txtBerat.getText()),
                        Double.parseDouble(txtHarga.getText())
                );

                dao.ubah(laundry);

                JOptionPane.showMessageDialog(
                        this, "Data berhasil diubah!");

                bersih();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this, "Gagal mengubah data!");
            }
        });

        // Tombol Hapus

        btnHapus.addActionListener(e -> {

            try {
                int id = Integer.parseInt(txtId.getText());

                int konfirmasi = JOptionPane.showConfirmDialog(
                        this,
                        "Yakin ingin menghapus data?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {

                    dao.hapus(id);

                    JOptionPane.showMessageDialog(
                            this, "Data berhasil dihapus!");

                    bersih();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this, "Gagal menghapus data!");
            }
        });

        // Tombol Bersih

        btnBersih.addActionListener(e -> {
            bersih();
        });

        // Tombol Lihat Data

        btnLihat.addActionListener(e -> {
            new LihatLaundry_Akhir().setVisible(true);
        });

        // Tombol Keluar

        btnKeluar.addActionListener(e -> {
            dispose();
        });
    }

    private void hitungTotal() {

        try {
            double berat = Double.parseDouble(txtBerat.getText());
            double harga = Double.parseDouble(txtHarga.getText());

            double total = berat * harga;

            txtTotal.setText(String.valueOf(total));

        } catch (Exception e) {
            txtTotal.setText("0");
        }
    }

    private void bersih() {

        txtId.setText("");
        txtNama.setText("");
        txtHP.setText("");
        txtJenis.setText("");
        txtBerat.setText("");
        txtHarga.setText("");
        txtTotal.setText("");
    }
}