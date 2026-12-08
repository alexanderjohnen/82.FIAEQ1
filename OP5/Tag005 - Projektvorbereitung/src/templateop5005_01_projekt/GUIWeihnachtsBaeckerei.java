package templateop5005_01_projekt;

import javax.swing.*;
import java.awt.*;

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


        anlegenButton.addActionListener(e ->
        {
            OfenWeihnachtsBaeckerei.ofenHinzufuegen(ofenRezeptComboBox, listModelOefen);

            RezeptWeihnachtsBaeckerei.rezeptHinzufuegen(ofenRezeptComboBox, listModelRezepte);
        });

        entfernenButton.addActionListener(e ->
                {
                    OfenWeihnachtsBaeckerei.rezeptEntfernen(list1);

                    RezeptWeihnachtsBaeckerei.rezeptEntfernen(list2);
                }
        );

        // Am Anfang deaktiviert/versteckt starten, weil noch nichts ausgewählt ist
        bearbeitenButton.setVisible(false);

        list2.addListSelectionListener(e ->
        {
            boolean istAusgewaehlt = list2.getSelectedValue() != null;
            bearbeitenButton.setVisible(istAusgewaehlt);
        });

        bearbeitenButton.addActionListener(e ->
        {
            RezeptWeihnachtsBaeckerei ausgewaehltesRezept = list2.getSelectedValue();
            if (ausgewaehltesRezept != null)
            {
                zeigeRezeptfenster();
            }
        });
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
}
