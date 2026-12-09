package templateop5005_01_projekt;

import javax.swing.*;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionListener;

public class GUIWeihnachtsBaeckerei
{
    private JLabel labelTitle;
    private JComboBox ofenRezeptComboBox;
    private JButton anlegenButton;
    private JButton entfernenButton;
    private JPanel contentFrame;
    private JList<OfenWeihnachtsBaeckerei> list1;
    private JList<RezeptWeihnachtsBaeckerei> list2;
    private JButton bearbeitenButton;


    private DefaultListModel<OfenWeihnachtsBaeckerei> listModelOefen;
    private DefaultListModel<RezeptWeihnachtsBaeckerei> listModelRezepte;

    public GUIWeihnachtsBaeckerei()
    {
        ofenRezeptComboBox.addItem("Neuer Ofen");
        ofenRezeptComboBox.addItem("Neues Rezept");

        // Am Anfang deaktiviert/versteckt starten, weil noch nichts ausgewählt ist
        bearbeitenButton.setVisible(false);
        entfernenButton.setVisible(false);

        ActionListener gemeinsameAktion = e ->
        {
            Object quelle = e.getSource();

            if (quelle == anlegenButton)
            {
                OfenWeihnachtsBaeckerei.ofenHinzufuegen(ofenRezeptComboBox, listModelOefen);
                RezeptWeihnachtsBaeckerei.rezeptHinzufuegen(ofenRezeptComboBox, listModelRezepte);
            } else if (quelle == entfernenButton)
            {
                OfenWeihnachtsBaeckerei.rezeptEntfernen(list1);
                RezeptWeihnachtsBaeckerei.rezeptEntfernen(list2);
            }

            aktualisiereButtonZustand();
        };

        bearbeitenButton.addActionListener(e ->
        {
            RezeptWeihnachtsBaeckerei ausgewaehltesRezept = list2.getSelectedValue();

            if (ausgewaehltesRezept != null)
            {
                zeigeRezeptfenster();
            }
        });

        anlegenButton.addActionListener(gemeinsameAktion);
        entfernenButton.addActionListener(gemeinsameAktion);

        ListSelectionListener gemeinsameAktionListen = e ->
        {
            if (e.getSource() == list1.getSelectionModel() && list1.getSelectedValue() != null)
            {
                list2.clearSelection();
            } else if (e.getSource() == list2.getSelectionModel() && list2.getSelectedValue() != null)
            {
                list1.clearSelection();
            }

            aktualisiereButtonZustand();

        };

//        list1.addListSelectionListener(e -> {
//            if (list1.getSelectedValue() != null) {
//                list2.clearSelection();
//            }
//            aktualisiereButtonZustand();
//        });
//
//        list2.addListSelectionListener(e -> {
//            if (list2.getSelectedValue() != null) {
//                list1.clearSelection();
//            }
//            aktualisiereButtonZustand();
//        });
    }

    public JPanel getPanel()
    {
        return contentFrame;
    }

    private void createUIComponents()
    {
        this.listModelOefen = new DefaultListModel<>();
        list1 = new JList<>(this.listModelOefen);

        this.listModelRezepte = new DefaultListModel<>();
        list2 = new JList<>(this.listModelRezepte);
    }

    public void zeigeRezeptfenster()
    {

        Window owner = SwingUtilities.getWindowAncestor(contentFrame);

        DefaultListModel<RezeptWeihnachtsBaeckerei> model =
                (DefaultListModel<RezeptWeihnachtsBaeckerei>) list2.getModel();
        GUIRezepteWeihnachtsBaeckerei r = new GUIRezepteWeihnachtsBaeckerei(owner, model);

        r.pack();
        r.setLocationRelativeTo(contentFrame);
        r.setVisible(true);
    }

    private void aktualisiereButtonZustand()
    {
        boolean ofenAusgewaehlt = list1.getSelectedValue() != null;
        boolean rezeptAusgewaehlt = list2.getSelectedValue() != null;

        bearbeitenButton.setVisible(rezeptAusgewaehlt);
        entfernenButton.setVisible(ofenAusgewaehlt || rezeptAusgewaehlt);
    }
}
