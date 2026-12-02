package templateop5001_01_prozess_und_main_thread;

public class Main
{
    static void main()
    {
        Thread aktuellerThread = Thread.currentThread();
        System.out.println("Name des aktuellen Threads: " + aktuellerThread.getName() + " mit der ID " + aktuellerThread.threadId());
        System.out.println("Zustand des aktuellen Threads: " + aktuellerThread.getState());

        zeigeAusfuehrendenThread();
    }

    private static void zeigeAusfuehrendenThread()
    {
        System.out.println("Name des aktuellen Threads: " + Thread.currentThread().getName() + " mit der ID " + Thread.currentThread().threadId());
        System.out.println("Zustand des aktuellen Threads: " + Thread.currentThread().getState());
    }
}
