package aufgabenop5001_03;

public class Kaffeeautomat
{
    static void main()
    {
        new KaffeeMahlen().start();
        new Thread(new WasserErhitzen()).start();
        new Thread(new TasseBereitstellen()).start();
    }
}

class KaffeeMahlen extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Kaffee wird gemahlen.");

        try
        {
            Thread.sleep(1_000);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }

        System.out.println("Kaffee wurde gemahlen.");

    }
}

class WasserErhitzen implements Runnable
{
    @Override
    public void run()
    {
        System.out.println("Wasser wird erhitzt.");

        try
        {
            Thread.sleep(2_000);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }

        System.out.println("Wasser wurde erhitzt.");
    }
}

class TasseBereitstellen implements Runnable
{
    @Override
    public void run()
    {
        System.out.println("Tasse wird bereitgestellt.");

        try
        {
            Thread.sleep(3_000);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }

        System.out.println("Tasse wurde bereitgestellt.");
    }
}
