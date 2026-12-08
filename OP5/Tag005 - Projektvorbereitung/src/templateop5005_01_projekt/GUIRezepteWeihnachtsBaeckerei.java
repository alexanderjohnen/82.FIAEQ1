package templateop5005_01_projekt;

import javax.swing.*;
import java.awt.*;

public class GUIRezepteWeihnachtsBaeckerei extends JDialog
{
    private JPanel contentFrame;
    private JTextField textField1;
    private JPasswordField passwordField1;
    private JButton bestaetigenButton;
    private DefaultListModel<RezeptWeihnachtsBaeckerei> rezeptModel;

    public GUIRezepteWeihnachtsBaeckerei(Window owner, DefaultListModel<RezeptWeihnachtsBaeckerei> rezeptModel)
    {

        //Sorgt dafür, dass die Weihnachtsbäckerei in diesem Moment nicht ausgewählt werden kann
        super(owner, Dialog.ModalityType.APPLICATION_MODAL);

        this.rezeptModel = rezeptModel;

        setContentPane(contentFrame);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        bestaetigenButton.addActionListener(e ->
        {
        });
    }
}
