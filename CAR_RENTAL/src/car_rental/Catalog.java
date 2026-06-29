/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package car_rental;
import static car_rental.connection.wmail;
import static car_rental.connection.wname;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.sql.*;
import java.util.Vector;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.sql.PreparedStatement;
import java.lang.NullPointerException;

/**
 *
 * @author Tiger
 */
public class Catalog extends javax.swing.JFrame {
    ConnectDB conn;
    public int numb_car;
    /**
     * Creates new form Catalog
     */
    public Catalog() {
        this.conn = new ConnectDB();     
        initComponents();
        txtlabel1.setText("WELCOME "+wname);
        PreparedStatement pst = null;
        ResultSet rs = null;
                
        String sql ="SELECT * FROM car";
        try {
            pst = conn.myconnection().prepareStatement(sql);
            //pst.setString(1,wmail); 

            rs = pst.executeQuery();
           
                while(rs.next()){
                brandlabel.setText(rs.getString("brand"));
                modellabel.setText(rs.getString("model"));
                powerlabel.setText(String.valueOf((rs.getInt("power"))+" CV"));
                colorlabel.setText(rs.getString("Color"));
                numbseatlabel.setText(String.valueOf((rs.getInt("Numb_seat"))+" SEAT"));
                kmlabel.setText(String.valueOf((rs.getInt("km"))));
                rentallabel.setText(String.valueOf((rs.getDouble("rental")+" £")));  
                rentallabel3.setText(String.valueOf((rs.getDouble("rental")*rs.getDouble("Discount_lvl"))+" £"));
                String path=String.valueOf(rs.getString("image_path"));
                ImageIcon im=new ImageIcon(path);
                image.setIcon(im);
                discount.setText(String.valueOf("- "+rs.getDouble("Discount_lvl")*100+" %"));
                
            }      
        }
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, ex);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        title1 = new javax.swing.JLabel();
        txtlabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        scroll = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        rentallabel = new javax.swing.JLabel();
        colorlabel = new javax.swing.JLabel();
        kmlabel = new javax.swing.JLabel();
        numbseatlabel = new javax.swing.JLabel();
        brandlabel = new javax.swing.JLabel();
        image = new javax.swing.JLabel();
        rentallabel1 = new javax.swing.JLabel();
        modellabel = new javax.swing.JLabel();
        rentallabel2 = new javax.swing.JLabel();
        rentallabel3 = new javax.swing.JLabel();
        powerlabel = new javax.swing.JLabel();
        createcar = new javax.swing.JButton();
        txtlabel1 = new javax.swing.JLabel();
        disconnect = new javax.swing.JButton();
        txtlabel2 = new javax.swing.JLabel();
        discount = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        title1.setBackground(new java.awt.Color(255, 255, 255));
        title1.setFont(new java.awt.Font("Gill Sans Ultra Bold Condensed", 0, 24)); // NOI18N
        title1.setForeground(new java.awt.Color(255, 0, 0));
        title1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        title1.setText("CAR RENTAL");
        title1.setToolTipText("");
        title1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        txtlabel.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        txtlabel.setForeground(new java.awt.Color(0, 204, 102));
        txtlabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        scroll.setBackground(new java.awt.Color(51, 51, 51));
        scroll.setBorder(new javax.swing.border.MatteBorder(null));

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));

        rentallabel.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        rentallabel.setForeground(new java.awt.Color(255, 255, 255));
        rentallabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        rentallabel.setText("price");

        colorlabel.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        colorlabel.setForeground(new java.awt.Color(255, 255, 255));
        colorlabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        colorlabel.setText("COLOR :");

        kmlabel.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        kmlabel.setForeground(new java.awt.Color(255, 255, 255));
        kmlabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        kmlabel.setText("KM :");

        numbseatlabel.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        numbseatlabel.setForeground(new java.awt.Color(255, 255, 255));
        numbseatlabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        numbseatlabel.setText("SEAT :");

        brandlabel.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        brandlabel.setForeground(new java.awt.Color(255, 255, 255));
        brandlabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        brandlabel.setText("BRAND MODEL ");

        image.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        image.setIcon(new javax.swing.ImageIcon(getClass().getResource("/car_rental/audi-q5-suv-green-2021.png"))); // NOI18N

        rentallabel1.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        rentallabel1.setForeground(new java.awt.Color(255, 255, 255));
        rentallabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        rentallabel1.setText("RENTAL :");

        modellabel.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        modellabel.setForeground(new java.awt.Color(255, 255, 255));
        modellabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        modellabel.setText("MODEL ");

        rentallabel2.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        rentallabel2.setForeground(new java.awt.Color(255, 255, 255));
        rentallabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        rentallabel2.setText("DISCOUNT PRICE :");

        rentallabel3.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        rentallabel3.setForeground(new java.awt.Color(255, 255, 255));
        rentallabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        rentallabel3.setText("price");

        powerlabel.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        powerlabel.setForeground(new java.awt.Color(255, 255, 255));
        powerlabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        powerlabel.setText("POWER");

        createcar.setBackground(new java.awt.Color(255, 255, 255));
        createcar.setFont(new java.awt.Font("MV Boli", 1, 18)); // NOI18N
        createcar.setForeground(new java.awt.Color(0, 0, 255));
        createcar.setText("RENT THIS CAR");
        createcar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                createcarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(image, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(206, 206, 206)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(brandlabel, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(modellabel, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(powerlabel, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(colorlabel, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(kmlabel, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(numbseatlabel)
                            .addComponent(rentallabel1))
                        .addComponent(rentallabel, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(rentallabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(rentallabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(createcar)))
                .addContainerGap(41, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(brandlabel)
                            .addComponent(modellabel))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(colorlabel)
                            .addComponent(powerlabel))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(kmlabel)
                            .addComponent(numbseatlabel))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rentallabel)
                            .addComponent(rentallabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rentallabel3)
                            .addComponent(rentallabel2)
                            .addComponent(createcar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(58, 58, 58))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(image, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout scrollLayout = new javax.swing.GroupLayout(scroll);
        scroll.setLayout(scrollLayout);
        scrollLayout.setHorizontalGroup(
            scrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(scrollLayout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(1322, Short.MAX_VALUE))
        );
        scrollLayout.setVerticalGroup(
            scrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(scrollLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(377, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(scroll);

        txtlabel1.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        txtlabel1.setForeground(new java.awt.Color(51, 51, 255));
        txtlabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtlabel1.setText("CATALOG");

        disconnect.setBackground(new java.awt.Color(255, 255, 255));
        disconnect.setFont(new java.awt.Font("MV Boli", 1, 18)); // NOI18N
        disconnect.setForeground(new java.awt.Color(204, 0, 0));
        disconnect.setText("DISCONNECT");
        disconnect.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                disconnectActionPerformed(evt);
            }
        });

        txtlabel2.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        txtlabel2.setForeground(new java.awt.Color(51, 51, 255));
        txtlabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtlabel2.setText("DISCOUNT RATE : ");

        discount.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        discount.setForeground(new java.awt.Color(0, 51, 255));
        discount.setText("jLabel1");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(title1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(264, 264, 264)
                        .addComponent(txtlabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtlabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(discount, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(99, 99, 99)
                        .addComponent(txtlabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 468, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 196, Short.MAX_VALUE)
                        .addComponent(disconnect)))
                .addContainerGap())
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(title1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtlabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(discount)
                    .addComponent(txtlabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(disconnect, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtlabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 644, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void disconnectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_disconnectActionPerformed
        // TODO add your handling code here:
        connection C= new connection();
        C.setVisible(true);
        dispose();
    }//GEN-LAST:event_disconnectActionPerformed

    private void createcarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createcarActionPerformed
        // TODO add your handling code here:
        selectedpay_car ="";
        dispose();
        renting C = new renting();
        C.setVisible(true);
    }//GEN-LAST:event_createcarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[])  {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Catalog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Catalog().setVisible(true);
            }
        });       
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel brandlabel;
    private javax.swing.JLabel colorlabel;
    private javax.swing.JButton createcar;
    private javax.swing.JButton disconnect;
    private javax.swing.JLabel discount;
    private javax.swing.JLabel image;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel kmlabel;
    private javax.swing.JLabel modellabel;
    private javax.swing.JLabel numbseatlabel;
    private javax.swing.JLabel powerlabel;
    private javax.swing.JLabel rentallabel;
    private javax.swing.JLabel rentallabel1;
    private javax.swing.JLabel rentallabel2;
    private javax.swing.JLabel rentallabel3;
    private javax.swing.JPanel scroll;
    private javax.swing.JLabel title1;
    private javax.swing.JLabel txtlabel;
    private javax.swing.JLabel txtlabel1;
    private javax.swing.JLabel txtlabel2;
    // End of variables declaration//GEN-END:variables
    public static String selectedpay_car;
}
