

package Client;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;

public class Edit extends javax.swing.JFrame {

    private Review reviewFrame; 
    
    private ArrayList<String> smallVenues = new ArrayList<>();
    private ArrayList<String> mediumVenues = new ArrayList<>();
    private ArrayList<String> largeVenues = new ArrayList<>();
    
    private ArrayList<Integer> smallprice = new ArrayList<>();
    private ArrayList<Integer> mediumprice= new ArrayList<>();
    private ArrayList<Integer> largeprice = new ArrayList<>();
    
    public Edit(Review reviewFrame) {
        setUndecorated(true);
        initComponents();
        this.reviewFrame = reviewFrame;
        setupVenueLists();
        pricelist();
        setupVenuePrice();
    }

    public Edit() {
        setUndecorated(true);
        initComponents();
        this.reviewFrame = null; 
        
        setupVenueLists();
        pricelist();
        setupVenuePrice();
    }
    
    private void setupVenueLists() {
        smallVenues.add("Don Pacifico");
        smallVenues.add("D'Events Venue");
        smallVenues.add("My Hub");
        smallVenues.add("Harbors Hotel");
        

        mediumVenues.add("The Pavilion");
        mediumVenues.add("4 Kings");
        mediumVenues.add("Xavier Sport&Country Club");
        mediumVenues.add("Elarvee Event Venue");
        
        largeVenues.add("Cove Garden");
        largeVenues.add("Limketkia Luxe Hotel");
        largeVenues.add("Xavier Sport&Country Club");
        largeVenues.add("Riverview Event");
    }
    
    private void pricelist() {
        smallprice.add(18500);
        smallprice.add(10000);
        smallprice.add(27000);
        smallprice.add(15000);
        

        mediumprice.add(38500);
        mediumprice.add(36000);
        mediumprice.add(50000);
        mediumprice.add(44000);
        
        largeprice.add(56000);
        largeprice.add(85000);
        largeprice.add(82500);
        largeprice.add(62000);
    }
    
    private void pricelist(String venueName) {
        int foundPrice = 0;
        
        if (smallVenues.contains(venueName)) {
            int index = smallVenues.indexOf(venueName);
            if (index < smallprice.size()) {
                foundPrice = smallprice.get(index);
            }
        } 
        else if (mediumVenues.contains(venueName)) {
            int index = mediumVenues.indexOf(venueName);
            if (index < mediumprice.size()) {
                foundPrice = mediumprice.get(index);
            }
        }
        else if (largeVenues.contains(venueName)) {
            int index = largeVenues.indexOf(venueName);
            if (index < largeprice.size()) {
                foundPrice = largeprice.get(index);
            }
        }
        
        price.setText(String.valueOf(foundPrice));
    }
    
