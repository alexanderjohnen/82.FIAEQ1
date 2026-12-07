package templateop5003_01_zaehler;

import templateop5003_02_problem_race_conditions.UnsichererZaehler;
import templateop5003_03_synchronized_add_method.SynchronisierterZaehler;
import templateop5003_04_synchronized_add_block.SynchronisierterBlockZaehler;
import templateop5003_05_reentrant_lock.ReentrantLockZaehler;
import templateop5003_06_atomic_integer.AtomicIntegerZaehler;

public class Main
{
    private static final int ANZAHL = 1_000_000;

    static void main() throws InterruptedException
    {
        // IZaehler zaehler = new UnsichererZaehler();
        // IZaehler zaehler = new SynchronisierterZaehler();
        // IZaehler zaehler = new SynchronisierterBlockZaehler();
        // IZaehler zaehler = new ReentrantLockZaehler();
        IZaehler zaehler = new AtomicIntegerZaehler();

        Runnable aufgabe = () ->
        {
            for (int i = 0; i < ANZAHL; i++)
            {
                zaehler.add();
            }
        };

        Thread t1 = new Thread(aufgabe,"T1");
        Thread t2 = new Thread(aufgabe, "T2");

        long start = System.nanoTime();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        long dauerMs = (System.nanoTime() - start) / 1_000_000;

        System.out.println("Erwartet: " + (2 * ANZAHL));
        System.out.println("Tatsächlich: " + zaehler.getValue());
        System.out.println("Dauer: " + dauerMs + " ms");
    }
}
