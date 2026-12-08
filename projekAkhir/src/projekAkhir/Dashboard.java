package projekAkhir;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends javax.swing.JFrame {

    /**
     * Creates new form Dashboard
     */
    public Dashboard() {
         initComponents();
         getContentPane().setBackground(new java.awt.Color(53, 56, 57));

        setLocationRelativeTo(null);

        tampilData();
        tampilComboBarang();
    }
    
    private void tampilData() {

        DefaultTableModel model =
            new DefaultTableModel();

        model.addColumn("No");
        model.addColumn("Kode");
        model.addColumn("Nama Barang");
        model.addColumn("Harga");
        model.addColumn("Stok");
        model.addColumn("Status");

        try {

        Connection conn = Koneksi.getConnection();

        String sql = "SELECT * FROM barang";

        PreparedStatement pst =
            conn.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        int no = 1;
        int total = 0;

        while (rs.next()) {

            model.addRow(new Object[]{
                no++,
                rs.getString("kode_barang"),
                rs.getString("nama_barang"),
                rs.getInt("harga"),
                rs.getInt("stok"),
                rs.getInt("status") == 1 ? "Aktif" : "Nonaktif"
            });

            total += rs.getInt("stok");
        }

        tblBarang.setModel(model);

        lblTotalStok.setText(
            "Total Stok: " + total
        );

        rs.close();
        pst.close();
        conn.close();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Gagal menampilkan data: " + e.getMessage()
        );
    }
}
    
    private void simpanData() {

    try {

        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();

        if (kode.isEmpty() || nama.isEmpty()
                || txtHarga.getText().trim().isEmpty()
                || txtStokAwal.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Semua data harus diisi!"
            );
            return;
        }

        int harga = Integer.parseInt(txtHarga.getText());
        int stok = Integer.parseInt(txtStokAwal.getText());

        if (harga < 0 || stok < 0) {
            JOptionPane.showMessageDialog(
                this, "Harga dan stok tidak boleh negatif!"
            );
            return;
        }

        Connection conn = Koneksi.getConnection();

        String sql = "INSERT INTO barang "
                + "(kode_barang, nama_barang, harga, stok) "
                + "VALUES (?, ?, ?, ?)";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, kode);
        pst.setString(2, nama);
        pst.setInt(3, harga);
        pst.setInt(4, stok);

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
            this, "Data barang berhasil disimpan!"
        );

        pst.close();
        conn.close();

        tampilData();
        tampilComboBarang();
        resetForm();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
            this, "Harga dan stok harus berupa angka!"
        );

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this, "Gagal menyimpan data: " + e.getMessage()
        );
    }
}
    
    private void resetForm() {

    txtKode.setText("");
    txtNama.setText("");
    txtHarga.setText("");
    txtStokAwal.setText("");
    
    btnStatus.setText("Nonaktifkan");

    btnStatus.setBackground(
        new java.awt.Color(255, 51, 51)
    );

    tblBarang.clearSelection();
}
    
    private void ubahData() {

    try {

        int baris = tblBarang.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih barang dari tabel terlebih dahulu!"
            );
            return;
        }

        String kodeLama =
            tblBarang.getValueAt(baris, 1).toString();

        String nama = txtNama.getText().trim();
        String kode = txtKode.getText().trim();

        if (kode.isEmpty() || nama.isEmpty()
                || txtHarga.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Kode, nama, dan harga harus diisi!"
            );
            return;
        }

        int harga = Integer.parseInt(txtHarga.getText());

        if (harga < 0) {
            JOptionPane.showMessageDialog(
                this, "Harga tidak boleh negatif!"
            );
            return;
        }

        Connection conn = Koneksi.getConnection();

        String sql = "UPDATE barang SET "
                + "kode_barang=?, nama_barang=?, harga=? "
                + "WHERE kode_barang=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, kode);
        pst.setString(2, nama);
        pst.setInt(3, harga);
        pst.setString(4, kodeLama);

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
            this, "Data berhasil diubah!"
        );

        pst.close();
        conn.close();

        tampilData();
        tampilComboBarang();
        resetForm();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
            this, "Harga harus berupa angka!"
        );

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this, "Gagal mengubah data: " + e.getMessage()
        );
    }
}
    
    
    private void ubahStatus() {

    int baris = tblBarang.getSelectedRow();

    if (baris == -1) {
        JOptionPane.showMessageDialog(
            this,
            "Pilih barang terlebih dahulu!"
        );
        return;
    }

    String kode = tblBarang.getValueAt(
        baris, 1
    ).toString();

    String statusSekarang = tblBarang.getValueAt(
        baris, 5
    ).toString();

    int statusBaru;
    String pesan;

    if (statusSekarang.equals("Aktif")) {

        statusBaru = 0;
        pesan = "Nonaktifkan barang ini?";

    } else {

        statusBaru = 1;
        pesan = "Aktifkan kembali barang ini?";
    }

    int konfirmasi = JOptionPane.showConfirmDialog(
        this,
        pesan,
        "Konfirmasi Status Barang",
        JOptionPane.YES_NO_OPTION
    );

    if (konfirmasi != JOptionPane.YES_OPTION) {
        return;
    }

    try {

        Connection conn = Koneksi.getConnection();

        String sql =
            "UPDATE barang SET status=? WHERE kode_barang=?";

        PreparedStatement pst =
            conn.prepareStatement(sql);

        pst.setInt(1, statusBaru);
        pst.setString(2, kode);

        pst.executeUpdate();

        pst.close();
        conn.close();

        JOptionPane.showMessageDialog(
            this,
            statusBaru == 1
                ? "Barang berhasil diaktifkan!"
                : "Barang berhasil dinonaktifkan!"
        );

        tampilData();
        tampilComboBarang();
        resetForm();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Gagal mengubah status: " + e.getMessage()
        );
    }
}
    
    
private void hapusData() {

    int baris = tblBarang.getSelectedRow();

    if (baris == -1) {
        JOptionPane.showMessageDialog(
            this, "Pilih barang yang ingin dihapus!"
        );
        return;
    }

    int konfirmasi = JOptionPane.showConfirmDialog(
        this,
        "Apakah kamu yakin ingin menghapus barang ini?",
        "Konfirmasi Hapus",
        JOptionPane.YES_NO_OPTION
    );

    if (konfirmasi != JOptionPane.YES_OPTION) {
        return;
    }

    String kode = tblBarang.getValueAt(baris, 1).toString();

    try {

        Connection conn = Koneksi.getConnection();

        // Mengambil ID barang berdasarkan kode
        String sqlId =
            "SELECT id_barang FROM barang WHERE kode_barang=?";

        PreparedStatement pstId =
            conn.prepareStatement(sqlId);

        pstId.setString(1, kode);

        ResultSet rs = pstId.executeQuery();

        if (!rs.next()) {
            JOptionPane.showMessageDialog(
                this, "Data barang tidak ditemukan!"
            );
            rs.close();
            pstId.close();
            conn.close();
            return;
        }

        int idBarang = rs.getInt("id_barang");

        rs.close();
        pstId.close();

        // Memeriksa apakah barang memiliki riwayat transaksi
        String sqlCek =
            "SELECT COUNT(*) FROM transaksi_stok WHERE id_barang=?";

        PreparedStatement pstCek =
            conn.prepareStatement(sqlCek);

        pstCek.setInt(1, idBarang);

        ResultSet rsCek = pstCek.executeQuery();

        rsCek.next();

        int jumlahTransaksi = rsCek.getInt(1);

        rsCek.close();
        pstCek.close();

        if (jumlahTransaksi > 0) {

            JOptionPane.showMessageDialog(
                this,
                "Barang tidak dapat dihapus karena sudah memiliki "
                + "riwayat transaksi stok!"
            );

            conn.close();
            return;
        }

        // Menghapus barang jika belum memiliki transaksi
        String sqlHapus =
            "DELETE FROM barang WHERE kode_barang=?";

        PreparedStatement pstHapus =
            conn.prepareStatement(sqlHapus);

        pstHapus.setString(1, kode);

        pstHapus.executeUpdate();

        pstHapus.close();
        conn.close();

        JOptionPane.showMessageDialog(
            this, "Barang berhasil dihapus!"
        );

        tampilData();
        tampilComboBarang();
        resetForm();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Gagal menghapus barang: " + e.getMessage()
        );
    }
}

    
    private void tampilComboBarang() {

    cmbBarang.removeAllItems();

    try {

        Connection conn = Koneksi.getConnection();

        String sql =
             "SELECT id_barang, nama_barang "
                + "FROM barang WHERE status = 1";

        PreparedStatement pst =
            conn.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {

            cmbBarang.addItem(
                rs.getInt("id_barang") + "|"
                + rs.getString("nama_barang")
            );
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this, e.getMessage()
        );
    }
}
    
    private void stokMasuk() {

    int idBarang = getIdBarang();

    if (idBarang == -1) {
        JOptionPane.showMessageDialog(
            this, "Pilih barang terlebih dahulu!"
        );
        return;
    }

    try {

        int jumlah = Integer.parseInt(
            txtJumlah.getText().trim()
        );

        if (jumlah <= 0) {
            JOptionPane.showMessageDialog(
                this, "Jumlah harus lebih dari 0!"
            );
            return;
        }

        Connection conn = Koneksi.getConnection();

        try {
            conn.setAutoCommit(false);

            String update = 
                 "UPDATE barang SET stok = stok + ? "
                    + "WHERE id_barang = ? AND status = 1";

            PreparedStatement pst1 =
                conn.prepareStatement(update);

            pst1.setInt(1, jumlah);
            pst1.setInt(2, idBarang);

            int hasil = pst1.executeUpdate();

            if (hasil != 1) {
                throw new SQLException("Barang tidak ditemukan");
            }

            String insert =
                "INSERT INTO transaksi_stok "
                + "(id_barang, jenis_transaksi, jumlah, keterangan) "
                + "VALUES (?, 'MASUK', ?, ?)";

            PreparedStatement pst2 =
                conn.prepareStatement(insert);

            pst2.setInt(1, idBarang);
            pst2.setInt(2, jumlah);
            pst2.setString(3, txtKeterangan.getText());

            pst2.executeUpdate();

            conn.commit();

            JOptionPane.showMessageDialog(
                this, "Stok masuk berhasil disimpan!"
            );

            txtJumlah.setText("");
            txtKeterangan.setText("");

        } catch (SQLException e) {

            conn.rollback();
            throw e;

        } finally {

            conn.setAutoCommit(true);
            conn.close();
        }

        tampilData();
        tampilComboBarang();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
            this, "Jumlah harus berupa angka!"
        );

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this, "Transaksi gagal: " + e.getMessage()
        );
    }
}
    
    private int getIdBarang() {

    if (cmbBarang.getSelectedItem() == null) {
        return -1;
    }

    String pilihan =
        cmbBarang.getSelectedItem().toString();

    return Integer.parseInt(
        pilihan.split("\\|")[0]
    );
}
    
    private void stokKeluar() {

    int idBarang = getIdBarang();

    if (idBarang == -1) {
        JOptionPane.showMessageDialog(
            this, "Pilih barang terlebih dahulu!"
        );
        return;
    }

    try {

        int jumlah = Integer.parseInt(
            txtJumlah.getText().trim()
        );

        if (jumlah <= 0) {
            JOptionPane.showMessageDialog(
                this, "Jumlah harus lebih dari 0!"
            );
            return;
        }

        Connection conn = Koneksi.getConnection();

        try {

            conn.setAutoCommit(false);

            // Mengurangi stok hanya jika stok mencukupi
            String update =
                 "UPDATE barang SET stok = stok - ? "
                    + "WHERE id_barang = ? "
                    + "AND stok >= ? AND status = 1";

            PreparedStatement pst1 =
                conn.prepareStatement(update);

            pst1.setInt(1, jumlah);
            pst1.setInt(2, idBarang);
            pst1.setInt(3, jumlah);

            int hasil = pst1.executeUpdate();

            if (hasil == 0) {

                throw new SQLException(
                    "Stok tidak mencukupi!"
                );
            }

            // Mencatat transaksi stok keluar
            String insert =
                "INSERT INTO transaksi_stok "
                + "(id_barang, jenis_transaksi, jumlah, keterangan) "
                + "VALUES (?, 'KELUAR', ?, ?)";

            PreparedStatement pst2 =
                conn.prepareStatement(insert);

            pst2.setInt(1, idBarang);
            pst2.setInt(2, jumlah);
            pst2.setString(3, txtKeterangan.getText());

            pst2.executeUpdate();

            conn.commit();

            JOptionPane.showMessageDialog(
                this, "Stok keluar berhasil disimpan!"
            );

            txtJumlah.setText("");
            txtKeterangan.setText("");

        } catch (SQLException e) {

            conn.rollback();
            throw e;

        } finally {

            conn.setAutoCommit(true);
            conn.close();
        }

        tampilData();
        tampilComboBarang();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
            this, "Jumlah harus berupa angka!"
        );

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this, "Transaksi gagal: " + e.getMessage()
        );
    }
}
    
    
    private void tampilStokSaatIni() {

    int idBarang = getIdBarang();

    if (idBarang == -1) {
        lblStokSaatIni.setText("Stok tersedia: 0");
        return;
    }

    try {

        Connection conn = Koneksi.getConnection();

        String sql =
            "SELECT stok FROM barang WHERE id_barang=?";

        PreparedStatement pst =
            conn.prepareStatement(sql);

        pst.setInt(1, idBarang);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            lblStokSaatIni.setText(
                "Stok tersedia: " + rs.getInt("stok")
            );
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this, e.getMessage()
        );
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtKode = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        txtHarga = new javax.swing.JTextField();
        txtStokAwal = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        lblTransaksi = new javax.swing.JLabel();
        lblPilihBarang = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtJumlah = new javax.swing.JTextField();
        cmbBarang = new javax.swing.JComboBox<>();
        btnMasuk = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBarang = new javax.swing.JTable();
        lblKeterangan = new javax.swing.JLabel();
        txtKeterangan = new javax.swing.JTextField();
        lblStokSaatIni = new javax.swing.JLabel();
        lblTotalStok = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        btnStatus = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setText("APLIKASI STOK BARANG UMKM");
        jLabel1.setToolTipText("");

        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Sistem Informasi Pengelolaan Persediaan Barang");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("FORM DATA BARANG");

        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("Kode Barang");

        jLabel5.setForeground(new java.awt.Color(204, 204, 204));
        jLabel5.setText("Harga Barang");

        jLabel6.setForeground(new java.awt.Color(204, 204, 204));
        jLabel6.setText("Stok Awal");

        jLabel7.setForeground(new java.awt.Color(204, 204, 204));
        jLabel7.setText("Nama Barang");

        txtKode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKodeActionPerformed(evt);
            }
        });

        txtHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaActionPerformed(evt);
            }
        });

        btnSimpan.setBackground(new java.awt.Color(0, 255, 0));
        btnSimpan.setForeground(new java.awt.Color(51, 0, 51));
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setBackground(new java.awt.Color(0, 204, 255));
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(255, 51, 51));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setBackground(new java.awt.Color(153, 153, 153));
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        lblTransaksi.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTransaksi.setForeground(new java.awt.Color(204, 204, 204));
        lblTransaksi.setText("TRANSAKSI STOK");

        lblPilihBarang.setForeground(new java.awt.Color(204, 204, 204));
        lblPilihBarang.setText("Pilih Barang");

        jLabel10.setForeground(new java.awt.Color(204, 204, 204));
        jLabel10.setText("Jumlah Transaksi");

        cmbBarang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbBarangActionPerformed(evt);
            }
        });

        btnMasuk.setBackground(new java.awt.Color(102, 255, 102));
        btnMasuk.setText("Stok Masuk");
        btnMasuk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMasukActionPerformed(evt);
            }
        });

        btnKeluar.setBackground(new java.awt.Color(255, 51, 51));
        btnKeluar.setText("Stok Keluar");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(204, 204, 204));
        jLabel11.setText("TABEL DATA BARANG");

        tblBarang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "id Barang", "namaBarang", "Harga Barang", "Stok"
            }
        ));
        tblBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBarangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBarang);

        lblKeterangan.setForeground(new java.awt.Color(204, 204, 204));
        lblKeterangan.setText("Keterangan");

        lblStokSaatIni.setForeground(new java.awt.Color(204, 204, 204));
        lblStokSaatIni.setText("Stok Saat Ini :");

        lblTotalStok.setForeground(new java.awt.Color(204, 204, 204));
        lblTotalStok.setText("Total Stok : ");

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        btnStatus.setText("Nonaktifkan");
        btnStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStatusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(lblTransaksi)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblKeterangan)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(txtKeterangan, javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                                    .addComponent(btnSimpan)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                    .addComponent(btnUbah)
                                                    .addGap(36, 36, 36))
                                                .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txtKode, javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txtHarga, javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(lblPilihBarang, javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(cmbBarang, javax.swing.GroupLayout.Alignment.LEADING, 0, 224, Short.MAX_VALUE)))
                                        .addGap(138, 138, 138)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblStokSaatIni)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(jLabel10)
                                                .addComponent(jLabel7)
                                                .addComponent(jLabel6)
                                                .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, 224, Short.MAX_VALUE)
                                                .addComponent(txtStokAwal)
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                    .addGap(26, 26, 26)
                                                    .addComponent(btnHapus)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addComponent(txtJumlah))
                                            .addComponent(lblTotalStok)))
                                    .addComponent(btnLogout)
                                    .addComponent(btnStatus)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(476, 476, 476)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(btnMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 258, Short.MAX_VALUE)
                        .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(112, 112, 112)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 587, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11))))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(455, 455, 455)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jLabel3))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(btnLogout))
                        .addGap(34, 34, 34)
                        .addComponent(jLabel11)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtStokAwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(btnUbah)
                            .addComponent(btnHapus)
                            .addComponent(btnReset))
                        .addGap(14, 14, 14)
                        .addComponent(btnStatus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTransaksi)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPilihBarang)
                            .addComponent(jLabel10))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblKeterangan)
                            .addComponent(lblStokSaatIni))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtKeterangan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotalStok))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnMasuk)
                            .addComponent(btnKeluar))
                        .addGap(42, 42, 42))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jScrollPane1))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtKodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKodeActionPerformed

    private void txtHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHargaActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
       simpanData();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
         resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void tblBarangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBarangMouseClicked
            int baris = tblBarang.getSelectedRow();

            txtKode.setText(
                tblBarang.getValueAt(baris, 1).toString()
            );

            txtNama.setText(
                tblBarang.getValueAt(baris, 2).toString()
            );

            txtHarga.setText(
                tblBarang.getValueAt(baris, 3).toString()
            );

            txtStokAwal.setText(
                tblBarang.getValueAt(baris, 4).toString()
            );

            String status = tblBarang.getValueAt(
                baris, 5
            ).toString();

            if (status.equals("Aktif")) {

                btnStatus.setText("Nonaktifkan");
                btnStatus.setBackground(
                    new java.awt.Color(255, 51, 51)
                );

            } else {

                btnStatus.setText("Aktifkan");
                btnStatus.setBackground(
                    new java.awt.Color(102, 255, 102)
                );
        }
    }//GEN-LAST:event_tblBarangMouseClicked

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
         ubahData();
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
          hapusData();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnMasukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMasukActionPerformed
           stokMasuk();
    }//GEN-LAST:event_btnMasukActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        stokKeluar();
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void cmbBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbBarangActionPerformed
        tampilStokSaatIni();
    }//GEN-LAST:event_cmbBarangActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
         int pilihan = JOptionPane.showConfirmDialog(
        this,
        "Apakah kamu yakin ingin logout?",
        "Konfirmasi Logout",
        JOptionPane.YES_NO_OPTION
    );

    if (pilihan == JOptionPane.YES_OPTION) {

        new Login().setVisible(true);

        this.dispose();
    }
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStatusActionPerformed
         ubahStatus();
    }//GEN-LAST:event_btnStatusActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       java.awt.EventQueue.invokeLater(
        new Runnable() {

            public void run() {

                new Login().setVisible(true);

            }
        }
    );
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMasuk;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnStatus;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbBarang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblKeterangan;
    private javax.swing.JLabel lblPilihBarang;
    private javax.swing.JLabel lblStokSaatIni;
    private javax.swing.JLabel lblTotalStok;
    private javax.swing.JLabel lblTransaksi;
    private javax.swing.JTable tblBarang;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JTextField txtKeterangan;
    private javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtStokAwal;
    // End of variables declaration//GEN-END:variables
}
