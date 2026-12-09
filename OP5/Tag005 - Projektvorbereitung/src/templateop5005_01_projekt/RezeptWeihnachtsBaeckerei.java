package templateop5005_01_projekt;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class RezeptWeihnachtsBaeckerei
{
    private String name;
    private int nummer = 1;
    private List<String> zutaten;
    private static final ArrayList<RezeptWeihnachtsBaeckerei> rezeptListe = new ArrayList<>();

    RezeptWeihnachtsBaeckerei(int nummer, List<String> zutaten)
    {
        this.nummer = nummer;
        this.name = "Rezept " + nummer;
        this.zutaten = new ArrayList<>();
    }

    public RezeptWeihnachtsBaeckerei(int neueNummer)
    {
        this.nummer = neueNummer;
        this.name = "Rezept " + neueNummer;
    }

    public int getNummer()
    {
        return nummer;
    }

    public void setNummerUndName(int neueNummer)
    {
        this.nummer = neueNummer;
        this.name = "Rezept " + neueNummer;
    }

    public String getName()
    {
        return name;
    }

    public void zutatHinzufuegen(String zutat)
    {
        zutaten.add(zutat);
    }

    public List<String> getZutaten()
    {
        return zutaten;
    }

    @Override
    public String toString()
    {
        return name; // JList zeigt dadurch automatisch z. B. "Rezept 1" an
    }

    public static void rezeptHinzufuegen(JComboBox<?> ofenRezeptBox, DefaultListModel<RezeptWeihnachtsBaeckerei> rezeptListModel)
    {
        if (ofenRezeptBox.getSelectedItem().equals("Neues Rezept"))
        {
            int neueNummer = rezeptListModel.getSize() + 1;
            RezeptWeihnachtsBaeckerei neuesRezept = new RezeptWeihnachtsBaeckerei(neueNummer);
            rezeptListModel.addElement(neuesRezept);
        }
    }

    public static void rezeptEntfernen(JList<RezeptWeihnachtsBaeckerei> angelegteRezepte)
    {
        DefaultListModel<RezeptWeihnachtsBaeckerei> listModel =
                (DefaultListModel<RezeptWeihnachtsBaeckerei>) angelegteRezepte.getModel();

        int index = angelegteRezepte.getSelectedIndex();

        if (index == -1)
        {
            return; // nichts ausgewählt
        }

        listModel.remove(index);

        // Alle verbliebenen Rezepte neu durchnummerieren
        for (int i = 0; i < listModel.getSize(); i++)
        {
            RezeptWeihnachtsBaeckerei r = listModel.getElementAt(i);
            r.setNummerUndName(i + 1);
            listModel.set(i, r); // stößt die Neuzeichnung in der JList an
        }
    }
}
