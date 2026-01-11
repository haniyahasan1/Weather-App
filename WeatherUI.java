/*
programmer: Haniya hasan
date: jan 18
 */
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import nu.xom.*;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author haniyahasan
 */
public class WeatherUI extends javax.swing.JFrame {
    //backgroundPanel for custom background
    public class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            try {
                backgroundImage = new ImageIcon(getClass().getResource(imagePath)).getImage();
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error: Could not load image from " + imagePath);
            }
        }

    protected void paintComponent(Graphics g) {
    if (backgroundImage != null) {
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
}
private String[] conditions = new String[7];
    private int[] highTemp = new int[7];
    private int[] lowTemp = new int[7];
    /**
     * Creates new form WeatherUI
     */
    public WeatherUI() {
        initComponents();
        
        BackgroundPanel backgroundPanel = new BackgroundPanel("/background.jpg");
        backgroundPanel.setLayout(null); //use absolute positioning
        setContentPane(backgroundPanel);
          initializeComponents();

        addComponentsToBackgroundPanel(backgroundPanel);

        fetchWeatherData();

        updateGUI();
    }
    
     private void initializeComponents() {
        cityLabel = new JLabel("Toronto, Ontario");
        cityLabel.setFont(new Font("Lao MN", Font.BOLD, 24));
        cityLabel.setBounds(85, 20, 300, 30);

        currentDay = new JLabel("Current Day");
        currentDay.setFont(new Font("Lao MN", Font.PLAIN, 18));
        currentDay.setBounds(160, 60, 200, 20);

        currentCondition = new JLabel("Current Conditions");
        currentCondition.setFont(new Font("Lao MN", Font.PLAIN, 14));
        currentCondition.setBounds(170, 80, 200, 20);
        
        currentTemp = new JLabel("Current Temperature");
        currentTemp.setFont(new Font("Lao MN", Font.PLAIN, 20));
        currentTemp.setBounds(150, 100, 200, 20);

        dayOneLabel = new JLabel("Day One");
        dayOneLabel.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dayOneLabel.setBounds(50, 150, 150, 20);

        dOneHigh = new JLabel("High: ");
        dOneHigh.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dOneHigh.setBounds(50, 180, 100, 20);

        dayOneLow = new JLabel("Low: ");
        dayOneLow.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dayOneLow.setBounds(150, 180, 100, 20);

        dayTwoLabel = new JLabel("Day Two");
        dayTwoLabel.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dayTwoLabel.setBounds(50, 230, 150, 20);

        dTwoHigh = new JLabel("High: ");
        dTwoHigh.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dTwoHigh.setBounds(50, 260, 100, 20);

        dTwoLow = new JLabel("Low: ");
        dTwoLow.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dTwoLow.setBounds(150, 260, 100, 20);

        dayThreeLabel = new JLabel("Day Three");
        dayThreeLabel.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dayThreeLabel.setBounds(50, 310, 150, 20);

        dThreeHigh = new JLabel("High: ");
        dThreeHigh.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dThreeHigh.setBounds(50, 340, 100, 20);

        dThreeLow = new JLabel("Low: ");
        dThreeLow.setFont(new Font("Lao MN", Font.PLAIN, 14));
        dThreeLow.setBounds(150, 340, 100, 20);
        
        iconLabelOne.setBounds(275, 170, 50, 50); // x y width height
        iconLabelTwo.setBounds(275, 245, 50, 50);
        iconLabelThree.setBounds(275, 315, 50, 50); 
    }

    private void addComponentsToBackgroundPanel(JPanel panel) {
        panel.add(cityLabel);
        panel.add(currentDay);
        panel.add(currentCondition);
        panel.add(currentTemp);
        panel.add(dayOneLabel);
        panel.add(dOneHigh);
        panel.add(dayOneLow);
        panel.add(dayTwoLabel);
        panel.add(dTwoHigh);
        panel.add(dTwoLow);
        panel.add(dayThreeLabel);
        panel.add(dThreeHigh);
        panel.add(dThreeLow);
        panel.add(iconLabelOne);
        panel.add(iconLabelTwo);
        panel.add(iconLabelThree);
        
       
    }
    
private void fetchWeatherData() {
        try {
            
            Builder builder = new Builder();
            Document doc = builder.build("https://api.openweathermap.org/data/2.5/forecast/daily?q=Toronto,CA&mode=xml&units=metric&cnt=7&appid=3f2e224b815c0ed45524322e145149f0");
            Element root = doc.getRootElement();
            Element forecast = root.getFirstChildElement("forecast");
            Elements times = forecast.getChildElements("time");
            Element main = root.getFirstChildElement("main");
        
       

            for (int i = 0; i < times.size(); i++) {
                Element day = times.get(i);
                Element symbol = day.getFirstChildElement("symbol");
                Element temperature = day.getFirstChildElement("temperature");

                String condition = symbol.getAttribute("name").getValue();
                String max = temperature.getAttribute("max").getValue();
                String min = temperature.getAttribute("min").getValue();

                lowTemp[i] = (int) Double.parseDouble(min);
                highTemp[i] = (int) Double.parseDouble(max);
                conditions[i] = condition;
            }
             Document currentWeatherDoc = builder.build("https://api.openweathermap.org/data/2.5/weather?q=Toronto,CA&mode=xml&units=metric&appid=3f2e224b815c0ed45524322e145149f0");
        Element currentRoot = currentWeatherDoc.getRootElement();
        Element currentMain = currentRoot.getFirstChildElement("temperature");
        String currentTempValue = currentMain.getAttribute("value").getValue();

        // Update the current temperature label
        currentTemp.setText(currentTempValue + "°C");

            //update GUI with fetched data
            updateGUI();

        } catch (ParsingException | IOException ex) {
            Logger.getLogger(WeatherUI.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
private void updateGUI() {
        //current cay
        currentDay.setText("Today");
        currentCondition.setText(conditions[0]);
        dOneHigh.setText("High: " + highTemp[0] + "°C");
        dayOneLow.setText("Low: " + lowTemp[0] + "°C");

         setWeatherIcon(iconLabelOne, conditions[0]);

        
        //day 1
        dayOneLabel.setText("Tomorrow");
        dOneHigh.setText("High: " + highTemp[1] + "°C");
        dayOneLow.setText("Low: " + lowTemp[1] + "°C");
        setWeatherIcon(iconLabelTwo, conditions[1]);

        //day 2
        dayTwoLabel.setText("Day After Tomorrow");
        dTwoHigh.setText("High: " + highTemp[2] + "°C");
        dTwoLow.setText("Low: " + lowTemp[2] + "°C");
        setWeatherIcon(iconLabelThree, conditions[2]);

        //day 3
        dayThreeLabel.setText("Day 3");
        dThreeHigh.setText("High: " + highTemp[3] + "°C");
        dThreeLow.setText("Low: " + lowTemp[3] + "°C");
    }

private void setWeatherIcon(JLabel iconLabel, String condition) {
    String iconPath = "/weatherIcon.png"; // path to the weather icon image
    if (condition != null) {
        
    }
    ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
    iconLabel.setIcon(icon);
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        dayTwoLabel = new javax.swing.JLabel();
        dTwoHigh = new javax.swing.JLabel();
        dTwoLow = new javax.swing.JLabel();
        dayThreeLabel = new javax.swing.JLabel();
        dThreeHigh = new javax.swing.JLabel();
        dThreeLow = new javax.swing.JLabel();
        cityLabel = new javax.swing.JLabel();
        currentDay = new javax.swing.JLabel();
        currentCondition = new javax.swing.JLabel();
        dayOneLabel = new javax.swing.JLabel();
        dOneHigh = new javax.swing.JLabel();
        dayOneLow = new javax.swing.JLabel();
        currentTemp = new javax.swing.JLabel();
        iconLabelOne = new javax.swing.JLabel();
        iconLabelTwo = new javax.swing.JLabel();
        iconLabelThree = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        dayTwoLabel.setText("dayTwo");

        dTwoHigh.setText("dayTwoHigh");

        dTwoLow.setText("dayTwoLow");

        dayThreeLabel.setText("dayThree");

        dThreeHigh.setText("dayThreeHigh");

        dThreeLow.setText("dayThreeLow");

        cityLabel.setFont(new java.awt.Font("Lao MN", 1, 24)); // NOI18N
        cityLabel.setText("Toronto, Ontario");

        currentDay.setFont(new java.awt.Font("Lao MN", 0, 14)); // NOI18N
        currentDay.setText("Current Day");

        currentCondition.setText("currentConditions");

        dayOneLabel.setFont(new java.awt.Font("Lao MN", 0, 14)); // NOI18N
        dayOneLabel.setText("DayOne");
        dayOneLabel.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                dayOneLabelComponentShown(evt);
            }
        });

        dOneHigh.setText("dayOneHigh");

        dayOneLow.setText("jLabel1");

        currentTemp.setText("jLabel1");

        iconLabelOne.setText("jLabel1");

        iconLabelTwo.setText("jLabel1");

        iconLabelThree.setText("jLabel1");

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGap(98, 98, 98)
                        .addComponent(currentDay))
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(backgroundLayout.createSequentialGroup()
                                .addGap(60, 60, 60)
                                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(backgroundLayout.createSequentialGroup()
                                        .addComponent(dThreeLow)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 84, Short.MAX_VALUE)
                                        .addComponent(iconLabelThree))
                                    .addGroup(backgroundLayout.createSequentialGroup()
                                        .addComponent(dTwoLow)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(iconLabelTwo))))
                            .addGroup(backgroundLayout.createSequentialGroup()
                                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(currentTemp)
                                    .addComponent(currentCondition)
                                    .addComponent(dayOneLow))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(iconLabelOne))))
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(dayOneLabel))
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dOneHigh)
                            .addComponent(cityLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(backgroundLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(dayTwoLabel))
                            .addComponent(dTwoHigh)
                            .addGroup(backgroundLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(dayThreeLabel))
                            .addComponent(dThreeHigh))))
                .addGap(37, 37, 37))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(cityLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(currentDay)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(currentCondition)
                .addGap(18, 18, 18)
                .addComponent(currentTemp)
                .addGap(77, 77, 77)
                .addComponent(dayOneLabel)
                .addGap(8, 8, 8)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dOneHigh)
                    .addComponent(dayOneLow)
                    .addComponent(iconLabelOne))
                .addGap(18, 18, 18)
                .addComponent(dayTwoLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dTwoHigh)
                    .addComponent(dTwoLow)
                    .addComponent(iconLabelTwo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(dayThreeLabel)
                .addGap(12, 12, 12)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dThreeLow)
                    .addComponent(dThreeHigh)
                    .addComponent(iconLabelThree))
                .addContainerGap(104, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void dayOneLabelComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_dayOneLabelComponentShown
        // TODO add your handling code here:
    }//GEN-LAST:event_dayOneLabelComponentShown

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
            java.util.logging.Logger.getLogger(WeatherUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(WeatherUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(WeatherUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(WeatherUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new WeatherUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JLabel cityLabel;
    private javax.swing.JLabel currentCondition;
    private javax.swing.JLabel currentDay;
    private javax.swing.JLabel currentTemp;
    private javax.swing.JLabel dOneHigh;
    private javax.swing.JLabel dThreeHigh;
    private javax.swing.JLabel dThreeLow;
    private javax.swing.JLabel dTwoHigh;
    private javax.swing.JLabel dTwoLow;
    private javax.swing.JLabel dayOneLabel;
    private javax.swing.JLabel dayOneLow;
    private javax.swing.JLabel dayThreeLabel;
    private javax.swing.JLabel dayTwoLabel;
    private javax.swing.JLabel iconLabelOne;
    private javax.swing.JLabel iconLabelThree;
    private javax.swing.JLabel iconLabelTwo;
    // End of variables declaration//GEN-END:variables
}
