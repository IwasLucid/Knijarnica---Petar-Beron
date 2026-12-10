package app;

/**
 *
 * @author dimitar
 */
public class ClientForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ClientForm.class.getName());

    public ClientForm() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        pnlHeader = new javax.swing.JPanel();
        lblPhoto = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        pnlSearch = new javax.swing.JPanel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        lblGenre = new javax.swing.JLabel();
        cmbGenre = new javax.swing.JComboBox<>();
        btnSearch = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlTop.setLayout(new java.awt.BorderLayout());

        pnlHeader.setLayout(new java.awt.BorderLayout(12, 0));
        pnlHeader.add(lblPhoto, java.awt.BorderLayout.WEST);

        lblWelcome.setText("Добре дошли");
        pnlHeader.add(lblWelcome, java.awt.BorderLayout.CENTER);

        btnLogout.setText("Изход от профила");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);
        pnlHeader.add(btnLogout, java.awt.BorderLayout.EAST);

        pnlTop.add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlSearch.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 5));

        lblSearch.setText("Заглавие или автор:");
        pnlSearch.add(lblSearch);

        txtSearch.setColumns(18);
        txtSearch.addActionListener(this::txtSearchActionPerformed);
        pnlSearch.add(txtSearch);

        lblGenre.setText("Жанр:");
        pnlSearch.add(lblGenre);
        pnlSearch.add(cmbGenre);

        btnSearch.setText("Търси");
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        pnlSearch.add(btnSearch);

        pnlTop.add(pnlSearch, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlTop, java.awt.BorderLayout.NORTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        
    }//GEN-LAST:event_btnSearchActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ClientForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbGenre;
    private javax.swing.JLabel lblGenre;
    private javax.swing.JLabel lblPhoto;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
