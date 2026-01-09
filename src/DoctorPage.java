import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DoctorPage extends javax.swing.JFrame {
    
    public DoctorPage() {
        //jangan dihapus
        initComponents();
        this.setLocationRelativeTo(null); 
        this.setResizable(false); 
        populateTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel5 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        InfoPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        NameField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        PhoneField = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        EmailField = new javax.swing.JTextField();
        SaveButton = new javax.swing.JButton();
        SearchButton = new javax.swing.JButton();
        EditButton = new javax.swing.JButton();
        RefreshButton = new javax.swing.JButton();
        DeleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        SpecComboBox = new javax.swing.JComboBox<>();
        TitleLabel = new javax.swing.JLabel();
        HomeLabel = new javax.swing.JLabel();
        ResultPanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelDokter = new javax.swing.JTable();

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 204, 102));

        jPanel1.setBackground(new java.awt.Color(255, 204, 102));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        InfoPanel.setBackground(new java.awt.Color(255, 255, 255));
        InfoPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 5, true));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("DOCTOR INFO");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("NAME");

        NameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NameFieldActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("SPECIALITY");

        PhoneField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PhoneFieldActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("PHONE");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("EMAIL");

        EmailField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EmailFieldActionPerformed(evt);
            }
        });

        SaveButton.setBackground(new java.awt.Color(153, 204, 0));
        SaveButton.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        SaveButton.setText("SAVE");
        SaveButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveButtonActionPerformed(evt);
            }
        });

        SearchButton.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        SearchButton.setText("SEARCH");
        SearchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchButtonActionPerformed(evt);
            }
        });

        EditButton.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        EditButton.setText("EDIT");
        EditButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EditButtonActionPerformed(evt);
            }
        });

        RefreshButton.setFont(new java.awt.Font("Tw Cen MT", 0, 13)); // NOI18N
        RefreshButton.setText("REFRESH");
        RefreshButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RefreshButtonActionPerformed(evt);
            }
        });

        DeleteButton.setBackground(new java.awt.Color(255, 153, 153));
        DeleteButton.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        DeleteButton.setText("DELETE");
        DeleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteButtonActionPerformed(evt);
            }
        });

        clearButton.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        clearButton.setText("CLEAR");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });

        SpecComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "Sp.A.", "Sp.PD.", "Sp.B.", "Sp.M.", "Sp.N.", "Sp.U.", "Sp.PA.", "Sp.OG.", "Sp.THT.", "Sp.P.", "Sp.KK.", "Sp.KJ." }));
        SpecComboBox.setBorder(null);
        SpecComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SpecComboBoxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout InfoPanelLayout = new javax.swing.GroupLayout(InfoPanel);
        InfoPanel.setLayout(InfoPanelLayout);
        InfoPanelLayout.setHorizontalGroup(
            InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoPanelLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoPanelLayout.createSequentialGroup()
                        .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(SaveButton, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
                            .addComponent(clearButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(RefreshButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(SearchButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(DeleteButton, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
                            .addComponent(EditButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(InfoPanelLayout.createSequentialGroup()
                        .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6)
                            .addComponent(jLabel9))
                        .addGap(22, 22, 22)
                        .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(PhoneField)
                                .addComponent(NameField)
                                .addComponent(EmailField)
                                .addComponent(SpecComboBox, 0, 183, Short.MAX_VALUE)))))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        InfoPanelLayout.setVerticalGroup(
            InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(NameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(SpecComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(PhoneField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(EmailField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveButton)
                    .addComponent(SearchButton)
                    .addComponent(EditButton))
                .addGap(18, 18, 18)
                .addGroup(InfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(DeleteButton)
                    .addComponent(RefreshButton)
                    .addComponent(clearButton))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        TitleLabel.setFont(new java.awt.Font("Tw Cen MT", 3, 60)); // NOI18N
        TitleLabel.setForeground(new java.awt.Color(202, 93, 13));
        TitleLabel.setText("DOCTOR");

        HomeLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logo-kuningSmall.png"))); // NOI18N
        HomeLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                HomeLabelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(InfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(HomeLabel)
                        .addGap(30, 30, 30)
                        .addComponent(TitleLabel)))
                .addContainerGap(44, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(HomeLabel))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(TitleLabel)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(InfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        ResultPanel.setBackground(new java.awt.Color(255, 255, 255));
        ResultPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 5, true));

        tabelDokter.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        tabelDokter.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID DOCTOR", "NAME", "SPECIALITY", "PHONE", "EMAIL"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelDokter.setSelectionBackground(new java.awt.Color(255, 204, 102));
        tabelDokter.setShowVerticalLines(true);
        tabelDokter.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tabelDokter);

        javax.swing.GroupLayout ResultPanelLayout = new javax.swing.GroupLayout(ResultPanel);
        ResultPanel.setLayout(ResultPanelLayout);
        ResultPanelLayout.setHorizontalGroup(
            ResultPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 623, Short.MAX_VALUE)
        );
        ResultPanelLayout.setVerticalGroup(
            ResultPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 414, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(ResultPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 53, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(117, 117, 117)
                .addComponent(ResultPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void populateTable() {
        DefaultTableModel model = (DefaultTableModel) tabelDokter.getModel();
        model.setRowCount(0); 

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospitaldb", "root", "mysql")) {

            String sql = "SELECT * FROM dokter"; 
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    Object[] row = {
                        rs.getInt("id_dokter"),
                        rs.getString("nama"),
                        rs.getString("spesialis"),
                        rs.getString("no_telp"),
                        rs.getString("email")
                    };
                    model.addRow(row);
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage());
        }
    }
    public void clearData(){
        NameField.setText("");
        SpecComboBox.setSelectedIndex(0);
        PhoneField.setText("");
        EmailField.setText("");
    }
    
    private void NameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NameFieldActionPerformed

    }//GEN-LAST:event_NameFieldActionPerformed

    private void HomeLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeLabelMouseClicked
        Home homeFrame = new Home();
        this.setVisible(false);
        homeFrame.setVisible(true);
    }//GEN-LAST:event_HomeLabelMouseClicked
    private int selectedDoctorId = -1; 
    private void SaveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveButtonActionPerformed
     String name = NameField.getText().trim();
    String speciality = SpecComboBox.getSelectedItem().toString().trim();
    String telephone = PhoneField.getText().trim();
    String email = EmailField.getText().trim();

    // Validasi data, jika ada yang kosong
    if (name.isEmpty() || speciality.isEmpty() || telephone.isEmpty() || email.isEmpty()) {
        JOptionPane.showMessageDialog(this, "All fields must be filled in!", "Input Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        Doctor doctor = new Doctor();
        doctor.setNama(name);
        doctor.setSpesialis(speciality);
        doctor.setNoTelp(telephone);
        doctor.setEmail(email);

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitaldb", "root", "mysql")) {
            if (selectedDoctorId == -1) {
                // Menyimpan data dokter baru ke database
                String sql = "INSERT INTO dokter (nama, spesialis, no_telp, email) "
                        + "VALUES (?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, doctor.getNama());
                    stmt.setString(2, doctor.getSpesialis());
                    stmt.setString(3, doctor.getNoTelp());
                    stmt.setString(4, doctor.getEmail());

                    int rowsInserted = stmt.executeUpdate();
                    if (rowsInserted > 0) {
                        JOptionPane.showMessageDialog(this, "Data saved successfully!");
                        populateTable();  
                        clearData(); 
                    }
                }
            } else {
                // Memperbarui data dokter yang sudah ada
                String sql = "UPDATE dokter SET nama = ?, spesialis = ?, no_telp = ?, email = ? "
                        + "WHERE id_dokter = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, doctor.getNama());
                    stmt.setString(2, doctor.getSpesialis());
                    stmt.setString(3, doctor.getNoTelp());
                    stmt.setString(4, doctor.getEmail());
                    stmt.setInt(5, selectedDoctorId); 

                    int rowsUpdated = stmt.executeUpdate();
                    if (rowsUpdated > 0) {
                        JOptionPane.showMessageDialog(this, "Data updated successfully!");
                        populateTable();  
                        clearData();  
                        selectedDoctorId = -1;  // Reset after update
                    }
                }
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error saving/updating data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_SaveButtonActionPerformed

    private void SearchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchButtonActionPerformed
    String name = NameField.getText().trim();  
    String spec = SpecComboBox.getSelectedItem().toString().trim();
    String phone = PhoneField.getText().trim();  
    String email = EmailField.getText().trim(); 
    

    if (name.isEmpty() && spec.isEmpty() &&  phone.isEmpty() && email.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in at least one field.", "Input Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitaldb", "root", "mysql")) {

        
        String sql = "SELECT * FROM dokter WHERE 1=1"; 

        
        if (!name.isEmpty()) {
            sql += " AND nama LIKE ?";
        }
        if (!spec.isEmpty()) {
            sql += " AND spesialis LIKE ?";
        }
        if (!phone.isEmpty()) {
            sql += " AND no_telp LIKE ?";
        }
        if (!email.isEmpty()) {
            sql += " AND email LIKE ?";
        }

        
        PreparedStatement stmt = conn.prepareStatement(sql);

       
        int paramIndex = 1;
        if (!name.isEmpty()) {
            stmt.setString(paramIndex++, "%" + name + "%");
        }
        if(!spec.isEmpty()){
            stmt.setString(paramIndex++, "%" + spec + "%");
        }
        if (!phone.isEmpty()) {
            stmt.setString(paramIndex++, "%" + phone + "%");
        }
        if (!email.isEmpty()) {
            stmt.setString(paramIndex++, "%" + email + "%");
        }

        
        ResultSet rs = stmt.executeQuery();

        DefaultTableModel model = (DefaultTableModel) tabelDokter.getModel();
        model.setRowCount(0); 

        while (rs.next()) {
            int id = rs.getInt("id_dokter");
            String doctorName = rs.getString("nama");
            String doctorSpec = rs.getString("spesialis");
            String doctorPhone = rs.getString("no_telp");
            String doctorEmail = rs.getString("email");

            model.addRow(new Object[]{id, doctorName, doctorSpec, doctorPhone, doctorEmail});
        }

        rs.close();
        stmt.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_SearchButtonActionPerformed

    private void RefreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RefreshButtonActionPerformed
        populateTable();
    }//GEN-LAST:event_RefreshButtonActionPerformed

    private void EditButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditButtonActionPerformed
        int selectedRow = tabelDokter.getSelectedRow();  

        if (selectedRow != -1) {

            selectedDoctorId = (int) tabelDokter.getValueAt(selectedRow, 0);
            String name = (String) tabelDokter.getValueAt(selectedRow, 1);
            String speciality = (String) tabelDokter.getValueAt(selectedRow, 2);
            String telephone = (String) tabelDokter.getValueAt(selectedRow, 3);
            String email = (String) tabelDokter.getValueAt(selectedRow, 4);

            NameField.setText(name);
            SpecComboBox.setSelectedItem(speciality);
            PhoneField.setText(telephone);
            EmailField.setText(email);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a row to edit.", "Edit Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_EditButtonActionPerformed

    private void DeleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteButtonActionPerformed
       
       int selectedRow = tabelDokter.getSelectedRow();  

       if (selectedRow != -1) {
           int id = (int) tabelDokter.getValueAt(selectedRow, 0);  

          
           int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", 
                                                        "Delete Confirmation", JOptionPane.YES_NO_OPTION);

           if (confirm == JOptionPane.YES_OPTION) {
               try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitaldb", "root", "mysql")) {
                   String sql = "DELETE FROM dokter WHERE id_dokter = ?";
                   try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                       stmt.setInt(1, id);
                       int rowsDeleted = stmt.executeUpdate();
                       if (rowsDeleted > 0) {
                           JOptionPane.showMessageDialog(this, "Data deleted successfully!");
                           populateTable();  
                       }
                   }
               } catch (SQLException e) {
                   JOptionPane.showMessageDialog(this, "Error deleting data: " + e.getMessage());
               }
           }
       } else {
           JOptionPane.showMessageDialog(this, "Please select a row to delete.", "Delete Error", JOptionPane.WARNING_MESSAGE);
       }
    }//GEN-LAST:event_DeleteButtonActionPerformed

    private void PhoneFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PhoneFieldActionPerformed
        
    }//GEN-LAST:event_PhoneFieldActionPerformed

    private void EmailFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EmailFieldActionPerformed

    }//GEN-LAST:event_EmailFieldActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        clearData();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void SpecComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SpecComboBoxActionPerformed
        String selectedSpec = (String) SpecComboBox.getSelectedItem();

        String specCode = "";

      
        switch (selectedSpec) {
            case "Sp.A.":
                specCode = "Sp.A.";
                break;
            case "Sp.D.":
                specCode = "Sp.PD.";
                break;
            case "Sp.B.":
                specCode = "Sp.B.";
                break;
            case "Sp.M.":
                specCode = "Sp.M.";
                break;
            case "Sp.N.":
                specCode = "Sp.N.";
                break;
            case "Sp.U.":
                specCode = "Sp.U.";
                break;
            case "Sp.PA.":
                specCode = "Sp.PA.";
                break;
            case "Sp.OG.":
                specCode = "Sp.OG.";
                break;
            case "Sp.THT.":
                specCode = "Sp.THT.";
                break;
            case "Sp.P.":
                specCode = "Sp.P.";
                break;
            case "Sp.KK.":
                specCode = "Sp.KK.";
                break;
            case "Sp.KJ.":
                specCode = "Sp.KJ.";
                break;
            default:
                specCode = "";
                break;
        }

    }//GEN-LAST:event_SpecComboBoxActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DoctorPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DoctorPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DoctorPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DoctorPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DoctorPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton DeleteButton;
    private javax.swing.JButton EditButton;
    private javax.swing.JTextField EmailField;
    private javax.swing.JLabel HomeLabel;
    private javax.swing.JPanel InfoPanel;
    private javax.swing.JTextField NameField;
    private javax.swing.JTextField PhoneField;
    private javax.swing.JButton RefreshButton;
    private javax.swing.JPanel ResultPanel;
    private javax.swing.JButton SaveButton;
    private javax.swing.JButton SearchButton;
    private javax.swing.JComboBox<String> SpecComboBox;
    private javax.swing.JLabel TitleLabel;
    private javax.swing.JButton clearButton;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelDokter;
    // End of variables declaration//GEN-END:variables

    private String generateNewDoctorId(ResultSet rs, String specCode) throws SQLException {
        String lastId = null;
        if (rs.next()) {
            lastId = rs.getString(1); // Get last doctor ID
        }

        // Parse the last ID to get the increment number
        int nextId = 1; // Default to 1 if no previous ID is found
        if (lastId != null) {
            String lastSpecCode = lastId.substring(2, 5); // Extract code from ID
            if (lastSpecCode.equals(specCode)) {
                nextId = Integer.parseInt(lastId.substring(5)) + 1; // Increment the last ID's number
            }
        }

        // Format new ID with 3 digits
        return "57" + specCode + String.format("%03d", nextId);
    }


    private String getSpecCode(String speciality) {
        switch (speciality) {
            case "Sp.A.": return "001";
            case "Sp.PD.": return "002";
            case "Sp.B.": return "003";
            case "Sp.M.": return "004";
            case "Sp.N.": return "005";
            case "Sp.U.": return "006";
            case "Sp.PA.": return "007";
            case "Sp.OG.": return "008";
            case "Sp.THT.": return "009";
            case "Sp.P.": return "010";
            case "Sp.KK.": return "011";
            case "Sp.KJ.": return "012";
            default: return "000"; // Default if unknown
        }
    }

}
