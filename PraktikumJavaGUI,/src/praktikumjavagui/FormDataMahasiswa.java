//AHMAD ZAYYAN WIDYADHANA
//09020626044
package praktikumjavagui;

import java.io.ObjectOutputStream;
import java.io.Serializable;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.FileNotFoundException;

public class FormDataMahasiswa extends javax.swing.JFrame {
    
    ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    DefaultTableModel model;

    String dataMahasiswa = "";
    
    
    public FormDataMahasiswa() {
        initComponents();

    model = new DefaultTableModel();

    model.addColumn("NIM");
    model.addColumn("Nama");
    model.addColumn("Program Studi");
    model.addColumn("Jenis Kelamin");

    tblMahasiswa.setModel(model);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtNim = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        cmbProdi = new javax.swing.JComboBox<>();
        rbLaki = new javax.swing.JRadioButton();
        rbPerempuan = new javax.swing.JRadioButton();
        btnSimpan = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnTampilkan = new javax.swing.JButton();
        scrollPane1 = new java.awt.ScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtHasil = new javax.swing.JTextArea();
        jLabel7 = new javax.swing.JLabel();
        txtCariNim = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblMahasiswa = new javax.swing.JTable();
        btnSimpanFile = new javax.swing.JButton();
        btnMuatFile = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Administrasi Data Mahasiswa");

        jLabel1.setText("Administrasi Data Mahasiswa");

        jLabel2.setText("NIM");

        jLabel3.setText("NAMA MAHASISWA");

        jLabel4.setText("PROGRAM STUDI");

        jLabel5.setText("JENIS KELAMIN");

        jLabel6.setText("HASIL");

        txtNama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaActionPerformed(evt);
            }
        });

        cmbProdi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SISTEM INFORMASI", "TEKNIK LINGKUNGAN", "TEKNIK SIPIL", "ARSITEK" }));

        buttonGroup1.add(rbLaki);
        rbLaki.setText("LAKI - LAKI");

        buttonGroup1.add(rbPerempuan);
        rbPerempuan.setText("PEREMPUAN");

        btnSimpan.setText("SIMPAN");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnReset.setText("RESET");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnTampilkan.setText("TAMPILKAN");
        btnTampilkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTampilkanActionPerformed(evt);
            }
        });

        txtHasil.setColumns(20);
        txtHasil.setRows(5);
        jScrollPane1.setViewportView(txtHasil);

        scrollPane1.add(jScrollPane1);

        jLabel7.setText("CARI DATA MAHASISWA");

        txtCariNim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariNimActionPerformed(evt);
            }
        });

        btnCari.setText("CARI");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        tblMahasiswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblMahasiswa);

        btnSimpanFile.setText("SIMPAN FILE");
        btnSimpanFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanFileActionPerformed(evt);
            }
        });

        btnMuatFile.setText("MUAT FILE");
        btnMuatFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatFileActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addGap(20, 20, 20))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel6)
                                        .addGap(83, 83, 83))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4)
                                            .addComponent(jLabel5))
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(btnMuatFile)))
                                .addGap(18, 18, 18)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(scrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(161, 161, 161))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnHapus)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnCari)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnSimpanFile))
                                    .addComponent(txtCariNim, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(25, 25, 25))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnSimpan)
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(136, 136, 136)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(rbLaki)
                                            .addComponent(cmbProdi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(rbPerempuan)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(txtNama, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)
                                                .addComponent(txtNim, javax.swing.GroupLayout.Alignment.LEADING))))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(40, 40, 40)
                                        .addComponent(btnTampilkan)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnReset)
                                        .addGap(19, 19, 19)))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 51, 51))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(416, 416, 416)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtNim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(scrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addComponent(jLabel6)))
                        .addGap(68, 68, 68)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtCariNim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnSimpanFile)
                                    .addComponent(btnCari)
                                    .addComponent(btnHapus)
                                    .addComponent(btnMuatFile))
                                .addGap(40, 40, 40))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel4)
                                    .addComponent(cmbProdi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(19, 19, 19)))))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(rbLaki)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel5))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(rbPerempuan)))
                        .addGap(94, 94, 94)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(btnReset)
                            .addComponent(btnTampilkan)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        
String nim = txtNim.getText().trim();
String nama = txtNama.getText().trim();

if (nim.isEmpty()) {
    JOptionPane.showMessageDialog(this, "NIM harus diisi!");
    txtNim.requestFocus();
    return;
}

if (nama.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Nama harus diisi!");
    txtNama.requestFocus();
    return;
}
for (Mahasiswa m : daftarMahasiswa) {
    if (m.getNim().equalsIgnoreCase(nim)) {
        JOptionPane.showMessageDialog(this,
                "NIM sudah terdaftar!");
        return;
    }
}

String prodi = cmbProdi.getSelectedItem().toString();

String jk = "";

if (rbLaki.isSelected()) {
    jk = "Laki-laki";
} else if (rbPerempuan.isSelected()) {
    jk = "Perempuan";
} else {
    JOptionPane.showMessageDialog(this,
            "Pilih jenis kelamin!");
    return;
}

Mahasiswa m = new Mahasiswa(nim, nama, prodi, jk);

daftarMahasiswa.add(m);

tampilkanTabel();

