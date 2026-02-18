package loginandsignup;

import Admin.Overview;
import Client.ClientFrame;
import javax.swing.JOptionPane;
import Sadmin.Over_view;


public class LoadingScreen extends javax.swing.JFrame {

    private final String Role;

    public LoadingScreen(String role) {
        setUndecorated(true);
        this.Role = role;
        initComponents();
        setLocationRelativeTo(null); // center frame
        Screen();
    }

    private void Screen() {
        new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                try {
                    Thread.sleep(20); // loading speed
                    LoadingBar.setValue(i);
                    LoadingValue.setText(i + "%");

                    if (i == 0) {
                        LoadingText.setText("Loading...");
                    } else if (i == 10) {
                        LoadingText.setText("Loading codes...");
                    } else if (i == 40) {
                        LoadingText.setText("Loading designs...");
                    } else if (i == 80) {
                        LoadingText.setText("Loading database...");
                    } else if (i == 100) {
                        LoadingText.setText("Completed!");
                    }
                } catch (InterruptedException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            OpenModule();
        }).start();
    }
 
    private void OpenModule() {
        this.dispose();

        if ("Admin".equalsIgnoreCase(Role)) {
            new Overview().setVisible(true);
        } else if ("Super Admin".equalsIgnoreCase(Role)) {            
            new Over_view().setVisible(true);
        } else if ("Client".equalsIgnoreCase(Role)) {
            new ClientFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Unknown Role");
        }
    }

@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LoadingText = new javax.swing.JLabel();
        LoadingValue = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        LoadingBar = new javax.swing.JProgressBar();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1000, 600));
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(133, 170, 140));
        jPanel1.setMaximumSize(new java.awt.Dimension(1000, 600));
        jPanel1.setMinimumSize(new java.awt.Dimension(1000, 600));
        jPanel1.setPreferredSize(new java.awt.Dimension(1000, 600));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        LoadingText.setFont(new java.awt.Font("Sitka Text", 2, 18)); // NOI18N
        LoadingText.setForeground(new java.awt.Color(255, 255, 255));
        LoadingText.setText("Loading...");
        jPanel1.add(LoadingText, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 620, -1, -1));

        LoadingValue.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        LoadingValue.setForeground(new java.awt.Color(255, 255, 255));
        LoadingValue.setText("0%");
        jPanel1.add(LoadingValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 610, -1, -1));

        jLabel2.setText("jLabel2");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        LoadingBar.setBackground(new java.awt.Color(109, 149, 118));
        LoadingBar.setForeground(new java.awt.Color(240, 242, 245));
        LoadingBar.setBorder(null);
        jPanel1.add(LoadingBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 645, 1020, 20));
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 170, -1, 290));

        jLabel3.setFont(new java.awt.Font("Sitka Text", 3, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("YOUR EVENT PLANNING PARTNER");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 470, 260, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon("C:\\Users\\psych\\OneDrive\\Documents\\NetBeansProjects\\logo.png")); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 170, 300, 280));

        jLabel5.setText("jLabel5");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 290, -1, -1));

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, -60, 1000, 660);

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar LoadingBar;
    private javax.swing.JLabel LoadingText;
    private javax.swing.JLabel LoadingValue;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
