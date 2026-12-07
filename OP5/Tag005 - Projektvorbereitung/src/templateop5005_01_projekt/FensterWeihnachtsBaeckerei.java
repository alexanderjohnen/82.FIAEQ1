package templateop5005_01_projekt;

import javax.swing.*;

public class FensterWeihnachtsBaeckerei
{
    public static void initialize()
    {
        JFrame frame = new JFrame();

        frame.setTitle("Weihnachtsbäckerei");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GUIWeihnachtsBaeckerei baeckerei = new GUIWeihnachtsBaeckerei();

        frame.setContentPane(baeckerei.getPanel());

        frame.pack();

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}
