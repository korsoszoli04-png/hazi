package com.example;

import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CarServiceGUI extends JFrame {
   
    
    // A CardLayout és a fő konténer panel
    private final CardLayout cardLayout;
    private final JPanel mainCardPanel;
    
    private final MenuPanel menuPanel;
    private final DeletePanel deletePanel;
    private final ServicePackageInfoPanel servicePackageInfoPanel;
    private final EloszlasokPanel chartPanel;
    private final CustomerCostsPanel costsPanel;
    private final UgyfelKeres searchPanel;
    private final CsomagManipulacio manipulacioPanel;

    private final UgyfelTarolo ugyfelTarolo;
    private final SzervizTarolo szervizTarolo;

    public CarServiceGUI() {
        // Inicializáljuk a fő panelt és az elrendezést
        mainCardPanel = new JPanel();
        mainCardPanel.setLayout(new CardLayout());
        cardLayout = (CardLayout) mainCardPanel.getLayout();
        Map<String, Double> eloszlas = new HashMap<>();

        this.ugyfelTarolo = new UgyfelTarolo(); 
        this.szervizTarolo = new SzervizTarolo(); 

        ugyfelTarolo.adatokBetolteseTxtbol();
        szervizTarolo.adatokBetolteseJsonbol();

        // Inicializáljuk a paneleket, átadva a váltáshoz szükséges metódus referenciákat
        menuPanel = new MenuPanel(this::showDeleteCard, this::showListCosts, this::showUgyfelKeresCard, this::showServicePackageInfoCard, this::showManipulacio, this::showMarkakDiagram, this::showPenzEloszlasaDiagram, this::showCsomagokDiagram);
        deletePanel = new DeletePanel(this::showMenuCard, this::confirmDeleteAction);
        servicePackageInfoPanel = new ServicePackageInfoPanel(this::showMenuCard);
        chartPanel = new EloszlasokPanel(this::showMenuCard, eloszlas);
        searchPanel=new UgyfelKeres(this::showMenuCard, this::confirmSearchAction);
        manipulacioPanel=new CsomagManipulacio(this::showMenuCard, this::confirmSaveAction);
        costsPanel = new CustomerCostsPanel(this::showMenuCard, ugyfelTarolo, szervizTarolo);
        this.setResizable(false);
        initComponents();
    }
    
    private void initComponents() {

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        
        // Panelek hozzáadása a CardLayout-hoz + itt állítom be az egyedi neveket is
        mainCardPanel.add(menuPanel, "menuCard");
        mainCardPanel.add(deletePanel, "deleteCard"); 
        mainCardPanel.add(servicePackageInfoPanel, "servicePackageInfoCard"); 
        mainCardPanel.add(chartPanel, "chartCard");
        mainCardPanel.add(costsPanel, "costsCard");
        mainCardPanel.add(searchPanel, "searchCard");
        mainCardPanel.add(manipulacioPanel,"manipulacioCard");

        //FŐ ABLAK ELRENDEZÉSE
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainCardPanel, BorderLayout.CENTER);
        pack();//Átméretezés, hogy illeszkedjen a gombok köré
    } 

            /**
     * Létrehozza a Márkák eloszlását tartalmazó Map-et.
     * (Ide jönne a valós adatlekérdezés az UgyfelTarolo-ból!)
     */
    private Map<String, Double> createMarkakEloszlas() {
        return EloszlasSzamol.getMarkakEloszlasa(ugyfelTarolo);
    }
    
    /**
     * Létrehozza a Pénz/Költség eloszlását tartalmazó Map-et.
     * (Ide jönne a valós adatlekérdezés a SzervizTarolo-ból!)
     */
    private Map<String, Double> createPenzEloszlas() {
        int oraber = 10000;   
        return EloszlasSzamol.getPenzEloszlasa(szervizTarolo, oraber);
    }

    /**
 * Létrehozza a Csomagok eloszlását tartalmazó Map-et.
 * (Ez a metódus a valós lekérdezést szimulálja az UgyfelTarolo-ból)
 */
private Map<String, Double> createCsomagokEloszlasa() {
    return EloszlasSzamol.getCsomagokEloszlasa(ugyfelTarolo);
}

