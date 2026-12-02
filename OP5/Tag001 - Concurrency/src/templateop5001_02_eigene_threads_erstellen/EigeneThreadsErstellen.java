package templateop5001_02_eigene_threads_erstellen;

public class EigeneThreadsErstellen
{
    static void main()
    {
        System.out.println("main() läuft in: " + Thread.currentThread().getName());

        EigenerThread eigenerThread = new EigenerThread();
        EigeneAufgabe eigeneAufgabe = new EigeneAufgabe();

        Thread threadMitAufgabe = new Thread(eigeneAufgabe);

        eigenerThread.start();
        threadMitAufgabe.start();

        System.out.println("main() läuft weiterhin in: " + Thread.currentThread().getName());

    }
}

class EigenerThread extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Eine Instanz der Thread-Unterklasse läuft in: " + Thread.currentThread().getName());
    }
}

class EigeneAufgabe implements Runnable
{
    @Override
    public void run()
    {
        System.out.println("Die Runnable Aufgabe läuft in: " + Thread.currentThread().getName());
    }
}
