package com.example;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Map;

public class EloszlasokPanel extends JPanel {

    private final ActionListener backAction;
    private  Map<String, Double> data; 

    /**
     * Konstruktor: Inicializálja az Eloszlás Panelt.
     * @param backAction A Vissza gombhoz rendelt akció.
     * @param data A kezdeti adatok a diagram megjelenítéséhez (Map<Kategória, Százalék>).
     */
    public EloszlasokPanel(ActionListener backAction, Map<String, Double> data) {
        this.backAction = backAction;
        this.data = data;
        initComponents();
    }

    /**
     * Inicializálja a panel Swing komponenseit és beállítja a BorderLayout-ot.
     */
    private void initComponents() {       
        JButton backButton = new JButton("Vissza");
        backButton.addActionListener(backAction);
        
        setLayout(new BorderLayout()); 
        add(backButton, BorderLayout.SOUTH);
        
        setPreferredSize(new Dimension(450, 400)); 
    }

    /**
     * A diagram rajzolási logikája.
     * * Ez a metódus felülírja az alapértelmezett festési rutint, és kirajzolja
     * az oszlopdiagramot a 'data' Map adatai alapján.
     * @param g A grafikus kontextus.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Graphics2D g2d = (Graphics2D) g;
        int szelesseg = getWidth(); //450
        int magassag = getHeight(); //400
        
        g2d.setColor(Color.DARK_GRAY);
        Font eredeti=getFont();
        Font felkover=eredeti.deriveFont(Font.BOLD,18f);

        g2d.setFont(felkover);
        g2d.drawString("Eloszlás diagramok az adatbázisról", szelesseg / 2-150, 30);
        g2d.setFont(eredeti);
        
        
        int db=data.size();

        int tav=50-db*2;
        if (db*2>44){
            tav=5;
        }
        
        int x = 40; 
        int barWidth = (szelesseg-x*2-(db-1)*tav)/db;
        int start = 41;
        int y = magassag-60; //340
        int lineend=szelesseg - 41;
        g2d.drawLine(x, y, lineend, y); // Vízszintes tengely
        g2d.drawLine(x, y, x, 116);
        g2d.drawLine(lineend,y,lineend, 116);
        for (int i=1;i<6;i++){
            int height=y-i*60;
            g2d.drawLine(x, height, lineend, height);
            String szazalek=String.valueOf(100/5*i)+"%";
            g2d.drawString(szazalek,x-30,height+5);
        }

        
        Color[] colors = {Color.YELLOW, Color.GREEN, Color.ORANGE, Color.RED, Color.MAGENTA, Color.PINK, Color.GRAY, Color.BLUE};
        int colorIndex = 0;
        
        for (Map.Entry<String, Double> entry : data.entrySet()) {
            double percent = entry.getValue();
            String label = entry.getKey();
            int barHeight = (int) (percent*3)-1; 
            
            g2d.setColor(colors[colorIndex % colors.length]);
            g2d.fillRect(start, y - barHeight, barWidth, barHeight);
            
            g2d.setColor(Color.black);
            // Címkék rajzolása az oszlopok alá
            
            int egykarakterPixelben=3;
            g2d.drawString(label, start+barWidth/2-egykarakterPixelben*(label.length()), y + 20); 
            g2d.drawString(String.valueOf((int)(Math.ceil(percent)))+"%",start+barWidth/2-egykarakterPixelben*3,y-barHeight-2);
            
            start += barWidth + tav;
            colorIndex++;
        }
    }
    public void updateChartData(Map<String, Double> uj) {
        this.data = uj;
     repaint();
    }



}