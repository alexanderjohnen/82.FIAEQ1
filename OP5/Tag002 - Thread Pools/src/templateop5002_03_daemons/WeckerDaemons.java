package templateop5002_03_daemons;

public class WeckerDaemons
{
    static void main()
    {
        System.out.println("Main: Ich starte zwei Wecker.");

        Thread daemonWecker = new Thread(() -> klingeln("Daemon-Wecker", 10));

        Thread vordergrundWecker = new Thread(() -> klingeln("Vordergrund-Wecker", 5));

        daemonWecker.setDaemon(true);
        vordergrundWecker.setDaemon(false);

        daemonWecker.start();
        vordergrundWecker.start();

        try
        {
            // daemonWecker.join();
            Thread.sleep(500);
        } catch (InterruptedException e)
        {

        }

        System.out.println("Main: Meine Arbeit ist beendet");

    }

    public static void klingeln(String name, int anzahl)
    {
        for (int i = 1; i <= anzahl; i++)
        {
            System.out.println(name + " : Klingeling " + i + "/" + anzahl);

            try
            {
                Thread.sleep(300);
            } catch (InterruptedException e)
            {

            }
        }

        System.out.println(name + ": Alle Wecksignale gesendet.");
    }
}
