import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException; // Import for explicit SQL Exception handling
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils; // Required library for JTable population
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Customers extends javax.swing.JFrame {

    // Database connection variables (Class-level)
    Connection Con = null;
    Statement St = null;
    ResultSet Rs = null;
    
    // Variable to hold the primary key (customer_id) of the selected row
    int Key = 0;

    public Customers() {
        initComponents();
        ConnectDb(); // Establish database connection
        DisplayCustomers(); // Load customer data into the table

        // Add a MouseListener to the table to handle row clicks
        tblCustomerInfo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                CustomerTableMouseClicked(e);
            }
        });
    }
    
    // --- Database Connection Method ---
    private void ConnectDb() {
        try {
            // Ensure you have the MySQL Connector/J driver in your project path
            Con = DriverManager.getConnection("jdbc:mysql://localhost:3306/pos_db", "root", "");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database connection failed: " + e.getMessage());
        }
    }
    
    // --- Close Database Connection for Cleanup ---
    private void CloseDbConnection() {
        try {
            if (Rs != null) Rs.close();
            if (St != null) St.close();
            if (Con != null) Con.close();
        } catch (SQLException e) {
            // Ignore errors on closing
        }
    }
    
    // --- Display Customers in JTable ---
    private void DisplayCustomers() {
        try {
            // Note: We use St and Rs here, which are class variables, so they only close 
            // when CloseDbConnection is called (e.g., on application exit).
            // A safer approach is to use local variables, but we follow your pattern.
            St = Con.createStatement();
            Rs = St.executeQuery("SELECT customer_id as ID, customer_name as Name, customer_address as Address, customer_phone as Phone FROM customers");
            tblCustomerInfo.setModel(DbUtils.resultSetToTableModel(Rs));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to display customers: " + e.getMessage());
        }
    }
    
    // --- Clear Input Fields ---
    private void ClearFields() {
        txtCustomerName.setText("");
        txtAddress.setText("");
        txtPhoneNumber.setText("");
        Key = 0; // Reset the selected key, making next "Save" an INSERT
    }

    // --- Handle mouse click on the customer table ---
    private void CustomerTableMouseClicked(java.awt.event.MouseEvent evt) { 
        DefaultTableModel model = (DefaultTableModel) tblCustomerInfo.getModel();
        int MyIndex = tblCustomerInfo.getSelectedRow();
        
        // Check if a row is actually selected
        if (MyIndex != -1) {
            try {
                // Get the ID (Primary Key, should not be null)
                Key = Integer.parseInt(model.getValueAt(MyIndex, 0).toString());

                // Get Name, Address, and Phone, checking for null values
                Object nameValue = model.getValueAt(MyIndex, 1);
                Object addressValue = model.getValueAt(MyIndex, 2);
                Object phoneValue = model.getValueAt(MyIndex, 3);

                // Set text fields, using an empty string "" if the value from the table is null
                txtCustomerName.setText(nameValue == null ? "" : nameValue.toString());
                txtAddress.setText(addressValue == null ? "" : addressValue.toString());
                txtPhoneNumber.setText(phoneValue == null ? "" : phoneValue.toString());
            } catch (NumberFormatException e) {
                // Handle case where customer_id might not be a valid integer
                Key = 0;
            }
        }
    }
    
    // ************************************************************
    // *** FIX FOR REDLINE ERROR: MISSING txtAddressActionPerformed ***
    // ************************************************************
    private void txtAddressActionPerformed(java.awt.event.ActionEvent evt) {
        // Intentionally empty method to satisfy the component's action listener.
    }
    
    // ************************************************************
    // *** Generated Code (initComponents) - DO NOT MODIFY ***
    // ************************************************************
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCustomerName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtPhoneNumber = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCustomerInfo = new javax.swing.JTable();
        btnSave = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        txtAddress = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        btnProduct = new javax.swing.JButton();
        btnCustomer = new javax.swing.JButton();
        btnSupplier = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(0, 0, 0));

        jLabel9.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Point of Sale");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(293, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(256, 256, 256))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel9)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(382, 0, -1, -1));

        jLabel1.setFont(new java.awt.Font("Algerian", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 22, 22));
        jLabel1.setText("P.O.S");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(87, 0, -1, -1));

        jLabel2.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 14)); // NOI18N
        jLabel2.setText("Customer Name");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 104, -1, 17));

        txtCustomerName.setFont(new java.awt.Font("Arial Rounded MT Bold", 2, 14)); // NOI18N
        jPanel1.add(txtCustomerName, new org.netbeans.lib.awtextra.AbsoluteConstraints(44, 127, 280, -1));

        jLabel3.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 14)); // NOI18N
        jLabel3.setText("Address");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 164, -1, -1));

        jLabel5.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 14)); // NOI18N
        jLabel5.setText("Phone");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 271, -1, -1));

        txtPhoneNumber.setFont(new java.awt.Font("Arial Rounded MT Bold", 2, 14)); // NOI18N
        txtPhoneNumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPhoneNumberActionPerformed(evt);
            }
        });
        jPanel1.add(txtPhoneNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(44, 296, 280, -1));

        jLabel7.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 14)); // NOI18N
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(28, 442, -1, -1));

        tblCustomerInfo.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblCustomerInfo);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(354, 127, 666, 414));

        btnSave.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        btnSave.setForeground(new java.awt.Color(0, 0, 255));
        btnSave.setText("Save");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        jPanel1.add(btnSave, new org.netbeans.lib.awtextra.AbsoluteConstraints(39, 491, -1, -1));

        btnEdit.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        btnEdit.setForeground(new java.awt.Color(0, 0, 255));
        btnEdit.setText("Edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });
        jPanel1.add(btnEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 491, 64, -1));

        btnDelete.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(0, 0, 255));
        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        jPanel1.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(235, 491, -1, -1));

        txtAddress.setFont(new java.awt.Font("Arial Rounded MT Bold", 2, 14)); // NOI18N
        txtAddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAddressActionPerformed(evt);
            }
        });
        jPanel1.add(txtAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(44, 191, 280, 74));

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Arial", 3, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(327, 12, 64, -1));

        jLabel12.setFont(new java.awt.Font("Arial", 3, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(452, 12, -1, -1));

        btnProduct.setText("Product");
        btnProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProductActionPerformed(evt);
            }
        });
        jPanel2.add(btnProduct, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 12, -1, -1));

        btnCustomer.setText("Billings");
        btnCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCustomerActionPerformed(evt);
            }
        });
        jPanel2.add(btnCustomer, new org.netbeans.lib.awtextra.AbsoluteConstraints(136, 12, -1, -1));

        btnSupplier.setText("Supplier");
        btnSupplier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSupplierActionPerformed(evt);
            }
        });
        jPanel2.add(btnSupplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(247, 12, -1, -1));

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        jPanel2.add(btnLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 10, -1, -1));



        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 70, -1, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1085, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // ************************************************************
    // *** Working Action Listeners ***
    // ************************************************************

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtCustomerName.getText().isEmpty() || txtAddress.getText().isEmpty() || txtPhoneNumber.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Missing Information. Please fill all fields.");
            return; // Stop the process if fields are empty
        }

        PreparedStatement Pst = null;

        // 2. Decide whether to INSERT a new record (Key == 0) or UPDATE an existing one (Key != 0)
        if (Key == 0) {
            // --- THIS IS A NEW CUSTOMER (INSERT) ---
            try {
                String query = "INSERT INTO customers (customer_name, customer_address, customer_phone) VALUES (?, ?, ?)";
                Pst = Con.prepareStatement(query);
                Pst.setString(1, txtCustomerName.getText());
                Pst.setString(2, txtAddress.getText());
                Pst.setString(3, txtPhoneNumber.getText());
                int row = Pst.executeUpdate();

                if (row > 0) {
                    JOptionPane.showMessageDialog(this, "Customer Saved Successfully!");
                    DisplayCustomers(); // Refresh the table with the new data
                    ClearFields();
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error saving customer: " + e.getMessage());
            } finally {
                try { if (Pst != null) Pst.close(); } catch (SQLException ex) { } // Close resource
            }
        } else {
            // --- THIS IS AN EXISTING CUSTOMER (UPDATE) ---
            try {
                String query = "UPDATE customers SET customer_name=?, customer_address=?, customer_phone=? WHERE customer_id=?";
                Pst = Con.prepareStatement(query);
                Pst.setString(1, txtCustomerName.getText());
                Pst.setString(2, txtAddress.getText());
                Pst.setString(3, txtPhoneNumber.getText());
                Pst.setInt(4, Key); // Use the Key to identify which customer to update
                int row = Pst.executeUpdate();
                
                if (row > 0) {
                    JOptionPane.showMessageDialog(this, "Customer Updated Successfully!");
                    DisplayCustomers(); // Refresh the table to show the changes
                    ClearFields();
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error updating customer: " + e.getMessage());
            } finally {
                try { if (Pst != null) Pst.close(); } catch (SQLException ex) { } // Close resource
            }
        }
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        // NOTE: The btnSaveActionPerformed method above already handles the UPDATE logic
        // when a row is selected (Key != 0). This method is redundant but we'll implement
        // it for a dedicated "Edit" button action.
        
        if (Key == 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer to edit.");
            return;
        } 
        
        if (txtCustomerName.getText().isEmpty() || txtAddress.getText().isEmpty() || txtPhoneNumber.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Missing Information. Please fill all fields.");
            return;
        } 
        
        PreparedStatement Pst = null;
        try {
            String query = "UPDATE customers SET customer_name=?, customer_address=?, customer_phone=? WHERE customer_id=?";
            Pst = Con.prepareStatement(query);
            Pst.setString(1, txtCustomerName.getText());
            Pst.setString(2, txtAddress.getText());
            Pst.setString(3, txtPhoneNumber.getText());
            Pst.setInt(4, Key);
            int row = Pst.executeUpdate();
            
            if (row > 0) {
                JOptionPane.showMessageDialog(this, "Customer Updated Successfully!");
                DisplayCustomers();
                ClearFields();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating customer: " + e.getMessage());
        } finally {
            try { if (Pst != null) Pst.close(); } catch (SQLException ex) { } // Close resource
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        if (Key == 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer to delete.");
            return;
        } 
        
        PreparedStatement Pst = null;
        try {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this customer?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String query = "DELETE FROM customers WHERE customer_id=?";
                Pst = Con.prepareStatement(query);
                Pst.setInt(1, Key);
                int row = Pst.executeUpdate();
                
                if (row > 0) {
                    JOptionPane.showMessageDialog(this, "Customer Deleted Successfully!");
                    DisplayCustomers();
                    ClearFields();
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting customer: " + e.getMessage());
        } finally {
            try { if (Pst != null) Pst.close(); } catch (SQLException ex) { } // Close resource
        }
    }



    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        // Login.java exists
        new Login().setVisible(true);
        this.dispose();
    }

    private void btnSupplierActionPerformed(java.awt.event.ActionEvent evt) {
        //Assuming Supplier.java exists
        new Supplier().setVisible(true);
        this.dispose();
    }

    private void btnCustomerActionPerformed(java.awt.event.ActionEvent evt) {
        // Already on the Customers screen, no action needed.
        new Billings().setVisible(true);
        this.dispose();
    }

    private void btnProductActionPerformed(java.awt.event.ActionEvent evt) {
        // Assuming Product.java exists
        new Product().setVisible(true);
        this.dispose();
    }
    
    // --- Text Field Actions ---
    private void txtPhoneNumberActionPerformed(java.awt.event.ActionEvent evt) {
        // Placeholder method
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Customers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Ensure the database connection is closed when the application exits
                Customers frame = new Customers();
                frame.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); 
                frame.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                        frame.CloseDbConnection();
                    }
                });
                frame.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                   
                 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCustomer;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnProduct;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSupplier;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCustomerInfo;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtCustomerName;
    private javax.swing.JTextField txtPhoneNumber;
    // End of variables declaration//GEN-END:variables
}