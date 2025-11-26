package form;

import Config.Koneksi;
import java.awt.HeadlessException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.table.DefaultTableModel;

public class CAFEAMAX extends javax.swing.JFrame
{

    private final Connection conn;

public CAFEAMAX() {
    initComponents();
    conn = Koneksi.getConnection();
    getData();
    nonaktifbutton();
    aktifbutton();
}


    private void getData() {
    try {
        String sql = "SELECT * FROM cafeamax02";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        DefaultTableModel model = (DefaultTableModel) tbl_data.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id_transaksi"),
                rs.getString("menu"),
                rs.getInt("jumlah_pesanan"),
                rs.getInt("harga")
            });
        }
    } catch (SQLException e) {
        System.out.println(e);
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_data = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        t_id_transaksi = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        t_menu = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        t_jumlah_pesanan = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        t_harga = new javax.swing.JTextField();
        t_pencarian = new javax.swing.JTextField();
        t_tambah = new javax.swing.JButton();
        t_perbarui = new javax.swing.JButton();
        t_batal = new javax.swing.JButton();
        t_hapus = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 255, 255));
        jLabel1.setText("CAFE AMAX");

        tbl_data.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tbl_data.setForeground(new java.awt.Color(153, 153, 153));
        tbl_data.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "id", "menu", "jumlah pesanan", "harga"
            }
        ));
        tbl_data.setGridColor(new java.awt.Color(204, 204, 204));
        tbl_data.setRowHeight(30);
        tbl_data.setRowSelectionAllowed(false);
        tbl_data.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_dataMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_data);

        jLabel2.setForeground(new java.awt.Color(0, 255, 255));
        jLabel2.setText("ID TRANSAKSI");

        jLabel3.setForeground(new java.awt.Color(0, 255, 255));
        jLabel3.setText("MENU");

        t_menu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_menuActionPerformed(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(51, 255, 255));
        jLabel4.setText("JUMLAH PESANAN");

        t_jumlah_pesanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_jumlah_pesananActionPerformed(evt);
            }
        });

        jLabel5.setForeground(new java.awt.Color(51, 255, 255));
        jLabel5.setText("HARGA");

        t_harga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_hargaActionPerformed(evt);
            }
        });

        t_pencarian.setForeground(new java.awt.Color(0, 255, 255));
        t_pencarian.setText("PENCARIAN");
        t_pencarian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                t_pencarianMouseClicked(evt);
            }
        });
        t_pencarian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_pencarianActionPerformed(evt);
            }
        });
        t_pencarian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                t_pencarianKeyTyped(evt);
            }
        });

        t_tambah.setText("TAMBAH");
        t_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_tambahActionPerformed(evt);
            }
        });

        t_perbarui.setText("PERBARUI");
        t_perbarui.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_perbaruiActionPerformed(evt);
            }
        });

        t_batal.setText("BATAL");
        t_batal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_batalActionPerformed(evt);
            }
        });

        t_hapus.setText("HAPUS");
        t_hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_hapusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 337, Short.MAX_VALUE)
        );

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gambar/79b313159b268b34f122e1f93cf105ea.jpg"))); // NOI18N
        jLabel7.setText("jLabel7");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(t_harga, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel3)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(t_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(t_perbarui)
                                        .addGap(18, 18, 18)
                                        .addComponent(t_batal, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(t_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(t_menu, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 381, Short.MAX_VALUE)
                                        .addComponent(t_jumlah_pesanan, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(t_id_transaksi)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(333, 333, 333))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(t_pencarian, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(260, 260, 260))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(29, 29, 29)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(t_id_transaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(t_menu, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(t_jumlah_pesanan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(t_harga, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(t_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(t_perbarui, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(t_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(t_batal, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(t_pencarian, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 6, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void t_menuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_menuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_menuActionPerformed

    private void t_jumlah_pesananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_jumlah_pesananActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_jumlah_pesananActionPerformed

    private void t_hargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_hargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_hargaActionPerformed

    private void t_pencarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_pencarianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_pencarianActionPerformed

    private void t_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_batalActionPerformed
        resetForm();
        aktifbutton();
        nonaktifbutton();
    }//GEN-LAST:event_t_batalActionPerformed

    private void t_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_hapusActionPerformed
    int selectedRow = tbl_data.getSelectedRow();
    
    // Validasi: pastikan baris dipilih
    if(selectedRow == -1){
        JOptionPane.showMessageDialog(this, "Pilih baris yang akan dihapus!");
        return;
    }

    // 2. Konfirmasi Hapus
    int confirm = JOptionPane.showConfirmDialog(this, 
            "Apakah Anda yakin ingin menghapus data ini?", 
            "Konfirmasi Hapus", 
            JOptionPane.YES_NO_OPTION);
    
    // Jika pengguna memilih YA (YES_OPTION)
    if (confirm == JOptionPane.YES_OPTION) {
        // Ambil ID Transaksi dari kolom 0
        String id_transaksi = tbl_data.getValueAt(selectedRow, 0).toString(); 

        try {
            // 3. SQL DELETE: Gunakan nama tabel cafeamax02 dan kolom id_transaksi
            String sql = "DELETE FROM cafeamax02 WHERE id_transaksi=?";
            
            try (PreparedStatement st = conn.prepareStatement(sql)) {
                st.setString(1, id_transaksi);
                
                int rowDelete = st.executeUpdate();

                if (rowDelete > 0) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
                    resetForm(); // Reset form dan nonaktifkan tombol
                    getData();   // Muat ulang tabel
                }
            }
        } catch (SQLException e) {
            // Logging error SQL
            java.util.logging.Logger.getLogger(CAFEAMAX.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
        }
    }
    }//GEN-LAST:event_t_hapusActionPerformed

    private void t_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_tambahActionPerformed
        String menu = t_menu.getText();
        String jumlah_pesanan_str = t_jumlah_pesanan.getText(); // Simpan sebagai String
        String harga_str = t_harga.getText();                 // Simpan sebagai String
    
    // --- Validasi Kekosongan ---
    if (menu.isEmpty() || jumlah_pesanan_str.isEmpty() || harga_str.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        // --- VALIDASI DAN KONVERSI ANGKA ---
        int jumlah_pesanan = Integer.parseInt(jumlah_pesanan_str); // Konversi String ke Integer
        int harga = Integer.parseInt(harga_str);                   // Konversi String ke Integer

        // --- Eksekusi SQL ---
        String sql = "INSERT INTO cafeamax02 (menu, jumlah_pesanan, harga) VALUES (?, ?, ?)";
        
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, menu);
            st.setInt(2, jumlah_pesanan); // Gunakan setInt untuk kolom INT
            st.setInt(3, harga);          // Gunakan setInt untuk kolom INT

            int rowInserted = st.executeUpdate();

            if (rowInserted > 0) {
                JOptionPane.showMessageDialog(this, "Data Berhasil Ditambahkan!");
                resetForm();
                getData();
            }
        }
    // Tangkap SQLException
    } catch (SQLException e) {
        java.util.logging.Logger.getLogger(CAFEAMAX.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
    
    // Tangkap NumberFormatException (jika input bukan angka)
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Kolom Jumlah Pesanan dan Harga harus berupa angka!", "Kesalahan Tipe Data", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_t_tambahActionPerformed

    private void tbl_dataMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_dataMouseClicked
        int selectedRow = tbl_data.getSelectedRow();
        if(selectedRow !=-1){
          String id_transaksi   = tbl_data.getValueAt(selectedRow, 0).toString();
          String menu           = tbl_data.getValueAt(selectedRow, 1).toString();
          String jumlah_pesanan = tbl_data.getValueAt(selectedRow, 2).toString();
          String harga          = tbl_data.getValueAt(selectedRow, 3).toString();

            t_id_transaksi.setText(id_transaksi);
            t_menu.setText(menu);
            t_jumlah_pesanan.setText(jumlah_pesanan);
            t_harga.setText(harga);
        }
        
        t_perbarui.setEnabled(true);    // Mengaktifkan tombol Hapus
        t_tambah.setEnabled(false);  // Menonaktifkan tombol Tambah (Karena sedang mode Edit/Perbarui)
        t_batal.setEnabled(true);
    }//GEN-LAST:event_tbl_dataMouseClicked

    private void t_perbaruiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_perbaruiActionPerformed
        int selectedRow = tbl_data.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih baris yang akan diperbarui!");
        return;
    }

    // Ambil ID dari tabel (kolom 0)
    String id = tbl_data.getValueAt(selectedRow, 0).toString();

    // Ambil input dari form
    String menu = t_menu.getText();
    String jumlah_pesanan = t_jumlah_pesanan.getText();
    String harga = t_harga.getText();

    // Validasi
    if (menu.isEmpty() || jumlah_pesanan.isEmpty() || harga.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        String sql = "UPDATE cafeamax02 SET menu=?, jumlah_pesanan=?, harga=? WHERE id_transaksi=?"; // ✅ Perbaikan: Mengganti 'id' menjadi 'id_transaksi'
            try (PreparedStatement st = conn.prepareStatement(sql)) {
                st.setString(1, menu);
                st.setString(2, jumlah_pesanan);
                st.setString(3, harga);
                st.setString(4, id);
                
                int rowUpdated = st.executeUpdate();
                if (rowUpdated > 0) {
                    JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");
                    resetForm();
                    getData();
                }   }

        } catch (HeadlessException | SQLException e) {
            Logger.getLogger(CAFEAMAX.class.getName()).log(Level.SEVERE, null, e);
           
        }
    }//GEN-LAST:event_t_perbaruiActionPerformed

    private void t_pencarianKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_t_pencarianKeyTyped
        // Ambil model tabel dan reset jumlah baris (kosongkan tabel)
    DefaultTableModel model = (DefaultTableModel) tbl_data.getModel();
    model.setRowCount(0); 

    // Ambil teks dari field pencarian
    String pencarian = t_pencarian.getText();

    try {
        // Query untuk mencari di kolom 'menu' DAN 'jumlah_pesanan' DAN 'harga'
        String sql = "SELECT * FROM cafeamax02 WHERE menu LIKE ? OR jumlah_pesanan LIKE ? OR harga LIKE ?";
        
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            // ParameterIndex dimulai dari 1
            st.setString(1, "%" + pencarian + "%");
            st.setString(2, "%" + pencarian + "%");
            st.setString(3, "%" + pencarian + "%");

            ResultSet rs = st.executeQuery();

            // Isi kembali tabel dengan hasil pencarian
            while (rs.next()) {
                // Pastikan nama kolom di database (cafeamax02) adalah 'id_transaksi', 'menu', dll.
                int id = rs.getInt("id_transaksi");
                String menu = rs.getString("menu");
                String jumlah_pesanan = rs.getString("jumlah_pesanan");
                String harga = rs.getString("harga");
                
                Object[] rowData = {id, menu, jumlah_pesanan, harga};
                model.addRow(rowData);
            }
            
            rs.close();
        }
    } catch (Exception e) {
        // Logging error SQL
        java.util.logging.Logger.getLogger(CAFEAMAX.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
    }
    }//GEN-LAST:event_t_pencarianKeyTyped

    private void t_pencarianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_t_pencarianMouseClicked
        t_pencarian.setText("");
    }//GEN-LAST:event_t_pencarianMouseClicked

    /**
     * @param args the command line arguments
     */
public static void main(String args[]) {

    /* Set the Nimbus look and feel */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Windows".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(CAFEAMAX.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(() -> {
        new CAFEAMAX().setVisible(true);
    });
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton t_batal;
    private javax.swing.JButton t_hapus;
    private javax.swing.JTextField t_harga;
    private javax.swing.JTextField t_id_transaksi;
    private javax.swing.JTextField t_jumlah_pesanan;
    private javax.swing.JTextField t_menu;
    private javax.swing.JTextField t_pencarian;
    private javax.swing.JButton t_perbarui;
    private javax.swing.JButton t_tambah;
    private javax.swing.JTable tbl_data;
    // End of variables declaration//GEN-END:variables

    private void resetForm() {
        t_id_transaksi.setText("");
        t_menu.setText("");
        t_jumlah_pesanan.setText("");
        t_harga.setText("");
    }

    private void nonaktifbutton() {
        t_perbarui.setEnabled(false); // Menonaktifkan tombol Perbarui
        
    }

    private void aktifbutton() {
        t_tambah.setEnabled(true); // Menonaktifkan tombol Perbarui
        t_batal.setEnabled(true);    // Menonaktifkan tombol Hapus
    }


}
