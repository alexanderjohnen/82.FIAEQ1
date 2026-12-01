package templateop5002_02_forkjoinpool;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

public class ForkJoinPoolDemo
{
    static void main()
    {
//        int[] zahlen = new int[1000000];
//        Random random = new Random();
//
//        for (int i = 0; i < zahlen.length; i++)
//        {
//            zahlen[i] = random.nextInt();
//        }
//
//        Arrays.parallelSort(zahlen);
//
//        // System.out.println("Erste 10 sortierte Zahlen: " + Arrays.toString(Arrays.copyOf(zahlen, 10)));
//
//        System.out.println(Arrays.toString(zahlen));
//
//        System.out.println("Parallelität des gemeinsamen ForkJoinPools: " + ForkJoinPool.commonPool().getParallelism());
//
//        System.out.println("Anzahl der Prozessoren: " + Runtime.getRuntime().availableProcessors());

        // ------------------------------------------------------------------------------------------------------------------------

        ForkJoinPool eigenerPool = new ForkJoinPool(2);

        try
        {
            eigenerPool.execute(() -> zeigeThreadInfo("Aufgabe A"));
            eigenerPool.execute(() -> zeigeThreadInfo("Aufgabe B"));
        } finally
        {
            eigenerPool.shutdown();
        }

        try
        {
            eigenerPool.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e)
        {

        }

        System.out.println("Fertig");
    }

    private static void zeigeThreadInfo(String aufgabe)
    {
        System.out.println(aufgabe + " läuft auf " + Thread.currentThread().getName());

        try
        {
            Thread.sleep(500);
        } catch (InterruptedException e)
        {

        }
    }
}