private void showChartWithData(Map<String, Double> data) {
        if (data != null && !data.isEmpty()) {
            chartPanel.updateChartData(data);
            cardLayout.show(mainCardPanel, "chartCard"); 
        } else {
            JOptionPane.showMessageDialog(this, "Nincs adat a kiválasztott diagramhoz!");
        }
    }

    
    private void showDeleteCard(ActionEvent evt) {                                         
        cardLayout.show(mainCardPanel, "deleteCard");
        deletePanel.clearLicensePlateField();
    }

    private void showUgyfelKeresCard(ActionEvent evt) {                                         
        cardLayout.show(mainCardPanel, "searchCard");
        deletePanel.clearLicensePlateField();
    }


    
    private void showMenuCard(ActionEvent evt) {                                         
        cardLayout.show(mainCardPanel, "menuCard");
    }

    private void showServicePackageInfoCard(ActionEvent evt) {
        cardLayout.show(mainCardPanel, "servicePackageInfoCard");
    }

    private void showMarkakDiagram(ActionEvent evt) {
        showChartWithData(createMarkakEloszlas()); // Adatok létrehozása és azonnali átadása
    }

    private void showPenzEloszlasaDiagram(ActionEvent evt) {
        showChartWithData(createPenzEloszlas()); // Adatok létrehozása és azonnali átadása
    }

    private void showCsomagokDiagram(ActionEvent evt) {
        showChartWithData(createCsomagokEloszlasa()); 
    }

    private void showListCosts(ActionEvent evt){
        costsPanel.refreshData();
        cardLayout.show(mainCardPanel, "costsCard");
    }

    private void showManipulacio(ActionEvent evt){
        cardLayout.show(mainCardPanel, "manipulacioCard");
    }
    
    // -------------------------------------------------------------------------
    //                             ÜZLETI AKCIÓK
    // -------------------------------------------------------------------------
    
    private void confirmDeleteAction(ActionEvent evt) {
        String licensePlate = deletePanel.getLicensePlate();
        if (ugyfelTarolo.ugyfelKereseseRendszamAlapjan(licensePlate)!=null && licensePlate.length()==7){
        ugyfelTarolo.ugyfelTorlese(licensePlate);
        szervizTarolo.bejegyzesekTorlese(licensePlate);
        ugyfelTarolo.adatokMenteseTxtbe();
        szervizTarolo.adatokMenteseJsonba();
        JOptionPane.showMessageDialog(this, "Törlés végrehajtása a rendszámra: " + licensePlate);
        }else{
            JOptionPane.showMessageDialog(this, "Kérlek, adj meg egy érvényes rendszámot!", "Keresési Hiba", JOptionPane.WARNING_MESSAGE);
        return;
        }
         
    }
    
    

private void confirmSearchAction(ActionEvent evt) {
    String rendszam = searchPanel.getLicensePlate().trim(); 

    if (rendszam.isEmpty() || rendszam.equals("Keresendő rendszám...")) {
        JOptionPane.showMessageDialog(this, "Kérlek, adj meg egy érvényes rendszámot!", "Keresési Hiba", JOptionPane.WARNING_MESSAGE);
        return;
    }
    Ugyfel keresettUgyfel = ugyfelTarolo.ugyfelKereseseRendszamAlapjan(rendszam);
    
    if (keresettUgyfel != null) {
        DefaultTableModel model = UgyfelModelSeged.createSearchResultModel(keresettUgyfel);

        searchPanel.setResultData(model);
        cardLayout.show(mainCardPanel, "searchCard"); 
        
    } else {
        searchPanel.setResultData(UgyfelModelSeged.createEmptyTableModel());
        JOptionPane.showMessageDialog(this, "A rendszámhoz (" + rendszam + ") nem tartozik ügyfél!", "Nincs Találat", JOptionPane.ERROR_MESSAGE);
    }
}

private void confirmSaveAction(ActionEvent evt) {

    ((Alap)Csomag.ALAP).setAlkatreszKedv(Double.parseDouble(manipulacioPanel.getAlapSzorzo())/100.0);
    ((Premium)Csomag.PREMIUM).setVegosszegKedv(Double.parseDouble(manipulacioPanel.getPremiumSzorzo()) / 100.0);
    ((Komfort)Csomag.KOMFORT).setKritikusPercek(Integer.parseInt(manipulacioPanel.getKomfortKritikusPercek()));
    ((Komfort)Csomag.KOMFORT).setMunkadijSzorzo(Double.parseDouble(manipulacioPanel.getKomfortSzorzo()) / 100.0);
    servicePackageInfoPanel.refreshTableData();
    
    JOptionPane.showMessageDialog(this, "Csomag kedvezmények mentve.", "Siker", JOptionPane.INFORMATION_MESSAGE);
}
}
    