
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;

/**
 *
 * @author ADVAN
 */
public class tb_user extends javax.swing.JFrame {
    private Statement St;
    private ResultSet Rs;
    private String sql="";
    
    /**
     * Creates new form tb_user
     */
    public tb_user(){
        initComponents();
        koneksiDatabase();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
                   
public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new tb_user().setVisible(true); // jalankan form utama
        }
    });
}

private Connection Con;

private void koneksiDatabase() {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/POS_db", 
                "root", 
                "");
        JOptionPane.showMessageDialog(null, "Koneksi Berhasil");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + e.getMessage());
    }
}
public void buatTabelBarang() {
    try {
        java.sql.Statement stmt = Con.createStatement();
        String sql = "CREATE TABLE IF NOT EXISTS tb_barang ("
                   + "id_barang INT AUTO_INCREMENT PRIMARY KEY, "
                   + "nama_barang VARCHAR(100), "
                   + "harga INT, "
                   + "stok INT)";
        stmt.executeUpdate(sql);
        JOptionPane.showMessageDialog(null, "Tabel Barang berhasil dibuat!");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }
}



    private void buatTabelUser() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }




} // <--- penutup class tb_user

