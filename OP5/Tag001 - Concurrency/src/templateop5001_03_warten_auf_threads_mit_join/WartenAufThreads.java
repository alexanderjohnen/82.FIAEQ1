package templateop5001_03_warten_auf_threads_mit_join;

public class WartenAufThreads
{
    static void main()
    {
        Thread arbeiter = new Thread(() ->
        {
            System.out.println("Arbeiter: Ich fange an.");

            try
            {
                Thread.sleep(5_000);
            } catch (InterruptedException e)
            {
                System.out.println("Arbeiter: Abbruchsignal erhalten.");
                return;
            }

            System.out.println("Arbeiter: Ich bin fertig mit meiner Arbeit!");

        });

        arbeiter.start();

        try
        {
            Thread.sleep(3_000);
            // arbeiter.interrupt();
            arbeiter.join();
        }
        catch (InterruptedException e)
        {
            return;
        }

        System.out.println("Main: Der Arbeiter ist fertig mit seiner Arbeit und wurde beendet. Weiter geht's.");

    }
}