JOptionPane.showMessageDialog(this,
        "Data mahasiswa berhasil disimpan!");

    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnTampilkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTampilkanActionPerformed
        if (daftarMahasiswa.isEmpty()) {

    JOptionPane.showMessageDialog(this,
            "Belum ada data mahasiswa!");

} else {

    tampilkanTabel();

    JOptionPane.showMessageDialog(this,
            "Data mahasiswa berhasil ditampilkan!");
        }
    }//GEN-LAST:event_btnTampilkanActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
         txtNim.setText("");
         txtNama.setText("");

         cmbProdi.setSelectedIndex(0);

         buttonGroup1.clearSelection();

         txtCariNim.setText("");

         txtHasil.setText("");

         txtNim.requestFocus();
    }//GEN-LAST:event_btnResetActionPerformed

    private void txtCariNimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariNimActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariNimActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        
String cariNim = txtCariNim.getText().trim();

    if (cariNim.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Masukkan NIM yang ingin dicari!");
        return;
    }

    boolean ditemukan = false;

for (int i = 0; i < daftarMahasiswa.size(); i++) {

    Mahasiswa m = daftarMahasiswa.get(i);

    if (m.getNim().equalsIgnoreCase(cariNim)) {

        int barisTabel = tblMahasiswa.convertRowIndexToView(i);

        if (barisTabel != -1) {
            tblMahasiswa.setRowSelectionInterval(barisTabel, barisTabel);
        }

        JOptionPane.showMessageDialog(this,
                "Data mahasiswa ditemukan!\n"
                + "Nama: " + m.getNama()
                + "\nProgram Studi: " + m.getProdi());

        ditemukan = true;
        break;
    }
}

if (!ditemukan) {
    JOptionPane.showMessageDialog(this,
            "Data mahasiswa tidak ditemukan!");
}

    }//GEN-LAST:event_btnCariActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        
    int baris = tblMahasiswa.getSelectedRow();

    if (baris != -1) {
        baris = tblMahasiswa.convertRowIndexToModel(baris);
    }

    if (baris == -1) {

        JOptionPane.showMessageDialog(this,
                "Pilih data mahasiswa yang ingin dihapus!");

        return;
}

String nim = model.getValueAt(baris, 0).toString();

int konfirmasi = JOptionPane.showConfirmDialog(
        this,
        "Yakin ingin menghapus data NIM " + nim + "?",
        "Konfirmasi Hapus",
        JOptionPane.YES_NO_OPTION
);

if (konfirmasi == JOptionPane.YES_OPTION) {

    daftarMahasiswa.removeIf(
            m -> m.getNim().equals(nim)
    );

    tampilkanTabel();

    JOptionPane.showMessageDialog(this,
            "Data berhasil dihapus!");
}

    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnSimpanFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanFileActionPerformed
        simpanKeFile();
    }//GEN-LAST:event_btnSimpanFileActionPerformed

    private void btnMuatFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatFileActionPerformed
        bacaDariFile();
    }//GEN-LAST:event_btnMuatFileActionPerformed

    public static class Mahasiswa implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nim;
    private String nama;
    private String prodi;
    private String jenisKelamin;

    public Mahasiswa(String nim, String nama,
                     String prodi, String jenisKelamin) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.jenisKelamin = jenisKelamin;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public String getProdi() {
        return prodi;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }
}
    
    private void tampilkanTabel() {

    model.setRowCount(0);

    for (Mahasiswa m : daftarMahasiswa) {

        Object[] data = {
            m.getNim(),
            m.getNama(),
            m.getProdi(),
            m.getJenisKelamin()
        };

        model.addRow(data);
    }
}
    
    private void simpanKeFile() {

    try (ObjectOutputStream output =
            new ObjectOutputStream(
                    new FileOutputStream("data_mahasiswa.dat"))) {

        output.writeObject(daftarMahasiswa);

        JOptionPane.showMessageDialog(this,
                "Data berhasil disimpan ke file!");

    } catch (IOException e) {

        JOptionPane.showMessageDialog(this,
                "Gagal menyimpan file: " + e.getMessage());
    }
}
    
    private void bacaDariFile() {

    try (ObjectInputStream input =
            new ObjectInputStream(
                    new FileInputStream("data_mahasiswa.dat"))) {

        daftarMahasiswa.clear();

        daftarMahasiswa.addAll(
                (ArrayList<Mahasiswa>) input.readObject()
        );

        tampilkanTabel();

        JOptionPane.showMessageDialog(this,
                "Data berhasil dimuat!");

    } catch (FileNotFoundException e) {

        JOptionPane.showMessageDialog(this,
                "File data belum tersedia!");

    } catch (IOException | ClassNotFoundException e) {

        JOptionPane.showMessageDialog(this,
                "Gagal membaca data: " + e.getMessage());
    }
}
    
    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormDataMahasiswa().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnMuatFile;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnSimpanFile;
    private javax.swing.JButton btnTampilkan;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cmbProdi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JRadioButton rbLaki;
    private javax.swing.JRadioButton rbPerempuan;
    private java.awt.ScrollPane scrollPane1;
    private javax.swing.JTable tblMahasiswa;
    private javax.swing.JTextField txtCariNim;
    private javax.swing.JTextArea txtHasil;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNim;
    // End of variables declaration//GEN-END:variables
}
