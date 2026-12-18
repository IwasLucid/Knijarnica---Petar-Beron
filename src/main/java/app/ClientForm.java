package app;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
    
    private static final String[] BOOK_COLUMNS = {"№", "Дата", "Книга", "Брой", "Сума", "Цена", "Наличност"};
    private static final String[] ORDER_COLUMNS = {"№", "Дата", "Книга", "Брой", "Сума"};
    
    private final DefaultTableModel model = new DefaultTableModel(BOOK_COLUMNS, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    
    private final DefaultTableModel orderModel = new DefaultTableModel(ORDER_COLUMNS, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    
    private final BookRepository bookRepo;
    private final OrderRepository orderRepo;
    private final Connect db;
    private final User user;
    private final List<Order> orders = new ArrayList<>();
    private final List<Book> books = new ArrayList<>();
    
    public ClientForm(Connect db, User user) {
        this.db = db;
        this.user = user;
        initComponents();
        tblBooks.setModel(model);
        tblOrders.setModel(orderModel);
        bookRepo = new BookRepository(db);
        orderRepo = new OrderRepository(db);
        fillGenres();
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
        lblGenre = new javax.swing.JLabel();
        cmbGenre = new javax.swing.JComboBox<>();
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

        lblGenre.setText("Жанр:");
        pnlSearch.add(lblGenre);

        cmbGenre.addActionListener(this::cmbGenreActionPerformed);
        pnlSearch.add(cmbGenre);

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
        new LoginForm(db).setVisible(true);
        dispose();        
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnBuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuyActionPerformed
        int row = tblBooks.getSelectedRow();
        int count = 0;

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Първо изберете книга.");
            return;
        }
        Book b = books.get(row);
        int answer = JOptionPane.showConfirmDialog(this,
                String.format("Да купя ли „%s“ за %.2f евро?", b.getTitle(), b.getPrice()),
                "Покупка", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (b.getQuantity() <= 0) {
                JOptionPane.showMessageDialog(this, "Книгата не е налична.",
                        "Внимание", JOptionPane.WARNING_MESSAGE);
                return;
            }
            b.setQuantity(b.getQuantity() - 1);
            bookRepo.update(b);
            count++;
            double total = b.getPrice() * count;
            String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            orderRepo.insert(new Order(user.getUserId(), b.getBookId(), count, total, now));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Грешка в базата", JOptionPane.ERROR_MESSAGE);
            return;
        }
        reload();
        JOptionPane.showMessageDialog(this, "Благодарим за покупката!");
    }//GEN-LAST:event_btnBuyActionPerformed

    private void btnCancelOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelOrderActionPerformed
        int row = tblOrders.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Първо изберете поръчка.");
            return;
        }
        Order o = orders.get(row);
        int answer = JOptionPane.showConfirmDialog(this,
                String.format("Да откажа ли поръчка №%d (%s)?", o.getOrderId(), o.getBookTitle()),
                "Отказ", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            orderRepo.delete(o.getOrderId());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Грешка в базата", JOptionPane.ERROR_MESSAGE);
            return;
        }
        reload();
    }//GEN-LAST:event_btnCancelOrderActionPerformed

    private void cmbGenreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbGenreActionPerformed
        if (cmbGenre.getSelectedItem() == null) {
            return;
        }
        reload();
    }//GEN-LAST:event_cmbGenreActionPerformed


    public void show(List<Book> data, List<Order> orders) {
        model.setRowCount(0);
        orderModel.setRowCount(0);
        books.clear();
        this.orders.clear();
        for (Book b : data) {
            if ("Всички".equals(cmbGenre.getSelectedItem())) {
                books.add(b);
                model.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(), b.getGenre(), b.getPublishYear(), b.getPrice(), b.getQuantity()});
            } else if (b.getGenre().equals(cmbGenre.getSelectedItem())) {
                books.add(b);
                model.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(), b.getGenre(), b.getPublishYear(), b.getPrice(), b.getQuantity()});
            }
        }
        for (Order o : orders) {
            this.orders.add(o);
            orderModel.addRow(new Object[]{o.getOrderId(), o.getOrderDate(), o.getBookTitle(), o.getQuantity(), o.getTotal()});
        }
    }
    
    private void fillGenres() {
        cmbGenre.removeAllItems();
        cmbGenre.addItem("Всички");
        try {
            for (String genre : bookRepo.loadGenres()) {
                cmbGenre.addItem(genre);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void reload() {
        try {
            String genre = (String) cmbGenre.getSelectedItem();
            List<Book> data;
            if (genre == null || genre.equals("Всички")) {
                data = bookRepo.loadAll();
            } else {
                data = bookRepo.loadByGenre(genre);
            }
            List<Order> orders = orderRepo.loadByUser(user.getUserId());
            show(data, orders);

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
    private javax.swing.JComboBox<String> cmbGenre;
    private javax.swing.JLabel lblBooks;
    private javax.swing.JLabel lblClock;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblGenre;
    private javax.swing.JLabel lblOrders;
    private javax.swing.JLabel lblPhoto;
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
    // End of variables declaration//GEN-END:variables
}
