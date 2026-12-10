package app;

import com.formdev.flatlaf.FlatLightLaf;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author dimitar
 */
public class ClientForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ClientForm.class.getName());
    private static final String[] COLUMNS = {"№", "Дата", "Книга", "Брой", "Сума", "Цена", "Наличност"};
    private final DefaultTableModel model = new DefaultTableModel(COLUMNS, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final BookRepository bookRepo;
    private final Connect db;
    
    public ClientForm(Connect db) {
        this.db = db;
        initComponents();
        tblBooks.setModel(model);
        bookRepo = new BookRepository(db);
        reload();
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
        pnlTables = new javax.swing.JPanel();
        pnlBooks = new javax.swing.JPanel();
        lblBooks = new javax.swing.JLabel();
        scrBooks = new javax.swing.JScrollPane();
        tblBooks = new javax.swing.JTable();
        pnlBuy = new javax.swing.JPanel();
        btnBuy = new javax.swing.JButton();
        pnlOrders = new javax.swing.JPanel();
        lblOrders = new javax.swing.JLabel();
        scrOrders = new javax.swing.JScrollPane();
        tblOrders = new javax.swing.JTable();
        pnlOrderButtons = new javax.swing.JPanel();
        btnCancelOrder = new javax.swing.JButton();
        pnlStatus = new javax.swing.JPanel();
        lblCount = new javax.swing.JLabel();
        lblClock = new javax.swing.JLabel();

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

        pnlTables.setLayout(new java.awt.BorderLayout());

        pnlBooks.setLayout(new java.awt.BorderLayout(0, 5));

        lblBooks.setText("Книги");
        pnlBooks.add(lblBooks, java.awt.BorderLayout.NORTH);

        scrBooks.setViewportView(tblBooks);

        pnlBooks.add(scrBooks, java.awt.BorderLayout.CENTER);

        pnlBuy.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 5));

        btnBuy.setText("Купи избраната книга");
        btnBuy.addActionListener(this::btnBuyActionPerformed);
        pnlBuy.add(btnBuy);

        pnlBooks.add(pnlBuy, java.awt.BorderLayout.SOUTH);

        pnlTables.add(pnlBooks, java.awt.BorderLayout.CENTER);

        pnlOrders.setLayout(new java.awt.BorderLayout(0, 5));

        lblOrders.setText("Моите поръчки");
        pnlOrders.add(lblOrders, java.awt.BorderLayout.NORTH);

        scrOrders.setViewportView(tblOrders);

        pnlOrders.add(scrOrders, java.awt.BorderLayout.CENTER);

        pnlOrderButtons.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 5));

        btnCancelOrder.setText("Откажи избраната поръчка");
        btnCancelOrder.addActionListener(this::btnCancelOrderActionPerformed);
        pnlOrderButtons.add(btnCancelOrder);

        pnlOrders.add(pnlOrderButtons, java.awt.BorderLayout.SOUTH);

        pnlTables.add(pnlOrders, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(pnlTables, java.awt.BorderLayout.CENTER);

        pnlStatus.setLayout(new java.awt.BorderLayout(10, 0));

        lblCount.setText("Книги: 0");
        pnlStatus.add(lblCount, java.awt.BorderLayout.WEST);
        pnlStatus.add(lblClock, java.awt.BorderLayout.EAST);

        getContentPane().add(pnlStatus, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnBuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuyActionPerformed
        
    }//GEN-LAST:event_btnBuyActionPerformed

    private void btnCancelOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelOrderActionPerformed
        
    }//GEN-LAST:event_btnCancelOrderActionPerformed

    public static void main(String args[]) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> {
            Path file = Path.of("bookstore.db");
            if (!Files.exists(file)) {
                JOptionPane.showMessageDialog(null,
                        "Няма файл с база:\n" + file.toAbsolutePath(),
                        "Грешка при стартиране", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Connect db;
            try {
                db = new Connect();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null,
                        "Няма връзка с базата.\n" + ex.getMessage(),
                        "Грешка при стартиране", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Runtime.getRuntime().addShutdownHook(new Thread(() -> db.close()));
            new ClientForm(db).setVisible(true);
        });
    }

    public void show(List<Book> data) {
        model.setRowCount(0);
        for(Book b : data) {
            model.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(), b.getGenre(), b.getPublishYear(), b.getPrice(), b.getQuantity()});
        }
    }
    
    private void reload() {
        try {
            List<Book> data = bookRepo.loadAll();
            show(data);

            if (data.isEmpty()) {
                lblCount.setText("Показани: 0 от " + data.size());
            } else {
                lblCount.setText("Показани книги: " + data.size());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuy;
    private javax.swing.JButton btnCancelOrder;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbGenre;
    private javax.swing.JLabel lblBooks;
    private javax.swing.JLabel lblClock;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblGenre;
    private javax.swing.JLabel lblOrders;
    private javax.swing.JLabel lblPhoto;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlBooks;
    private javax.swing.JPanel pnlBuy;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlOrderButtons;
    private javax.swing.JPanel pnlOrders;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JPanel pnlStatus;
    private javax.swing.JPanel pnlTables;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JScrollPane scrBooks;
    private javax.swing.JScrollPane scrOrders;
    private javax.swing.JTable tblBooks;
    private javax.swing.JTable tblOrders;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
