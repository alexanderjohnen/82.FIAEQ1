package templateop5005_01_projekt;

import javax.swing.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OfenWeihnachtsBaeckerei
{
    private String name;
    private int nummer;
    private Status status;
    private static final ArrayList<OfenWeihnachtsBaeckerei> ofenliste = new ArrayList<>();

    OfenWeihnachtsBaeckerei(int nummer)
    {
        this.nummer = nummer;
        this.name = "Ofen " + nummer;
    }

    public int getNummer()
    {
        return nummer;
    }

    public void setNummerUndName(int neueNummer)
    {
        this.nummer = neueNummer;
        this.name = "Ofen " + neueNummer;
    }

    public Status getStatus()
    {
        return status;
    }

    public void setStatus(Status status)
    {
        this.status = status;
    }

    @Override
    public String toString()
    {
        return name; // JList zeigt dadurch automatisch z. B. "Rezept 1" an
    }

    public static void ofenHinzufuegen(JComboBox<?> ofenRezeptBox, DefaultListModel<OfenWeihnachtsBaeckerei> ofenListModel)
    {

        if (ofenRezeptBox.getSelectedItem().equals("Neuer Ofen"))
        {
            // int neueNummer = ofenListModel.getSize() + 1;
            // OfenWeihnachtsBaeckerei neuerOfen = new OfenWeihnachtsBaeckerei(neueNummer);
            try
            {
                List<OfenWeihnachtsBaeckerei> oefen = Datenbank.ladeOefen();
                for (OfenWeihnachtsBaeckerei ofen : oefen)
                {
                    ofenListModel.addElement(ofen);
                }
            } catch (SQLException e)
            {
                throw new RuntimeException(e);
            }
        }
    }

    public static void rezeptEntfernen(JList<OfenWeihnachtsBaeckerei> angelegteRezepte)
    {
        DefaultListModel<OfenWeihnachtsBaeckerei> listModel =
                (DefaultListModel<OfenWeihnachtsBaeckerei>) angelegteRezepte.getModel();

        int index = angelegteRezepte.getSelectedIndex();

        if (index == -1)
        {
            return; // nichts ausgewählt
        }

        listModel.remove(index);

        // Alle verbliebenen Öfen neu durchnummerieren
        for (int i = 0; i < listModel.getSize(); i++)
        {
            OfenWeihnachtsBaeckerei r = listModel.getElementAt(i);
            r.setNummerUndName(i + 1);
            listModel.set(i, r); // stößt die Neuzeichnung in der JList an
        }
    }
}