    private void setupVenuePrice() {
        money.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                updateVenues();
            }
        });

        venuelist(largeVenues);
    }
    
    private void updateVenues() {
        try {
            String budgetText = money.getText().replace(",", "").trim();
            if (budgetText.isEmpty()) {
                return;
            }
            
            int budget = Integer.parseInt(budgetText);
            String category = category(budget);
            
            if (category.equals("small")) {
                venuelist(smallVenues);
            } else if (category.equals("medium")) {
                venuelist(mediumVenues);
            } else {
                venuelist(largeVenues);
            }
            
        } catch (NumberFormatException e) {
        }
    }
    
    private void venuelist(ArrayList<String> venues) {
        vname.removeAllItems();

        for (String venue : venues) {
            vname.addItem(venue);
        }

        vname.addActionListener(e -> {
            if (vname.getSelectedItem() != null) {
                String selectedVenue = vname.getSelectedItem().toString();
                pricelist(selectedVenue);
            }
        });

        if (!venues.isEmpty()) {
            pricelist(venues.get(0));
        }
    }
    
    private String category(int budget) {
        if (budget <= 41000) {
            return "small";
        } else if (budget <= 71000) {
            return "medium";
        } else {
            return "large";
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Exit = new javax.swing.JLabel();
        min = new javax.swing.JLabel();
        Save = new javax.swing.JButton();
        money = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        price = new javax.swing.JTextField();
        guest = new javax.swing.JTextField();
        date = new com.toedter.calendar.JDateChooser();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        Type = new javax.swing.JComboBox<>();
        vname = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(188, 211, 191));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(133, 170, 140));

        jLabel1.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Edit Event Information");

        Exit.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Exit.setForeground(new java.awt.Color(255, 255, 255));
        Exit.setText("X");
        Exit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ExitMouseClicked(evt);
            }
        });

        min.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        min.setForeground(new java.awt.Color(255, 255, 255));
        min.setText("-");
        min.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        min.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                minMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(149, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(99, 99, 99)
                .addComponent(min)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Exit)
                .addGap(15, 15, 15))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Exit)
                    .addComponent(min))
                .addContainerGap(29, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(16, 16, 16))
        );

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 500, 60);

        Save.setBackground(new java.awt.Color(109, 149, 118));
        Save.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        Save.setForeground(new java.awt.Color(255, 255, 255));
        Save.setText("Save");
        Save.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Save.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SaveMouseClicked(evt);
            }
        });
        Save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveActionPerformed(evt);
            }
        });
        jPanel1.add(Save);
        Save.setBounds(150, 530, 200, 23);

        money.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jPanel1.add(money);
        money.setBounds(80, 180, 350, 40);

        jLabel2.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel2.setText("Date:");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(80, 440, 110, 16);

        jLabel3.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel3.setText("Event Type:");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(80, 90, 110, 18);

        jLabel5.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel5.setText("Budget:");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(80, 160, 110, 16);

        price.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jPanel1.add(price);
        price.setBounds(80, 320, 350, 40);

        guest.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jPanel1.add(guest);
        guest.setBounds(80, 390, 350, 40);

        date.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jPanel1.add(date);
        date.setBounds(80, 460, 350, 40);

        jLabel4.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel4.setText("Venue Name:");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(80, 230, 110, 16);

        jLabel6.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel6.setText("Venue Price:");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(80, 300, 110, 16);

        jLabel7.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel7.setText("Guests:");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(80, 370, 110, 16);

        Type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Wedding", "Birthday", "Corporate", "Conference" }));
        jPanel1.add(Type);
        Type.setBounds(80, 110, 350, 40);

        vname.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Don Pacifico", "Harbors Hotel", "My Hub", "D'Events Venue" }));
        vname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vnameActionPerformed(evt);
            }
        });
        jPanel1.add(vname);
        vname.setBounds(80, 250, 350, 40);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExitMouseClicked
        this.dispose();
    }//GEN-LAST:event_ExitMouseClicked

    private void minMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minMouseClicked
        this.setState(Edit.ICONIFIED);
    }//GEN-LAST:event_minMouseClicked

    private void SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveActionPerformed
    }//GEN-LAST:event_SaveActionPerformed

    private void SaveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveMouseClicked
        try {
            //#GUEST
            int guests = Integer.parseInt(guest.getText().trim());
            String category = category(Integer.parseInt(money.getText().replace(",", "").trim()));


            if (category.equalsIgnoreCase("Small") && guests > 40) {
                JOptionPane.showMessageDialog(this, "Too many guests for small scale event");
                return; 
            } else if (category.equalsIgnoreCase("Medium") && guests > 60) {
                JOptionPane.showMessageDialog(this, "Too many guests for medium scale event");
                return;
            } else if (category.equalsIgnoreCase("Large") && guests > 100) {
                JOptionPane.showMessageDialog(this, "Too many guests for large scale event");
                return;
            }
            
            //BUDGET
            double budget = Double.parseDouble(money.getText().replace(",", "").trim());
            double venuePriceValue = Double.parseDouble(price.getText().trim());

            if (budget < venuePriceValue) {
                JOptionPane.showMessageDialog(this, "The venue price has exceeded the budget.");
                return;
            }
            
            if (reviewFrame != null) {
                reviewFrame.setType(Type.getSelectedItem().toString());
                reviewFrame.setMoney(money.getText());
                reviewFrame.setName(vname.getSelectedItem().toString());
                reviewFrame.setPrice(price.getText());
                reviewFrame.setGuests(guest.getText());
            
            //DATE    
                Date selectedDate = date.getDate();
                String newDate = "";

                if (selectedDate == null) {
                    JOptionPane.showMessageDialog(this, "Please select a valid date.");
                } else {
                    
                    Date today = new Date();
                    long diff = selectedDate.getTime() - today.getTime();
                    long diffDays = diff / (1000 * 60 * 60 * 24);

                    if (diffDays < 7) {
                        JOptionPane.showMessageDialog(this, "Select a date at least 7 days from today.");
                        return;
                    } else {
                        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
                        newDate = sdf.format(selectedDate);
                        reviewFrame.setDate(newDate); 
                    }
                }
            }

            this.dispose(); // close edit frame

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format in budget or guests.");
        }

    }//GEN-LAST:event_SaveMouseClicked

    private void vnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_vnameActionPerformed


    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Review review = new Review(); // create Review frame
                review.setVisible(true);       // show Review frame
                new Edit(review).setVisible(true); // pass Review frame to Edit
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Exit;
    private javax.swing.JButton Save;
    private javax.swing.JComboBox<String> Type;
    private com.toedter.calendar.JDateChooser date;
    private javax.swing.JTextField guest;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel min;
    private javax.swing.JTextField money;
    private javax.swing.JTextField price;
    private javax.swing.JComboBox<String> vname;
    // End of variables declaration//GEN-END:variables
}
