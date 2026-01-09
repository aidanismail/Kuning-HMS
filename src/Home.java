public class Home extends javax.swing.JFrame {

    public Home() {
        //jangan dihapus
        initComponents();
        this.setLocationRelativeTo(null); 
        this.setResizable(false); 
    }

    @SuppressWarnings("unchecked")
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        LogoutButton = new javax.swing.JButton();
        bg = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        PatientPanel = new javax.swing.JPanel();
        DoctorLabel3 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        DoctorPanel = new javax.swing.JPanel();
        DoctorLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        MedicinePanel = new javax.swing.JPanel();
        MedicineLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        AppointmentPanel = new javax.swing.JPanel();
        DoctorLabel = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Microsoft Sans Serif", 3, 50)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 51));
        jLabel2.setText("HELLO, ADMIN!");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(230, 30, 440, 54);

        jPanel3.setBackground(new java.awt.Color(255, 204, 102));
        jPanel1.add(jPanel3);
        jPanel3.setBounds(260, 70, 430, 10);

        LogoutButton.setBackground(new java.awt.Color(255, 153, 153));
        LogoutButton.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        LogoutButton.setText("LOGOUT");
        LogoutButton.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(51, 51, 51), 5, true));
        LogoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutButtonActionPerformed(evt);
            }
        });
        jPanel1.add(LogoutButton);
        LogoutButton.setBounds(790, 480, 110, 37);

        bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logo-transparent.png"))); // NOI18N
        jPanel1.add(bg);
        bg.setBounds(320, 50, 490, 470);

        jPanel2.setBackground(new java.awt.Color(255, 204, 102));
        jPanel2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 8, new java.awt.Color(255, 204, 102)));

        PatientPanel.setBackground(new java.awt.Color(255, 255, 255));
        PatientPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 4, true));
        PatientPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PatientPanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PatientPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PatientPanelMouseExited(evt);
            }
        });

        DoctorLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        DoctorLabel3.setText("PATIENT");

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/patient.png"))); // NOI18N

        javax.swing.GroupLayout PatientPanelLayout = new javax.swing.GroupLayout(PatientPanel);
        PatientPanel.setLayout(PatientPanelLayout);
        PatientPanelLayout.setHorizontalGroup(
            PatientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PatientPanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(PatientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DoctorLabel3)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PatientPanelLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(4, 4, 4)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        PatientPanelLayout.setVerticalGroup(
            PatientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PatientPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addGap(3, 3, 3)
                .addComponent(DoctorLabel3)
                .addContainerGap())
        );

        DoctorPanel.setBackground(new java.awt.Color(255, 255, 255));
        DoctorPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 4, true));
        DoctorPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DoctorPanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                DoctorPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                DoctorPanelMouseExited(evt);
            }
        });

        DoctorLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        DoctorLabel1.setText("DOCTOR");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/doctor.png"))); // NOI18N

        javax.swing.GroupLayout DoctorPanelLayout = new javax.swing.GroupLayout(DoctorPanel);
        DoctorPanel.setLayout(DoctorPanelLayout);
        DoctorPanelLayout.setHorizontalGroup(
            DoctorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DoctorPanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(DoctorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DoctorLabel1)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DoctorPanelLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(4, 4, 4)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        DoctorPanelLayout.setVerticalGroup(
            DoctorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DoctorPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(3, 3, 3)
                .addComponent(DoctorLabel1)
                .addContainerGap())
        );

        MedicinePanel.setBackground(new java.awt.Color(255, 255, 255));
        MedicinePanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 4, true));
        MedicinePanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MedicinePanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                MedicinePanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                MedicinePanelMouseExited(evt);
            }
        });

        MedicineLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        MedicineLabel.setText("MEDICINE");

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/medicine.png"))); // NOI18N

        javax.swing.GroupLayout MedicinePanelLayout = new javax.swing.GroupLayout(MedicinePanel);
        MedicinePanel.setLayout(MedicinePanelLayout);
        MedicinePanelLayout.setHorizontalGroup(
            MedicinePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MedicinePanelLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(MedicinePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(MedicineLabel)
                    .addComponent(jLabel1))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        MedicinePanelLayout.setVerticalGroup(
            MedicinePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MedicinePanelLayout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(MedicineLabel)
                .addContainerGap())
        );

        AppointmentPanel.setBackground(new java.awt.Color(255, 255, 255));
        AppointmentPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 102, 102), 4, true));
        AppointmentPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AppointmentPanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                AppointmentPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                AppointmentPanelMouseExited(evt);
            }
        });

        DoctorLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        DoctorLabel.setText("APPOINTMENT");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/appointment.png"))); // NOI18N

        javax.swing.GroupLayout AppointmentPanelLayout = new javax.swing.GroupLayout(AppointmentPanel);
        AppointmentPanel.setLayout(AppointmentPanelLayout);
        AppointmentPanelLayout.setHorizontalGroup(
            AppointmentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AppointmentPanelLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(DoctorLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AppointmentPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(30, 30, 30))
        );
        AppointmentPanelLayout.setVerticalGroup(
            AppointmentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AppointmentPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(3, 3, 3)
                .addComponent(DoctorLabel)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(53, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(AppointmentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MedicinePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DoctorPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PatientPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(PatientPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DoctorPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(MedicinePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AppointmentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(63, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 220, 540);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 944, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 541, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void MedicinePanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MedicinePanelMouseEntered
        MedicinePanel.setBackground(java.awt.Color.decode("#deedee"));
    }//GEN-LAST:event_MedicinePanelMouseEntered

    private void PatientPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PatientPanelMouseEntered
        PatientPanel.setBackground(java.awt.Color.decode("#deedee"));
    }//GEN-LAST:event_PatientPanelMouseEntered

    private void AppointmentPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AppointmentPanelMouseEntered
        AppointmentPanel.setBackground(java.awt.Color.decode("#deedee"));
    }//GEN-LAST:event_AppointmentPanelMouseEntered

    private void DoctorPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DoctorPanelMouseEntered
        DoctorPanel.setBackground(java.awt.Color.decode("#deedee"));
    }//GEN-LAST:event_DoctorPanelMouseEntered

    private void MedicinePanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MedicinePanelMouseExited
        MedicinePanel.setBackground(java.awt.Color.decode("#ffffff"));
    }//GEN-LAST:event_MedicinePanelMouseExited

    private void PatientPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PatientPanelMouseExited
        PatientPanel.setBackground(java.awt.Color.decode("#ffffff"));
    }//GEN-LAST:event_PatientPanelMouseExited

    private void AppointmentPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AppointmentPanelMouseExited
        AppointmentPanel.setBackground(java.awt.Color.decode("#ffffff"));
    }//GEN-LAST:event_AppointmentPanelMouseExited

    private void DoctorPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DoctorPanelMouseExited
        DoctorPanel.setBackground(java.awt.Color.decode("#ffffff"));
    }//GEN-LAST:event_DoctorPanelMouseExited

    private void MedicinePanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MedicinePanelMouseClicked
        MedicinePage medicine = new MedicinePage();
        this.setVisible(false);
        medicine.setVisible(true);
    }//GEN-LAST:event_MedicinePanelMouseClicked

    private void PatientPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PatientPanelMouseClicked
        PatientPage patient = new PatientPage();
        this.setVisible(false);
        patient.setVisible(true);
    }//GEN-LAST:event_PatientPanelMouseClicked

    private void AppointmentPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AppointmentPanelMouseClicked
        AppointmentPage appointment = new AppointmentPage();
        this.setVisible(false);
        appointment.setVisible(true);
    }//GEN-LAST:event_AppointmentPanelMouseClicked

    private void DoctorPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DoctorPanelMouseClicked
        DoctorPage doctor = new DoctorPage();
        this.setVisible(false);
        doctor.setVisible(true);
    }//GEN-LAST:event_DoctorPanelMouseClicked

    private void LogoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutButtonActionPerformed
        Login loginFrame = new Login();
        this.setVisible(false);
        loginFrame.setVisible(true);
    }//GEN-LAST:event_LogoutButtonActionPerformed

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
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Home().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel AppointmentPanel;
    private javax.swing.JLabel DoctorLabel;
    private javax.swing.JLabel DoctorLabel1;
    private javax.swing.JLabel DoctorLabel3;
    private javax.swing.JPanel DoctorPanel;
    private javax.swing.JButton LogoutButton;
    private javax.swing.JLabel MedicineLabel;
    private javax.swing.JPanel MedicinePanel;
    private javax.swing.JPanel PatientPanel;
    private javax.swing.JLabel bg;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
