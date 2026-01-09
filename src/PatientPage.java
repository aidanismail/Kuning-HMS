import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane; 
import javax.swing.table.DefaultTableModel;



public class PatientPage extends javax.swing.JFrame {

    public PatientPage() {
        //jangan dihapus
        initComponents();
        populateTable();
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        NameField = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        AgeField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        TelpField = new javax.swing.JTextField();
        EmailField = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        DoBField = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        AddressField = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        MHField = new javax.swing.JTextField();
        SaveButton = new javax.swing.JButton();
        SearchButton = new javax.swing.JButton();
        editButton = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        GenderComboBox = new javax.swing.JComboBox<>();
        HomeLabel = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelPasien = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 102));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 5, true));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("PATIENT INFO");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("NAME");

        NameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NameFieldActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("AGE");

        AgeField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgeFieldActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("GENDER");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("EMAIL");

        TelpField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TelpFieldActionPerformed(evt);
            }
        });

        EmailField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EmailFieldActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("TELEPHONE");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setText("DATE OF BIRTH");

        DoBField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DoBFieldActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("ADDRESS");

        AddressField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddressFieldActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setText("MEDICAL HISTORY");

        MHField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MHFieldActionPerformed(evt);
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

        editButton.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        editButton.setText("EDIT");
        editButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editButtonActionPerformed(evt);
            }
        });

        buttonRefresh.setFont(new java.awt.Font("Tw Cen MT", 0, 13)); // NOI18N
        buttonRefresh.setText("REFRESH");
        buttonRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonRefreshActionPerformed(evt);
            }
        });

        deleteButton.setBackground(new java.awt.Color(255, 153, 153));
        deleteButton.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        deleteButton.setText("DELETE");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });

        clearButton.setFont(new java.awt.Font("Tw Cen MT", 0, 12)); // NOI18N
        clearButton.setText("CLEAR");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });

        GenderComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "MALE", "FEMALE" }));
        GenderComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GenderComboBoxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3)
                    .addComponent(NameField)
                    .addComponent(AgeField)
                    .addComponent(TelpField)
                    .addComponent(EmailField)
                    .addComponent(DoBField)
                    .addComponent(AddressField)
                    .addComponent(MHField)
                    .addComponent(GenderComboBox, 0, 221, Short.MAX_VALUE))
                .addGap(29, 29, 29))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(71, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(SaveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(SearchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(buttonRefresh)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(deleteButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(71, 71, 71))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel3)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(jLabel5))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(NameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AgeField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(GenderComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(DoBField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AddressField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TelpField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EmailField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(MHField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveButton)
                    .addComponent(SearchButton)
                    .addComponent(editButton))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(deleteButton)
                    .addComponent(clearButton)
                    .addComponent(buttonRefresh))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        HomeLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logo-kuningSmall.png"))); // NOI18N
        HomeLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                HomeLabelMouseClicked(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tw Cen MT", 3, 60)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(202, 93, 13));
        jLabel2.setText("PATIENT");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(HomeLabel)
                        .addGap(64, 64, 64)
                        .addComponent(jLabel2)))
                .addGap(12, 12, 12))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(HomeLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2)
                        .addGap(29, 29, 29)))
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(17, 17, 17))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 5, true));

        tabelPasien.setFont(new java.awt.Font("Tw Cen MT", 0, 13)); // NOI18N
        tabelPasien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID PATIENT", "NAME", "AGE", "GENDER", "DOB", "ADDRESS", "TELEPHONE", "EMAIL", "MED HISTORY"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, true, true, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelPasien.setSelectionBackground(new java.awt.Color(255, 204, 102));
        tabelPasien.setShowGrid(false);
        tabelPasien.setShowVerticalLines(true);
        tabelPasien.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tabelPasien);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 760, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(122, 122, 122)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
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

    public void populateTable() {
        DefaultTableModel model = (DefaultTableModel) tabelPasien.getModel();
        model.setRowCount(0);

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospitaldb", "root", "mysql")) {

            String sql = "SELECT * FROM pasien"; 
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    Object[] row = {
                        rs.getInt("id_pasien"),
                        rs.getString("nama"),
                        rs.getInt("umur"),
                        rs.getString("jk"),
                        rs.getString("tgl_lahir"),
                        rs.getString("alamat"),
                        rs.getString("no_telp"),
                        rs.getString("email"),
                        rs.getString("riwayat_penyakit")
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
        AgeField.setText("");
        GenderComboBox.setSelectedIndex(0);
        DoBField.setText("");
        AddressField.setText("");
        TelpField.setText("");
        EmailField.setText("");
        MHField.setText("");
    }
    
    private void NameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NameFieldActionPerformed

    }//GEN-LAST:event_NameFieldActionPerformed

    private void AgeFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgeFieldActionPerformed

    }//GEN-LAST:event_AgeFieldActionPerformed

    private void TelpFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TelpFieldActionPerformed

    }//GEN-LAST:event_TelpFieldActionPerformed

    private void EmailFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EmailFieldActionPerformed

    }//GEN-LAST:event_EmailFieldActionPerformed

    private void DoBFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DoBFieldActionPerformed

    }//GEN-LAST:event_DoBFieldActionPerformed

    private void AddressFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddressFieldActionPerformed

    }//GEN-LAST:event_AddressFieldActionPerformed

    private void MHFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MHFieldActionPerformed

    }//GEN-LAST:event_MHFieldActionPerformed
    

    private void SearchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchButtonActionPerformed
    String name = NameField.getText().trim();  
    String ageText = AgeField.getText().trim();
    String gender = GenderComboBox.getSelectedItem().toString().trim();
    String dob = DoBField.getText().trim(); 
    String address = AddressField.getText().trim();
    String phone = TelpField.getText().trim();  
    String email = EmailField.getText().trim(); 
    String medHistory = MHField.getText().trim();

    if (name.isEmpty() && ageText.isEmpty() && gender.isEmpty() && dob.isEmpty() && address.isEmpty() && phone.isEmpty() && email.isEmpty() && medHistory.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in at least one field.", "Input Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitaldb", "root", "mysql")) {
        String sql = "SELECT * FROM pasien WHERE 1=1";  

        // Menambahkan kondisi berdasarkan input yang tidak kosong
        if (!name.isEmpty()) {
            sql += " AND nama LIKE ?";
        }
        if (!ageText.isEmpty()) {
            sql += " AND umur = ?";
        }
        if (!gender.isEmpty()) {
            // Ensure gender is set to 'MALE' or 'FEMALE'
            if (gender.equalsIgnoreCase("Male")) {
                gender = "MALE";
            } else if (gender.equalsIgnoreCase("Female")) {
                gender = "FEMALE";
            }
            sql += " AND jk = ?"; 
        }
        if (!dob.isEmpty()) {
            sql += " AND tgl_lahir = ?";
        }
        if (!address.isEmpty()) {
            sql += " AND alamat LIKE ?";
        }
        if (!phone.isEmpty()) {
            sql += " AND no_telp LIKE ?";
        }
        if (!email.isEmpty()) {
            sql += " AND email LIKE ?";
        }
        if (!medHistory.isEmpty()) {
            sql += " AND riwayat_penyakit LIKE ?";
        }

        PreparedStatement stmt = conn.prepareStatement(sql);
        int paramIndex = 1;
        
        if (!name.isEmpty()) {
            stmt.setString(paramIndex++, "%" + name + "%");
        }
        if (!ageText.isEmpty()) {
            int age = Integer.parseInt(ageText);
            stmt.setInt(paramIndex++, age);
        }
        if (!gender.isEmpty()) {
            stmt.setString(paramIndex++, gender);
        }
        if (!dob.isEmpty()) {
            stmt.setString(paramIndex++, dob);
        }
        if (!address.isEmpty()) {
            stmt.setString(paramIndex++, "%" + address + "%");
        }
        if (!phone.isEmpty()) {
            stmt.setString(paramIndex++, "%" + phone + "%");
        }
        if (!email.isEmpty()) {
            stmt.setString(paramIndex++, "%" + email + "%");
        }
        if (!medHistory.isEmpty()) {
           stmt.setString(paramIndex++, "%" + medHistory + "%");
        }

        ResultSet rs = stmt.executeQuery();

        DefaultTableModel model = (DefaultTableModel) tabelPasien.getModel();
        model.setRowCount(0); 

        while (rs.next()) {
            int id = rs.getInt("id_pasien");
            String patientName = rs.getString("nama");
            int age = rs.getInt("umur");
            String patientGender = rs.getString("jk");
            String patientDob = rs.getString("tgl_lahir");
            String patientAddress = rs.getString("alamat");
            String patientPhone = rs.getString("no_telp");
            String patientEmail = rs.getString("email");
            String medicalHistory = rs.getString("riwayat_penyakit");

            model.addRow(new Object[]{id, patientName, age, patientGender, patientDob, patientAddress, patientPhone, patientEmail, medicalHistory});
        }

        rs.close();
        stmt.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid age format: " + e.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_SearchButtonActionPerformed
    
    //error handling untuk tahu kapan save kapan edit
    private int selectedPatientId = -1; 
    private void SaveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveButtonActionPerformed
    String name = NameField.getText().trim();
    String ageText = AgeField.getText().trim();
    String gender = GenderComboBox.getSelectedItem().toString().trim();
    String dob = DoBField.getText().trim();
    String address = AddressField.getText().trim();
    String telephone = TelpField.getText().trim();
    String email = EmailField.getText().trim();
    String medicalHistory = MHField.getText().trim();

    // Validasi data, jika ada yang kosong
    if (name.isEmpty() || ageText.isEmpty() || gender.isEmpty() || dob.isEmpty() || address.isEmpty() || 
        telephone.isEmpty() || email.isEmpty() || medicalHistory.isEmpty()) {
        JOptionPane.showMessageDialog(this, "All fields must be filled in!", "Input Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        int age = Integer.parseInt(ageText); 
        Patient patient = new Patient();
        patient.setNama(name);
        patient.setUmur(age);
        patient.setJk(gender);
        patient.setTglLahir(dob);
        patient.setAlamat(address);
        patient.setNoTelp(telephone);
        patient.setEmail(email);
        patient.setRiwayatPenyakit(medicalHistory);

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitaldb", "root", "mysql")) {
            if (selectedPatientId == -1) {
                // Menyimpan data pasien baru ke database
                String sql = "INSERT INTO pasien (nama, umur, jk, tgl_lahir, alamat, no_telp, email, riwayat_penyakit) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, patient.getNama());
                    stmt.setInt(2, patient.getUmur());
                    stmt.setString(3, patient.getJk());
                    stmt.setString(4, patient.getTglLahir());
                    stmt.setString(5, patient.getAlamat());
                    stmt.setString(6, patient.getNoTelp());
                    stmt.setString(7, patient.getEmail());
                    stmt.setString(8, patient.getRiwayatPenyakit());

                    int rowsInserted = stmt.executeUpdate();
                    if (rowsInserted > 0) {
                        JOptionPane.showMessageDialog(this, "Data saved successfully!");
                        populateTable();  
                        clearData(); 
                    }
                }
            } else {
                // Memperbarui data pasien yang sudah ada
                String sql = "UPDATE pasien SET nama = ?, umur = ?, jk = ?, tgl_lahir = ?, alamat = ?, no_telp = ?, email = ?, riwayat_penyakit = ? "
                        + "WHERE id_pasien = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, patient.getNama());
                    stmt.setInt(2, patient.getUmur());
                    stmt.setString(3, patient.getJk());
                    stmt.setString(4, patient.getTglLahir());
                    stmt.setString(5, patient.getAlamat());
                    stmt.setString(6, patient.getNoTelp());
                    stmt.setString(7, patient.getEmail());
                    stmt.setString(8, patient.getRiwayatPenyakit());
                    stmt.setInt(9, selectedPatientId); 

                    int rowsUpdated = stmt.executeUpdate();
                    if (rowsUpdated > 0) {
                        JOptionPane.showMessageDialog(this, "Data updated successfully!");
                        populateTable(); 
                        clearData(); 
                        selectedPatientId = -1;  
                    }
                }
            }
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid age format: " + ageText, "Input Error", JOptionPane.ERROR_MESSAGE);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error saving/updating data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_SaveButtonActionPerformed

    private void HomeLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeLabelMouseClicked
        Home homeFrame = new Home();
        this.setVisible(false);
        homeFrame.setVisible(true);
    }//GEN-LAST:event_HomeLabelMouseClicked

    private void buttonRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonRefreshActionPerformed
    populateTable();
    }//GEN-LAST:event_buttonRefreshActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
    int selectedRow = tabelPasien.getSelectedRow();  

    if (selectedRow != -1) {
        selectedPatientId = (int) tabelPasien.getValueAt(selectedRow, 0);
        
        String name = (String) tabelPasien.getValueAt(selectedRow, 1);
        int age = (int) tabelPasien.getValueAt(selectedRow, 2);
        String gender = (String) tabelPasien.getValueAt(selectedRow, 3);
        String dob = (String) tabelPasien.getValueAt(selectedRow, 4);
        String address = (String) tabelPasien.getValueAt(selectedRow, 5);
        String telephone = (String) tabelPasien.getValueAt(selectedRow, 6);
        String email = (String) tabelPasien.getValueAt(selectedRow, 7);
        String medicalHistory = (String) tabelPasien.getValueAt(selectedRow, 8);

        NameField.setText(name);
        AgeField.setText(String.valueOf(age));
        GenderComboBox.setSelectedItem(gender);
        DoBField.setText(dob);
        AddressField.setText(address);
        TelpField.setText(telephone);
        EmailField.setText(email);
        MHField.setText(medicalHistory);
    } else {
        JOptionPane.showMessageDialog(this, "Please select a row to edit.", "Edit Error", JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_editButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
    int selectedRow = tabelPasien.getSelectedRow();

    if (selectedRow != -1) {
        int id = (int) tabelPasien.getValueAt(selectedRow, 0);

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", 
                                                     "Delete Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitaldb", "root", "mysql")) {
                String sql = "DELETE FROM pasien WHERE id_pasien = ?";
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
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
      clearData();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void GenderComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GenderComboBoxActionPerformed
        String selectedGender = (String) GenderComboBox.getSelectedItem();
        String genderCode = ""; 

       
        if ("MALE".equals(selectedGender)) {
            genderCode = "MALE"; 
        } else if ("FEMALE".equals(selectedGender)) {
            genderCode = "FEMALE"; 
        } else {
            genderCode = ""; 
        }

    }//GEN-LAST:event_GenderComboBoxActionPerformed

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
            java.util.logging.Logger.getLogger(PatientPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PatientPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PatientPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PatientPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PatientPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AddressField;
    private javax.swing.JTextField AgeField;
    private javax.swing.JTextField DoBField;
    private javax.swing.JTextField EmailField;
    private javax.swing.JComboBox<String> GenderComboBox;
    private javax.swing.JLabel HomeLabel;
    private javax.swing.JTextField MHField;
    private javax.swing.JTextField NameField;
    private javax.swing.JButton SaveButton;
    private javax.swing.JButton SearchButton;
    private javax.swing.JTextField TelpField;
    private javax.swing.JButton buttonRefresh;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelPasien;
    // End of variables declaration//GEN-END:variables
}
