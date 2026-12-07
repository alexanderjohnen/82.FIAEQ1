package templateop5005_01_projekt;

import javax.swing.*;
import java.util.ArrayList;

public class GUIWeihnachtsBaeckerei
{
    private JLabel labelTitle;
    private JComboBox ofenRezeptComboBox;
    private JButton bestaetigenButton;
    private JButton bestaetigenButton1;
    private JButton anpassenButton;
    private JPanel bossPanel;
    private JList<String> list1;
    private JList<String> list2;

    private final ArrayList<OfenWeihnachtsBaeckerei> ofenliste = new ArrayList<>();
    private final ArrayList<RezeptWeihnachsBaeckerei> rezeptListe = new ArrayList<>();
    private DefaultListModel<String> listModelOefen;
    private DefaultListModel<String> listModelRezepte;

    public GUIWeihnachtsBaeckerei()
    {
        ofenRezeptComboBox.addItem(new OfenWeihnachtsBaeckerei("Neuer Ofen").getName());
        ofenRezeptComboBox.addItem(new RezeptWeihnachsBaeckerei("Neues Rezept").getName());

        bestaetigenButton.addActionListener(e ->
        {
            int ofenNummer = ofenliste.size() + 1;
            int rezeptNummer = rezeptListe.size() + 1;
            String ofenName = "Ofen " + ofenNummer;
            String rezeptName = "Rezept " + rezeptNummer;

            if (ofenRezeptComboBox.getSelectedItem().equals("Neuer Ofen"))
            {
                OfenWeihnachtsBaeckerei neuerOfen = new OfenWeihnachtsBaeckerei(ofenName);
                ofenliste.add(neuerOfen);

                listModelOefen.addElement(ofenName);
            }

            if (ofenRezeptComboBox.getSelectedItem().equals("Neues Rezept"))
            {
                RezeptWeihnachsBaeckerei neuesRezept = new RezeptWeihnachsBaeckerei(rezeptName);
                rezeptListe.add(neuesRezept);

                listModelRezepte.addElement(rezeptName);
            }
        });
    }

    public JPanel getPanel()
    {
        return bossPanel;
    }

    private void createUIComponents()
    {
        this.listModelOefen = new DefaultListModel<>();
        list1 = new JList<>(this.listModelOefen);

        this.listModelRezepte = new DefaultListModel<>();
        list2 = new JList<>(this.listModelRezepte);
    }
}
